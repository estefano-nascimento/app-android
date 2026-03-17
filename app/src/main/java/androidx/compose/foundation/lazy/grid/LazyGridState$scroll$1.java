package androidx.compose.foundation.lazy.grid;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "scroll", ColorUtilsCompanion = "LazyGridState.kt", FlutterError = "androidx.compose.foundation.lazy.grid.LazyGridState", IsEnabledMessage = {0, 0, 0}, IsEnabledMessageCompanion = {289, 290}, ToggleMessage = {"L$0", "L$1", "L$2"}, ToggleMessageCompanion = {"this", "scrollPriority", "block"})
final class LazyGridState$scroll$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    int IsEnabledMessageCompanion;
    final /* synthetic */ LazyGridState WakelockPlusApi;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.WakelockPlusApi.ColorUtilsCompanion(null, null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LazyGridState$scroll$1(LazyGridState lazyGridState, Continuation<? super LazyGridState$scroll$1> continuation) {
        super(continuation);
        this.WakelockPlusApi = lazyGridState;
    }
}
