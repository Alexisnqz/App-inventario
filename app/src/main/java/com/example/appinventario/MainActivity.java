package com.example.appinventario;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.appinventario.databinding.ActivityMainBinding;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Cargar opciones en el spinner
        String[] opciones = {"Persona", "Producto", "Inventario"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, opciones);
        binding.spinnerTipo.setAdapter(adapter);

        // Acción del botón Ingresar
        binding.btnIngresar.setOnClickListener(v -> {
            String usuario = binding.etUsuario.getText().toString();
            String password = binding.etPassword.getText().toString();
            String tipo = binding.spinnerTipo.getSelectedItem().toString();

            if (usuario.equals("admin") && password.equals("12345")) {
                Intent intent;
                switch (tipo) {
                    case "Persona":
                        intent = new Intent(this, PersonaActivity.class);
                        break;
                    case "Producto":
                        intent = new Intent(this, ProductoActivity.class);
                        break;
                    case "Inventario":
                        intent = new Intent(this, InventarioActivity.class);
                        break;
                    default:
                        Toast.makeText(this, "Tipo no válido", Toast.LENGTH_SHORT).show();
                        return;
                }
                startActivity(intent);
            } else {
                Snackbar.make(v, "Usuario o contraseña incorrectos", Snackbar.LENGTH_LONG).show();
            }
        });
    }
}