package br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen;

import br.com.xp.push.pendingItem.fragments.pdf.data.service.PdfViewService;
import br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class FullScreenPdfModule_Companion_ProvideServiceFactory implements Factory<PdfViewService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final FullScreenPdfModule.Companion FlutterError;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private PdfViewService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PdfViewService pdfViewServiceFlutterError = FlutterError(this.FlutterError, this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtils + 105;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return pdfViewServiceFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PdfViewService FlutterError(FullScreenPdfModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PdfViewService pdfViewService = (PdfViewService) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 39 / 0;
        }
        return pdfViewService;
    }
}
