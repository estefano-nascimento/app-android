package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "invokeSafely$FlowKt__EmittersKt", ColorUtilsCompanion = "Emitters.kt", FlutterError = "kotlinx.coroutines.flow.FlowKt__EmittersKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {216}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"cause"})
final class FlowKt__EmittersKt$invokeSafely$1<T> extends ContinuationImpl {
    Object ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return FlowKt__EmittersKt.IsEnabledMessage(null, null, null, this);
    }

    FlowKt__EmittersKt$invokeSafely$1(Continuation<? super FlowKt__EmittersKt$invokeSafely$1> continuation) {
        super(continuation);
    }
}
