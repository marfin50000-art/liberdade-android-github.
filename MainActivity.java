package com.marfin.mods;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int BG = Color.rgb(12, 14, 24);
    private final int PANEL = Color.rgb(25, 29, 45);
    private final int ACCENT = Color.rgb(116, 92, 255);
    private final int WHITE = Color.WHITE;
    private final int MUTED = Color.rgb(185, 190, 210);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(BG);

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(24), dp(42), dp(24), dp(28));
        scroll.addView(page);

        TextView brand = new TextView(this);
        brand.setText("MARFIN MODS");
        brand.setTextColor(WHITE);
        brand.setTextSize(30);
        brand.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        brand.setGravity(Gravity.CENTER);
        page.addView(brand);

        TextView tagline = new TextView(this);
        tagline.setText("DIGITAL PRODUCT HUB");
        tagline.setTextColor(ACCENT);
        tagline.setTextSize(12);
        tagline.setLetterSpacing(0.18f);
        tagline.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams tagParams = params(-1, -2);
        tagParams.topMargin = dp(8);
        page.addView(tagline, tagParams);

        TextView welcome = new TextView(this);
        welcome.setText("Selamat datang!");
        welcome.setTextColor(WHITE);
        welcome.setTextSize(23);
        welcome.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        LinearLayout.LayoutParams welcomeParams = params(-1, -2);
        welcomeParams.topMargin = dp(38);
        page.addView(welcome, welcomeParams);

        TextView description = new TextView(this);
        description.setText("Pusat informasi produk digital MARFIN MODS. Pilih menu di bawah untuk melihat informasi.");
        description.setTextColor(MUTED);
        description.setTextSize(15);
        description.setLineSpacing(dp(4), 1f);
        LinearLayout.LayoutParams descParams = params(-1, -2);
        descParams.topMargin = dp(10);
        page.addView(description, descParams);

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(18), dp(18), dp(18), dp(18));
        card.setBackground(background(PANEL, 18));
        LinearLayout.LayoutParams cardParams = params(-1, -2);
        cardParams.topMargin = dp(26);
        page.addView(card, cardParams);

        TextView cardTitle = new TextView(this);
        cardTitle.setText("Tentang MARFIN");
        cardTitle.setTextColor(WHITE);
        cardTitle.setTextSize(18);
        cardTitle.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        card.addView(cardTitle);

        TextView cardBody = new TextView(this);
        cardBody.setText("Aplikasi ini merupakan halaman informasi resmi MARFIN MODS. Informasi produk dan layanan dapat diperbarui oleh pengelola.");
        cardBody.setTextColor(MUTED);
        cardBody.setTextSize(14);
        cardBody.setLineSpacing(dp(4), 1f);
        LinearLayout.LayoutParams bodyParams = params(-1, -2);
        bodyParams.topMargin = dp(10);
        card.addView(cardBody, bodyParams);

        Button info = makeButton("Lihat Informasi");
        LinearLayout.LayoutParams infoParams = params(-1, dp(52));
        infoParams.topMargin = dp(24);
        page.addView(info, infoParams);
        info.setOnClickListener(v -> Toast.makeText(this,
                "Informasi produk akan ditambahkan.", Toast.LENGTH_SHORT).show());

        Button contact = makeButton("Hubungi Admin");
        LinearLayout.LayoutParams contactParams = params(-1, dp(52));
        contactParams.topMargin = dp(12);
        page.addView(contact, contactParams);
        contact.setOnClickListener(v -> Toast.makeText(this,
                "Nomor WhatsApp admin belum diatur.", Toast.LENGTH_SHORT).show());

        TextView footer = new TextView(this);
        footer.setText("© MARFIN MODS • Versi 1.0");
        footer.setTextColor(MUTED);
        footer.setTextSize(12);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams footerParams = params(-1, -2);
        footerParams.topMargin = dp(36);
        page.addView(footer, footerParams);

        setContentView(scroll);
    }

    private Button makeButton(String label) {
        Button button = new Button(this);
        button.setText(label);
        button.setTextAllCaps(false);
        button.setTextColor(WHITE);
        button.setTextSize(15);
        button.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        button.setBackground(background(ACCENT, 14));
        return button;
    }

    private GradientDrawable background(int color, int radius) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(dp(radius));
        return drawable;
    }

    private LinearLayout.LayoutParams params(int width, int height) {
        return new LinearLayout.LayoutParams(width, height);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
