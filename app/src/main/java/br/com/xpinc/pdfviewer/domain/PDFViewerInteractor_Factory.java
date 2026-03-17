package br.com.xpinc.pdfviewer.domain;

import br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepository;
import br.com.xpinc.pdfviewer.domain.PDFViewerContract;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class PDFViewerInteractor_Factory implements Factory<PDFViewerInteractor> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<DocumentFileRepository> IsEnabledMessage;
    private final Provider<PDFViewerContract.IRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private PDFViewerInteractor IsEnabledMessage() {
        int i = 2 % 2;
        PDFViewerInteractor pDFViewerInteractor = new PDFViewerInteractor(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtils + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pDFViewerInteractor;
    }
}
