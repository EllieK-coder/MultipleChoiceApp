package com.example.multiplechoicetest;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import java.util.List;

// Turns each ReviewItem into one row of the list
public class ReviewAdapter extends ArrayAdapter<ReviewItem> {

    public ReviewAdapter(Context context, List<ReviewItem> items) {
        super(context, R.layout.item_review, items);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Reuse a row that scrolled off the screen, or create one if there is none
        View row = convertView;
        if (row == null) {
            row = LayoutInflater.from(getContext()).inflate(R.layout.item_review, parent, false);
        }

        ReviewItem item = getItem(position);
        TextView tvQuestion = row.findViewById(R.id.tv_review_question);
        ImageView ivImage = row.findViewById(R.id.iv_review_image);
        TextView tvChosen = row.findViewById(R.id.tv_review_chosen);
        TextView tvCorrect = row.findViewById(R.id.tv_review_correct);

        tvQuestion.setText(getContext().getString(R.string.review_question,
                position + 1, item.getQuestionText()));

        if (item.getImageResId() != Question.NO_IMAGE) {
            ivImage.setImageResource(item.getImageResId());
            ivImage.setVisibility(View.VISIBLE);
        } else {
            ivImage.setVisibility(View.GONE);
        }

        // Rows are reused, so every case has to set the text, the colour and the visibility
        if (item.isCorrect()) {
            tvChosen.setText(getContext().getString(R.string.review_right, item.getChosenAnswer()));
            tvChosen.setTextColor(ContextCompat.getColor(getContext(), R.color.answer_right));
            tvCorrect.setVisibility(View.GONE);
        } else {
            tvChosen.setText(item.isAnswered()
                    ? getContext().getString(R.string.review_wrong, item.getChosenAnswer())
                    : getContext().getString(R.string.review_unanswered));
            tvChosen.setTextColor(ContextCompat.getColor(getContext(), R.color.answer_wrong));
            tvCorrect.setText(getContext().getString(R.string.review_correct, item.getCorrectAnswer()));
            tvCorrect.setVisibility(View.VISIBLE);
        }

        return row;
    }

    // Rows are only for reading, so they don't react to taps
    @Override
    public boolean isEnabled(int position) {
        return false;
    }
}