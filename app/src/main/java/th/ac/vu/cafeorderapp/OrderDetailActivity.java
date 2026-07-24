package th.ac.vu.cafeorderapp;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;
import th.ac.vu.cafeorderapp.databinding.ActivityOrderDetailBinding;

public class OrderDetailActivity extends AppCompatActivity {

    private ActivityOrderDetailBinding binding;
    private CoffeeModel selectedCoffee;
    private int quantity = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityOrderDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (getIntent().hasExtra("SELECTED_COFFEE")) {
            selectedCoffee = (CoffeeModel) getIntent().getSerializableExtra("SELECTED_COFFEE");
            displayCoffeeDetails();
        }

        binding.btnPlus.setOnClickListener(v -> {
            quantity++;
            updatePrice();
        });

        binding.btnMinus.setOnClickListener(v -> {
            if (quantity > 1) {
                quantity--;
                updatePrice();
            }
        });

        binding.btnAddToCart.setOnClickListener(v -> {
            double total = selectedCoffee.getPrice() * quantity;
            android.content.Intent intent = new android.content.Intent(this, tip_calculate.class);
            intent.putExtra("BILL_AMOUNT", total);
            startActivity(intent);
        });

        binding.btnBack.setOnClickListener(v -> finish());
    }

    private void displayCoffeeDetails() {
        if (selectedCoffee == null) return;
        
        binding.tvDetailName.setText(selectedCoffee.getName());
        binding.tvDetailDesc.setText(selectedCoffee.getDescription());
        binding.tvDetailVolume.setText(String.format("Volume: %s", selectedCoffee.getVolume()));
        binding.imgDetailCoffee.setImageResource(selectedCoffee.getImageResourceId());
        updatePrice();
    }

    private void updatePrice() {
        if (selectedCoffee == null) return;
        
        binding.tvQuantity.setText(String.valueOf(quantity));
        double totalPrice = selectedCoffee.getPrice() * quantity;
        binding.tvDetailPrice.setText(String.format(Locale.getDefault(), "$%.2f", totalPrice));
    }
}
