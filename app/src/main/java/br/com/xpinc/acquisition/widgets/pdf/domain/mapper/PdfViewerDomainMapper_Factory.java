package br.com.xpinc.acquisition.widgets.pdf.domain.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class PdfViewerDomainMapper_Factory implements Factory<PdfViewerDomainMapper> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static final PdfViewerDomainMapper_Factory IsEnabledMessage = new PdfViewerDomainMapper_Factory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerDomainMapper pdfViewerDomainMapperColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 27;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pdfViewerDomainMapperColorUtils;
    }

    static {
        int i = ColorUtilsCompanion + 107;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private static PdfViewerDomainMapper ColorUtils() {
        int i = 2 % 2;
        PdfViewerDomainMapper pdfViewerDomainMapper = new PdfViewerDomainMapper();
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pdfViewerDomainMapper;
    }
}
