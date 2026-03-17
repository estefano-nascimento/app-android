package androidx.browser.customtabs;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class CustomTabColorSchemeParams {
    public final Integer ColorUtils;
    public final Integer ColorUtilsCompanion;
    public final Integer FlutterError;
    public final Integer IsEnabledMessageCompanion;

    public static final class Builder {
        public Integer ColorUtils;
        public Integer ColorUtilsCompanion;
        public Integer IsEnabledMessage;
        public Integer IsEnabledMessageCompanion;
    }

    public CustomTabColorSchemeParams(Integer num, Integer num2, Integer num3, Integer num4) {
        this.ColorUtils = num;
        this.FlutterError = num2;
        this.ColorUtilsCompanion = num3;
        this.IsEnabledMessageCompanion = num4;
    }

    public final Bundle FlutterError() {
        Bundle bundle = new Bundle();
        Integer num = this.ColorUtils;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.FlutterError;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.ColorUtilsCompanion;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.IsEnabledMessageCompanion;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
