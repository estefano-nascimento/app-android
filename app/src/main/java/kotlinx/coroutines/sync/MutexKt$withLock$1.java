package kotlinx.coroutines.sync;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
@DebugMetadata(ColorUtils = "withLock", ColorUtilsCompanion = "Mutex.kt", FlutterError = "kotlinx.coroutines.sync.MutexKt", IsEnabledMessage = {0, 0, 0}, IsEnabledMessageCompanion = {125}, ToggleMessage = {"L$0", "L$1", "L$2"}, ToggleMessageCompanion = {"$this$withLock", "owner", "action"})
final class MutexKt$withLock$1<T> extends ContinuationImpl {
    int ColorUtils;
    Object ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return MutexKt.ColorUtils(this);
    }

    MutexKt$withLock$1(Continuation<? super MutexKt$withLock$1> continuation) {
        super(continuation);
    }
}
