package br.com.xpinc.mobile.commons.session.balanceprovider.di;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes.dex */
public final class SchedulerImpl_Factory implements Factory<SchedulerImpl> {
    private static int ColorUtils = 0;
    private static final SchedulerImpl_Factory ColorUtilsCompanion = new SchedulerImpl_Factory();
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SchedulerImpl schedulerImplIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 123;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return schedulerImplIsEnabledMessage;
    }

    static {
        int i = FlutterError + 35;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    private static SchedulerImpl IsEnabledMessage() {
        int i = 2 % 2;
        SchedulerImpl schedulerImpl = new SchedulerImpl();
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return schedulerImpl;
    }

    public static SchedulerImpl_Factory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SchedulerImpl_Factory schedulerImpl_Factory = ColorUtilsCompanion;
        if (i3 != 0) {
            int i4 = 5 / 0;
        }
        return schedulerImpl_Factory;
    }
}
