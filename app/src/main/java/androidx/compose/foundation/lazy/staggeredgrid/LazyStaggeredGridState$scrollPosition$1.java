package androidx.compose.foundation.lazy.staggeredgrid;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class LazyStaggeredGridState$scrollPosition$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, int[]> {
    public final int[] FlutterError(int i, int i2) {
        return LazyStaggeredGridState.ColorUtilsCompanion((LazyStaggeredGridState) this.receiver, i, i2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ int[] invoke(Integer num, Integer num2) {
        return FlutterError(num.intValue(), num2.intValue());
    }

    LazyStaggeredGridState$scrollPosition$1(Object obj) {
        super(2, obj, LazyStaggeredGridState.class, "fillNearestIndices", "fillNearestIndices(II)[I", 0);
    }
}
