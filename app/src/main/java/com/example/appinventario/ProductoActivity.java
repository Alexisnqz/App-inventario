package com.example.appinventario;


import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.appinventario.databinding.ActivityProductoBinding;
import org.json.JSONObject;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

public class ProductoActivity extends AppCompatActivity {
    private ActivityProductoBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityProductoBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnGuardar.setOnClickListener(v -> enviarDatos("guardar_producto.php"));
        binding.btnActualizar.setOnClickListener(v -> enviarDatos("actualizar_producto.php"));
        binding.btnBorrar.setOnClickListener(v -> enviarDatos("borrar_producto.php"));

        binding.btnBuscar.setOnClickListener(v -> {
            String codigo = binding.etCodigo.getText().toString();
            try {
                URL url = new URL("http://10.0.2.2/appinventario/buscar_producto.php");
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
                    Toast.makeText(this, "Producto no encontrado", Toast.LENGTH_SHORT).show();
                } else {
                    JSONObject json = new JSONObject(resultado.toString());
                    binding.etNombre.setText(json.getString("nombre"));
                    binding.etPrecio.setText(json.getString("precio"));
                    binding.etCantidad.setText(json.getString("cantidad"));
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
        String codigo = binding.etCodigo.getText().toString();
        String nombre = binding.etNombre.getText().toString();
        String precio = binding.etPrecio.getText().toString();
        String cantidad = binding.etCantidad.getText().toString();

        try {
            URL url = new URL("http://10.0.2.2/appinventario/" + archivoPHP);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);

            String datos = "codigo=" + URLEncoder.encode(codigo, "UTF-8") +
                    "&nombre=" + URLEncoder.encode(nombre, "UTF-8") +
                    "&precio=" + URLEncoder.encode(precio, "UTF-8") +
                    "&cantidad=" + URLEncoder.encode(cantidad, "UTF-8");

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