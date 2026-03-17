package com.github.barteksc.pdfviewer.source;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.github.barteksc.pdfviewer.util.FileUtils;
import com.shockwave.pdfium.PdfDocument;
import com.shockwave.pdfium.PdfiumCore;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public class AssetSource implements DocumentSource {
    private final String ColorUtilsCompanion;

    public AssetSource(String str) {
        this.ColorUtilsCompanion = str;
    }

    @Override // com.github.barteksc.pdfviewer.source.DocumentSource
    public final PdfDocument ColorUtils(Context context, PdfiumCore pdfiumCore, String str) throws IOException {
        return pdfiumCore.newDocument(ParcelFileDescriptor.open(FileUtils.ColorUtils(context, this.ColorUtilsCompanion), 268435456), str);
    }
}
