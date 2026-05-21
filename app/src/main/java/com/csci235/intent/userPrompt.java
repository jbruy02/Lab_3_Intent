package com.csci235.intent;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class userPrompt extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_user_prompt, container, false);
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        Button button = view.findViewById(R.id.button);
        EditText editText = view.findViewById(R.id.USER_INPUT);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String authorName = editText.getText().toString().trim();
                if (authorName.isEmpty()) {
                    Toast.makeText(getActivity(), "Please enter an author name", Toast.LENGTH_SHORT).show();
                    return;
                }
                Intent intent = new Intent(getActivity(), Activity2.class);
                intent.putExtra("USER_INPUT", authorName);
                startActivity(intent);
            }
        });
    }
}
