package br.com.xpinc.pdfviewer.data;

import br.com.xpinc.pdfviewer.data.service.PDFViewerService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class PdfViewerRepositoryImpl_Factory implements Factory<PdfViewerRepositoryImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<PDFViewerService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerRepositoryImpl pdfViewerRepositoryImplColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 9 / 0;
        }
        return pdfViewerRepositoryImplColorUtilsCompanion;
    }

    private PdfViewerRepositoryImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        PdfViewerRepositoryImpl pdfViewerRepositoryImpl = new PdfViewerRepositoryImpl(this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return pdfViewerRepositoryImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
