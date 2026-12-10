package com.brightminds.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.widget.TextView;
import android.widget.LinearLayout;
import android.view.Gravity;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("BRIGHT MINDS");
        title.setTextSize(30);
        title.setTextColor(Color.rgb(30, 144, 255));
        title.setGravity(Gravity.CENTER);

        layout.addView(title);
        setContentView(layout);
    }
}
