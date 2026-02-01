package br.com.bbip.twa;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextDistanceA, editTextDistanceB;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textDistanceGapResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextDistanceA = findViewById(R.id.editTextDistanceA);
        editTextDistanceB = findViewById(R.id.editTextDistanceB);
        btnCalculate = findViewById(R.id.btnCalculateDistanceGap);
        btnCopy = findViewById(R.id.btnCopyDistanceGap);
        btnShare = findViewById(R.id.btnShareDistanceGap);
        btnReset = findViewById(R.id.btnResetDistanceGap);
        resultCard = findViewById(R.id.resultCardDistanceGap);
        textDistanceGapResult = findViewById(R.id.textDistanceGapResult);

        resultCard.setVisibility(View.VISIBLE);
        textDistanceGapResult.setText("Difference value will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateDistanceGap();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateDistanceGap() {
        String aStr = editTextDistanceA.getText().toString().trim();
        String bStr = editTextDistanceB.getText().toString().trim();

        if (aStr.isEmpty() || bStr.isEmpty()) {
            Toast.makeText(this, "Enter both distances.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double a = Double.parseDouble(aStr);
            double b = Double.parseDouble(bStr);

            double diff = Math.abs(a - b);
            resultText = String.format("Difference: %.2f\nA: %.2f\nB: %.2f", diff, a, b);
            textDistanceGapResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("DistanceGap Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextDistanceA.setText("");
        editTextDistanceB.setText("");
        resultText = "";
        textDistanceGapResult.setText("Difference value will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}