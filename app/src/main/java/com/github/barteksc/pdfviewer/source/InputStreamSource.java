package com.github.barteksc.pdfviewer.source;

import android.content.Context;
import com.github.barteksc.pdfviewer.util.Util;
import com.shockwave.pdfium.PdfDocument;
import com.shockwave.pdfium.PdfiumCore;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class InputStreamSource implements DocumentSource {
    private InputStream ColorUtils;

    public InputStreamSource(InputStream inputStream) {
        this.ColorUtils = inputStream;
    }

    @Override // com.github.barteksc.pdfviewer.source.DocumentSource
    public final PdfDocument ColorUtils(Context context, PdfiumCore pdfiumCore, String str) throws IOException {
        return pdfiumCore.newDocument(Util.ColorUtilsCompanion(this.ColorUtils), str);
    }
}
