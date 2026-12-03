package com.wvrclient.gillamenu;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private LinearLayout root, panel;
    private TextView status;

    private int dp(float v) {
        return (int)(v * getResources().getDisplayMetrics().density + 0.5f);
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        buildUi();
    }

    private TextView label(String text, int size, int color) {
        TextView t = new TextView(this);
        t.setText(text); t.setTextSize(size); t.setTextColor(color);
        t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setPadding(dp(8), dp(8), dp(8), dp(8));
        return t;
    }

    private void buildUi() {
        root = new LinearLayout(this);
        root.setGravity(Gravity.CENTER);
        root.setBackgroundColor(Color.rgb(7, 5, 15));
        setContentView(root);

        panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(dp(22), dp(18), dp(22), dp(18));
        panel.setBackgroundColor(Color.rgb(20, 13, 35));
        root.addView(panel, new LinearLayout.LayoutParams(dp(620), -2));

        TextView title = label("WVRCLIENT  //  GILLA CONTROL", 23, Color.rgb(207, 170, 255));
        panel.addView(title);
        TextView subtitle = label("QUEST 3S  •  MENU PROTOTYPE  •  v0.1.0", 12, Color.LTGRAY);
        panel.addView(subtitle);

        status = label("STATUS: STANDALONE DEMO — NOT CONNECTED TO GILLA", 13,
                       Color.rgb(255, 190, 100));
        panel.addView(status);

        addSection("MENU OPTIONS");
        addToggle("Show menu hints", true);
        addToggle("Left-hand menu layout", false);
        addToggle("Haptic feedback demo", true);
        addToggle("Compact panel", false);

        addSection("DEMO ACTIONS");
        addButton("Refresh menu", () -> status.setText("STATUS: MENU REFRESHED (LOCAL UI ONLY)"));
        addButton("Reset demo settings", () -> {
            status.setText("STATUS: SETTINGS RESET (LOCAL UI ONLY)");
            buildUi();
        });
        TextView footer = label(
            "A real in-game mod needs an official GILLA plugin/API integration.",
            12, Color.LTGRAY);
        panel.addView(footer);
    }

    private void addSection(String text) {
        TextView t = label(text, 14, Color.rgb(90, 205, 255));
        panel.addView(t);
    }

    private void addToggle(String name, boolean initial) {
        Switch s = new Switch(this);
        s.setText(name);
        s.setTextColor(Color.WHITE);
        s.setTextSize(16);
        s.setChecked(initial);
        s.setPadding(dp(8), dp(8), dp(8), dp(8));
        panel.addView(s);
    }

    private void addButton(String text, Runnable action) {
        Button b = new Button(this);
        b.setText(text);
        b.setTextColor(Color.WHITE);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(
            Color.rgb(104, 48, 160)));
        b.setOnClickListener(v -> action.run());
        panel.addView(b, new LinearLayout.LayoutParams(-1, dp(52)));
    }
}
