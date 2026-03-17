package br.com.xpinc.acquisition.widgets.pdf.data.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class PdfViewerDataMapper_Factory implements Factory<PdfViewerDataMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final PdfViewerDataMapper_Factory FlutterError = new PdfViewerDataMapper_Factory();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerDataMapper pdfViewerDataMapperColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pdfViewerDataMapperColorUtilsCompanion;
    }

    static {
        int i = ColorUtils + 5;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private static PdfViewerDataMapper ColorUtilsCompanion() {
        int i = 2 % 2;
        PdfViewerDataMapper pdfViewerDataMapper = new PdfViewerDataMapper();
        int i2 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pdfViewerDataMapper;
    }
}
