package br.com.xp.shared.legacy.config;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/shared/legacy/config/GenericError;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GenericError {
    private static int ColorUtils = 0;
    public static final GenericError INSTANCE = new GenericError();
    private static int IsEnabledMessageCompanion = 1;

    private GenericError() {
    }

    static {
        int i = ColorUtils + 91;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
