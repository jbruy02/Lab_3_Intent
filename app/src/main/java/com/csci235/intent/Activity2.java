package com.csci235.intent;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class Activity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_2);

        String authorName = getIntent().getStringExtra("USER_INPUT");

        TextView headerView = findViewById(R.id.header);
        ListView listView = findViewById(R.id.book_list);

        List<Book> books = Book.getBooksByBlurber(authorName);

        if (books.isEmpty()) {
            headerView.setText("No books found with a blurb by \"" + authorName + "\"");
        } else {
            headerView.setText("Books blurbed by " + authorName + ":");
            List<String> displayItems = new ArrayList<>();
            for (Book book : books) {
                displayItems.add(book.title + "\n  by " + book.bookAuthor);
            }
            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_list_item_1,
                    displayItems
            );
            listView.setAdapter(adapter);
        }
    }
}
