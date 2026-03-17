package br.com.xp.productoperations.pdfTerms.presentation;

import br.com.xp.productoperations.pdfTerms.data.service.PdfTermsService;
import br.com.xp.productoperations.pdfTerms.presentation.PdfTermsModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class PdfTermsModule_Companion_ProvideServiceFactory implements Factory<PdfTermsService> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtils;
    private final PdfTermsModule.Companion ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PdfTermsService pdfTermsServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 35 / 0;
        }
        return pdfTermsServiceColorUtilsCompanion;
    }

    private PdfTermsService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PdfTermsService pdfTermsServiceFlutterError = FlutterError(this.ColorUtilsCompanion, this.ColorUtils.get());
        int i4 = FlutterError + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return pdfTermsServiceFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PdfTermsService FlutterError(PdfTermsModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PdfTermsService pdfTermsService = (PdfTermsService) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        int i4 = FlutterError + 45;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pdfTermsService;
    }
}
