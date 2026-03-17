package br.com.xp.push.shoppingCart.presentation.fragment.order.di;

import br.com.xp.push.shoppingCart.data.model.XPDynamicPushOrder;
import br.com.xp.push.shoppingCart.presentation.fragment.order.presentation.PushOrderFragment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PushOrderModule_ProvideOrderFactory implements Factory<XPDynamicPushOrder> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<PushOrderFragment> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        XPDynamicPushOrder xPDynamicPushOrderIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            xPDynamicPushOrderIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 23 / 0;
        } else {
            xPDynamicPushOrderIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ColorUtilsCompanion + 13;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 4 / 0;
        }
        return xPDynamicPushOrderIsEnabledMessageCompanion;
    }

    private PushOrderModule_ProvideOrderFactory(Provider<PushOrderFragment> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private XPDynamicPushOrder IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
        }
        ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PushOrderModule_ProvideOrderFactory FlutterError(Provider<PushOrderFragment> provider) {
        int i = 2 % 2;
        PushOrderModule_ProvideOrderFactory pushOrderModule_ProvideOrderFactory = new PushOrderModule_ProvideOrderFactory(provider);
        int i2 = ColorUtilsCompanion + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pushOrderModule_ProvideOrderFactory;
    }

    private static XPDynamicPushOrder ColorUtilsCompanion(PushOrderFragment pushOrderFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPDynamicPushOrder xPDynamicPushOrderColorUtilsCompanion = PushOrderModule.ColorUtilsCompanion(pushOrderFragment);
        if (i3 == 0) {
            int i4 = 17 / 0;
        }
        int i5 = ColorUtilsCompanion + 37;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 64 / 0;
        }
        return xPDynamicPushOrderColorUtilsCompanion;
    }
}
