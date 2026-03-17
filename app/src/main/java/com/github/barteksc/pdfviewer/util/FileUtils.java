package com.github.barteksc.pdfviewer.util;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes9.dex */
public class FileUtils {
    private FileUtils() {
    }

    public static File ColorUtils(Context context, String str) throws Throwable {
        Throwable th;
        FileOutputStream fileOutputStream;
        File cacheDir = context.getCacheDir();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("-pdfview.pdf");
        File file = new File(cacheDir, sb.toString());
        if (str.contains("/")) {
            file.getParentFile().mkdirs();
        }
        InputStream inputStreamOpen = context.getAssets().open(str);
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStreamOpen.read(bArr);
                if (i == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i);
            }
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } finally {
                    fileOutputStream.close();
                }
            }
            return file;
        } catch (Throwable th3) {
            th = th3;
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } finally {
                    if (fileOutputStream != null) {
                    }
                }
            }
            throw th;
        }
    }
}
