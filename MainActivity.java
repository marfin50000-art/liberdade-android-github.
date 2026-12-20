package com.marfin.liberdade;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density); }
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(dp(28), dp(28), dp(28), dp(28));
        root.setBackgroundColor(Color.rgb(19, 17, 30));

        TextView title = new TextView(this);
        title.setText("LIBERDADE APK"); title.setTextColor(Color.WHITE);
        title.setTextSize(26); title.setGravity(Gravity.CENTER);
        title.setTypeface(null, 1);
        root.addView(title, new LinearLayout.LayoutParams(-1, -2));

        TextView status = new TextView(this);
        status.setText("Project Android berhasil dibuat.\n\nBuild APK dilakukan melalui GitHub Actions.\n\nScript .sh yang kamu kirim belum dijalankan atau dimasukkan ke APK karena membutuhkan akses root dan memuat binary native yang belum diverifikasi.");
        status.setTextColor(Color.rgb(220, 216, 235)); status.setTextSize(16);
        status.setGravity(Gravity.CENTER); status.setLineSpacing(dp(5), 1f);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = dp(24); root.addView(status, p);
        setContentView(root);
    }
}
