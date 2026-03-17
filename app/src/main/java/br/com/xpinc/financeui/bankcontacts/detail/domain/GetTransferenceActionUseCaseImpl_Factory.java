package br.com.xpinc.financeui.bankcontacts.detail.domain;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class GetTransferenceActionUseCaseImpl_Factory implements Factory<GetTransferenceActionUseCaseImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static final GetTransferenceActionUseCaseImpl_Factory IsEnabledMessageCompanion = new GetTransferenceActionUseCaseImpl_Factory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 93;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static GetTransferenceActionUseCaseImpl ColorUtils() {
        int i = 2 % 2;
        GetTransferenceActionUseCaseImpl getTransferenceActionUseCaseImpl = new GetTransferenceActionUseCaseImpl();
        int i2 = ColorUtils + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return getTransferenceActionUseCaseImpl;
    }

    public static GetTransferenceActionUseCaseImpl_Factory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        GetTransferenceActionUseCaseImpl_Factory getTransferenceActionUseCaseImpl_Factory = IsEnabledMessageCompanion;
        int i5 = i2 + 77;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return getTransferenceActionUseCaseImpl_Factory;
        }
        throw null;
    }
}
