package br.com.xpinc.credit.rotativeloan.domain.usecase;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanDeactivationReasonErrorUseCaseImpl_Factory implements Factory<RotativeLoanDeactivationReasonErrorUseCaseImpl> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final RotativeLoanDeactivationReasonErrorUseCaseImpl_Factory IsEnabledMessage = new RotativeLoanDeactivationReasonErrorUseCaseImpl_Factory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    static {
        int i = FlutterError + 7;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static RotativeLoanDeactivationReasonErrorUseCaseImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        RotativeLoanDeactivationReasonErrorUseCaseImpl rotativeLoanDeactivationReasonErrorUseCaseImpl = new RotativeLoanDeactivationReasonErrorUseCaseImpl();
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanDeactivationReasonErrorUseCaseImpl;
    }

    public static RotativeLoanDeactivationReasonErrorUseCaseImpl_Factory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 45;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        RotativeLoanDeactivationReasonErrorUseCaseImpl_Factory rotativeLoanDeactivationReasonErrorUseCaseImpl_Factory = IsEnabledMessage;
        int i5 = i2 + 31;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 51 / 0;
        }
        return rotativeLoanDeactivationReasonErrorUseCaseImpl_Factory;
    }
}
