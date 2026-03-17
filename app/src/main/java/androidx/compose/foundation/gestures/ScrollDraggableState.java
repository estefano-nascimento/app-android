package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJA\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u000b2'\u0010\u0010\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f¢\u0006\u0002\b\u000fH\u0096@¢\u0006\u0004\b\t\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\nR\u0016\u0010\t\u001a\u00020\u00138\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0012\u001a\u00020\u00038\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollDraggableState;", "Landroidx/compose/foundation/gestures/DraggableState;", "Landroidx/compose/foundation/gestures/DragScope;", "Landroidx/compose/foundation/gestures/ScrollingLogic;", "p0", "<init>", "(Landroidx/compose/foundation/gestures/ScrollingLogic;)V", "", "", "ColorUtilsCompanion", "(F)V", "Landroidx/compose/foundation/MutatePriority;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "p1", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ColorUtils", "Landroidx/compose/foundation/gestures/ScrollScope;", "IsEnabledMessage", "Landroidx/compose/foundation/gestures/ScrollScope;", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/gestures/ScrollingLogic;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ScrollDraggableState implements DraggableState, DragScope {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    ScrollScope ColorUtilsCompanion = ScrollableKt.WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public ScrollingLogic ColorUtils;

    public ScrollDraggableState(ScrollingLogic scrollingLogic) {
        this.ColorUtils = scrollingLogic;
    }

    @Override // androidx.compose.foundation.gestures.DragScope
    public final void ColorUtils(float p0) {
        ScrollingLogic scrollingLogic = this.ColorUtils;
        ScrollScope scrollScope = this.ColorUtilsCompanion;
        long jIsEnabledMessageCompanion = scrollingLogic.IsEnabledMessageCompanion(p0);
        NestedScrollSource.Companion companion = NestedScrollSource.INSTANCE;
        scrollingLogic.ColorUtilsCompanion(scrollScope, jIsEnabledMessageCompanion, NestedScrollSource.Companion.ColorUtilsCompanion());
    }

    @Override // androidx.compose.foundation.gestures.DraggableState
    public final void ColorUtilsCompanion(float p0) {
        ScrollingLogic scrollingLogic = this.ColorUtils;
        scrollingLogic.IsEnabledMessageCompanion(scrollingLogic.IsEnabledMessageCompanion(p0));
    }

    @Override // androidx.compose.foundation.gestures.DraggableState
    public final Object ColorUtilsCompanion(MutatePriority mutatePriority, Function2<? super DragScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objColorUtilsCompanion = this.ColorUtils.WakelockPlusApi.ColorUtilsCompanion(mutatePriority, new ScrollDraggableState$drag$2(this, function2, null), continuation);
        return objColorUtilsCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtilsCompanion : Unit.INSTANCE;
    }
}
