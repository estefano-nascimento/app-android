package br.com.xpinc.pdfviewer.di;

import br.com.xpinc.pdfviewer.data.service.PDFViewerService;
import br.com.xpinc.pdfviewer.di.PdfViewerModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class PdfViewerModule_Companion_ProvidesPDFViewerV2ServiceAPIServiceFactory implements Factory<PDFViewerService> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final PdfViewerModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PDFViewerService pDFViewerServiceFlutterError = FlutterError();
        int i4 = ColorUtils + 73;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return pDFViewerServiceFlutterError;
        }
        throw null;
    }

    private PDFViewerService FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
            throw null;
        }
        PDFViewerService pDFViewerServiceColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
        int i3 = FlutterError + 1;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return pDFViewerServiceColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static PDFViewerService ColorUtilsCompanion(PdfViewerModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PDFViewerService pDFViewerService = (PDFViewerService) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 70 / 0;
        }
        return pDFViewerService;
    }
}
