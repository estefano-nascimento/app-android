package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ9\u0010\u0013\u001a\u00020\u00102'\u0010\u0003\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00110\r¢\u0006\u0002\b\u0012H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u000b\u001a\u00020\u0010*\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\u0015R\u0014\u0010\u0013\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u000b\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0016R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0016"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridAnimateScrollScope;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "p0", "<init>", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;)V", "", "p1", "", "ColorUtilsCompanion", "(II)F", "IsEnabledMessage", "(I)I", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "FlutterError", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Landroidx/compose/foundation/gestures/ScrollScope;II)V", "()I", "ColorUtils", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridAnimateScrollScope implements LazyLayoutAnimateScrollScope {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final LazyStaggeredGridState ColorUtilsCompanion;

    public LazyStaggeredGridAnimateScrollScope(LazyStaggeredGridState lazyStaggeredGridState) {
        this.ColorUtilsCompanion = lazyStaggeredGridState;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final int FlutterError() {
        return this.ColorUtilsCompanion.WakelockPlusApi.ColorUtilsCompanion();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final int ColorUtilsCompanion() {
        return this.ColorUtilsCompanion.WakelockPlusApi.ColorUtils();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final int ColorUtils() {
        LazyStaggeredGridItemInfo lazyStaggeredGridItemInfo = (LazyStaggeredGridItemInfo) CollectionsKt.lastOrNull((List) this.ColorUtilsCompanion.FlutterError.getIsEnabledMessage().ColorUtilsCompanion());
        if (lazyStaggeredGridItemInfo != null) {
            return lazyStaggeredGridItemInfo.getWakelockPlusApiCompanion();
        }
        return 0;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final int IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion.FlutterError.getIsEnabledMessage().getWakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final int IsEnabledMessage(final int p0) {
        long _creation = this.ColorUtilsCompanion.FlutterError.getIsEnabledMessage().ColorUtilsCompanion().get(CollectionsKt.binarySearch$default(this.ColorUtilsCompanion.FlutterError.getIsEnabledMessage().ColorUtilsCompanion(), 0, 0, new Function1<LazyStaggeredGridItemInfo, Integer>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridAnimateScrollScope$getVisibleItemScrollOffset$searchedIndex$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(LazyStaggeredGridItemInfo lazyStaggeredGridItemInfo) {
                return Integer.valueOf(lazyStaggeredGridItemInfo.getWakelockPlusApiCompanion() - p0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }, 3, (Object) null)).get_CREATION();
        return this.ColorUtilsCompanion.ColorUtils ? IntOffset.ToggleMessageCompanion(_creation) : IntOffset.ColorUtilsCompanion(_creation);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final void IsEnabledMessage(ScrollScope scrollScope, int i, int i2) {
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(scrollScope, i, i2);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final float ColorUtilsCompanion(int p0, int p1) {
        int[] flutterError;
        int[] flutterError2;
        int iIsEnabledMessage = IsEnabledMessage();
        LazyStaggeredGridSlots lazyStaggeredGridSlots = this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int length = 0;
        int length2 = p0 / ((lazyStaggeredGridSlots == null || (flutterError2 = lazyStaggeredGridSlots.getFlutterError()) == null) ? 0 : flutterError2.length);
        int iColorUtilsCompanion = this.ColorUtilsCompanion.WakelockPlusApi.ColorUtilsCompanion();
        LazyStaggeredGridSlots lazyStaggeredGridSlots2 = this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (lazyStaggeredGridSlots2 != null && (flutterError = lazyStaggeredGridSlots2.getFlutterError()) != null) {
            length = flutterError.length;
        }
        int i = iColorUtilsCompanion / length;
        int iMin = Math.min(Math.abs(p1), iIsEnabledMessage);
        if (p1 < 0) {
            iMin *= -1;
        }
        return ((iIsEnabledMessage * (length2 - i)) + iMin) - this.ColorUtilsCompanion.WakelockPlusApi.ColorUtils();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final Object FlutterError(Function2<? super ScrollScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(MutatePriority.Default, function2, continuation);
        return objColorUtilsCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtilsCompanion : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final int IsEnabledMessage() {
        LazyStaggeredGridMeasureResult isEnabledMessage = this.ColorUtilsCompanion.FlutterError.getIsEnabledMessage();
        List<LazyStaggeredGridItemInfo> listColorUtilsCompanion = isEnabledMessage.ColorUtilsCompanion();
        int size = listColorUtilsCompanion.size();
        int iIsEnabledMessageCompanion = 0;
        for (int i = 0; i < size; i++) {
            LazyStaggeredGridItemInfo lazyStaggeredGridItemInfo = listColorUtilsCompanion.get(i);
            iIsEnabledMessageCompanion += this.ColorUtilsCompanion.ColorUtils ? IntSize.IsEnabledMessageCompanion(lazyStaggeredGridItemInfo.getICustomTabsCallback()) : IntSize.ColorUtilsCompanion(lazyStaggeredGridItemInfo.getICustomTabsCallback());
        }
        return (iIsEnabledMessageCompanion / listColorUtilsCompanion.size()) + isEnabledMessage.getWakelockPlusApiCompanion();
    }
}
