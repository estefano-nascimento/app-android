package com.bumptech.glide.disklrucache;

import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
final class Util {
    static final Charset FlutterError = Charset.forName(C.ASCII_NAME);
    static final Charset ColorUtilsCompanion = Charset.forName("UTF-8");

    private Util() {
    }

    static void IsEnabledMessageCompanion(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            StringBuilder sb = new StringBuilder("not a readable directory: ");
            sb.append(file);
            throw new IOException(sb.toString());
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                IsEnabledMessageCompanion(file2);
            }
            if (!file2.delete()) {
                StringBuilder sb2 = new StringBuilder("failed to delete file: ");
                sb2.append(file2);
                throw new IOException(sb2.toString());
            }
        }
    }

    static void IsEnabledMessage(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }
}
