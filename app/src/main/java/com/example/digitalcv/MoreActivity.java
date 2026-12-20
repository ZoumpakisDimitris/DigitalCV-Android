package com.example.digitalcv;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayoutMediator;

/** Two swipeable tabs, matching the Interests and Quiz screens of the Power Apps version. */
public class MoreActivity extends BaseActivity {

    private static final int[] TITLES = {R.string.interests, R.string.quiz};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setScreen(R.layout.activity_more);

        ViewPager2 pager = findViewById(R.id.viewPager);
        pager.setAdapter(new FragmentStateAdapter(this) {
            @NonNull
            @Override
            public Fragment createFragment(int position) {
                return position == 0 ? new InterestsFragment() : new QuizFragment();
            }

            @Override
            public int getItemCount() {
                return TITLES.length;
            }
        });
        new TabLayoutMediator(findViewById(R.id.tabLayout), pager,
                (tab, position) -> tab.setText(TITLES[position])).attach();
    }
}
