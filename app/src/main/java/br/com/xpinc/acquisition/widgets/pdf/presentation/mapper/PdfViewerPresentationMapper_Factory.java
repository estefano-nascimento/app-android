package br.com.xpinc.acquisition.widgets.pdf.presentation.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class PdfViewerPresentationMapper_Factory implements Factory<PdfViewerPresentationMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final PdfViewerPresentationMapper_Factory FlutterError = new PdfViewerPresentationMapper_Factory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerPresentationMapper pdfViewerPresentationMapperFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pdfViewerPresentationMapperFlutterError;
    }

    static {
        int i = IsEnabledMessageCompanion + 115;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private static PdfViewerPresentationMapper FlutterError() {
        int i = 2 % 2;
        PdfViewerPresentationMapper pdfViewerPresentationMapper = new PdfViewerPresentationMapper();
        int i2 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 28 / 0;
        }
        return pdfViewerPresentationMapper;
    }

    public static PdfViewerPresentationMapper_Factory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
