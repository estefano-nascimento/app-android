package io.endigo.plugins.pdfviewflutter;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.github.barteksc.pdfviewer.PDFView;
import com.github.barteksc.pdfviewer.link.LinkHandler;
import com.github.barteksc.pdfviewer.model.LinkTapEvent;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes10.dex */
public class PDFLinkHandler implements LinkHandler {
    boolean ColorUtils;
    MethodChannel ColorUtilsCompanion;
    PDFView IsEnabledMessage;
    Context IsEnabledMessageCompanion;

    public PDFLinkHandler(Context context, PDFView pDFView, MethodChannel methodChannel, boolean z) {
        this.IsEnabledMessageCompanion = context;
        this.IsEnabledMessage = pDFView;
        this.ColorUtilsCompanion = methodChannel;
        this.ColorUtils = z;
    }

    @Override // com.github.barteksc.pdfviewer.link.LinkHandler
    public final void ColorUtils(LinkTapEvent linkTapEvent) {
        String uri = linkTapEvent.getLink().getUri();
        Integer destPageIdx = linkTapEvent.getLink().getDestPageIdx();
        if (uri == null || uri.isEmpty()) {
            if (destPageIdx != null) {
                this.IsEnabledMessage.jumpTo(destPageIdx.intValue());
                return;
            }
            return;
        }
        if (!this.ColorUtils) {
            Uri uri2 = Uri.parse(uri);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri2);
            intent.addFlags(268435456);
            intent.addFlags(32768);
            if (intent.resolveActivity(this.IsEnabledMessageCompanion.getPackageManager()) != null) {
                this.IsEnabledMessageCompanion.startActivity(intent, null);
            }
        }
        this.ColorUtilsCompanion.invokeMethod("onLinkHandler", uri);
    }
}
