package br.com.xpinc.acquisition.widgets.pdf.di;

import br.com.xpinc.acquisition.widgets.pdf.data.mapper.PdfViewerDataMapper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class PdfViewerWidgetDependenciesModule_ProvideDataMapperFactory implements Factory<PdfViewerDataMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final PdfViewerWidgetDependenciesModule_ProvideDataMapperFactory FlutterError = new PdfViewerWidgetDependenciesModule_ProvideDataMapperFactory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerDataMapper pdfViewerDataMapperColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 73;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return pdfViewerDataMapperColorUtilsCompanion;
        }
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 5;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PdfViewerDataMapper ColorUtilsCompanion() {
        PdfViewerDataMapper pdfViewerDataMapperIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            pdfViewerDataMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 9 / 0;
        } else {
            pdfViewerDataMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = IsEnabledMessageCompanion + 51;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return pdfViewerDataMapperIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PdfViewerDataMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerDataMapper pdfViewerDataMapper = (PdfViewerDataMapper) Preconditions.IsEnabledMessage(PdfViewerWidgetDependenciesModule.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 93;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pdfViewerDataMapper;
    }

    public static PdfViewerWidgetDependenciesModule_ProvideDataMapperFactory FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 83;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PdfViewerWidgetDependenciesModule_ProvideDataMapperFactory pdfViewerWidgetDependenciesModule_ProvideDataMapperFactory = FlutterError;
        int i4 = i2 + 113;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pdfViewerWidgetDependenciesModule_ProvideDataMapperFactory;
    }
}
