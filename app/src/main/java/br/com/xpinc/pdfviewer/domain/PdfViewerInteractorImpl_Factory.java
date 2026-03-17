package br.com.xpinc.pdfviewer.domain;

import br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepository;
import br.com.xpinc.pdfviewer.data.PdfViewerV2Repository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class PdfViewerInteractorImpl_Factory implements Factory<PdfViewerInteractorImpl> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<PdfViewerV2Repository> FlutterError;
    private final Provider<DocumentFileRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerInteractorImpl pdfViewerInteractorImplIsEnabledMessage = IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 14 / 0;
        }
        return pdfViewerInteractorImplIsEnabledMessage;
    }

    private PdfViewerInteractorImpl IsEnabledMessage() {
        int i = 2 % 2;
        PdfViewerInteractorImpl pdfViewerInteractorImpl = new PdfViewerInteractorImpl(this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return pdfViewerInteractorImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
