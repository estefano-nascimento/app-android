package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.IntervalList;
import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0016J\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u00198WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR\u0014\u0010\u000f\u001a\u00020\f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001f\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u0014\u001a\u00020\b8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b\u000f\u0010\"R\u0014\u0010$\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010#"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListItemProviderImpl;", "Landroidx/compose/foundation/lazy/LazyListItemProvider;", "Landroidx/compose/foundation/lazy/LazyListState;", "p0", "Landroidx/compose/foundation/lazy/LazyListIntervalContent;", "p1", "Landroidx/compose/foundation/lazy/LazyItemScopeImpl;", "p2", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "p3", "<init>", "(Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/lazy/LazyListIntervalContent;Landroidx/compose/foundation/lazy/LazyItemScopeImpl;Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;)V", "", "", "", "ColorUtilsCompanion", "(ILjava/lang/Object;Landroidx/compose/runtime/Composer;I)V", "", "equals", "(Ljava/lang/Object;)Z", "IsEnabledMessageCompanion", "(I)Ljava/lang/Object;", "(Ljava/lang/Object;)I", "hashCode", "()I", "", "()Ljava/util/List;", "IsEnabledMessage", "Landroidx/compose/foundation/lazy/LazyListIntervalContent;", "FlutterError", "Landroidx/compose/foundation/lazy/LazyItemScopeImpl;", "ColorUtils", "()Landroidx/compose/foundation/lazy/LazyItemScopeImpl;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "Landroidx/compose/foundation/lazy/LazyListState;", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class LazyListItemProviderImpl implements LazyListItemProvider {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final LazyLayoutKeyIndexMap IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final LazyListState ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final LazyItemScopeImpl ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final LazyListIntervalContent FlutterError;

    public LazyListItemProviderImpl(LazyListState lazyListState, LazyListIntervalContent lazyListIntervalContent, LazyItemScopeImpl lazyItemScopeImpl, LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap) {
        this.ToggleMessageCompanion = lazyListState;
        this.FlutterError = lazyListIntervalContent;
        this.ColorUtils = lazyItemScopeImpl;
        this.IsEnabledMessageCompanion = lazyLayoutKeyIndexMap;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final void ColorUtilsCompanion(final int i, final Object obj, Composer composer, final int i2) {
        Composer composerFlutterError = composer.FlutterError(-462424778);
        LazyLayoutPinnableItemKt.IsEnabledMessage(obj, i, this.ToggleMessageCompanion.getICustomTabsCallbackStub(), ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -824725566, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderImpl$Item$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                ColorUtilsCompanion(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(Composer composer2, int i3) {
                if ((i3 & 11) != 2 || !composer2.ICustomTabsServiceDefault()) {
                    LazyListIntervalContent lazyListIntervalContent = this.ColorUtilsCompanion.FlutterError;
                    int i4 = i;
                    LazyListItemProviderImpl lazyListItemProviderImpl = this.ColorUtilsCompanion;
                    IntervalList.Interval<LazyListInterval> intervalIsEnabledMessageCompanion = lazyListIntervalContent.ColorUtilsCompanion().IsEnabledMessageCompanion(i4);
                    intervalIsEnabledMessageCompanion.ColorUtils().IsEnabledMessageCompanion().invoke(lazyListItemProviderImpl.getColorUtils(), Integer.valueOf(i4 - intervalIsEnabledMessageCompanion.getColorUtils()), composer2, 0);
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
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderImpl$Item$2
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

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final Object ColorUtilsCompanion(int p0) {
        Object objColorUtils = getIsEnabledMessageCompanion().ColorUtils(p0);
        return objColorUtils == null ? this.FlutterError.ColorUtils(p0) : objColorUtils;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final Object IsEnabledMessageCompanion(int p0) {
        return this.FlutterError.ColorUtilsCompanion(p0);
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemProvider
    public final List<Integer> IsEnabledMessageCompanion() {
        List<Integer> list = this.FlutterError.IsEnabledMessageCompanion;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final int IsEnabledMessageCompanion(Object p0) {
        return getIsEnabledMessageCompanion().ColorUtilsCompanion(p0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 instanceof LazyListItemProviderImpl) {
            return Intrinsics.areEqual(this.FlutterError, ((LazyListItemProviderImpl) p0).FlutterError);
        }
        return false;
    }

    public final int hashCode() {
        return this.FlutterError.hashCode();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final int IsEnabledMessage() {
        return this.FlutterError.ColorUtilsCompanion().getIsEnabledMessage();
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemProvider
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final LazyLayoutKeyIndexMap getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemProvider
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final LazyItemScopeImpl getColorUtils() {
        return this.ColorUtils;
    }
}
