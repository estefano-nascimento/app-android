package br.com.xp.productoperations.terms.presentation;

import br.com.xp.productoperations.terms.data.service.TermsWebViewService;
import br.com.xp.productoperations.terms.presentation.TermsWebViewModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class TermsWebViewModule_Companion_ProvideServiceFactory implements Factory<TermsWebViewService> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final TermsWebViewModule.Companion ColorUtils;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TermsWebViewService termsWebViewServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 81;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return termsWebViewServiceIsEnabledMessageCompanion;
        }
        throw null;
    }

    private TermsWebViewService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(this.ColorUtils, this.IsEnabledMessageCompanion.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TermsWebViewService termsWebViewServiceFlutterError = FlutterError(this.ColorUtils, this.IsEnabledMessageCompanion.get());
        int i3 = FlutterError + 37;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return termsWebViewServiceFlutterError;
    }

    private static TermsWebViewService FlutterError(TermsWebViewModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (TermsWebViewService) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
