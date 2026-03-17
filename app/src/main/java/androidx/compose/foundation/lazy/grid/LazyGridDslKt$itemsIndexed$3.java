package androidx.compose.foundation.lazy.grid;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Landroidx/compose/foundation/lazy/grid/LazyGridItemSpanScope;", "", "p0", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "ColorUtils", "(Landroidx/compose/foundation/lazy/grid/LazyGridItemSpanScope;I)J"}, k = 3, mv = {1, 8, 0}, xi = 176)
public final class LazyGridDslKt$itemsIndexed$3 extends Lambda implements Function2<LazyGridItemSpanScope, Integer, GridItemSpan> {
    final /* synthetic */ Function3<LazyGridItemSpanScope, Integer, T, GridItemSpan> $ColorUtilsCompanion;
    final /* synthetic */ List<T> $FlutterError;

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ GridItemSpan invoke(LazyGridItemSpanScope lazyGridItemSpanScope, Integer num) {
        return GridItemSpan.FlutterError(ColorUtils(lazyGridItemSpanScope, num.intValue()));
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final long ColorUtils(LazyGridItemSpanScope lazyGridItemSpanScope, int i) {
        return this.$ColorUtilsCompanion.invoke(lazyGridItemSpanScope, Integer.valueOf(i), (T) this.$FlutterError.get(i)).ColorUtils;
    }
}
