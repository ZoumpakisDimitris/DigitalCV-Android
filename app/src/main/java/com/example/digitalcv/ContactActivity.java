package com.example.digitalcv;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import com.google.android.material.textfield.TextInputLayout;

/** Checks the form, then hands the message to the user's own email app to send. */
public class ContactActivity extends BaseActivity {

    private TextInputLayout name;
    private TextInputLayout email;
    private TextInputLayout message;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setScreen(R.layout.activity_contact);
        name = findViewById(R.id.tilName);
        email = findViewById(R.id.tilEmail);
        message = findViewById(R.id.tilMessage);
        findViewById(R.id.btnSend).setOnClickListener(v -> send());
    }

    private void send() {
        String from = text(email);
        boolean nameOk = check(name, !text(name).isEmpty(), R.string.error_name);
        boolean emailOk = check(email, Patterns.EMAIL_ADDRESS.matcher(from).matches(), R.string.error_email);
        boolean messageOk = check(message, !text(message).isEmpty(), R.string.error_message);
        if (!nameOk || !emailOk || !messageOk) {
            return;
        }
        RadioGroup reasons = findViewById(R.id.rgReason);
        RadioButton reason = findViewById(reasons.getCheckedRadioButtonId());
        String subject = getString(R.string.email_subject, reason.getText());
        String body = getString(R.string.email_body, text(message), text(name), from);
        Uri mail = Uri.parse("mailto:" + getString(R.string.contact_email)
                + "?subject=" + Uri.encode(subject) + "&body=" + Uri.encode(body));
        openExternal(new Intent(Intent.ACTION_SENDTO, mail), R.string.no_email_app);
    }

    private boolean check(TextInputLayout field, boolean valid, int error) {
        field.setError(valid ? null : getString(error));
        return valid;
    }

    private static String text(TextInputLayout field) {
        return field.getEditText().getText().toString().trim();
    }
}
