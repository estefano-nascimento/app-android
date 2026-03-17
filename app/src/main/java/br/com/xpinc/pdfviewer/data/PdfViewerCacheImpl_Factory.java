package br.com.xpinc.pdfviewer.data;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class PdfViewerCacheImpl_Factory implements Factory<PdfViewerCacheImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ICache> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerCacheImpl pdfViewerCacheImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pdfViewerCacheImplColorUtilsCompanion;
    }

    private PdfViewerCacheImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        PdfViewerCacheImpl pdfViewerCacheImpl = new PdfViewerCacheImpl(this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pdfViewerCacheImpl;
    }
}
