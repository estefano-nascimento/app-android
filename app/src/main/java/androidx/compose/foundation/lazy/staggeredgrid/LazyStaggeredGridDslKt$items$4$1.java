package androidx.compose.foundation.lazy.staggeredgrid;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "p0", "Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridItemSpan;", "ColorUtils", "(I)Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridItemSpan;"}, k = 3, mv = {1, 8, 0}, xi = 176)
public final class LazyStaggeredGridDslKt$items$4$1 extends Lambda implements Function1<Integer, StaggeredGridItemSpan> {
    final /* synthetic */ List<T> $ColorUtils;
    final /* synthetic */ Function1<T, StaggeredGridItemSpan> $IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final StaggeredGridItemSpan ColorUtils(int i) {
        return this.$IsEnabledMessageCompanion.invoke((T) this.$ColorUtils.get(i));
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ StaggeredGridItemSpan invoke(Integer num) {
        return ColorUtils(num.intValue());
    }
}
