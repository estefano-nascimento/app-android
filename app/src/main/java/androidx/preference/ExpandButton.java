package androidx.preference;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class ExpandButton extends Preference {
    private long ColorUtilsCompanion;

    ExpandButton(Context context, List<Preference> list, long j) {
        super(context);
        IsEnabledMessage(R.layout.IsEnabledMessageCompanion);
        FlutterError(R.drawable.FlutterError);
        WakelockPlusApiCompanion(R.string.ColorUtils);
        ColorUtils(999);
        ArrayList arrayList = new ArrayList();
        CharSequence string = null;
        for (Preference preference : list) {
            CharSequence charSequenceICustomTabsServiceDefault = preference.ICustomTabsServiceDefault();
            boolean z = preference instanceof PreferenceGroup;
            if (z && !TextUtils.isEmpty(charSequenceICustomTabsServiceDefault)) {
                arrayList.add((PreferenceGroup) preference);
            }
            if (arrayList.contains(preference._CREATION())) {
                if (z) {
                    arrayList.add((PreferenceGroup) preference);
                }
            } else if (!TextUtils.isEmpty(charSequenceICustomTabsServiceDefault)) {
                string = string == null ? charSequenceICustomTabsServiceDefault : WakelockPlusApi().getString(R.string.FlutterError, string, charSequenceICustomTabsServiceDefault);
            }
        }
        IsEnabledMessage(string);
        this.ColorUtilsCompanion = j + 1000000;
    }

    @Override // androidx.preference.Preference
    public final void ColorUtilsCompanion(PreferenceViewHolder preferenceViewHolder) {
        super.ColorUtilsCompanion(preferenceViewHolder);
        preferenceViewHolder.FlutterError = false;
    }

    @Override // androidx.preference.Preference
    final long ColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
