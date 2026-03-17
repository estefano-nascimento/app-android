package br.com.xpinc.pix.withdraw.places.di;

import br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData;
import br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixWithdrawPlacesModuleBuilder_ProvidesSearchDataFactory implements Factory<PixWithdrawSearchData> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<PixWithdrawPlacesActivity> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private PixWithdrawPlacesModuleBuilder_ProvidesSearchDataFactory(Provider<PixWithdrawPlacesActivity> provider) {
        this.ColorUtils = provider;
    }

    private PixWithdrawSearchData FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.ColorUtils.get());
        }
        ColorUtilsCompanion(this.ColorUtils.get());
        throw null;
    }

    public static PixWithdrawPlacesModuleBuilder_ProvidesSearchDataFactory IsEnabledMessage(Provider<PixWithdrawPlacesActivity> provider) {
        int i = 2 % 2;
        PixWithdrawPlacesModuleBuilder_ProvidesSearchDataFactory pixWithdrawPlacesModuleBuilder_ProvidesSearchDataFactory = new PixWithdrawPlacesModuleBuilder_ProvidesSearchDataFactory(provider);
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawPlacesModuleBuilder_ProvidesSearchDataFactory;
    }

    private static PixWithdrawSearchData ColorUtilsCompanion(PixWithdrawPlacesActivity pixWithdrawPlacesActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PixWithdrawSearchData pixWithdrawSearchData = (PixWithdrawSearchData) Preconditions.IsEnabledMessage(PixWithdrawPlacesModuleBuilder.IsEnabledMessage(pixWithdrawPlacesActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return pixWithdrawSearchData;
        }
        throw null;
    }
}
