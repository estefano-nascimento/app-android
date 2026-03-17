package com.squareup.picasso;

/* JADX INFO: loaded from: classes5.dex */
public enum NetworkPolicy {
    NO_CACHE(1),
    NO_STORE(2),
    OFFLINE(4);

    final int ColorUtils;

    public static boolean IsEnabledMessage(int i) {
        return (i & NO_CACHE.ColorUtils) == 0;
    }

    public static boolean ColorUtils(int i) {
        return (i & NO_STORE.ColorUtils) == 0;
    }

    public static boolean IsEnabledMessageCompanion(int i) {
        return (i & OFFLINE.ColorUtils) != 0;
    }

    NetworkPolicy(int i) {
        this.ColorUtils = i;
    }
}
