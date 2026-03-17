package br.com.xp.push.shoppingCart.presentation.fragment.order.presentation;

import br.com.xp.push.shoppingCart.data.model.XPDynamicPushOrder;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushRolloutOrder;
import br.com.xp.push.shoppingCart.presentation.fragment.order.domain.PushOrderInteractor;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PushOrderViewModel_Factory implements Factory<PushOrderViewModel> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<PushOrderInteractor> ColorUtilsCompanion;
    private final Provider<XPDynamicPushOrder> IsEnabledMessage;
    private final Provider<XPDynamicPushRolloutOrder> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PushOrderViewModel pushOrderViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return pushOrderViewModelIsEnabledMessageCompanion;
        }
        throw null;
    }

    private PushOrderViewModel_Factory(Provider<PushOrderInteractor> provider, Provider<XPDynamicPushRolloutOrder> provider2, Provider<XPDynamicPushOrder> provider3) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.IsEnabledMessage = provider3;
    }

    private PushOrderViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PushOrderViewModel pushOrderViewModel = new PushOrderViewModel(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtils + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return pushOrderViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PushOrderViewModel_Factory IsEnabledMessage(Provider<PushOrderInteractor> provider, Provider<XPDynamicPushRolloutOrder> provider2, Provider<XPDynamicPushOrder> provider3) {
        int i = 2 % 2;
        PushOrderViewModel_Factory pushOrderViewModel_Factory = new PushOrderViewModel_Factory(provider, provider2, provider3);
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 79 / 0;
        }
        return pushOrderViewModel_Factory;
    }
}
