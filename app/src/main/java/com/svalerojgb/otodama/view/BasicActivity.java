package com.svalerojgb.otodama.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.navigation.fragment.NavHostFragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.svalerojgb.otodama.R;


public class BasicActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_action_bar_view);

        Toolbar myToolbar = findViewById(R.id.my_toolbar);
        setSupportActionBar(myToolbar);


        // Inicializar la barra de navegación
        BottomNavigationView navView = findViewById(R.id.bottom_navigation);

        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.

        AppBarConfiguration appBarConfiguration = new AppBarConfiguration.Builder(
                R.id.navigation_map,
                R.id.navigation_refuge,
                R.id.navigation_fav,
                R.id.navigation_profile
        ).build();

        // Controlar la navegación
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment_otodama);
        assert navHostFragment != null;
        NavController navController = navHostFragment.getNavController();

        // Conectar la actionBar se actualice automáticamente
        NavigationUI.setupActionBarWithNavController(
                this, // actividad donde estamos
                navController, // controlador que controla la navegación
                appBarConfiguration // confi. de pantallas principales
        );

        // Conectar el menu inferior
        NavigationUI.setupWithNavController(
                navView,
                navController
        );

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.base_root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.action_bar_menu, menu);
        return true;
    }
    // permite evaluar que botón del actionbar se ha pulsado
    // 2. Evalúa qué botón de la Toolbar se ha pulsado
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.navigation_settings) {
            // Aquí abriremos Ajustes (con Intent o NavController)
            return true;
        } else if (id == R.id.navigation_search) {
            // Aquí activaremos la búsqueda
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}