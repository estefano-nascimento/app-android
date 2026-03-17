package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "joinAll", ColorUtilsCompanion = "Await.kt", FlutterError = "kotlinx.coroutines.AwaitKt", IsEnabledMessage = {}, IsEnabledMessageCompanion = {66}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class AwaitKt$joinAll$3 extends ContinuationImpl {
    /* synthetic */ Object ColorUtilsCompanion;
    Object FlutterError;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return AwaitKt.ColorUtils(null, this);
    }

    AwaitKt$joinAll$3(Continuation<? super AwaitKt$joinAll$3> continuation) {
        super(continuation);
    }
}
