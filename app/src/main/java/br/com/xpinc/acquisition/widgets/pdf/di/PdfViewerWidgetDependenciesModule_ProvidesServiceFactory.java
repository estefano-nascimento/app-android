package br.com.xpinc.acquisition.widgets.pdf.di;

import br.com.xpinc.acquisition.widgets.pdf.data.service.PdfViewerService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class PdfViewerWidgetDependenciesModule_ProvidesServiceFactory implements Factory<PdfViewerService> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<Retrofit> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        PdfViewerService pdfViewerServiceIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 35;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return pdfViewerServiceIsEnabledMessage;
    }

    private PdfViewerWidgetDependenciesModule_ProvidesServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtils = provider;
    }

    private PdfViewerService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(this.ColorUtils.get());
        }
        ColorUtils(this.ColorUtils.get());
        throw null;
    }

    public static PdfViewerWidgetDependenciesModule_ProvidesServiceFactory ColorUtils(Provider<Retrofit> provider) {
        int i = 2 % 2;
        PdfViewerWidgetDependenciesModule_ProvidesServiceFactory pdfViewerWidgetDependenciesModule_ProvidesServiceFactory = new PdfViewerWidgetDependenciesModule_ProvidesServiceFactory(provider);
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pdfViewerWidgetDependenciesModule_ProvidesServiceFactory;
    }

    private static PdfViewerService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerService pdfViewerService = (PdfViewerService) Preconditions.IsEnabledMessage(PdfViewerWidgetDependenciesModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 4 / 0;
        }
        return pdfViewerService;
    }
}
