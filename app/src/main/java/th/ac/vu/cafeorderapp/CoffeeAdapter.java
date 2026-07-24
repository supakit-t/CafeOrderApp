package th.ac.vu.cafeorderapp;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Locale;
import th.ac.vu.cafeorderapp.databinding.ItemCoffeeBinding;

public class CoffeeAdapter extends RecyclerView.Adapter<CoffeeAdapter.CoffeeViewHolder> {
    private final List<CoffeeModel> coffeeList;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(CoffeeModel coffee);
    }

    public CoffeeAdapter(List<CoffeeModel> coffeeList, OnItemClickListener listener) {
        this.coffeeList = coffeeList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CoffeeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCoffeeBinding binding = ItemCoffeeBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new CoffeeViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull CoffeeViewHolder holder, int position) {
        CoffeeModel coffee = coffeeList.get(position);
        holder.bind(coffee, listener);
    }

    @Override
    public int getItemCount() {
        return coffeeList.size();
    }

    public static class CoffeeViewHolder extends RecyclerView.ViewHolder {
        private final ItemCoffeeBinding binding;

        public CoffeeViewHolder(ItemCoffeeBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(CoffeeModel coffee, OnItemClickListener listener) {
            binding.tvCoffeeName.setText(coffee.getName());
            binding.tvCoffeeDesc.setText(coffee.getDescription());
            binding.tvCoffeePrice.setText(String.format(Locale.getDefault(), "$%.2f", coffee.getPrice()));
            binding.imgCoffee.setImageResource(coffee.getImageResourceId());

            itemView.setOnClickListener(v -> listener.onItemClick(coffee));
        }
    }
}
