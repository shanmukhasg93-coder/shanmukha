package com.sanjana.ai;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private LinearLayout messages;
    private EditText input;

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }

    private TextView makeText(String value, int size, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        if (bold) view.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return view;
    }

    private void addMessage(String who, String text) {
        TextView bubble = makeText(who + "\n" + text, 16, false);
        bubble.setPadding(dp(14), dp(10), dp(14), dp(10));
        bubble.setBackgroundColor(0xFFEAF0FF);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(0, dp(5), 0, dp(5));
        messages.addView(bubble, params);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(18), dp(16), dp(12));
        root.setBackgroundColor(0xFFF7F8FC);

        TextView title = makeText("SANJANA AI", 25, true);
        title.setTextColor(0xFF253A80);
        root.addView(title);

        TextView subtitle = makeText("Your all-in-one AI assistant", 14, false);
        subtitle.setTextColor(0xFF606779);
        root.addView(subtitle);

        ScrollView scroll = new ScrollView(this);
        messages = new LinearLayout(this);
        messages.setOrientation(LinearLayout.VERTICAL);
        messages.setPadding(0, dp(12), 0, dp(12));
        scroll.addView(messages);
        root.addView(scroll, new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1));

        addMessage("SANJANA AI", "Welcome! Your assistant app is ready to be connected to its secure AI service. Chat is the first feature; voice, study, coding, image creation and web search can be added step by step.");

        LinearLayout composer = new LinearLayout(this);
        composer.setGravity(Gravity.CENTER_VERTICAL);
        input = new EditText(this);
        input.setSingleLine(true);
        input.setHint("Type a message...");
        composer.addView(input, new LinearLayout.LayoutParams(0, dp(52), 1));

        Button send = new Button(this);
        send.setText("Send");
        composer.addView(send);
        send.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) {
                String message = input.getText().toString().trim();
                if (message.isEmpty()) return;
                addMessage("You", message);
                input.setText("");
                addMessage("SANJANA AI", "Your message is shown in the chat. To generate real AI replies, the app still needs a secure server connection; no API key is stored in this Android app.");
                scroll.post(new Runnable() {
                    @Override public void run() { scroll.fullScroll(View.FOCUS_DOWN); }
                });
            }
        });

        root.addView(composer);
        setContentView(root);
    }
}
