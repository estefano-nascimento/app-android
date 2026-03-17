package com.github.barteksc.pdfviewer.source;

import android.content.Context;
import android.net.Uri;
import com.shockwave.pdfium.PdfDocument;
import com.shockwave.pdfium.PdfiumCore;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public class UriSource implements DocumentSource {
    private Uri IsEnabledMessage;

    public UriSource(Uri uri) {
        this.IsEnabledMessage = uri;
    }

    @Override // com.github.barteksc.pdfviewer.source.DocumentSource
    public final PdfDocument ColorUtils(Context context, PdfiumCore pdfiumCore, String str) throws IOException {
        return pdfiumCore.newDocument(context.getContentResolver().openFileDescriptor(this.IsEnabledMessage, "r"), str);
    }
}
