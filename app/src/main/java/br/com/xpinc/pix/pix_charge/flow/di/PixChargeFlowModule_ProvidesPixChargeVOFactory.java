package br.com.xpinc.pix.pix_charge.flow.di;

import br.com.xpinc.finance.navigations.model.pix.PixChargeVO;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowActivity;
import dagger.internal.Factory;
import javax.annotation.Nullable;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixChargeFlowModule_ProvidesPixChargeVOFactory implements Factory<PixChargeVO> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<PixChargeFlowActivity> ColorUtils;

    @Override // javax.inject.Provider
    @Nullable
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PixChargeFlowModule_ProvidesPixChargeVOFactory(Provider<PixChargeFlowActivity> provider) {
        this.ColorUtils = provider;
    }

    @Nullable
    private PixChargeVO IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PixChargeVO pixChargeVOIsEnabledMessage = IsEnabledMessage(this.ColorUtils.get());
        int i4 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 70 / 0;
        }
        return pixChargeVOIsEnabledMessage;
    }

    public static PixChargeFlowModule_ProvidesPixChargeVOFactory ColorUtilsCompanion(Provider<PixChargeFlowActivity> provider) {
        int i = 2 % 2;
        PixChargeFlowModule_ProvidesPixChargeVOFactory pixChargeFlowModule_ProvidesPixChargeVOFactory = new PixChargeFlowModule_ProvidesPixChargeVOFactory(provider);
        int i2 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixChargeFlowModule_ProvidesPixChargeVOFactory;
    }

    @Nullable
    private static PixChargeVO IsEnabledMessage(PixChargeFlowActivity pixChargeFlowActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixChargeVO pixChargeVOColorUtils = PixChargeFlowModule.ColorUtils(pixChargeFlowActivity);
        int i4 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixChargeVOColorUtils;
    }
}
