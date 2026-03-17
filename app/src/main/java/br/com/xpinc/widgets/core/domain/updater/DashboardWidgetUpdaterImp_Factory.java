package br.com.xpinc.widgets.core.domain.updater;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes9.dex */
public final class DashboardWidgetUpdaterImp_Factory implements Factory<DashboardWidgetUpdaterImp> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final DashboardWidgetUpdaterImp_Factory FlutterError = new DashboardWidgetUpdaterImp_Factory();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        DashboardWidgetUpdaterImp dashboardWidgetUpdaterImpIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return dashboardWidgetUpdaterImpIsEnabledMessage;
    }

    static {
        int i = ColorUtils + 67;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static DashboardWidgetUpdaterImp IsEnabledMessage() {
        int i = 2 % 2;
        DashboardWidgetUpdaterImp dashboardWidgetUpdaterImp = new DashboardWidgetUpdaterImp();
        int i2 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 24 / 0;
        }
        return dashboardWidgetUpdaterImp;
    }
}
