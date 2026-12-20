package com.example.digitalcv;

import android.app.Application;

/** Applies the saved theme before any screen is drawn. */
public class DigitalCvApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        ThemePrefs.apply(this);
    }
}
