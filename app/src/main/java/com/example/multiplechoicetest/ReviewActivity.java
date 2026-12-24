package com.example.multiplechoicetest;

import android.os.Bundle;
import android.view.View;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

// Shows every question of the test with the given and the correct answer
public class ReviewActivity extends AppCompatActivity {

    public static final String EXTRA_REVIEW = "review_items";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_review);

        // Keep the 24dp padding from the XML and add the system bars on top
        View root = findViewById(R.id.main);
        final int padLeft = root.getPaddingLeft();
        final int padTop = root.getPaddingTop();
        final int padRight = root.getPaddingRight();
        final int padBottom = root.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(
                    padLeft + systemBars.left,
                    padTop + systemBars.top,
                    padRight + systemBars.right,
                    padBottom + systemBars.bottom);
            return insets;
        });

        // Safe cast: only our own result screen opens this one, always with this type
        @SuppressWarnings("unchecked")
        ArrayList<ReviewItem> review =
                (ArrayList<ReviewItem>) getIntent().getSerializableExtra(EXTRA_REVIEW);

        ListView lvReview = findViewById(R.id.lv_review);
        lvReview.setAdapter(new ReviewAdapter(this, review));
    }
}