package br.com.xp.productoperations.terms.data;

import br.com.xp.productoperations.terms.data.service.TermsWebViewService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class TermsWebViewRepository_Factory implements Factory<TermsWebViewRepository> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<TermsWebViewService> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TermsWebViewRepository termsWebViewRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 73;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return termsWebViewRepositoryIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private TermsWebViewRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        TermsWebViewRepository termsWebViewRepository = new TermsWebViewRepository(this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return termsWebViewRepository;
    }
}
