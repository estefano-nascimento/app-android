package br.com.xpinc.pix.withdraw.places.di;

import br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData;
import br.com.xpinc.pix.withdraw.places.di.PixWithdrawPlacesModuleBuilder;
import br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class PixWithdrawPlacesModuleBuilder_Companion_ProvidesSearchDataFactory implements Factory<PixWithdrawSearchData> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final PixWithdrawPlacesModuleBuilder.Companion ColorUtils;
    private final Provider<PixWithdrawPlacesActivity> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixWithdrawSearchData pixWithdrawSearchDataColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 123;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 6 / 0;
        }
        return pixWithdrawSearchDataColorUtils;
    }

    private PixWithdrawSearchData ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixWithdrawSearchData pixWithdrawSearchDataIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessage.get());
        int i4 = ColorUtilsCompanion + 89;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return pixWithdrawSearchDataIsEnabledMessageCompanion;
    }

    private static PixWithdrawSearchData IsEnabledMessageCompanion(PixWithdrawPlacesModuleBuilder.Companion companion, PixWithdrawPlacesActivity pixWithdrawPlacesActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixWithdrawSearchData pixWithdrawSearchData = (PixWithdrawSearchData) Preconditions.IsEnabledMessage(companion.ColorUtils(pixWithdrawPlacesActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixWithdrawSearchData;
    }
}
