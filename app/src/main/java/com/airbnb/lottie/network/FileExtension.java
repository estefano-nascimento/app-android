package com.airbnb.lottie.network;

/* JADX INFO: loaded from: classes9.dex */
public enum FileExtension {
    JSON(".json"),
    ZIP(".zip");

    public final String ColorUtils;

    FileExtension(String str) {
        this.ColorUtils = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.ColorUtils;
    }
}
