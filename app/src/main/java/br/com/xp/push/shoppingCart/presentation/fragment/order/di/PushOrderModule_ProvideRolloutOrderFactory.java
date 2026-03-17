package br.com.xp.push.shoppingCart.presentation.fragment.order.di;

import br.com.xp.push.shoppingCart.data.model.XPDynamicPushRolloutOrder;
import br.com.xp.push.shoppingCart.presentation.fragment.order.presentation.PushOrderFragment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PushOrderModule_ProvideRolloutOrderFactory implements Factory<XPDynamicPushRolloutOrder> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<PushOrderFragment> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPDynamicPushRolloutOrder xPDynamicPushRolloutOrderColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return xPDynamicPushRolloutOrderColorUtilsCompanion;
    }

    private PushOrderModule_ProvideRolloutOrderFactory(Provider<PushOrderFragment> provider) {
        this.IsEnabledMessage = provider;
    }

    private XPDynamicPushRolloutOrder ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPDynamicPushRolloutOrder xPDynamicPushRolloutOrderIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage.get());
        int i4 = ColorUtilsCompanion + 85;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return xPDynamicPushRolloutOrderIsEnabledMessage;
        }
        throw null;
    }

    public static PushOrderModule_ProvideRolloutOrderFactory ColorUtils(Provider<PushOrderFragment> provider) {
        int i = 2 % 2;
        PushOrderModule_ProvideRolloutOrderFactory pushOrderModule_ProvideRolloutOrderFactory = new PushOrderModule_ProvideRolloutOrderFactory(provider);
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pushOrderModule_ProvideRolloutOrderFactory;
    }

    private static XPDynamicPushRolloutOrder IsEnabledMessage(PushOrderFragment pushOrderFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        XPDynamicPushRolloutOrder xPDynamicPushRolloutOrderFlutterError = PushOrderModule.FlutterError(pushOrderFragment);
        int i4 = ColorUtilsCompanion + 9;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return xPDynamicPushRolloutOrderFlutterError;
    }
}
