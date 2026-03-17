package androidx.compose.foundation.lazy.staggeredgrid;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "IsEnabledMessageCompanion", "(I)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class LazyStaggeredGridScope$items$1 extends Lambda implements Function1 {
    public static final LazyStaggeredGridScope$items$1 ColorUtilsCompanion = new LazyStaggeredGridScope$items$1();

    public final Void IsEnabledMessageCompanion(int i) {
        return null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return IsEnabledMessageCompanion(((Number) obj).intValue());
    }

    LazyStaggeredGridScope$items$1() {
        super(1);
    }
}
