package br.com.xpinc.pdfviewer.data;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class PDFViewerMockRepository_Factory implements Factory<PDFViewerMockRepository> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<Context> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PDFViewerMockRepository pDFViewerMockRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = FlutterError + 63;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 10 / 0;
        }
        return pDFViewerMockRepositoryIsEnabledMessageCompanion;
    }

    private PDFViewerMockRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PDFViewerMockRepository pDFViewerMockRepository = new PDFViewerMockRepository(this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 71 / 0;
        }
        return pDFViewerMockRepository;
    }
}
