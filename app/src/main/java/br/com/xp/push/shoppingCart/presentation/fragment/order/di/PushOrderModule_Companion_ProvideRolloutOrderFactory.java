package br.com.xp.push.shoppingCart.presentation.fragment.order.di;

import br.com.xp.push.shoppingCart.data.model.XPDynamicPushRolloutOrder;
import br.com.xp.push.shoppingCart.presentation.fragment.order.di.PushOrderModule;
import br.com.xp.push.shoppingCart.presentation.fragment.order.presentation.PushOrderFragment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PushOrderModule_Companion_ProvideRolloutOrderFactory implements Factory<XPDynamicPushRolloutOrder> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final PushOrderModule.Companion ColorUtils;
    private final Provider<PushOrderFragment> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private XPDynamicPushRolloutOrder ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPDynamicPushRolloutOrder xPDynamicPushRolloutOrderIsEnabledMessage = IsEnabledMessage(this.ColorUtils, this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessageCompanion + 125;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return xPDynamicPushRolloutOrderIsEnabledMessage;
    }

    private static XPDynamicPushRolloutOrder IsEnabledMessage(PushOrderModule.Companion companion, PushOrderFragment pushOrderFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        XPDynamicPushRolloutOrder xPDynamicPushRolloutOrderIsEnabledMessage = companion.IsEnabledMessage(pushOrderFragment);
        int i4 = IsEnabledMessageCompanion + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return xPDynamicPushRolloutOrderIsEnabledMessage;
    }
}
