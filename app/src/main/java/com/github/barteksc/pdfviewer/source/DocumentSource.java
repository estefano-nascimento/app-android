package com.github.barteksc.pdfviewer.source;

import android.content.Context;
import com.shockwave.pdfium.PdfDocument;
import com.shockwave.pdfium.PdfiumCore;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public interface DocumentSource {
    PdfDocument ColorUtils(Context context, PdfiumCore pdfiumCore, String str) throws IOException;
}
