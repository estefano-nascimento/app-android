package androidx.preference;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class MultiSelectListPreferenceDialogFragment extends PreferenceDialogFragment {
    CharSequence[] ColorUtils;
    CharSequence[] ColorUtilsCompanion;
    boolean FlutterError;
    Set<String> IsEnabledMessageCompanion = new HashSet();

    @Deprecated
    public MultiSelectListPreferenceDialogFragment() {
    }

    @Override // androidx.preference.PreferenceDialogFragment, android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.IsEnabledMessageCompanion.clear();
            this.IsEnabledMessageCompanion.addAll(bundle.getStringArrayList("MultiSelectListPreferenceDialogFragment.values"));
            this.FlutterError = bundle.getBoolean("MultiSelectListPreferenceDialogFragment.changed", false);
            this.ColorUtilsCompanion = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragment.entries");
            this.ColorUtils = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragment.entryValues");
            return;
        }
        MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) ColorUtils();
        if (multiSelectListPreference.WakelockPlusApi == null || multiSelectListPreference.ToggleMessage == null) {
            throw new IllegalStateException("MultiSelectListPreference requires an entries array and an entryValues array.");
        }
        this.IsEnabledMessageCompanion.clear();
        this.IsEnabledMessageCompanion.addAll(multiSelectListPreference.ToggleMessageCompanion);
        this.FlutterError = false;
        this.ColorUtilsCompanion = multiSelectListPreference.WakelockPlusApi;
        this.ColorUtils = multiSelectListPreference.ToggleMessage;
    }

    @Override // androidx.preference.PreferenceDialogFragment, android.app.DialogFragment, android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putStringArrayList("MultiSelectListPreferenceDialogFragment.values", new ArrayList<>(this.IsEnabledMessageCompanion));
        bundle.putBoolean("MultiSelectListPreferenceDialogFragment.changed", this.FlutterError);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragment.entries", this.ColorUtilsCompanion);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragment.entryValues", this.ColorUtils);
    }

    @Override // androidx.preference.PreferenceDialogFragment
    protected final void IsEnabledMessageCompanion(AlertDialog.Builder builder) {
        super.IsEnabledMessageCompanion(builder);
        int length = this.ColorUtils.length;
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            zArr[i] = this.IsEnabledMessageCompanion.contains(this.ColorUtils[i].toString());
        }
        builder.setMultiChoiceItems(this.ColorUtilsCompanion, zArr, new DialogInterface.OnMultiChoiceClickListener() { // from class: androidx.preference.MultiSelectListPreferenceDialogFragment.1
            @Override // android.content.DialogInterface.OnMultiChoiceClickListener
            public void onClick(DialogInterface dialogInterface, int i2, boolean z) {
                if (z) {
                    MultiSelectListPreferenceDialogFragment multiSelectListPreferenceDialogFragment = MultiSelectListPreferenceDialogFragment.this;
                    multiSelectListPreferenceDialogFragment.FlutterError = MultiSelectListPreferenceDialogFragment.this.IsEnabledMessageCompanion.add(MultiSelectListPreferenceDialogFragment.this.ColorUtils[i2].toString()) | multiSelectListPreferenceDialogFragment.FlutterError;
                } else {
                    MultiSelectListPreferenceDialogFragment multiSelectListPreferenceDialogFragment2 = MultiSelectListPreferenceDialogFragment.this;
                    multiSelectListPreferenceDialogFragment2.FlutterError = MultiSelectListPreferenceDialogFragment.this.IsEnabledMessageCompanion.remove(MultiSelectListPreferenceDialogFragment.this.ColorUtils[i2].toString()) | multiSelectListPreferenceDialogFragment2.FlutterError;
                }
            }
        });
    }

    @Override // androidx.preference.PreferenceDialogFragment
    @Deprecated
    public final void ColorUtils(boolean z) {
        MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) ColorUtils();
        if (z && this.FlutterError) {
            Set<String> set = this.IsEnabledMessageCompanion;
            if (multiSelectListPreference.IsEnabledMessageCompanion((Object) set)) {
                multiSelectListPreference.FlutterError(set);
            }
        }
        this.FlutterError = false;
    }
}
