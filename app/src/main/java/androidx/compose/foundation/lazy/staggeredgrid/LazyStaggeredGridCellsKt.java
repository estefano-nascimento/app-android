package androidx.compose.foundation.lazy.staggeredgrid;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridCellsKt {
    public static final /* synthetic */ int[] FlutterError(int i, int i2, int i3) {
        int i4 = i - (i3 * (i2 - 1));
        int i5 = i4 / i2;
        int[] iArr = new int[i2];
        int i6 = 0;
        while (i6 < i2) {
            iArr[i6] = (i6 < i4 % i2 ? 1 : 0) + i5;
            i6++;
        }
        return iArr;
    }
}
