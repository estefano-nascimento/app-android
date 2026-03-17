package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "runFrameLoop", ColorUtilsCompanion = "Recomposer.kt", FlutterError = "androidx.compose.runtime.Recomposer", IsEnabledMessage = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, IsEnabledMessageCompanion = {871, 878}, ToggleMessage = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"}, ToggleMessageCompanion = {"this", "parentFrameClock", "frameSignal", "toRecompose", "toApply", "this", "parentFrameClock", "frameSignal", "toRecompose", "toApply"})
final class Recomposer$runFrameLoop$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    final /* synthetic */ Recomposer Messages_gKt;
    /* synthetic */ Object WakelockPlusApi;
    int WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.WakelockPlusApi = obj;
        this.WakelockPlusApiCompanion |= Integer.MIN_VALUE;
        return Recomposer.IsEnabledMessageCompanion(this.Messages_gKt, null, null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Recomposer$runFrameLoop$1(Recomposer recomposer, Continuation<? super Recomposer$runFrameLoop$1> continuation) {
        super(continuation);
        this.Messages_gKt = recomposer;
    }
}
