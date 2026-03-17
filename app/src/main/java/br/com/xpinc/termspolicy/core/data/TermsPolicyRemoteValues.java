package br.com.xpinc.termspolicy.core.data;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/TermsPolicyRemoteValues;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermsPolicyRemoteValues {
    private static int ColorUtils = 1;
    public static final TermsPolicyRemoteValues INSTANCE = new TermsPolicyRemoteValues();
    private static int IsEnabledMessageCompanion;

    private TermsPolicyRemoteValues() {
    }

    static {
        int i = IsEnabledMessageCompanion + 51;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
