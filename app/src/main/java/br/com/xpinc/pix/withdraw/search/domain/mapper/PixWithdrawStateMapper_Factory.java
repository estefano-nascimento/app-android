package br.com.xpinc.pix.withdraw.search.domain.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class PixWithdrawStateMapper_Factory implements Factory<PixWithdrawStateMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final PixWithdrawStateMapper_Factory IsEnabledMessage = new PixWithdrawStateMapper_Factory();
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PixWithdrawStateMapper pixWithdrawStateMapperColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 73;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return pixWithdrawStateMapperColorUtilsCompanion;
    }

    static {
        int i = IsEnabledMessageCompanion + 7;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private static PixWithdrawStateMapper ColorUtilsCompanion() {
        int i = 2 % 2;
        PixWithdrawStateMapper pixWithdrawStateMapper = new PixWithdrawStateMapper();
        int i2 = FlutterError + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawStateMapper;
    }

    public static PixWithdrawStateMapper_Factory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 27;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        PixWithdrawStateMapper_Factory pixWithdrawStateMapper_Factory = IsEnabledMessage;
        int i5 = i2 + 95;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return pixWithdrawStateMapper_Factory;
    }
}
