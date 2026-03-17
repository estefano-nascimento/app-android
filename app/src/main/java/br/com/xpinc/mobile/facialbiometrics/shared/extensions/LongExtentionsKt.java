package br.com.xpinc.mobile.facialbiometrics.shared.extensions;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "IsEnabledMessageCompanion", "(J)J"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LongExtentionsKt {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    public static final long IsEnabledMessageCompanion(long j) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessage = i2 % 128;
        return i2 % 2 == 0 ? j - 1000 : j / 1000;
    }
}
