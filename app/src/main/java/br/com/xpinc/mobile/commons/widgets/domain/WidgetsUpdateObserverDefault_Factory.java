package br.com.xpinc.mobile.commons.widgets.domain;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes8.dex */
public final class WidgetsUpdateObserverDefault_Factory implements Factory<WidgetsUpdateObserverDefault> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final WidgetsUpdateObserverDefault_Factory FlutterError = new WidgetsUpdateObserverDefault_Factory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        WidgetsUpdateObserverDefault widgetsUpdateObserverDefaultIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            widgetsUpdateObserverDefaultIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 19 / 0;
        } else {
            widgetsUpdateObserverDefaultIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ColorUtilsCompanion + 81;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return widgetsUpdateObserverDefaultIsEnabledMessageCompanion;
    }

    static {
        int i = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static WidgetsUpdateObserverDefault IsEnabledMessageCompanion() {
        int i = 2 % 2;
        WidgetsUpdateObserverDefault widgetsUpdateObserverDefault = new WidgetsUpdateObserverDefault();
        int i2 = ColorUtils + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return widgetsUpdateObserverDefault;
        }
        throw null;
    }
}
