package br.com.xpinc.acquisition.widgets.pdf.di;

import br.com.xpinc.acquisition.widgets.pdf.data.mapper.PdfViewerDataMapper;
import br.com.xpinc.acquisition.widgets.pdf.di.PdfViewerWidgetDependenciesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes7.dex */
public final class PdfViewerWidgetDependenciesModule_Companion_ProvideDataMapperFactory implements Factory<PdfViewerDataMapper> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final PdfViewerWidgetDependenciesModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        PdfViewerDataMapper pdfViewerDataMapperIsEnabledMessage;
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            pdfViewerDataMapperIsEnabledMessage = IsEnabledMessage();
            int i3 = 56 / 0;
        } else {
            pdfViewerDataMapperIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = ColorUtils + 81;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return pdfViewerDataMapperIsEnabledMessage;
    }

    private PdfViewerDataMapper IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerDataMapper pdfViewerDataMapperColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion);
        int i4 = ColorUtils + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return pdfViewerDataMapperColorUtilsCompanion;
    }

    private static PdfViewerDataMapper ColorUtilsCompanion(PdfViewerWidgetDependenciesModule.Companion companion) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        PdfViewerDataMapper pdfViewerDataMapper = (PdfViewerDataMapper) objIsEnabledMessage;
        int i4 = ColorUtils + 73;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return pdfViewerDataMapper;
        }
        obj.hashCode();
        throw null;
    }
}
