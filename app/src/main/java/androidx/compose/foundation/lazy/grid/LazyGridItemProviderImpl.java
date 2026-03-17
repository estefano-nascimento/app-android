package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.IntervalList;
import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0014J\u0017\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\n8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u0012\u0010\u001bR\u0014\u0010\r\u001a\u00020\u001d8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001eR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001f"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridItemProviderImpl;", "Landroidx/compose/foundation/lazy/grid/LazyGridItemProvider;", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "p0", "Landroidx/compose/foundation/lazy/grid/LazyGridIntervalContent;", "p1", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "p2", "<init>", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/lazy/grid/LazyGridIntervalContent;Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;)V", "", "", "", "ColorUtilsCompanion", "(ILjava/lang/Object;Landroidx/compose/runtime/Composer;I)V", "", "equals", "(Ljava/lang/Object;)Z", "IsEnabledMessageCompanion", "(I)Ljava/lang/Object;", "(Ljava/lang/Object;)I", "hashCode", "()I", "ColorUtils", "Landroidx/compose/foundation/lazy/grid/LazyGridIntervalContent;", "IsEnabledMessage", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "FlutterError", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "()Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "Landroidx/compose/foundation/lazy/grid/LazyGridState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class LazyGridItemProviderImpl implements LazyGridItemProvider {
    private final LazyGridIntervalContent ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final LazyLayoutKeyIndexMap FlutterError;
    private final LazyGridState IsEnabledMessageCompanion;

    public LazyGridItemProviderImpl(LazyGridState lazyGridState, LazyGridIntervalContent lazyGridIntervalContent, LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap) {
        this.IsEnabledMessageCompanion = lazyGridState;
        this.ColorUtils = lazyGridIntervalContent;
        this.FlutterError = lazyLayoutKeyIndexMap;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final Object ColorUtilsCompanion(int p0) {
        Object objColorUtils = getFlutterError().ColorUtils(p0);
        return objColorUtils == null ? this.ColorUtils.ColorUtils(p0) : objColorUtils;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final Object IsEnabledMessageCompanion(int p0) {
        return this.ColorUtils.ColorUtilsCompanion(p0);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final void ColorUtilsCompanion(final int i, final Object obj, Composer composer, final int i2) {
        Composer composerFlutterError = composer.FlutterError(1493551140);
        LazyLayoutPinnableItemKt.IsEnabledMessage(obj, i, this.IsEnabledMessageCompanion.get_BOUNDARY(), ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, 726189336, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl$Item$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                IsEnabledMessageCompanion(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(Composer composer2, int i3) {
                if ((i3 & 11) != 2 || !composer2.ICustomTabsServiceDefault()) {
                    LazyGridIntervalContent lazyGridIntervalContent = this.ColorUtilsCompanion.ColorUtils;
                    int i4 = i;
                    IntervalList.Interval<LazyGridInterval> intervalIsEnabledMessageCompanion = lazyGridIntervalContent.ColorUtilsCompanion().IsEnabledMessageCompanion(i4);
                    intervalIsEnabledMessageCompanion.ColorUtils().ColorUtils().invoke(LazyGridItemScopeImpl.INSTANCE, Integer.valueOf(i4 - intervalIsEnabledMessageCompanion.getColorUtils()), composer2, 6);
                    return;
                }
                composer2.ICustomTabsCallbackStub();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }
        }), composerFlutterError, ((i2 << 3) & 112) | 3592);
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl$Item$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    this.IsEnabledMessageCompanion.ColorUtilsCompanion(i, obj, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i2 | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemProvider
    public final LazyGridSpanLayoutProvider FlutterError() {
        return this.ColorUtils.getColorUtils();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final int IsEnabledMessageCompanion(Object p0) {
        return getFlutterError().ColorUtilsCompanion(p0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 instanceof LazyGridItemProviderImpl) {
            return Intrinsics.areEqual(this.ColorUtils, ((LazyGridItemProviderImpl) p0).ColorUtils);
        }
        return false;
    }

    public final int hashCode() {
        return this.ColorUtils.hashCode();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final int IsEnabledMessage() {
        return this.ColorUtils.ColorUtilsCompanion().getIsEnabledMessage();
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemProvider
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final LazyLayoutKeyIndexMap getFlutterError() {
        return this.FlutterError;
    }
}
