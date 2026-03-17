package br.com.xp.productoperations.terms.domain;

import br.com.xp.productoperations.terms.domain.TermsWebViewContract;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class TermsWebViewInteractor_Factory implements Factory<TermsWebViewInteractor> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<TermsWebViewContract.IRepository> ColorUtilsCompanion;
    private final Provider<CustomerCache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TermsWebViewInteractor termsWebViewInteractorColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 119;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return termsWebViewInteractorColorUtilsCompanion;
    }

    private TermsWebViewInteractor ColorUtilsCompanion() {
        int i = 2 % 2;
        TermsWebViewInteractor termsWebViewInteractor = new TermsWebViewInteractor(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return termsWebViewInteractor;
    }
}
