package br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen;

import br.com.xp.push.pendingItem.fragments.pdf.data.service.PdfViewService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class FullScreenPdfModule_ProvideServiceFactory implements Factory<PdfViewService> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PdfViewService pdfViewServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 69;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 9 / 0;
        }
        return pdfViewServiceColorUtilsCompanion;
    }

    private PdfViewService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(this.FlutterError.get());
        }
        int i3 = 99 / 0;
        return ColorUtils(this.FlutterError.get());
    }

    public static PdfViewService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PdfViewService pdfViewService = (PdfViewService) Preconditions.IsEnabledMessage(FullScreenPdfModule.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 67;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pdfViewService;
    }
}
