package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.IntervalList;
import androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0018\u001a\u00020\u000b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u0014\u0010\u0013\u001a\u00020\u001c8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001e"}, d2 = {"Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "Landroidx/compose/foundation/pager/PagerState;", "p0", "Landroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent;", "Landroidx/compose/foundation/pager/PagerIntervalContent;", "p1", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "p2", "<init>", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent;Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;)V", "", "", "", "ColorUtilsCompanion", "(ILjava/lang/Object;Landroidx/compose/runtime/Composer;I)V", "", "equals", "(Ljava/lang/Object;)Z", "IsEnabledMessageCompanion", "(Ljava/lang/Object;)I", "(I)Ljava/lang/Object;", "hashCode", "()I", "FlutterError", "Landroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent;", "IsEnabledMessage", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "Landroidx/compose/foundation/pager/PagerScopeImpl;", "Landroidx/compose/foundation/pager/PagerScopeImpl;", "Landroidx/compose/foundation/pager/PagerState;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PagerLazyLayoutItemProvider implements LazyLayoutItemProvider {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final LazyLayoutKeyIndexMap IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final LazyLayoutIntervalContent<PagerIntervalContent> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PagerState ColorUtils;
    private final PagerScopeImpl IsEnabledMessageCompanion = PagerScopeImpl.INSTANCE;

    public PagerLazyLayoutItemProvider(PagerState pagerState, LazyLayoutIntervalContent<PagerIntervalContent> lazyLayoutIntervalContent, LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap) {
        this.ColorUtils = pagerState;
        this.ColorUtilsCompanion = lazyLayoutIntervalContent;
        this.IsEnabledMessage = lazyLayoutKeyIndexMap;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final void ColorUtilsCompanion(final int i, final Object obj, Composer composer, final int i2) {
        Composer composerFlutterError = composer.FlutterError(-1201380429);
        LazyLayoutPinnableItemKt.IsEnabledMessage(obj, i, this.ColorUtils.getICustomTabsService(), ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, 1142237095, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.pager.PagerLazyLayoutItemProvider$Item$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                ColorUtils(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void ColorUtils(Composer composer2, int i3) {
                if ((i3 & 11) != 2 || !composer2.ICustomTabsServiceDefault()) {
                    LazyLayoutIntervalContent lazyLayoutIntervalContent = this.ColorUtilsCompanion.ColorUtilsCompanion;
                    int i4 = i;
                    PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider = this.ColorUtilsCompanion;
                    IntervalList.Interval intervalIsEnabledMessageCompanion = lazyLayoutIntervalContent.ColorUtilsCompanion().IsEnabledMessageCompanion(i4);
                    ((PagerIntervalContent) intervalIsEnabledMessageCompanion.ColorUtils()).IsEnabledMessageCompanion().invoke(pagerLazyLayoutItemProvider.IsEnabledMessageCompanion, Integer.valueOf(i4 - intervalIsEnabledMessageCompanion.getColorUtils()), composer2, 0);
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
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.pager.PagerLazyLayoutItemProvider$Item$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    this.ColorUtils.ColorUtilsCompanion(i, obj, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i2 | 1));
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
        Object objColorUtils = this.IsEnabledMessage.ColorUtils(p0);
        return objColorUtils == null ? this.ColorUtilsCompanion.ColorUtils(p0) : objColorUtils;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final int IsEnabledMessageCompanion(Object p0) {
        return this.IsEnabledMessage.ColorUtilsCompanion(p0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 instanceof PagerLazyLayoutItemProvider) {
            return Intrinsics.areEqual(this.ColorUtilsCompanion, ((PagerLazyLayoutItemProvider) p0).ColorUtilsCompanion);
        }
        return false;
    }

    public final int hashCode() {
        return this.ColorUtilsCompanion.hashCode();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final int IsEnabledMessage() {
        return this.ColorUtilsCompanion.ColorUtilsCompanion().getIsEnabledMessage();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public final /* synthetic */ Object IsEnabledMessageCompanion(int i) {
        return LazyLayoutItemProvider.CC.IsEnabledMessage();
    }
}
