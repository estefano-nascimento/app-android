package br.com.xpinc.finance.financecomponents.patterns.facade;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class SchedulersFacade_Factory implements Factory<SchedulersFacade> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final SchedulersFacade_Factory FlutterError = new SchedulersFacade_Factory();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SchedulersFacade schedulersFacadeIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return schedulersFacadeIsEnabledMessage;
    }

    static {
        int i = ColorUtilsCompanion + 105;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private static SchedulersFacade IsEnabledMessage() {
        int i = 2 % 2;
        SchedulersFacade schedulersFacade = new SchedulersFacade();
        int i2 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return schedulersFacade;
        }
        throw null;
    }

    public static SchedulersFacade_Factory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError;
        }
        throw null;
    }
}
