package br.com.xpinc.pdfviewer.presentation;

import br.com.xpinc.pdfviewer.data.service.PDFViewerService;
import br.com.xpinc.pdfviewer.presentation.PDFViewerModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class PDFViewerModule_Companion_ProvideServiceFactory implements Factory<PDFViewerService> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final PDFViewerModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PDFViewerService pDFViewerServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 101;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pDFViewerServiceColorUtilsCompanion;
    }

    private PDFViewerService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
        }
        int i3 = 94 / 0;
        return FlutterError(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
    }

    private static PDFViewerService FlutterError(PDFViewerModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PDFViewerService pDFViewerService = (PDFViewerService) Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtils + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 47 / 0;
        }
        return pDFViewerService;
    }
}
