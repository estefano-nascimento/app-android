package androidx.preference;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class ListPreferenceDialogFragment extends PreferenceDialogFragment {
    int ColorUtilsCompanion;
    private CharSequence[] FlutterError;
    private CharSequence[] IsEnabledMessage;

    @Deprecated
    public ListPreferenceDialogFragment() {
    }

    @Override // androidx.preference.PreferenceDialogFragment, android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.ColorUtilsCompanion = bundle.getInt("ListPreferenceDialogFragment.index", 0);
            this.IsEnabledMessage = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
            this.FlutterError = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
            return;
        }
        ListPreference listPreference = (ListPreference) ColorUtils();
        if (listPreference.WakelockPlusApi == null || listPreference.WakelockPlusApiCompanion == null) {
            throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        }
        this.ColorUtilsCompanion = listPreference.IsEnabledMessage(listPreference.ToggleMessageCompanion);
        this.IsEnabledMessage = listPreference.WakelockPlusApi;
        this.FlutterError = listPreference.WakelockPlusApiCompanion;
    }

    @Override // androidx.preference.PreferenceDialogFragment, android.app.DialogFragment, android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.ColorUtilsCompanion);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.IsEnabledMessage);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.FlutterError);
    }

    @Override // androidx.preference.PreferenceDialogFragment
    protected final void IsEnabledMessageCompanion(AlertDialog.Builder builder) {
        super.IsEnabledMessageCompanion(builder);
        builder.setSingleChoiceItems(this.IsEnabledMessage, this.ColorUtilsCompanion, new DialogInterface.OnClickListener() { // from class: androidx.preference.ListPreferenceDialogFragment.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                ListPreferenceDialogFragment.this.ColorUtilsCompanion = i;
                ListPreferenceDialogFragment.this.onClick(dialogInterface, -1);
                dialogInterface.dismiss();
            }
        });
        builder.setPositiveButton((CharSequence) null, (DialogInterface.OnClickListener) null);
    }

    @Override // androidx.preference.PreferenceDialogFragment
    @Deprecated
    public final void ColorUtils(boolean z) {
        int i;
        ListPreference listPreference = (ListPreference) ColorUtils();
        if (!z || (i = this.ColorUtilsCompanion) < 0) {
            return;
        }
        String string = this.FlutterError[i].toString();
        if (listPreference.IsEnabledMessageCompanion((Object) string)) {
            listPreference.ColorUtilsCompanion(string);
        }
    }
}
