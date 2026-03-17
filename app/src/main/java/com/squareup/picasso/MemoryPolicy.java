package com.squareup.picasso;

/* JADX INFO: loaded from: classes5.dex */
public enum MemoryPolicy {
    NO_CACHE(1),
    NO_STORE(2);

    final int ColorUtilsCompanion;

    static boolean ColorUtils(int i) {
        return (i & NO_CACHE.ColorUtilsCompanion) == 0;
    }

    static boolean ColorUtilsCompanion(int i) {
        return (i & NO_STORE.ColorUtilsCompanion) == 0;
    }

    MemoryPolicy(int i) {
        this.ColorUtilsCompanion = i;
    }
}
