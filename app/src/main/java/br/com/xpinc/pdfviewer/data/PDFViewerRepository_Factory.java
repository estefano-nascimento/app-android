package br.com.xpinc.pdfviewer.data;

import br.com.xpinc.pdfviewer.data.service.PDFViewerService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class PDFViewerRepository_Factory implements Factory<PDFViewerRepository> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<PDFViewerService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PDFViewerRepository pDFViewerRepositoryFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 29;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return pDFViewerRepositoryFlutterError;
    }

    private PDFViewerRepository FlutterError() {
        int i = 2 % 2;
        PDFViewerRepository pDFViewerRepository = new PDFViewerRepository(this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return pDFViewerRepository;
        }
        throw null;
    }
}
