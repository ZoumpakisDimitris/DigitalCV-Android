package com.example.digitalcv;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.IdRes;
import androidx.annotation.StringRes;

public class SkillsActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setScreen(R.layout.activity_skills);
        link(R.id.btnWebsite, R.string.website_url);
        link(R.id.btnGithub, R.string.github_url);
    }

    private void link(@IdRes int button, @StringRes int url) {
        View view = findViewById(button);
        view.setOnClickListener(v -> openExternal(
                new Intent(Intent.ACTION_VIEW, Uri.parse(getString(url))), R.string.no_browser));
    }
}
