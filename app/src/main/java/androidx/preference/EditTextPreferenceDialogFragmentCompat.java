package androidx.preference;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.preference.EditTextPreference;

/* JADX INFO: loaded from: classes6.dex */
public class EditTextPreferenceDialogFragmentCompat extends PreferenceDialogFragmentCompat {
    private EditText ColorUtils;
    private CharSequence ColorUtilsCompanion;
    private final Runnable IsEnabledMessageCompanion = new Runnable() { // from class: androidx.preference.EditTextPreferenceDialogFragmentCompat.1
        @Override // java.lang.Runnable
        public void run() {
            EditTextPreferenceDialogFragmentCompat.this.IsEnabledMessage();
        }
    };
    private long FlutterError = -1;

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    protected boolean IsEnabledMessageCompanion() {
        return true;
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            this.ColorUtilsCompanion = ColorUtils().ToggleMessage;
        } else {
            this.ColorUtilsCompanion = bundle.getCharSequence("EditTextPreferenceDialogFragment.text");
        }
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("EditTextPreferenceDialogFragment.text", this.ColorUtilsCompanion);
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    protected void FlutterError(View view) {
        super.FlutterError(view);
        EditText editText = (EditText) view.findViewById(android.R.id.edit);
        this.ColorUtils = editText;
        if (editText == null) {
            throw new IllegalStateException("Dialog view must contain an EditText with id @android:id/edit");
        }
        editText.requestFocus();
        this.ColorUtils.setText(this.ColorUtilsCompanion);
        EditText editText2 = this.ColorUtils;
        editText2.setSelection(editText2.getText().length());
        if (ColorUtils().ToggleMessageCompanion != null) {
            EditTextPreference.OnBindEditTextListener onBindEditTextListener = ColorUtils().ToggleMessageCompanion;
        }
    }

    private EditTextPreference ColorUtils() {
        return (EditTextPreference) FlutterError();
    }

    private boolean ToggleMessageCompanion() {
        long j = this.FlutterError;
        return j != -1 && j + 1000 > SystemClock.currentThreadTimeMillis();
    }

    private void FlutterError(boolean z) {
        this.FlutterError = z ? SystemClock.currentThreadTimeMillis() : -1L;
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    protected void ColorUtilsCompanion() {
        FlutterError(true);
        IsEnabledMessage();
    }

    void IsEnabledMessage() {
        if (ToggleMessageCompanion()) {
            EditText editText = this.ColorUtils;
            if (editText == null || !editText.isFocused() || ((InputMethodManager) this.ColorUtils.getContext().getSystemService("input_method")).showSoftInput(this.ColorUtils, 0)) {
                FlutterError(false);
            } else {
                this.ColorUtils.removeCallbacks(this.IsEnabledMessageCompanion);
                this.ColorUtils.postDelayed(this.IsEnabledMessageCompanion, 50L);
            }
        }
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public void ColorUtilsCompanion(boolean z) {
        if (z) {
            String string = this.ColorUtils.getText().toString();
            EditTextPreference editTextPreferenceColorUtils = ColorUtils();
            if (editTextPreferenceColorUtils.IsEnabledMessageCompanion((Object) string)) {
                editTextPreferenceColorUtils.IsEnabledMessage(string);
            }
        }
    }
}
