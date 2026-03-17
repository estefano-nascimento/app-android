package br.com.xpinc.mobile.commons.analytics;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes.dex */
public final class LogAnalytics_Factory implements Factory<LogAnalytics> {
    private static final LogAnalytics_Factory ColorUtils = new LogAnalytics_Factory();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        LogAnalytics logAnalyticsFlutterError = FlutterError();
        int i3 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return logAnalyticsFlutterError;
    }

    static {
        int i = IsEnabledMessage + 65;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static LogAnalytics FlutterError() {
        int i = 2 % 2;
        LogAnalytics logAnalytics = new LogAnalytics();
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return logAnalytics;
    }

    public static LogAnalytics_Factory ColorUtils() {
        LogAnalytics_Factory logAnalytics_Factory;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            logAnalytics_Factory = ColorUtils;
            int i4 = 43 / 0;
        } else {
            logAnalytics_Factory = ColorUtils;
        }
        int i5 = i3 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return logAnalytics_Factory;
        }
        throw null;
    }
}
