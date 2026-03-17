package br.com.xpinc.credit.rotativeloan.data.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanContractsDetailsMapperImpl_Factory implements Factory<RotativeLoanContractsDetailsMapperImpl> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final RotativeLoanContractsDetailsMapperImpl_Factory FlutterError = new RotativeLoanContractsDetailsMapperImpl_Factory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 25;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    private static RotativeLoanContractsDetailsMapperImpl IsEnabledMessage() {
        int i = 2 % 2;
        RotativeLoanContractsDetailsMapperImpl rotativeLoanContractsDetailsMapperImpl = new RotativeLoanContractsDetailsMapperImpl();
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return rotativeLoanContractsDetailsMapperImpl;
        }
        throw null;
    }

    public static RotativeLoanContractsDetailsMapperImpl_Factory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
