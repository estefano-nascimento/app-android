package com.airbnb.lottie.network;

import android.content.Context;
import androidx.core.util.Pair;
import com.airbnb.lottie.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes9.dex */
class NetworkCache {
    final String ColorUtils;
    final Context ColorUtilsCompanion;

    NetworkCache(Context context, String str) {
        this.ColorUtilsCompanion = context.getApplicationContext();
        this.ColorUtils = str;
    }

    final File IsEnabledMessage(InputStream inputStream, FileExtension fileExtension) throws IOException {
        File file = new File(this.ColorUtilsCompanion.getCacheDir(), FlutterError(this.ColorUtils, fileExtension, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i != -1) {
                        fileOutputStream.write(bArr, 0, i);
                    } else {
                        fileOutputStream.flush();
                        return file;
                    }
                }
            } finally {
                fileOutputStream.close();
            }
        } finally {
            inputStream.close();
        }
    }

    static String FlutterError(String str, FileExtension fileExtension, boolean z) {
        String string;
        StringBuilder sb = new StringBuilder("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        if (!z) {
            string = fileExtension.ColorUtils;
        } else {
            StringBuilder sb2 = new StringBuilder(".temp");
            sb2.append(fileExtension.ColorUtils);
            string = sb2.toString();
        }
        sb.append(string);
        return sb.toString();
    }

    final Pair<FileExtension, InputStream> IsEnabledMessage() {
        FileExtension fileExtension;
        try {
            String str = this.ColorUtils;
            File file = new File(this.ColorUtilsCompanion.getCacheDir(), FlutterError(str, FileExtension.JSON, false));
            if (!file.exists()) {
                file = new File(this.ColorUtilsCompanion.getCacheDir(), FlutterError(str, FileExtension.ZIP, false));
                if (!file.exists()) {
                    file = null;
                }
            }
            if (file == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            if (file.getAbsolutePath().endsWith(".zip")) {
                fileExtension = FileExtension.ZIP;
            } else {
                fileExtension = FileExtension.JSON;
            }
            StringBuilder sb = new StringBuilder("Cache hit for ");
            sb.append(this.ColorUtils);
            sb.append(" at ");
            sb.append(file.getAbsolutePath());
            Logger.ColorUtils(sb.toString());
            return new Pair<>(fileExtension, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }
}
