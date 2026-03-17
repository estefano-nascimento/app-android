package br.com.xpinc.financecomponenents.patterns;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes.dex */
public final class SchedulerFacadeImpl_Factory implements Factory<SchedulerFacadeImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final SchedulerFacadeImpl_Factory FlutterError = new SchedulerFacadeImpl_Factory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        SchedulerFacadeImpl schedulerFacadeImplFlutterError = FlutterError();
        int i3 = ColorUtilsCompanion + 75;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 0 / 0;
        }
        return schedulerFacadeImplFlutterError;
    }

    static {
        int i = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static SchedulerFacadeImpl FlutterError() {
        int i = 2 % 2;
        SchedulerFacadeImpl schedulerFacadeImpl = new SchedulerFacadeImpl();
        int i2 = ColorUtilsCompanion + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return schedulerFacadeImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SchedulerFacadeImpl_Factory ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 35;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        SchedulerFacadeImpl_Factory schedulerFacadeImpl_Factory = FlutterError;
        int i5 = i2 + 59;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return schedulerFacadeImpl_Factory;
    }
}
