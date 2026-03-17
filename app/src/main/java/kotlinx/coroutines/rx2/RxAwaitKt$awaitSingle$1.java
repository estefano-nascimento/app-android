package kotlinx.coroutines.rx2;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "awaitSingle", ColorUtilsCompanion = "RxAwait.kt", FlutterError = "kotlinx.coroutines.rx2.RxAwaitKt", IsEnabledMessage = {}, IsEnabledMessageCompanion = {82}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class RxAwaitKt$awaitSingle$1<T> extends ContinuationImpl {
    /* synthetic */ Object ColorUtilsCompanion;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return RxAwaitKt.IsEnabledMessage(this);
    }

    RxAwaitKt$awaitSingle$1(Continuation<? super RxAwaitKt$awaitSingle$1> continuation) {
        super(continuation);
    }
}
