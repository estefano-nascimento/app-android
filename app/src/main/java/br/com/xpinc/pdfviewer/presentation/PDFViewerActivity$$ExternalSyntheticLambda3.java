package br.com.xpinc.pdfviewer.presentation;

import com.github.barteksc.pdfviewer.listener.OnErrorListener;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class PDFViewerActivity$$ExternalSyntheticLambda3 implements OnErrorListener {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public final /* synthetic */ PDFViewerActivity IsEnabledMessageCompanion;

    @Override // com.github.barteksc.pdfviewer.listener.OnErrorListener
    public final void ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            PDFViewerActivity.ColorUtilsCompanion(this.IsEnabledMessageCompanion, th);
            throw null;
        }
        PDFViewerActivity.ColorUtilsCompanion(this.IsEnabledMessageCompanion, th);
        int i3 = ColorUtilsCompanion + 83;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}
