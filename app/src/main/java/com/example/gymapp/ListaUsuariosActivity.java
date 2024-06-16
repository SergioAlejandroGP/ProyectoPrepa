package com.example.gymapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.SearchView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.gymapp.db.DbUsuarios;
import com.example.gymapp.funciones.BackgroundUtils;
import com.example.gymapp.funciones.Usuario;

import java.util.ArrayList;
import java.util.List;

public class ListaUsuariosActivity extends AppCompatActivity {

    private DbUsuarios dbUsuarios;
    private ListView listViewUsuarios;
    private ArrayAdapter<String> adapter;
    private List<Usuario> usuarios;
    private List<String> usuariosNombres;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_usuarios);

        BackgroundUtils.applyUserBackground(this);


        dbUsuarios = new DbUsuarios(this);
        listViewUsuarios = findViewById(R.id.listViewUsuarios);
        SearchView searchView = findViewById(R.id.searchViewUsuario);
        ImageButton btnRefrescar = findViewById(R.id.btnRefrescar);

        usuarios = new ArrayList<>();
        usuariosNombres = new ArrayList<>();

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, usuariosNombres);
        listViewUsuarios.setAdapter(adapter);

        cargarUsuarios();

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                buscarUsuario(newText);
                return false;
            }
        });

        btnRefrescar.setOnClickListener(v -> {
            cargarUsuarios();
            adapter.notifyDataSetChanged();
        });

        /*listViewUsuarios.setOnItemClickListener((parent, view, position, id) -> {
            Usuario usuario = usuarios.get(position);
            Intent intent = new Intent(ListaUsuariosActivity.this, PantallaUsuarios.class);
            intent.putExtra("usuario_id", usuario.getId());
            startActivity(intent);
        });*/
    }

    private void cargarUsuarios() {
        usuarios.clear();
        usuariosNombres.clear();
        usuarios.addAll(dbUsuarios.obtenerTodosLosUsuarios());
        for (Usuario usuario : usuarios) {
            usuariosNombres.add(usuario.getUser());
        }
        adapter.notifyDataSetChanged();
    }

    private void buscarUsuario(String query) {
        List<String> resultados = new ArrayList<>();
        for (Usuario usuario : usuarios) {
            if (usuario.getUser().toLowerCase().contains(query.toLowerCase())) {
                resultados.add(usuario.getUser());
            }
        }
        adapter.clear();
        if (query.isEmpty()) {
            adapter.addAll(usuariosNombres);
        } else {
            adapter.addAll(resultados);
        }
        adapter.notifyDataSetChanged();
    }
}
