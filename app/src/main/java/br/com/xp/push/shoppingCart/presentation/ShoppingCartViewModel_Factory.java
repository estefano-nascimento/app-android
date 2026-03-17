package br.com.xp.push.shoppingCart.presentation;

import android.content.res.Resources;
import br.com.xp.push.shoppingCart.domain.interactor.ShoppingCartInteractor;
import br.com.xp.push.summary.domain.model.PendingItem;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import io.reactivex.subjects.PublishSubject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ShoppingCartViewModel_Factory implements Factory<ShoppingCartViewModel> {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<PublishSubject<Boolean>> FlutterError;
    private final Provider<ShoppingCartInteractor> IsEnabledMessage;
    private final Provider<PendingItem> IsEnabledMessageCompanion;
    private final Provider<Resources> ToggleMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ShoppingCartViewModel_Factory(Provider<Resources> provider, Provider<ShoppingCartInteractor> provider2, Provider<PendingItem> provider3, Provider<PublishSubject<Boolean>> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6) {
        this.ToggleMessage = provider;
        this.IsEnabledMessage = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.FlutterError = provider4;
        this.ColorUtilsCompanion = provider5;
        this.ColorUtils = provider6;
    }

    private ShoppingCartViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ShoppingCartViewModel shoppingCartViewModel = new ShoppingCartViewModel(this.ToggleMessage.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i2 = WakelockPlusApiCompanion + 85;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return shoppingCartViewModel;
        }
        throw null;
    }

    public static ShoppingCartViewModel_Factory IsEnabledMessageCompanion(Provider<Resources> provider, Provider<ShoppingCartInteractor> provider2, Provider<PendingItem> provider3, Provider<PublishSubject<Boolean>> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6) {
        int i = 2 % 2;
        ShoppingCartViewModel_Factory shoppingCartViewModel_Factory = new ShoppingCartViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = WakelockPlusApi + 19;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return shoppingCartViewModel_Factory;
    }
}
