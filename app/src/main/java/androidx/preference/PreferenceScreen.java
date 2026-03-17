package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import androidx.core.content.res.TypedArrayUtils;
import androidx.preference.PreferenceManager;

/* JADX INFO: loaded from: classes6.dex */
public final class PreferenceScreen extends PreferenceGroup {
    boolean IsEnabledMessageCompanion;

    @Override // androidx.preference.PreferenceGroup
    protected final boolean Messages_gKt() {
        return false;
    }

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, TypedArrayUtils.IsEnabledMessageCompanion(context, R.attr.Messages_gKt, android.R.attr.preferenceScreenStyle));
        this.IsEnabledMessageCompanion = true;
    }

    @Override // androidx.preference.Preference
    protected final void ColorUtils() {
        if (WakelockPlusApiCompanioncodec2() == null && WakelockPlusApiCompanionExternalSyntheticLambda1() == null && ((PreferenceGroup) this).ColorUtilsCompanion.size() != 0) {
            PreferenceManager.OnNavigateToScreenListener onNavigateToScreenListener = ICustomTabsCallback().ColorUtils;
        }
    }
}
