package kotlinx.coroutines.rx2;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "awaitOrDefault", ColorUtilsCompanion = "RxAwait.kt", FlutterError = "kotlinx.coroutines.rx2.RxAwaitKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {126}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"default"})
final class RxAwaitKt$awaitOrDefault$1<T> extends ContinuationImpl {
    int FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return RxAwaitKt.ColorUtils((Object) null, this);
    }

    RxAwaitKt$awaitOrDefault$1(Continuation<? super RxAwaitKt$awaitOrDefault$1> continuation) {
        super(continuation);
    }
}
