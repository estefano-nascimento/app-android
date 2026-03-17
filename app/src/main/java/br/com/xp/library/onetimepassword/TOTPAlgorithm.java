package br.com.xp.library.onetimepassword;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/library/onetimepassword/TOTPAlgorithm;", "", "<init>", "()V"}, k = 1, mv = {2, 2, 0})
public final class TOTPAlgorithm {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public static final TOTPAlgorithm INSTANCE = new TOTPAlgorithm();

    static {
        int i = FlutterError + 81;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private TOTPAlgorithm() {
    }
}
