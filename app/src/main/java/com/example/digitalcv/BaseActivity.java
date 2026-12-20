package com.example.digitalcv;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.LayoutRes;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/** Shared set-up: draws edge to edge and keeps content clear of the system bars and keyboard. */
abstract class BaseActivity extends AppCompatActivity {

    protected void setScreen(@LayoutRes int layout) {
        EdgeToEdge.enable(this);
        setContentView(layout);
        View root = ((ViewGroup) findViewById(android.R.id.content)).getChildAt(0);
        // Add the insets to the layout's own padding instead of replacing it.
        int left = root.getPaddingLeft();
        int top = root.getPaddingTop();
        int right = root.getPaddingRight();
        int bottom = root.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets bars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime());
            v.setPadding(left + bars.left, top + bars.top, right + bars.right, bottom + bars.bottom);
            return insets;
        });
    }

    /** Opens another app, or shows a message if nothing on the device can handle it. */
    protected void openExternal(Intent intent, @StringRes int errorMessage) {
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show();
        }
    }
}
