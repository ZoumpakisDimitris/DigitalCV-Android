package com.example.digitalcv;

import static org.junit.Assert.assertTrue;
import static org.robolectric.Shadows.shadowOf;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.os.Looper;
import android.view.View;

import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.color.MaterialColors;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import org.robolectric.annotation.GraphicsMode;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/** Draws every screen to app/build/screenshots, in light and dark mode. */
@RunWith(RobolectricTestRunner.class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
public class ScreenshotTest {

    @Test
    @Config(sdk = 35, qualifiers = "w411dp-h891dp-notnight-xhdpi")
    public void light() throws IOException {
        captureAll("light");
    }

    @Test
    @Config(sdk = 35, qualifiers = "w411dp-h891dp-night-xhdpi")
    public void dark() throws IOException {
        captureAll("dark");
    }

    private static void captureAll(String theme) throws IOException {
        capture(MainActivity.class, "home-" + theme, 0);
        capture(AboutMeActivity.class, "about-" + theme, 0);
        capture(ExperienceActivity.class, "experience-" + theme, 0);
        capture(EducationActivity.class, "education-" + theme, 0);
        capture(SkillsActivity.class, "skills-" + theme, 0);
        capture(ContactActivity.class, "contact-" + theme, 0);
        capture(MoreActivity.class, "interests-" + theme, 0);
        capture(MoreActivity.class, "quiz-" + theme, 1);
        capture(SplashActivity.class, "splash-" + theme, 0);
    }

    private static void capture(Class<? extends Activity> type, String name, int tab) throws IOException {
        Activity activity = Robolectric.buildActivity(type).setup().get();
        if (activity instanceof MoreActivity) {
            ((ViewPager2) activity.findViewById(R.id.viewPager)).setCurrentItem(tab, false);
        }
        shadowOf(Looper.getMainLooper()).idle();
        View root = activity.getWindow().getDecorView();
        Bitmap bitmap = Bitmap.createBitmap(root.getWidth(), root.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        root.draw(canvas);
        // The round photo is cut out as a transparent hole here, so fill in the theme background behind it.
        canvas.drawColor(MaterialColors.getColor(root, android.R.attr.colorBackground), PorterDuff.Mode.DST_OVER);
        File dir = new File("build/screenshots");
        assertTrue(dir.isDirectory() || dir.mkdirs());
        try (FileOutputStream out = new FileOutputStream(new File(dir, name + ".png"))) {
            assertTrue(bitmap.compress(Bitmap.CompressFormat.PNG, 100, out));
        }
    }
}
