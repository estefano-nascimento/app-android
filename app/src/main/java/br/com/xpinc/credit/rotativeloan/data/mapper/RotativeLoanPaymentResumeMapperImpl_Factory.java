package br.com.xpinc.credit.rotativeloan.data.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanPaymentResumeMapperImpl_Factory implements Factory<RotativeLoanPaymentResumeMapperImpl> {
    private static int ColorUtils = 1;
    private static final RotativeLoanPaymentResumeMapperImpl_Factory ColorUtilsCompanion = new RotativeLoanPaymentResumeMapperImpl_Factory();
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentResumeMapperImpl rotativeLoanPaymentResumeMapperImplIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanPaymentResumeMapperImplIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessageCompanion + 37;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static RotativeLoanPaymentResumeMapperImpl IsEnabledMessage() {
        int i = 2 % 2;
        RotativeLoanPaymentResumeMapperImpl rotativeLoanPaymentResumeMapperImpl = new RotativeLoanPaymentResumeMapperImpl();
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanPaymentResumeMapperImpl;
        }
        throw null;
    }

    public static RotativeLoanPaymentResumeMapperImpl_Factory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        RotativeLoanPaymentResumeMapperImpl_Factory rotativeLoanPaymentResumeMapperImpl_Factory = ColorUtilsCompanion;
        int i5 = i3 + 21;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return rotativeLoanPaymentResumeMapperImpl_Factory;
    }
}
