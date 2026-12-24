package com.example.multiplechoicetest;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

// Turns each TestResult into one row of the list
public class ResultAdapter extends ArrayAdapter<TestResult> {

    private final SimpleDateFormat dateFormat =
            new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());

    public ResultAdapter(Context context, List<TestResult> results) {
        super(context, R.layout.item_result, results);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Reuse a row that scrolled off the screen, or create one if there is none
        View row = convertView;
        if (row == null) {
            row = LayoutInflater.from(getContext()).inflate(R.layout.item_result, parent, false);
        }

        TestResult result = getItem(position);
        TextView tvName = row.findViewById(R.id.tv_item_name);
        TextView tvDate = row.findViewById(R.id.tv_item_date);
        TextView tvScore = row.findViewById(R.id.tv_item_score);

        tvName.setText(result.getName());
        tvDate.setText(dateFormat.format(new Date(result.getTestTime())));
        tvScore.setText(getContext().getString(R.string.result_score,
                result.getScore(), result.getTotal()));

        return row;
    }
}