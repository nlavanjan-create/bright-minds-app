package com.brightminds.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.widget.*;
import android.text.InputType;

public class MainActivity extends Activity {
    private static final int BLUE = Color.rgb(35, 130, 220);
    private static final int NAVY = Color.rgb(20, 55, 95);
    private static final int BG = Color.rgb(246, 251, 255);
    private LinearLayout page;

    @Override public void onCreate(Bundle b) { super.onCreate(b); showHome(); }

    private TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size);
        t.setTextColor(color); t.setPadding(0, 8, 0, 8);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }
    private void start(String heading) {
        page = new LinearLayout(this); page.setOrientation(1); page.setPadding(22,22,22,28);
        page.setBackgroundColor(BG);
        page.addView(text("BRIGHT MINDS", 28, BLUE, true));
        page.addView(text("TRADING ACADEMY  •  LEARN • TRADE • GROW", 12, NAVY, true));
        page.addView(text(heading, 22, NAVY, true));
        ScrollView sc = new ScrollView(this); sc.addView(page); setContentView(sc);
    }
    private void btn(String title, Runnable r) {
        Button b = new Button(this); b.setText(title); b.setAllCaps(false);
        b.setTextColor(Color.WHITE); b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(BLUE));
        b.setOnClickListener(v -> r.run());
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1,-2); p.setMargins(0,6,0,6); page.addView(b,p);
    }
    private void field(String hint, int type) {
        EditText e = new EditText(this); e.setSingleLine(true); e.setHint(hint); e.setInputType(type);
        page.addView(e, new LinearLayout.LayoutParams(-1,-2));
    }
    private void note(String s) { page.addView(text(s,14,Color.DKGRAY,false)); }

    private void showHome() {
        start("Welcome");
        page.addView(text("Your learning and trading companion",17,NAVY,false));
        btn("Create Account / Login", this::auth);
        btn("Forex Learning", this::learning);
        btn("Trading Dashboard", this::trading);
        btn("Copy Trading", this::copy);
        btn("KYC & Selfie Verification", this::kyc);
        btn("Member Dashboard", this::member);
        btn("Admin Dashboard (preview)", this::admin);
        note("Demo build: no real account, OTP, identity checks, deposits, live prices or trades are connected.");
        note("Forex/CFD trading is high risk. You can lose money. Use regulated services and understand the risks.");
    }
    private void auth() {
        start("Registration & Login");
        field("Full name", InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PERSON_NAME);
        field("Email address", InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        field("Mobile number", InputType.TYPE_CLASS_PHONE);
        field("Password (demo field)", InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        btn("Continue to OTP (demo)", () -> { start("OTP Verification"); field("Enter 6-digit OTP", InputType.TYPE_CLASS_NUMBER); note("Demo only: no OTP is sent or verified. A secure SMS/email provider and backend are required."); btn("Back Home", this::showHome); });
        btn("Back Home", this::showHome);
    }
    private void learning() {
        start("Forex Learning");
        String[][] lessons = {
            {"1. Forex basics","Forex is the exchange of one currency for another. Learn base and quote currencies."},
            {"2. Currency pairs","Understand major, minor and exotic pairs before trading."},
            {"3. Pips and spreads","Learn how price movement and trading costs are measured."},
            {"4. Charts and trends","Study candlesticks, support, resistance and timeframes."},
            {"5. Risk management","Learn position sizing, stop-losses and why losses are possible."},
            {"6. Demo practice","Practice with a broker demo account before risking real money."}
        };
        for (String[] x:lessons) { page.addView(text(x[0],18,BLUE,true)); note(x[1]); }
        btn("Back Home",this::showHome);
    }
    private void trading() {
        start("Trading Dashboard");
        page.addView(text("Watchlist • SAMPLE DATA ONLY",17,BLUE,true));
        note("EUR/USD     Demo quote: 1.0800");
        note("GBP/USD     Demo quote: 1.2700");
        note("USD/JPY     Demo quote: 150.00");
        note("These are illustrative values, not live market prices.");
        page.addView(text("Account summary",18,BLUE,true));
        note("Balance: Not connected"); note("Equity: Not connected"); note("Profit / Loss: Not connected");
        note("Live market data and order execution need provider and broker authorization.");
        btn("Back Home",this::showHome);
    }
    private void copy() {
        start("Copy Trading");
        note("Copy trading can mirror another trader's positions in a linked brokerage account.");
        note("A real connection requires broker-approved API access, secure token handling, user consent, risk limits and monitoring.");
        note("No broker is connected here. This app does not copy trades or move funds.");
        btn("Back Home",this::showHome);
    }
    private void kyc() {
        start("KYC & Selfie Verification");
        field("Legal full name", InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PERSON_NAME);
        field("Date of birth", InputType.TYPE_CLASS_DATETIME);
        field("Residential address", InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_POSTAL_ADDRESS);
        field("NIC / Passport number", InputType.TYPE_CLASS_TEXT);
        note("Identity document and selfie upload are not enabled in this demo.");
        note("Real KYC must use a compliant verification provider, secure storage, consent, retention rules and privacy safeguards. Do not enter real identity data into this demo.");
        btn("Submit (demo only)", () -> Toast.makeText(this,"Demo only — no data submitted",Toast.LENGTH_LONG).show());
        btn("Back Home",this::showHome);
    }
    private void member() {
        start("Member Dashboard");
        note("Profile status: Demo"); note("OTP status: Not verified"); note("KYC status: Not submitted");
        note("Trading account: Not connected"); note("Copy trading: Not active");
        btn("Back Home",this::showHome);
    }
    private void admin() {
        start("Admin Dashboard Preview");
        note("Member management: Not connected");
        note("KYC review queue: Not connected");
        note("Notifications: Not connected");
        note("Audit log and role-based access must be implemented on a secure backend before production.");
        btn("Back Home",this::showHome);
    }
}
