package br.com.xpinc.pix.pix_charge.flow.di;

import br.com.xpinc.finance.navigations.model.pix.PixChargeVO;
import br.com.xpinc.pix.pix_charge.flow.di.PixChargeFlowModule;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowActivity;
import dagger.internal.Factory;
import javax.annotation.Nullable;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class PixChargeFlowModule_Companion_ProvidesPixChargeVOFactory implements Factory<PixChargeVO> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<PixChargeFlowActivity> ColorUtils;
    private final PixChargeFlowModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    @Nullable
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PixChargeVO pixChargeVOColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 3;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return pixChargeVOColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Nullable
    private PixChargeVO ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(this.IsEnabledMessageCompanion, this.ColorUtils.get());
        }
        int i3 = 28 / 0;
        return FlutterError(this.IsEnabledMessageCompanion, this.ColorUtils.get());
    }

    @Nullable
    private static PixChargeVO FlutterError(PixChargeFlowModule.Companion companion, PixChargeFlowActivity pixChargeFlowActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return companion.ColorUtils(pixChargeFlowActivity);
        }
        companion.ColorUtils(pixChargeFlowActivity);
        throw null;
    }
}
