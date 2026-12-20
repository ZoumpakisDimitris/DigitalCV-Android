package com.example.digitalcv;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.robolectric.Shadows.shadowOf;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Looper;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.textfield.TextInputLayout;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 35, qualifiers = "w411dp-h891dp-xhdpi")
public class AppTest {

    private static <T extends Activity> T start(Class<T> type) {
        T activity = Robolectric.buildActivity(type).setup().get();
        shadowOf(Looper.getMainLooper()).idle();
        return activity;
    }

    @Test
    public void everyHomeButtonOpensItsScreen() {
        int[] buttons = {R.id.btnAboutMe, R.id.btnExperience, R.id.btnEducation,
                R.id.btnSkills, R.id.btnMore, R.id.btnContact};
        Class<?>[] screens = {AboutMeActivity.class, ExperienceActivity.class, EducationActivity.class,
                SkillsActivity.class, MoreActivity.class, ContactActivity.class};
        MainActivity home = start(MainActivity.class);
        for (int i = 0; i < buttons.length; i++) {
            home.findViewById(buttons[i]).performClick();
            Intent opened = shadowOf(home).getNextStartedActivity();
            assertEquals(screens[i].getName(), opened.getComponent().getClassName());
        }
    }

    @Test
    public void darkModeChoiceIsRemembered() {
        AboutMeActivity about = start(AboutMeActivity.class);
        about.findViewById(R.id.switchTheme).performClick();
        assertEquals(AppCompatDelegate.MODE_NIGHT_YES, AppCompatDelegate.getDefaultNightMode());

        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
        ThemePrefs.apply(about);  // what the app does on its next launch
        assertEquals(AppCompatDelegate.MODE_NIGHT_YES, AppCompatDelegate.getDefaultNightMode());
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
    }

    @Test
    public void contactFormRejectsBadInput() {
        ContactActivity contact = start(ContactActivity.class);
        fill(contact, R.id.tilEmail, "not-an-email");
        contact.findViewById(R.id.btnSend).performClick();

        assertNotNull(error(contact, R.id.tilName));
        assertNotNull(error(contact, R.id.tilEmail));
        assertNotNull(error(contact, R.id.tilMessage));
        assertNull(shadowOf(contact).getNextStartedActivity());
    }

    @Test
    public void contactFormOpensAFilledInEmail() {
        ContactActivity contact = start(ContactActivity.class);
        fill(contact, R.id.tilName, "Ada");
        fill(contact, R.id.tilEmail, "ada@example.com");
        fill(contact, R.id.tilMessage, "Tea & biscuits?");
        contact.findViewById(R.id.btnSend).performClick();

        Intent mail = shadowOf(contact).getNextStartedActivity();
        assertEquals(Intent.ACTION_SENDTO, mail.getAction());
        String uri = mail.getDataString();
        assertTrue(uri, uri.startsWith("mailto:" + contact.getString(R.string.contact_email) + "?subject="));
        assertTrue(uri, uri.contains("Tea%20%26%20biscuits%3F"));
        assertNull(error(contact, R.id.tilEmail));
    }

    @Test
    public void quizCountsCorrectAnswers() {
        MoreActivity more = start(MoreActivity.class);
        ((ViewPager2) more.findViewById(R.id.viewPager)).setCurrentItem(1, false);
        shadowOf(Looper.getMainLooper()).idle();
        TextView result = more.findViewById(R.id.tvResult);

        more.findViewById(R.id.btnSubmitQuiz).performClick();
        assertEquals(more.getString(R.string.quiz_incomplete), result.getText().toString());

        for (int id : new int[]{R.id.rbSoftware, R.id.rbDotnet, R.id.rbProduct}) {
            ((RadioButton) more.findViewById(id)).setChecked(true);
        }
        more.findViewById(R.id.btnSubmitQuiz).performClick();
        assertEquals(more.getString(R.string.quiz_score, 2, 3), result.getText().toString());
    }

    @Test
    public void projectLinksOpenInTheBrowser() {
        SkillsActivity skills = start(SkillsActivity.class);
        skills.findViewById(R.id.btnWebsite).performClick();
        assertEquals(skills.getString(R.string.website_url),
                shadowOf(skills).getNextStartedActivity().getDataString());
    }

    @Test
    public void appDoesNotAskForInternetAccess() {
        MainActivity home = start(MainActivity.class);
        assertEquals(PackageManager.PERMISSION_DENIED,
                home.checkSelfPermission(android.Manifest.permission.INTERNET));
    }

    private static void fill(Activity activity, int id, String value) {
        ((TextInputLayout) activity.findViewById(id)).getEditText().setText(value);
    }

    private static CharSequence error(Activity activity, int id) {
        return ((TextInputLayout) activity.findViewById(id)).getError();
    }
}
