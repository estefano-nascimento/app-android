package com.github.barteksc.pdfviewer.link;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.github.barteksc.pdfviewer.PDFView;
import com.github.barteksc.pdfviewer.model.LinkTapEvent;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultLinkHandler implements LinkHandler {
    private PDFView ColorUtilsCompanion;

    public DefaultLinkHandler(PDFView pDFView) {
        this.ColorUtilsCompanion = pDFView;
    }

    @Override // com.github.barteksc.pdfviewer.link.LinkHandler
    public final void ColorUtils(LinkTapEvent linkTapEvent) {
        String uri = linkTapEvent.getLink().getUri();
        Integer destPageIdx = linkTapEvent.getLink().getDestPageIdx();
        if (uri == null || uri.isEmpty()) {
            if (destPageIdx != null) {
                this.ColorUtilsCompanion.jumpTo(destPageIdx.intValue());
                return;
            }
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(uri));
        Context context = this.ColorUtilsCompanion.getContext();
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
        }
    }
}
