package br.com.xpinc.pdfviewer.di;

import br.com.xpinc.pdfviewer.data.service.PDFViewerService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class PdfViewerModule_ProvidesPDFViewerV2ServiceAPIServiceFactory implements Factory<PDFViewerService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PDFViewerService pDFViewerServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pDFViewerServiceIsEnabledMessageCompanion;
    }

    private PDFViewerService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PDFViewerService pDFViewerServiceColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessage.get());
        int i4 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 68 / 0;
        }
        return pDFViewerServiceColorUtilsCompanion;
    }

    private static PDFViewerService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PDFViewerService pDFViewerService = (PDFViewerService) Preconditions.IsEnabledMessage(PdfViewerModule.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pDFViewerService;
    }
}
