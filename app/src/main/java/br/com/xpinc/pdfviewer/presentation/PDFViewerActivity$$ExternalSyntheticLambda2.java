package br.com.xpinc.pdfviewer.presentation;

import com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class PDFViewerActivity$$ExternalSyntheticLambda2 implements OnLoadCompleteListener {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ PDFViewerActivity IsEnabledMessage;

    @Override // com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener
    public final void IsEnabledMessage(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        PDFViewerActivity.ColorUtils(this.IsEnabledMessage);
        int i5 = IsEnabledMessageCompanion + 119;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }
}
