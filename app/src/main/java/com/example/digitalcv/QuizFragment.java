package com.example.digitalcv;

import android.os.Bundle;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class QuizFragment extends Fragment {

    private static final int[] QUESTIONS = {R.id.rgFocus, R.id.rgStack, R.id.rgNext};
    private static final int[] ANSWERS = {R.id.rbSoftware, R.id.rbDotnet, R.id.rbSecurity};

    public QuizFragment() {
        super(R.layout.fragment_quiz);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        TextView result = view.findViewById(R.id.tvResult);
        view.findViewById(R.id.btnSubmitQuiz).setOnClickListener(v -> {
            int score = 0;
            for (int i = 0; i < QUESTIONS.length; i++) {
                int picked = ((RadioGroup) view.findViewById(QUESTIONS[i])).getCheckedRadioButtonId();
                if (picked == View.NO_ID) {
                    result.setText(R.string.quiz_incomplete);
                    return;
                }
                if (picked == ANSWERS[i]) {
                    score++;
                }
            }
            result.setText(getString(R.string.quiz_score, score, QUESTIONS.length));
        });
    }
}
