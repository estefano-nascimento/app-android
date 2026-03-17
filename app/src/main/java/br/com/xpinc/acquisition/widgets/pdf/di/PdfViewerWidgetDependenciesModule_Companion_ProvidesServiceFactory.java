package br.com.xpinc.acquisition.widgets.pdf.di;

import br.com.xpinc.acquisition.widgets.pdf.data.service.PdfViewerService;
import br.com.xpinc.acquisition.widgets.pdf.di.PdfViewerWidgetDependenciesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class PdfViewerWidgetDependenciesModule_Companion_ProvidesServiceFactory implements Factory<PdfViewerService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final PdfViewerWidgetDependenciesModule.Companion ColorUtilsCompanion;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PdfViewerService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.FlutterError.get());
        }
        IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.FlutterError.get());
        throw null;
    }

    private static PdfViewerService IsEnabledMessageCompanion(PdfViewerWidgetDependenciesModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerService pdfViewerService = (PdfViewerService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 53 / 0;
        }
        return pdfViewerService;
    }
}
