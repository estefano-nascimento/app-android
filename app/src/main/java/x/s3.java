package x;

import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class s3 {
    public static final char IsEnabledMessageCompanion(int i) {
        if (i == 1) {
            return Matrix.MATRIX_TYPE_RANDOM_REGULAR;
        }
        if (i == 2) {
            return 'A';
        }
        throw null;
    }
}
