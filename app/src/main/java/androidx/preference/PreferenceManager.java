package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes6.dex */
public class PreferenceManager {
    private SharedPreferences ArtificialStackFrames;
    OnNavigateToScreenListener ColorUtils;
    PreferenceComparisonCallback ColorUtilsCompanion;
    OnPreferenceTreeClickListener FlutterError;
    boolean IsEnabledMessage;
    OnDisplayPreferenceDialogListener IsEnabledMessageCompanion;
    PreferenceDataStore Messages_gKt;
    private SharedPreferences.Editor ToggleMessage;
    private final Context WakelockPlusApi;
    private int WakelockPlusApiCodec;
    PreferenceScreen WakelockPlusApiCompanion;
    private String WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long ToggleMessageCompanion = 0;
    private int WakelockPlusApiCompanioncodec2 = 0;

    public interface OnDisplayPreferenceDialogListener {
    }

    public interface OnNavigateToScreenListener {
    }

    public interface OnPreferenceTreeClickListener {
        boolean IsEnabledMessage();
    }

    public static abstract class PreferenceComparisonCallback {
        public abstract boolean ColorUtils(Preference preference, Preference preference2);

        public abstract boolean IsEnabledMessage(Preference preference, Preference preference2);
    }

    public PreferenceManager(Context context) {
        this.WakelockPlusApi = context;
        StringBuilder sb = new StringBuilder();
        sb.append(context.getPackageName());
        sb.append("_preferences");
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = sb.toString();
        this.ArtificialStackFrames = null;
    }

    final SharedPreferences.Editor IsEnabledMessage() {
        if (this.Messages_gKt != null) {
            return null;
        }
        if (!this.IsEnabledMessage) {
            return ColorUtils().edit();
        }
        if (this.ToggleMessage == null) {
            this.ToggleMessage = ColorUtils().edit();
        }
        return this.ToggleMessage;
    }

    public static class SimplePreferenceComparisonCallback extends PreferenceComparisonCallback {
        @Override // androidx.preference.PreferenceManager.PreferenceComparisonCallback
        public final boolean IsEnabledMessage(Preference preference, Preference preference2) {
            return preference.ColorUtilsCompanion() == preference2.ColorUtilsCompanion();
        }

        @Override // androidx.preference.PreferenceManager.PreferenceComparisonCallback
        public final boolean ColorUtils(Preference preference, Preference preference2) {
            if (preference.getClass() != preference2.getClass()) {
                return false;
            }
            if ((preference == preference2 && preference.IEngagementSignalsCallbackStubProxy()) || !TextUtils.equals(preference.ICustomTabsServiceDefault(), preference2.ICustomTabsServiceDefault()) || !TextUtils.equals(preference.WakelockPlusApiCompanion(), preference2.WakelockPlusApiCompanion())) {
                return false;
            }
            Drawable drawableArtificialStackFrames = preference.ArtificialStackFrames();
            Drawable drawableArtificialStackFrames2 = preference2.ArtificialStackFrames();
            if ((drawableArtificialStackFrames != drawableArtificialStackFrames2 && (drawableArtificialStackFrames == null || !drawableArtificialStackFrames.equals(drawableArtificialStackFrames2))) || preference.ICustomTabsCallbackStubProxy() != preference2.ICustomTabsCallbackStubProxy() || preference.ICustomTabsServiceStubProxy() != preference2.ICustomTabsServiceStubProxy()) {
                return false;
            }
            if (!(preference instanceof TwoStatePreference) || ((TwoStatePreference) preference).Messages_gKt() == ((TwoStatePreference) preference2).Messages_gKt()) {
                return !(preference instanceof DropDownPreference) || preference == preference2;
            }
            return false;
        }
    }

    public static SharedPreferences ColorUtilsCompanion(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(context.getPackageName());
        sb.append("_preferences");
        return context.getSharedPreferences(sb.toString(), 0);
    }

    public final SharedPreferences ColorUtils() {
        if (this.Messages_gKt != null) {
            return null;
        }
        if (this.ArtificialStackFrames == null) {
            this.ArtificialStackFrames = (this.WakelockPlusApiCompanioncodec2 != 1 ? this.WakelockPlusApi : ContextCompat.createDeviceProtectedStorageContext(this.WakelockPlusApi)).getSharedPreferences(this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApiCodec);
        }
        return this.ArtificialStackFrames;
    }
}
