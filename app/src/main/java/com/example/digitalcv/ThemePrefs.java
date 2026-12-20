package com.example.digitalcv;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatDelegate;

/** Remembers the dark mode choice. Until the user picks one, the app follows the system. */
final class ThemePrefs {
    private static final String FILE = "settings";
    private static final String DARK = "dark_mode";

    private ThemePrefs() {
    }

    static void apply(Context context) {
        SharedPreferences prefs = prefs(context);
        int mode = AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM;
        if (prefs.contains(DARK)) {
            mode = prefs.getBoolean(DARK, false)
                    ? AppCompatDelegate.MODE_NIGHT_YES
                    : AppCompatDelegate.MODE_NIGHT_NO;
        }
        AppCompatDelegate.setDefaultNightMode(mode);
    }

    static void setDark(Context context, boolean dark) {
        prefs(context).edit().putBoolean(DARK, dark).apply();
        apply(context);
    }

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(FILE, Context.MODE_PRIVATE);
    }
}
