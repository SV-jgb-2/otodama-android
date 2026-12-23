package com.svalerojgb.otodama.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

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

    private NavController navController;
    private AppBarConfiguration appBarConfiguration;
    private int currentDestinationId = R.id.navigation_map;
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


        // Escucha cada cambio de pantalla para adaptar BottomNav e iconos de la Toolbar
        navController.addOnDestinationChangedListener((controller, destination, arguments) -> {
            currentDestinationId = destination.getId();

            boolean isSecondaryScreen = currentDestinationId == R.id.navigation_settings
                    || currentDestinationId == R.id.navigation_search;
            navView.setVisibility(isSecondaryScreen ? View.GONE : View.VISIBLE);

            // Fuerza a Android a volver a llamar a onCreateOptionsMenu()
            invalidateOptionsMenu();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.base_root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // Decide qué iconos de la toolbar se ven según la pantalla
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.action_bar_menu, menu);

        MenuItem searchItem = menu.findItem(R.id.navigation_search);
        MenuItem settingsItem = menu.findItem(R.id.navigation_settings);

        // Lupa solo en mapa y kakurega
        if (searchItem != null) {
            boolean showSearch = currentDestinationId == R.id.navigation_map || currentDestinationId == R.id.navigation_refuge;
            searchItem.setVisible(showSearch);
        }

        // Ajustes oculto si estás dentro de ajustes o búsqueda
        if (settingsItem != null) {
            boolean showSettings = currentDestinationId != R.id.navigation_settings
                    && currentDestinationId != R.id.navigation_search;
            settingsItem.setVisible(showSettings);
        }
        return true;
    }
    // permite evaluar que botón del actionbar (toolbar) se ha pulsado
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
    // Hace que funcione la flecha ← atrás de la Toolbar en pantallas secundarias
    @Override
    public boolean onSupportNavigateUp() {
        return NavigationUI.navigateUp(navController, appBarConfiguration)
                || super.onSupportNavigateUp();
    }
}