package com.example.randomquotegenerator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView tvQuoteText;
    private TextView tvQuoteAuthor;
    private Button btnNewQuote;

    private List<Quote> quotesList;
    private Random random;
    private int currentQuoteIndex = -1;

    public static class Quote {
        private final String text;
        private final String author;

        public Quote(String text, String author) {
            this.text = text;
            this.author = author;
        }

        public String getText() {
            return text;
        }

        public String getAuthor() {
            return author;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Customize system UI colors to blend seamlessly
        getWindow().setStatusBarColor(getColor(R.color.bg_dark));
        getWindow().setNavigationBarColor(getColor(R.color.bg_dark));

        // Bind views
        tvQuoteText = findViewById(R.id.tvQuoteText);
        tvQuoteAuthor = findViewById(R.id.tvQuoteAuthor);
        btnNewQuote = findViewById(R.id.btnNewQuote);

        random = new Random();
        initializeQuotes();

        // Show a random quote immediately on start
        showRandomQuote(false);

        // Set button listener
        btnNewQuote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showRandomQuote(true);
            }
        });
    }

    private void initializeQuotes() {
        quotesList = new ArrayList<>();
        quotesList.add(new Quote("The only way to do great work is to love what you do.", "Steve Jobs"));
        quotesList.add(new Quote("In the middle of difficulty lies opportunity.", "Albert Einstein"));
        quotesList.add(new Quote("Success is not final, failure is not fatal: it is the courage to continue that counts.", "Winston Churchill"));
        quotesList.add(new Quote("It always seems impossible until it's done.", "Nelson Mandela"));
        quotesList.add(new Quote("The future belongs to those who believe in the beauty of their dreams.", "Eleanor Roosevelt"));
        quotesList.add(new Quote("What you get by achieving your goals is not as important as what you become by achieving your goals.", "Zig Ziglar"));
        quotesList.add(new Quote("Do not go where the path may lead, go instead where there is no path and leave a trail.", "Ralph Waldo Emerson"));
        quotesList.add(new Quote("The only limit to our realization of tomorrow will be our doubts of today.", "Franklin D. Roosevelt"));
        quotesList.add(new Quote("Believe you can and you're halfway there.", "Theodore Roosevelt"));
        quotesList.add(new Quote("Your time is limited, so don't waste it living someone else's life.", "Steve Jobs"));
        quotesList.add(new Quote("Act as if what you do makes a difference. It does.", "William James"));
        quotesList.add(new Quote("The best way to predict the future is to create it.", "Peter Drucker"));
        quotesList.add(new Quote("Life is what happens when you're busy making other plans.", "John Lennon"));
        quotesList.add(new Quote("Strive not to be a success, but rather to be of value.", "Albert Einstein"));
        quotesList.add(new Quote("You miss 100% of the shots you don't take.", "Wayne Gretzky"));
        quotesList.add(new Quote("Do what you can, with what you have, where you are.", "Theodore Roosevelt"));
        quotesList.add(new Quote("The mind is everything. What you think you become.", "Buddha"));
        quotesList.add(new Quote("An unexamined life is not worth living.", "Socrates"));
        quotesList.add(new Quote("I can control my passion and emotions if I can understand their nature.", "Baruch Spinoza"));
        quotesList.add(new Quote("Happiness depends upon ourselves.", "Aristotle"));
        quotesList.add(new Quote("If you want to live a happy life, tie it to a goal, not to people or things.", "Albert Einstein"));
    }

    private void showRandomQuote(boolean animate) {
        if (quotesList == null || quotesList.isEmpty()) {
            return;
        }

        // Select a new random index that is different from the current one
        int nextIndex;
        if (quotesList.size() > 1) {
            do {
                nextIndex = random.nextInt(quotesList.size());
            } while (nextIndex == currentQuoteIndex);
        } else {
            nextIndex = 0;
        }
        currentQuoteIndex = nextIndex;

        final Quote selected = quotesList.get(currentQuoteIndex);

        if (animate) {
            // Premium micro-animation: Fade out the current text, update content, then fade back in.
            tvQuoteText.animate().alpha(0f).setDuration(150).withEndAction(new Runnable() {
                @Override
                public void run() {
                    tvQuoteText.setText(selected.getText());
                    tvQuoteText.animate().alpha(1f).setDuration(250).start();
                }
            }).start();

            tvQuoteAuthor.animate().alpha(0f).setDuration(150).withEndAction(new Runnable() {
                @Override
                public void run() {
                    tvQuoteAuthor.setText("— " + selected.getAuthor());
                    tvQuoteAuthor.animate().alpha(1f).setDuration(250).start();
                }
            }).start();
        } else {
            // Immediate update (no animation) on first load
            tvQuoteText.setText(selected.getText());
            tvQuoteAuthor.setText("— " + selected.getAuthor());
        }
    }
}
