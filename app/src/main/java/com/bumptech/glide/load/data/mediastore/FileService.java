package com.bumptech.glide.load.data.mediastore;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
class FileService {
    FileService() {
    }

    public static boolean ColorUtils(File file) {
        return file.exists();
    }

    public static long ColorUtilsCompanion(File file) {
        return file.length();
    }

    public static File IsEnabledMessage(String str) {
        return new File(str);
    }
}
