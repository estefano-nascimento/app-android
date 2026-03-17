package androidx.preference;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class MultiSelectListPreferenceDialogFragmentCompat extends PreferenceDialogFragmentCompat {
    CharSequence[] ColorUtils;
    CharSequence[] ColorUtilsCompanion;
    Set<String> FlutterError = new HashSet();
    boolean IsEnabledMessageCompanion;

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            MultiSelectListPreference multiSelectListPreferenceColorUtils = ColorUtils();
            if (multiSelectListPreferenceColorUtils.WakelockPlusApi == null || multiSelectListPreferenceColorUtils.ToggleMessage == null) {
                throw new IllegalStateException("MultiSelectListPreference requires an entries array and an entryValues array.");
            }
            this.FlutterError.clear();
            this.FlutterError.addAll(multiSelectListPreferenceColorUtils.ToggleMessageCompanion);
            this.IsEnabledMessageCompanion = false;
            this.ColorUtils = multiSelectListPreferenceColorUtils.WakelockPlusApi;
            this.ColorUtilsCompanion = multiSelectListPreferenceColorUtils.ToggleMessage;
            return;
        }
        this.FlutterError.clear();
        this.FlutterError.addAll(bundle.getStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values"));
        this.IsEnabledMessageCompanion = bundle.getBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", false);
        this.ColorUtils = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries");
        this.ColorUtilsCompanion = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues");
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values", new ArrayList<>(this.FlutterError));
        bundle.putBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", this.IsEnabledMessageCompanion);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries", this.ColorUtils);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues", this.ColorUtilsCompanion);
    }

    private MultiSelectListPreference ColorUtils() {
        return (MultiSelectListPreference) FlutterError();
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    protected void FlutterError(AlertDialog.Builder builder) {
        super.FlutterError(builder);
        int length = this.ColorUtilsCompanion.length;
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            zArr[i] = this.FlutterError.contains(this.ColorUtilsCompanion[i].toString());
        }
        builder.setMultiChoiceItems(this.ColorUtils, zArr, new DialogInterface.OnMultiChoiceClickListener() { // from class: androidx.preference.MultiSelectListPreferenceDialogFragmentCompat.1
            @Override // android.content.DialogInterface.OnMultiChoiceClickListener
            public void onClick(DialogInterface dialogInterface, int i2, boolean z) {
                if (z) {
                    MultiSelectListPreferenceDialogFragmentCompat multiSelectListPreferenceDialogFragmentCompat = MultiSelectListPreferenceDialogFragmentCompat.this;
                    multiSelectListPreferenceDialogFragmentCompat.IsEnabledMessageCompanion = MultiSelectListPreferenceDialogFragmentCompat.this.FlutterError.add(MultiSelectListPreferenceDialogFragmentCompat.this.ColorUtilsCompanion[i2].toString()) | multiSelectListPreferenceDialogFragmentCompat.IsEnabledMessageCompanion;
                } else {
                    MultiSelectListPreferenceDialogFragmentCompat multiSelectListPreferenceDialogFragmentCompat2 = MultiSelectListPreferenceDialogFragmentCompat.this;
                    multiSelectListPreferenceDialogFragmentCompat2.IsEnabledMessageCompanion = MultiSelectListPreferenceDialogFragmentCompat.this.FlutterError.remove(MultiSelectListPreferenceDialogFragmentCompat.this.ColorUtilsCompanion[i2].toString()) | multiSelectListPreferenceDialogFragmentCompat2.IsEnabledMessageCompanion;
                }
            }
        });
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public void ColorUtilsCompanion(boolean z) {
        if (z && this.IsEnabledMessageCompanion) {
            MultiSelectListPreference multiSelectListPreferenceColorUtils = ColorUtils();
            if (multiSelectListPreferenceColorUtils.IsEnabledMessageCompanion((Object) this.FlutterError)) {
                multiSelectListPreferenceColorUtils.FlutterError(this.FlutterError);
            }
        }
        this.IsEnabledMessageCompanion = false;
    }
}
