package com.github.barteksc.pdfviewer.source;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.shockwave.pdfium.PdfDocument;
import com.shockwave.pdfium.PdfiumCore;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public class FileSource implements DocumentSource {
    private File IsEnabledMessage;

    public FileSource(File file) {
        this.IsEnabledMessage = file;
    }

    @Override // com.github.barteksc.pdfviewer.source.DocumentSource
    public final PdfDocument ColorUtils(Context context, PdfiumCore pdfiumCore, String str) throws IOException {
        return pdfiumCore.newDocument(ParcelFileDescriptor.open(this.IsEnabledMessage, 268435456), str);
    }
}
