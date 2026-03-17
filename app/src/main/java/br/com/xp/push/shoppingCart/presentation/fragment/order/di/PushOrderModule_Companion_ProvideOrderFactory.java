package br.com.xp.push.shoppingCart.presentation.fragment.order.di;

import br.com.xp.push.shoppingCart.data.model.XPDynamicPushOrder;
import br.com.xp.push.shoppingCart.presentation.fragment.order.di.PushOrderModule;
import br.com.xp.push.shoppingCart.presentation.fragment.order.presentation.PushOrderFragment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PushOrderModule_Companion_ProvideOrderFactory implements Factory<XPDynamicPushOrder> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<PushOrderFragment> ColorUtils;
    private final PushOrderModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        XPDynamicPushOrder xPDynamicPushOrderColorUtils = ColorUtils();
        int i3 = IsEnabledMessage + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return xPDynamicPushOrderColorUtils;
    }

    private XPDynamicPushOrder ColorUtils() {
        XPDynamicPushOrder xPDynamicPushOrderIsEnabledMessage;
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            xPDynamicPushOrderIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion, this.ColorUtils.get());
            int i3 = 46 / 0;
        } else {
            xPDynamicPushOrderIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion, this.ColorUtils.get());
        }
        int i4 = FlutterError + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return xPDynamicPushOrderIsEnabledMessage;
    }

    private static XPDynamicPushOrder IsEnabledMessage(PushOrderModule.Companion companion, PushOrderFragment pushOrderFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        XPDynamicPushOrder xPDynamicPushOrderIsEnabledMessageCompanion = companion.IsEnabledMessageCompanion(pushOrderFragment);
        int i4 = IsEnabledMessage + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return xPDynamicPushOrderIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
