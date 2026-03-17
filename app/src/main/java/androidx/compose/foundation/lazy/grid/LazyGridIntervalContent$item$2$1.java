package androidx.compose.foundation.lazy.grid;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridItemSpanScope;", "", "p0", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/lazy/grid/LazyGridItemSpanScope;I)J"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class LazyGridIntervalContent$item$2$1 extends Lambda implements Function2<LazyGridItemSpanScope, Integer, GridItemSpan> {
    final /* synthetic */ Function1<LazyGridItemSpanScope, GridItemSpan> $ColorUtilsCompanion;

    public final long IsEnabledMessageCompanion(LazyGridItemSpanScope lazyGridItemSpanScope, int i) {
        return this.$ColorUtilsCompanion.invoke(lazyGridItemSpanScope).ColorUtils;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ GridItemSpan invoke(LazyGridItemSpanScope lazyGridItemSpanScope, Integer num) {
        return GridItemSpan.FlutterError(IsEnabledMessageCompanion(lazyGridItemSpanScope, num.intValue()));
    }
}
