package br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation;

import br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class StepTransferenceSummaryFlutterActivity_MembersInjector implements MembersInjector<StepTransferenceSummaryFlutterActivity> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static void IsEnabledMessage(StepTransferenceSummaryFlutterActivity stepTransferenceSummaryFlutterActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        stepTransferenceSummaryFlutterActivity.androidInjector = dispatchingAndroidInjector;
        int i4 = IsEnabledMessage + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void ColorUtils(StepTransferenceSummaryFlutterActivity stepTransferenceSummaryFlutterActivity, SecurityScreenCachingConfig securityScreenCachingConfig) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        stepTransferenceSummaryFlutterActivity.securityScreenCachingConfig = securityScreenCachingConfig;
        if (i3 != 0) {
            throw null;
        }
    }
}
