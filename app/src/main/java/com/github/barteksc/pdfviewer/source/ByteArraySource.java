package com.github.barteksc.pdfviewer.source;

import android.content.Context;
import com.shockwave.pdfium.PdfDocument;
import com.shockwave.pdfium.PdfiumCore;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public class ByteArraySource implements DocumentSource {
    private byte[] IsEnabledMessageCompanion;

    public ByteArraySource(byte[] bArr) {
        this.IsEnabledMessageCompanion = bArr;
    }

    @Override // com.github.barteksc.pdfviewer.source.DocumentSource
    public final PdfDocument ColorUtils(Context context, PdfiumCore pdfiumCore, String str) throws IOException {
        return pdfiumCore.newDocument(this.IsEnabledMessageCompanion, str);
    }
}
