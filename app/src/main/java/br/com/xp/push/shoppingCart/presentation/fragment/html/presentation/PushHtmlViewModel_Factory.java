package br.com.xp.push.shoppingCart.presentation.fragment.html.presentation;

import br.com.xp.push.shoppingCart.data.model.XPDynamicPushPdf;
import br.com.xp.push.shoppingCart.presentation.fragment.html.domain.PushHtmlInteractor;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PushHtmlViewModel_Factory implements Factory<PushHtmlViewModel> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<PushHtmlInteractor> ColorUtilsCompanion;
    private final Provider<XPDynamicPushPdf> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PushHtmlViewModel pushHtmlViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 7;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return pushHtmlViewModelIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PushHtmlViewModel_Factory(Provider<XPDynamicPushPdf> provider, Provider<PushHtmlInteractor> provider2) {
        this.IsEnabledMessage = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private PushHtmlViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PushHtmlViewModel pushHtmlViewModel = new PushHtmlViewModel(this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pushHtmlViewModel;
    }

    public static PushHtmlViewModel_Factory ColorUtils(Provider<XPDynamicPushPdf> provider, Provider<PushHtmlInteractor> provider2) {
        int i = 2 % 2;
        PushHtmlViewModel_Factory pushHtmlViewModel_Factory = new PushHtmlViewModel_Factory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pushHtmlViewModel_Factory;
    }
}
