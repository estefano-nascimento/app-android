package br.com.xp.push.shoppingCart.presentation;

import br.com.xp.signature.modal.presentation.SignatureView;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ShoppingCartActivity_MembersInjector implements MembersInjector<ShoppingCartActivity> {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private final Provider<SignatureView> ColorUtils;
    private final Provider<DaggerViewModelFactory> ColorUtilsCompanion;
    private final Provider<IAdobe> FlutterError;
    private final Provider<SecurityScreenCachingConfig> IsEnabledMessage;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion((ShoppingCartActivity) obj);
        int i4 = WakelockPlusApi + 87;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private void ColorUtilsCompanion(ShoppingCartActivity shoppingCartActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 33;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DaggerAppCompatActivity_MembersInjector.FlutterError(shoppingCartActivity, this.IsEnabledMessageCompanion.get());
        BaseMvvmActivity_MembersInjector.FlutterError(shoppingCartActivity, this.ColorUtilsCompanion.get());
        BaseMvvmActivity_MembersInjector.ColorUtilsCompanion(shoppingCartActivity, this.IsEnabledMessage.get());
        BaseMvvmActivity_MembersInjector.IsEnabledMessageCompanion(shoppingCartActivity, this.FlutterError.get());
        ColorUtils(shoppingCartActivity, this.ColorUtils.get());
        int i4 = WakelockPlusApi + 37;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void ColorUtils(ShoppingCartActivity shoppingCartActivity, SignatureView signatureView) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        shoppingCartActivity.signatureView = signatureView;
        int i4 = WakelockPlusApi + 5;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
