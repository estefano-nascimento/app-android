package br.com.xp.productoperations.pdfTerms.presentation;

import br.com.xp.productoperations.pdfTerms.data.service.PdfTermsService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class PdfTermsModule_ProvideServiceFactory implements Factory<PdfTermsService> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PdfTermsService pdfTermsServiceFlutterError = FlutterError();
        if (i3 != 0) {
            int i4 = 40 / 0;
        }
        return pdfTermsServiceFlutterError;
    }

    private PdfTermsService FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PdfTermsService pdfTermsServiceFlutterError = FlutterError(this.FlutterError.get());
        int i4 = IsEnabledMessage + 89;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return pdfTermsServiceFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PdfTermsService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PdfTermsService pdfTermsService = (PdfTermsService) Preconditions.IsEnabledMessage(PdfTermsModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pdfTermsService;
    }
}
