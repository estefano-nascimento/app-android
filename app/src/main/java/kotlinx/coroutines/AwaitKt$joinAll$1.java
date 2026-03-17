package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "joinAll", ColorUtilsCompanion = "Await.kt", FlutterError = "kotlinx.coroutines.AwaitKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {54}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$forEach$iv"})
final class AwaitKt$joinAll$1 extends ContinuationImpl {
    int ColorUtils;
    int ColorUtilsCompanion;
    int FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return AwaitKt.FlutterError((Job[]) null, this);
    }

    AwaitKt$joinAll$1(Continuation<? super AwaitKt$joinAll$1> continuation) {
        super(continuation);
    }
}
