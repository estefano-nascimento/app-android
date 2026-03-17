package br.com.xpinc.pdfviewer.navigation;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes8.dex */
public final class PdfViewerIntentResolver_Factory implements Factory<PdfViewerIntentResolver> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static final PdfViewerIntentResolver_Factory FlutterError = new PdfViewerIntentResolver_Factory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerIntentResolver pdfViewerIntentResolverIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return pdfViewerIntentResolverIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 79;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static PdfViewerIntentResolver IsEnabledMessage() {
        int i = 2 % 2;
        PdfViewerIntentResolver pdfViewerIntentResolver = new PdfViewerIntentResolver();
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 28 / 0;
        }
        return pdfViewerIntentResolver;
    }
}
