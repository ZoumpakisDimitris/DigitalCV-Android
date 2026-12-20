package com.example.digitalcv;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.IdRes;

public class MainActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setScreen(R.layout.activity_main);
        open(R.id.btnAboutMe, AboutMeActivity.class);
        open(R.id.btnEducation, EducationActivity.class);
        open(R.id.btnExperience, ExperienceActivity.class);
        open(R.id.btnSkills, SkillsActivity.class);
        open(R.id.btnMore, MoreActivity.class);
        open(R.id.btnContact, ContactActivity.class);
    }

    private void open(@IdRes int button, Class<? extends Activity> screen) {
        findViewById(button).setOnClickListener(v -> startActivity(new Intent(this, screen)));
    }
}
