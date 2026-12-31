package com.example.myapk;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        TextView t = new TextView(this);
        t.setText("Hello! Akong unang APK");
        t.setTextSize(24);
        t.setGravity(17);
        setContentView(t);
    }
}
