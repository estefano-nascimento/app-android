package androidx.preference;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class EditTextPreferenceDialogFragment extends PreferenceDialogFragment {
    private EditText ColorUtils;
    private CharSequence ColorUtilsCompanion;

    @Override // androidx.preference.PreferenceDialogFragment
    protected final boolean IsEnabledMessage() {
        return true;
    }

    @Deprecated
    public EditTextPreferenceDialogFragment() {
    }

    @Override // androidx.preference.PreferenceDialogFragment, android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            this.ColorUtilsCompanion = ((EditTextPreference) ColorUtils()).ToggleMessage;
        } else {
            this.ColorUtilsCompanion = bundle.getCharSequence("EditTextPreferenceDialogFragment.text");
        }
    }

    @Override // androidx.preference.PreferenceDialogFragment, android.app.DialogFragment, android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("EditTextPreferenceDialogFragment.text", this.ColorUtilsCompanion);
    }

    @Override // androidx.preference.PreferenceDialogFragment
    protected final void IsEnabledMessageCompanion(View view) {
        super.IsEnabledMessageCompanion(view);
        EditText editText = (EditText) view.findViewById(android.R.id.edit);
        this.ColorUtils = editText;
        editText.requestFocus();
        EditText editText2 = this.ColorUtils;
        if (editText2 == null) {
            throw new IllegalStateException("Dialog view must contain an EditText with id @android:id/edit");
        }
        editText2.setText(this.ColorUtilsCompanion);
        EditText editText3 = this.ColorUtils;
        editText3.setSelection(editText3.getText().length());
    }

    @Override // androidx.preference.PreferenceDialogFragment
    @Deprecated
    public final void ColorUtils(boolean z) {
        if (z) {
            String string = this.ColorUtils.getText().toString();
            if (((EditTextPreference) ColorUtils()).IsEnabledMessageCompanion((Object) string)) {
                ((EditTextPreference) ColorUtils()).IsEnabledMessage(string);
            }
        }
    }
}
