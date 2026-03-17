package io.reactivex.internal.util;

/* JADX INFO: loaded from: classes5.dex */
public final class Pow2 {
    private Pow2() {
        throw new IllegalStateException("No instances!");
    }

    public static int IsEnabledMessageCompanion(int i) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i - 1));
    }
}
