package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b \u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u00028\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;", "", "Landroidx/compose/ui/unit/Constraints;", "p0", "", "p1", "Landroidx/compose/foundation/lazy/LazyListItemProvider;", "p2", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "p3", "<init>", "(JZLandroidx/compose/foundation/lazy/LazyListItemProvider;Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "", "Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "FlutterError", "(ILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;)Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "(I)Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "J", "IsEnabledMessageCompanion", "()J", "ColorUtils", "ArtificialStackFrames", "Landroidx/compose/foundation/lazy/LazyListItemProvider;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class LazyListMeasuredItemProvider {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    final LazyListItemProvider IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final LazyLayoutMeasureScope ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long ColorUtils;

    public abstract LazyListMeasuredItem FlutterError(int p0, Object p1, Object p2, List<? extends Placeable> p3);

    private LazyListMeasuredItemProvider(long j, boolean z, LazyListItemProvider lazyListItemProvider, LazyLayoutMeasureScope lazyLayoutMeasureScope) {
        this.IsEnabledMessageCompanion = lazyListItemProvider;
        this.ColorUtilsCompanion = lazyLayoutMeasureScope;
        this.ColorUtils = ConstraintsKt.IsEnabledMessage(z ? Constraints.WakelockPlusApiCompanion(j) : Integer.MAX_VALUE, z ? Integer.MAX_VALUE : Constraints.Messages_gKt(j), 5);
    }

    public final LazyListMeasuredItem FlutterError(int p0) {
        return FlutterError(p0, this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0), this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0), this.ColorUtilsCompanion.ColorUtils(p0, this.ColorUtils));
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final long getColorUtils() {
        return this.ColorUtils;
    }

    public /* synthetic */ LazyListMeasuredItemProvider(long j, boolean z, LazyListItemProvider lazyListItemProvider, LazyLayoutMeasureScope lazyLayoutMeasureScope, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, z, lazyListItemProvider, lazyLayoutMeasureScope);
    }
}
