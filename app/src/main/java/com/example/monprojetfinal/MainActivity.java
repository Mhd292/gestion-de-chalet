package com.example.monprojetfinal;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.FrameLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.tabs.TabLayout;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";
    Toolbar mytoolbar;
    TabLayout tabLayout;
    FrameLayout frameLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mytoolbar = findViewById(R.id.tbmenu);
        setSupportActionBar(mytoolbar);

        tabLayout = findViewById(R.id.tablayout);
        frameLayout = findViewById(R.id.framelayout);

        getSupportFragmentManager().beginTransaction().replace(R.id.framelayout, new PremierFragment())
                .addToBackStack(null)
                .commit();

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                Fragment fragment = null;
                switch (tab.getPosition()) {
                    case 0:
                        fragment = new PremierFragment();
                        break;
                    case 1:
                        fragment = new DeuxiemeFragment();
                        break;
                    case 2:
                        fragment = new TroisiemeFragment();
                        break;
                }

                getSupportFragmentManager().beginTransaction().replace(R.id.framelayout, fragment)
                        .setTransition(FragmentTransaction.TRANSIT_FRAGMENT_OPEN).commit();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);

        MenuItem m11 = menu.add(Menu.NONE, 1, 0, "Chambre");
        MenuItem m12 = menu.add(Menu.NONE, 2, 1, "Acces buffet");
        MenuItem m13 = menu.add(Menu.NONE, 3, 2, "Massage");
        MenuItem m14 = menu.add(Menu.NONE, 4, 3, "Sauna");

        // Adding Soin de beauté item
        MenuItem soinDeBeaute = menu.add(Menu.NONE, 5, 4, "Soin de beauté");
        Menu subMenu = menu.addSubMenu(Menu.NONE, 5, 4, "Soin de beauté");
        subMenu.add(Menu.NONE, 6, 5, "Manicure").setCheckable(true);
        subMenu.add(Menu.NONE, 7, 6, "Pedicure").setCheckable(true);
        subMenu.add(Menu.NONE, 8, 7, "Soin de visage").setCheckable(true);

        MenuItem m17 = menu.add(Menu.NONE, 10, 9, "Exit");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        super.onOptionsItemSelected(item);
        switch (item.getItemId()) {
            case 1:
                // Handle Chambre
                Toast.makeText(this, "Chambre selected", Toast.LENGTH_SHORT).show();
                return true;
            case 2:
                // Handle Acces buffet
                Toast.makeText(this, "Acces buffet selected", Toast.LENGTH_SHORT).show();
                return true;
            case 3:
                // Handle Massage
                Toast.makeText(this, "Massage selected", Toast.LENGTH_SHORT).show();
                return true;
            case 4:
                // Handle Sauna
                Toast.makeText(this, "Sauna selected", Toast.LENGTH_SHORT).show();
                return true;
            case 6:
                // Handle Manicure
                item.setChecked(!item.isChecked());
                Toast.makeText(this, "Manicure " + (item.isChecked() ? "checked" : "unchecked"), Toast.LENGTH_SHORT).show();
                return true;
            case 7:
                // Handle Pedicure
                item.setChecked(!item.isChecked());
                Toast.makeText(this, "Pedicure " + (item.isChecked() ? "checked" : "unchecked"), Toast.LENGTH_SHORT).show();
                return true;
            case 8:
                // Handle Soin de visage
                item.setChecked(!item.isChecked());
                Toast.makeText(this, "Soin de visage " + (item.isChecked() ? "checked" : "unchecked"), Toast.LENGTH_SHORT).show();
                return true;
            case 10:
                finish();
                return true;
            default:
                return false;
        }
    }
}
