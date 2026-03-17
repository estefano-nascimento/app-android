package androidx.compose.foundation.pager;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.ScrollScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "scroll$suspendImpl", ColorUtilsCompanion = "PagerState.kt", FlutterError = "androidx.compose.foundation.pager.PagerState", IsEnabledMessage = {0, 0, 0, 1}, IsEnabledMessageCompanion = {570, 575}, ToggleMessage = {"L$0", "L$1", "L$2", "L$0"}, ToggleMessageCompanion = {"$this", "scrollPriority", "block", "$this"})
final class PagerState$scroll$1 extends ContinuationImpl {
    Object ColorUtils;
    int ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;
    final /* synthetic */ PagerState Messages_gKt;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return PagerState.IsEnabledMessageCompanion(this.Messages_gKt, (MutatePriority) null, (Function2<? super ScrollScope, ? super Continuation<? super Unit>, ? extends Object>) null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PagerState$scroll$1(PagerState pagerState, Continuation<? super PagerState$scroll$1> continuation) {
        super(continuation);
        this.Messages_gKt = pagerState;
    }
}
