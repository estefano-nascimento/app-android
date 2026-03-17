package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "count", ColorUtilsCompanion = "Count.kt", FlutterError = "kotlinx.coroutines.flow.FlowKt__CountKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {17}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"i"})
final class FlowKt__CountKt$count$1<T> extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    int FlutterError;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return FlowKt.IsEnabledMessage((Flow) null, this);
    }

    FlowKt__CountKt$count$1(Continuation<? super FlowKt__CountKt$count$1> continuation) {
        super(continuation);
    }
}
