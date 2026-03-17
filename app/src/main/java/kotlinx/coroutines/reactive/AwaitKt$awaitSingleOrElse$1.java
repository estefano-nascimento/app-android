package kotlinx.coroutines.reactive;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "awaitSingleOrElse", ColorUtilsCompanion = "Await.kt", FlutterError = "kotlinx.coroutines.reactive.AwaitKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {170}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"defaultValue"})
final class AwaitKt$awaitSingleOrElse$1<T> extends ContinuationImpl {
    /* synthetic */ Object ColorUtilsCompanion;
    int FlutterError;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return AwaitKt.ColorUtils(null, this);
    }

    AwaitKt$awaitSingleOrElse$1(Continuation<? super AwaitKt$awaitSingleOrElse$1> continuation) {
        super(continuation);
    }
}
