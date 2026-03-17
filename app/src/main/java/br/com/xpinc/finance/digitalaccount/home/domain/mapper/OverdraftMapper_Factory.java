package br.com.xpinc.finance.digitalaccount.home.domain.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class OverdraftMapper_Factory implements Factory<OverdraftMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final OverdraftMapper_Factory IsEnabledMessage = new OverdraftMapper_Factory();
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        OverdraftMapper overdraftMapperFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 87;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return overdraftMapperFlutterError;
    }

    static {
        int i = ColorUtilsCompanion + 39;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    private static OverdraftMapper FlutterError() {
        int i = 2 % 2;
        OverdraftMapper overdraftMapper = new OverdraftMapper();
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return overdraftMapper;
    }

    public static OverdraftMapper_Factory ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
