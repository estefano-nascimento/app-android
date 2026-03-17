package br.com.xpinc.financecomponenents.patterns;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class DateHelper_Factory implements Factory<DateHelper> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static final DateHelper_Factory IsEnabledMessageCompanion = new DateHelper_Factory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        DateHelper dateHelperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = FlutterError + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return dateHelperIsEnabledMessageCompanion;
    }

    static {
        int i = ColorUtilsCompanion + 31;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private static DateHelper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DateHelper dateHelper = new DateHelper();
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return dateHelper;
        }
        throw null;
    }

    public static DateHelper_Factory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        DateHelper_Factory dateHelper_Factory = IsEnabledMessageCompanion;
        int i5 = i2 + 57;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return dateHelper_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
