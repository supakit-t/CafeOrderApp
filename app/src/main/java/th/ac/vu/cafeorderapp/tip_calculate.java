package th.ac.vu.cafeorderapp;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButtonToggleGroup;
import java.util.Locale;
import th.ac.vu.cafeorderapp.databinding.ActivityTipCalculateBinding;

public class tip_calculate extends AppCompatActivity {

    private ActivityTipCalculateBinding binding;
    private double billAmount = 0.0;
    private double tipPercentage = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityTipCalculateBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // รับค่าราคารวมจากหน้า Detail
        if (getIntent().hasExtra("BILL_AMOUNT")) {
            billAmount = getIntent().getDoubleExtra("BILL_AMOUNT", 0.0);
        }

        setupUI();
    }

    private void setupUI() {
        // แสดงราคาในหัวข้อ Bill Price
        binding.billPrice.setText(String.format(Locale.getDefault(), "%.2f", billAmount));
        
        // เข้าถึง View ใน include layout ผ่าน ViewBinding
        // เมื่อใส่ ID ให้ <include> ViewBinding จะสร้าง Binding object สำหรับ layout นั้นๆ ให้โดยอัตโนมัติ
        TextView tvResultBillAmount = binding.layoutResultCard.tvResultBillAmount;
        TextView tvResultTipAmount = binding.layoutResultCard.tvResultTipAmount;
        TextView tvResultTotalPay = binding.layoutResultCard.tvResultTotalPay;
        MaterialButtonToggleGroup tipToggleGroup = binding.layoutTipOptions.tipToggleGroup;

        // แสดงค่าเริ่มต้นใน Card ผลลัพธ์ (Tip เป็น 0)
        tvResultBillAmount.setText(String.format(Locale.getDefault(), "%.2f", billAmount));
        tvResultTipAmount.setText("0.00");
        tvResultTotalPay.setText(String.format(Locale.getDefault(), "%.2f", billAmount));

        // ตั้งค่าการเลือก Percentage
        tipToggleGroup.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (isChecked) {
                if (checkedId == R.id.btnTip5) tipPercentage = 0.05;
                else if (checkedId == R.id.btnTip10) tipPercentage = 0.10;
                else if (checkedId == R.id.btnTip15) tipPercentage = 0.15;
                else if (checkedId == R.id.btnTip20) tipPercentage = 0.20;
            }
        });

        // ปุ่มคำนวณ Tip

        binding.btnCalculateTip.setOnClickListener(v -> {
            calculateAndDisplay(tvResultBillAmount, tvResultTipAmount, tvResultTotalPay);
            Toast.makeText(tip_calculate.this, "Tip Calculated !", Toast.LENGTH_SHORT).show();
        });
    }

    private void calculateAndDisplay(TextView tvBill, TextView tvTip, TextView tvTotal) {
        double tipAmount = billAmount * tipPercentage;
        double totalPay = billAmount + tipAmount;

        if (tvBill != null) tvBill.setText(String.format(Locale.getDefault(), "%.2f", billAmount));
        if (tvTip != null) tvTip.setText(String.format(Locale.getDefault(), "%.2f", tipAmount));
        if (tvTotal != null) tvTotal.setText(String.format(Locale.getDefault(), "%.2f", totalPay));
    }
}