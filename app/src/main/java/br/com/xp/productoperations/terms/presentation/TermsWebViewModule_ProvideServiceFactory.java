package br.com.xp.productoperations.terms.presentation;

import br.com.xp.productoperations.terms.data.service.TermsWebViewService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class TermsWebViewModule_ProvideServiceFactory implements Factory<TermsWebViewService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TermsWebViewService termsWebViewServiceColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 63;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return termsWebViewServiceColorUtils;
        }
        throw null;
    }

    private TermsWebViewService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
        }
        IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
        throw null;
    }

    public static TermsWebViewService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TermsWebViewService termsWebViewService = (TermsWebViewService) Preconditions.IsEnabledMessage(TermsWebViewModule.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return termsWebViewService;
    }
}
