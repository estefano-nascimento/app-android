package org.bouncycastle.pqc.crypto.qtesla;

/* JADX INFO: loaded from: classes11.dex */
public class QTESLASecurityCategory {
    public static final int PROVABLY_SECURE_I = 5;
    public static final int PROVABLY_SECURE_III = 6;

    static void validate(int i) {
        if (i == 5 || i == 6) {
            return;
        }
        StringBuilder sb = new StringBuilder("unknown security category: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    static int getSignatureSize(int i) {
        if (i == 5) {
            return 2592;
        }
        if (i == 6) {
            return 5664;
        }
        StringBuilder sb = new StringBuilder("unknown security category: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    static int getPublicSize(int i) {
        if (i == 5) {
            return 14880;
        }
        if (i == 6) {
            return 38432;
        }
        StringBuilder sb = new StringBuilder("unknown security category: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    static int getPrivateSize(int i) {
        if (i == 5) {
            return 5224;
        }
        if (i == 6) {
            return 12392;
        }
        StringBuilder sb = new StringBuilder("unknown security category: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    public static String getName(int i) {
        if (i == 5) {
            return "qTESLA-p-I";
        }
        if (i == 6) {
            return "qTESLA-p-III";
        }
        StringBuilder sb = new StringBuilder("unknown security category: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    private QTESLASecurityCategory() {
    }
}
