package br.com.xpinc.pix.withdraw.search.domain.presentation;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class PixWithdrawSearchUIModel_Factory implements Factory<PixWithdrawSearchUIModel> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static final PixWithdrawSearchUIModel_Factory IsEnabledMessageCompanion = new PixWithdrawSearchUIModel_Factory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixWithdrawSearchUIModel pixWithdrawSearchUIModelColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return pixWithdrawSearchUIModelColorUtils;
    }

    static {
        int i = FlutterError + 107;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private static PixWithdrawSearchUIModel ColorUtils() {
        int i = 2 % 2;
        PixWithdrawSearchUIModel pixWithdrawSearchUIModel = new PixWithdrawSearchUIModel();
        int i2 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawSearchUIModel;
    }

    public static PixWithdrawSearchUIModel_Factory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        PixWithdrawSearchUIModel_Factory pixWithdrawSearchUIModel_Factory = IsEnabledMessageCompanion;
        int i5 = i2 + 1;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return pixWithdrawSearchUIModel_Factory;
    }
}
