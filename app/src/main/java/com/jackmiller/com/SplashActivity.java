package com.jackmiller.com;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

public class SplashActivity extends Activity {
    private int dp(float value) { return (int)(value * getResources().getDisplayMetrics().density + 0.5f); }

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(255,248,242));
        getWindow().setNavigationBarColor(Color.rgb(255,248,242));
        if (android.os.Build.VERSION.SDK_INT >= 21) {
            getWindow().getDecorView().setSystemUiVisibility(
                android.view.View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR |
                android.view.View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
        }

        FrameLayout screen = new FrameLayout(this);
        screen.setBackgroundColor(Color.rgb(255,248,242));

        android.view.View glow = new android.view.View(this);
        GradientDrawable glowShape = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{Color.rgb(255,239,224),Color.rgb(255,248,242)});
        glowShape.setShape(GradientDrawable.OVAL);
        glow.setBackground(glowShape);
        FrameLayout.LayoutParams glowParams = new FrameLayout.LayoutParams(dp(300),dp(300),Gravity.CENTER);
        glowParams.topMargin = -dp(70);
        screen.addView(glow,glowParams);

        LinearLayout center = new LinearLayout(this);
        center.setOrientation(LinearLayout.VERTICAL);
        center.setGravity(Gravity.CENTER);
        FrameLayout.LayoutParams centerParams = new FrameLayout.LayoutParams(-1,-2,Gravity.CENTER);
        centerParams.leftMargin = dp(24);
        centerParams.rightMargin = dp(24);
        center.setLayoutParams(centerParams);

        FrameLayout badgeView = new FrameLayout(this);
        GradientDrawable badge = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{Color.rgb(250,135,54),Color.rgb(221,91,19)});
        badge.setShape(GradientDrawable.OVAL);
        // Transparent logo presentation: keep the mark free of a badge/background.
        badgeView.setBackgroundColor(Color.TRANSPARENT);
        badgeView.setElevation(0f);
        ImageView logo = new ImageView(this);
        logo.setImageResource(R.drawable.ic_wj_logo);
        logo.setScaleType(ImageView.ScaleType.FIT_CENTER);
        badgeView.addView(logo,new FrameLayout.LayoutParams(dp(112),dp(112),Gravity.CENTER));
        center.addView(badgeView,new LinearLayout.LayoutParams(dp(184),dp(164)));

        TextView brand = new TextView(this);
        brand.setText("WARUNG JACK");
        brand.setTextColor(Color.rgb(65,43,30));
        brand.setTextSize(25);
        brand.setLetterSpacing(0.12f);
        brand.setTypeface(Typeface.create("casual",Typeface.BOLD));
        brand.setShadowLayer(dp(1.6f),dp(1),dp(2),Color.rgb(244,119,33));
        brand.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams brandParams = new LinearLayout.LayoutParams(-2,-2);
        brandParams.topMargin = dp(24);
        center.addView(brand,brandParams);

        TextView tagline = new TextView(this);
        tagline.setText("Catatan warung, lebih mudah dan rapi");
        tagline.setTextColor(Color.rgb(145,126,111));
        tagline.setTextSize(12);
        tagline.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams taglineParams = new LinearLayout.LayoutParams(-2,-2);
        taglineParams.topMargin = dp(7);
        center.addView(tagline,taglineParams);
        screen.addView(center);

        TextView credit = new TextView(this);
        credit.setText("Create By : Avai d Erlangga");
        credit.setTextColor(Color.rgb(153,126,105));
        credit.setTextSize(11);
        credit.setLetterSpacing(0.04f);
        credit.setGravity(Gravity.CENTER);
        FrameLayout.LayoutParams creditParams = new FrameLayout.LayoutParams(-1,dp(48),Gravity.BOTTOM);
        creditParams.bottomMargin = dp(18);
        screen.addView(credit,creditParams);
        setContentView(screen);

        badgeView.setScaleX(0.45f);
        badgeView.setScaleY(0.45f);
        badgeView.setAlpha(0f);
        brand.setTranslationY(dp(14));
        brand.setAlpha(0f);
        tagline.setAlpha(0f);
        credit.setAlpha(0f);
        badgeView.animate().alpha(1f).scaleX(1f).scaleY(1f)
            .setDuration(720).setInterpolator(new android.view.animation.OvershootInterpolator(1.15f)).start();
        brand.animate().alpha(1f).translationY(0f).setStartDelay(330).setDuration(520).start();
        tagline.animate().alpha(1f).setStartDelay(570).setDuration(450).start();
        credit.animate().alpha(1f).setStartDelay(760).setDuration(450).start();

        screen.postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this,MainActivity.class));
            overridePendingTransition(android.R.anim.fade_in,android.R.anim.fade_out);
            finish();
        },2100);
    }
}