package androidx.compose.foundation.lazy;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.ScrollScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "scroll", ColorUtilsCompanion = "LazyListState.kt", FlutterError = "androidx.compose.foundation.lazy.LazyListState", IsEnabledMessage = {0, 0, 0}, IsEnabledMessageCompanion = {294, 295}, ToggleMessage = {"L$0", "L$1", "L$2"}, ToggleMessageCompanion = {"this", "scrollPriority", "block"})
final class LazyListState$scroll$1 extends ContinuationImpl {
    Object ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    int IsEnabledMessageCompanion;
    final /* synthetic */ LazyListState WakelockPlusApi;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.WakelockPlusApi.ColorUtilsCompanion((MutatePriority) null, (Function2<? super ScrollScope, ? super Continuation<? super Unit>, ? extends Object>) null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LazyListState$scroll$1(LazyListState lazyListState, Continuation<? super LazyListState$scroll$1> continuation) {
        super(continuation);
        this.WakelockPlusApi = lazyListState;
    }
}
