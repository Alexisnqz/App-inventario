package com.example.appinventario;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.RadioButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.appinventario.databinding.ActivityPersonaBinding;
import java.util.HashMap;
import java.util.Map;

public class PersonaActivity extends AppCompatActivity {
    private ActivityPersonaBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPersonaBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Spinner de países
        String[] paises = {"Ecuador", "Colombia", "Venezuela"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, paises);
        binding.spinnerPais.setAdapter(adapter);

        // Botón Guardar
        binding.btnGuardar.setOnClickListener(view -> guardarPersona());
    }

    private void guardarPersona() {
        String cedula = binding.etCedula.getText().toString();
        String nombre = binding.etNombre.getText().toString();
        String correo = binding.etCorreo.getText().toString();
        String provincia = binding.etProvincia.getText().toString();
        String genero = ((RadioButton) findViewById(binding.rgGenero.getCheckedRadioButtonId())).getText().toString();
        String pais = binding.spinnerPais.getSelectedItem().toString();

        String url = "http://10.0.2.2/appinventario/guardar_persona.php";

        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> Toast.makeText(this, "Respuesta del servidor" + response, Toast.LENGTH_SHORT).show(),
                error -> Toast.makeText(this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show()
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> parametros = new HashMap<>();
                parametros.put("cedula", cedula);
                parametros.put("nombre", nombre);
                parametros.put("correo", correo);
                parametros.put("provincia", provincia);
                parametros.put("genero", genero);
                parametros.put("pais", pais);
                return parametros;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(request);
    }
}