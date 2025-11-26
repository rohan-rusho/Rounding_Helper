package id.gohelp.jasa;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextBill;
    private AppCompatButton btnSuggest, btnCopy, btnShare, btnReset;
    private CardView resultCardRoundingHelper;
    private TextView textTips;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextBill = findViewById(R.id.editTextBill);
        btnSuggest = findViewById(R.id.btnSuggest);
        btnCopy = findViewById(R.id.btnCopy);
        btnShare = findViewById(R.id.btnShare);
        btnReset = findViewById(R.id.btnReset);
        resultCardRoundingHelper = findViewById(R.id.resultCardRoundingHelper);
        textTips = findViewById(R.id.textTips);

        btnSuggest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                suggestTips();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void suggestTips() {
        String billStr = editTextBill.getText().toString().trim();

        if (billStr.isEmpty()) {
            Toast.makeText(this, "Please enter the total bill.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double bill = Double.parseDouble(billStr);
            if (bill <= 0) {
                Toast.makeText(this, "Total bill must be positive.", Toast.LENGTH_SHORT).show();
                return;
            }

            StringBuilder sb = new StringBuilder();
            int[] percents = {5, 10, 15, 20};
            for (int i = 0; i < percents.length; i++) {
                double tipVal = Math.round((bill * percents[i] / 100.0));
                sb.append(percents[i]).append("% tip: ");
                sb.append("৳ ").append(String.format("%.0f", tipVal));
                if (i != percents.length-1) sb.append("\n");
            }
            resultText = sb.toString();
            textTips.setText(resultText);

            resultCardRoundingHelper.setVisibility(View.VISIBLE);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);

            editTextBill.setText("");
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter a valid number.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (!resultText.isEmpty()) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("RoundingHelper Result", resultText);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareResult() {
        if (!resultText.isEmpty()) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
            startActivity(Intent.createChooser(shareIntent, "Share Result"));
        }
    }

    private void resetFields() {
        editTextBill.setText("");
        resultText = "";
        textTips.setText("Tip suggestions will appear here.");
        resultCardRoundingHelper.setVisibility(View.GONE);
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}