package br.com.xpinc.credit.rotativeloan.data.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanDeactivationReasonMapperImpl_Factory implements Factory<RotativeLoanDeactivationReasonMapperImpl> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static final RotativeLoanDeactivationReasonMapperImpl_Factory FlutterError = new RotativeLoanDeactivationReasonMapperImpl_Factory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanDeactivationReasonMapperImpl rotativeLoanDeactivationReasonMapperImplFlutterError = FlutterError();
        int i4 = ColorUtils + 15;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanDeactivationReasonMapperImplFlutterError;
    }

    static {
        int i = ColorUtilsCompanion + 119;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static RotativeLoanDeactivationReasonMapperImpl FlutterError() {
        int i = 2 % 2;
        RotativeLoanDeactivationReasonMapperImpl rotativeLoanDeactivationReasonMapperImpl = new RotativeLoanDeactivationReasonMapperImpl();
        int i2 = ColorUtils + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanDeactivationReasonMapperImpl;
        }
        throw null;
    }

    public static RotativeLoanDeactivationReasonMapperImpl_Factory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError;
        }
        throw null;
    }
}
