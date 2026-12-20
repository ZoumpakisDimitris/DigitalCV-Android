package com.example.digitalcv;

import android.content.res.Configuration;
import android.os.Bundle;

import com.google.android.material.materialswitch.MaterialSwitch;

public class AboutMeActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setScreen(R.layout.activity_about_me);

        int night = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        MaterialSwitch darkMode = findViewById(R.id.switchTheme);
        darkMode.setChecked(night == Configuration.UI_MODE_NIGHT_YES);
        darkMode.setOnClickListener(v -> ThemePrefs.setDark(this, darkMode.isChecked()));
    }
}
