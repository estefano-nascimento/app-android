package androidx.preference;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes6.dex */
public class ListPreferenceDialogFragmentCompat extends PreferenceDialogFragmentCompat {
    private CharSequence[] FlutterError;
    private CharSequence[] IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            ListPreference listPreferenceIsEnabledMessage = IsEnabledMessage();
            if (listPreferenceIsEnabledMessage.WakelockPlusApi == null || listPreferenceIsEnabledMessage.WakelockPlusApiCompanion == null) {
                throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
            }
            this.IsEnabledMessageCompanion = listPreferenceIsEnabledMessage.IsEnabledMessage(listPreferenceIsEnabledMessage.ToggleMessageCompanion);
            this.IsEnabledMessage = listPreferenceIsEnabledMessage.WakelockPlusApi;
            this.FlutterError = listPreferenceIsEnabledMessage.WakelockPlusApiCompanion;
            return;
        }
        this.IsEnabledMessageCompanion = bundle.getInt("ListPreferenceDialogFragment.index", 0);
        this.IsEnabledMessage = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
        this.FlutterError = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.IsEnabledMessageCompanion);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.IsEnabledMessage);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.FlutterError);
    }

    private ListPreference IsEnabledMessage() {
        return (ListPreference) FlutterError();
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    protected void FlutterError(AlertDialog.Builder builder) {
        super.FlutterError(builder);
        builder.setSingleChoiceItems(this.IsEnabledMessage, this.IsEnabledMessageCompanion, new DialogInterface.OnClickListener() { // from class: androidx.preference.ListPreferenceDialogFragmentCompat.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                ListPreferenceDialogFragmentCompat.this.IsEnabledMessageCompanion = i;
                ListPreferenceDialogFragmentCompat.this.onClick(dialogInterface, -1);
                dialogInterface.dismiss();
            }
        });
        builder.setPositiveButton((CharSequence) null, (DialogInterface.OnClickListener) null);
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public void ColorUtilsCompanion(boolean z) {
        int i;
        if (!z || (i = this.IsEnabledMessageCompanion) < 0) {
            return;
        }
        String string = this.FlutterError[i].toString();
        ListPreference listPreferenceIsEnabledMessage = IsEnabledMessage();
        if (listPreferenceIsEnabledMessage.IsEnabledMessageCompanion((Object) string)) {
            listPreferenceIsEnabledMessage.ColorUtilsCompanion(string);
        }
    }
}
