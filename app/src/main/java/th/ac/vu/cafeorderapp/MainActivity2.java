package th.ac.vu.cafeorderapp;

import android.os.Bundle;
import android.content.Intent;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import android.widget.Toast;
import th.ac.vu.cafeorderapp.databinding.ActivityMain2Binding;

public class MainActivity2 extends AppCompatActivity {

    private ActivityMain2Binding binding;
    private CoffeeAdapter adapter;
    private List<CoffeeModel> coffeeList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMain2Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupRecyclerView();
        setupBottomNavigation();
    }

    private void setupRecyclerView() {
        binding.recyclerViewMenu.setLayoutManager(new GridLayoutManager(this, 2));

        coffeeList = new ArrayList<>();
        coffeeList.add(new CoffeeModel("Latte", "Best Coffee", 30.00, "60 ml", R.drawable.latte));
        coffeeList.add(new CoffeeModel("Espresso", "Intensive", 30.20, "45 ml", R.drawable.espresso));
        coffeeList.add(new CoffeeModel("Black Coffee", "Super Intensive", 35.00, "50 ml", R.drawable.black_coffee));
        coffeeList.add(new CoffeeModel("Cold Coffee", "Chilling", 40.00, "70 ml", R.drawable.cold_coffee));

        adapter = new CoffeeAdapter(coffeeList, coffee -> {
            Intent intent = new Intent(MainActivity2.this, OrderDetailActivity.class);
            intent.putExtra("SELECTED_COFFEE", coffee);
            startActivity(intent);
        });

        binding.recyclerViewMenu.setAdapter(adapter);
    }

    private void setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                return true;
            } else if (id == R.id.nav_favorites) {
                Toast.makeText(this, "Favorites clicked", Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.nav_notifications) {
                Toast.makeText(this, "Notifications clicked", Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.nav_profile) {
                Toast.makeText(this, "Profile clicked", Toast.LENGTH_SHORT).show();
                return true;
            }
            return false;
        });
    }
}
