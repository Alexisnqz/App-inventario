package com.example.appinventario;


import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.appinventario.databinding.ActivityInventarioBinding;
import org.json.JSONObject;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

public class InventarioActivity extends AppCompatActivity {
    private ActivityInventarioBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityInventarioBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnGuardar.setOnClickListener(v -> enviarDatos("guardar_inventario.php"));
        binding.btnActualizar.setOnClickListener(v -> enviarDatos("actualizar_inventario.php"));
        binding.btnBorrar.setOnClickListener(v -> enviarDatos("borrar_inventario.php"));

        binding.btnBuscar.setOnClickListener(v -> {
            String codigo = binding.etCodigoProducto.getText().toString();
            try {
                URL url = new URL("http://10.0.2.2/appinventario/buscar_inventario.php");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setDoOutput(true);

                String datos = "codigo=" + URLEncoder.encode(codigo, "UTF-8");
                OutputStreamWriter writer = new OutputStreamWriter(conn.getOutputStream());
                writer.write(datos);
                writer.flush();

                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder resultado = new StringBuilder();
                String linea;
                while ((linea = reader.readLine()) != null) {
                    resultado.append(linea);
                }

                if (resultado.toString().equals("NO ENCONTRADO")) {
                    Toast.makeText(this, "Inventario no encontrado", Toast.LENGTH_SHORT).show();
                } else {
                    JSONObject json = new JSONObject(resultado.toString());
                    binding.etUbicacion.setText(json.getString("ubicacion"));
                    binding.etStock.setText(json.getString("stock"));
                }

                writer.close();
                reader.close();
                conn.disconnect();

            } catch (Exception e) {
                Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                e.printStackTrace();
            }
        });
    }

    private void enviarDatos(String archivoPHP) {
        String codigo = binding.etCodigoProducto.getText().toString();
        String ubicacion = binding.etUbicacion.getText().toString();
        String stock = binding.etStock.getText().toString();

        try {
            URL url = new URL("http://10.0.2.2/appinventario/" + archivoPHP);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);

            String datos = "codigo=" + URLEncoder.encode(codigo, "UTF-8") +
                    "&ubicacion=" + URLEncoder.encode(ubicacion, "UTF-8") +
                    "&stock=" + URLEncoder.encode(stock, "UTF-8");

            OutputStreamWriter writer = new OutputStreamWriter(conn.getOutputStream());
            writer.write(datos);
            writer.flush();

            int respuesta = conn.getResponseCode();
            if (respuesta == HttpURLConnection.HTTP_OK) {
                Toast.makeText(this, "Operación exitosa", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Error en la operación", Toast.LENGTH_SHORT).show();
            }

            writer.close();
            conn.disconnect();

        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }
}