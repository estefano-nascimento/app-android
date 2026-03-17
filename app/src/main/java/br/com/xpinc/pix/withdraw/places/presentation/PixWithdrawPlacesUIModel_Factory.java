package br.com.xpinc.pix.withdraw.places.presentation;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class PixWithdrawPlacesUIModel_Factory implements Factory<PixWithdrawPlacesUIModel> {
    private static final PixWithdrawPlacesUIModel_Factory ColorUtils = new PixWithdrawPlacesUIModel_Factory();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        PixWithdrawPlacesUIModel pixWithdrawPlacesUIModelIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return pixWithdrawPlacesUIModelIsEnabledMessage;
        }
        throw null;
    }

    static {
        int i = FlutterError + 3;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private static PixWithdrawPlacesUIModel IsEnabledMessage() {
        int i = 2 % 2;
        PixWithdrawPlacesUIModel pixWithdrawPlacesUIModel = new PixWithdrawPlacesUIModel();
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawPlacesUIModel;
    }

    public static PixWithdrawPlacesUIModel_Factory ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        PixWithdrawPlacesUIModel_Factory pixWithdrawPlacesUIModel_Factory = ColorUtils;
        int i4 = i3 + 77;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return pixWithdrawPlacesUIModel_Factory;
        }
        obj.hashCode();
        throw null;
    }
}
