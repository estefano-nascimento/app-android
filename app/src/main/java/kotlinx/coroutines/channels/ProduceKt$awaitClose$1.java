package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "awaitClose", ColorUtilsCompanion = "Produce.kt", FlutterError = "kotlinx.coroutines.channels.ProduceKt", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {153}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"$this$awaitClose", "block"})
final class ProduceKt$awaitClose$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtilsCompanion;
    int FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return ProduceKt.IsEnabledMessage(null, null, this);
    }

    ProduceKt$awaitClose$1(Continuation<? super ProduceKt$awaitClose$1> continuation) {
        super(continuation);
    }
}
