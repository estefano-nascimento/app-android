package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "withTimeoutOrNull", ColorUtilsCompanion = "Timeout.kt", FlutterError = "kotlinx.coroutines.TimeoutKt", IsEnabledMessage = {0, 0, 0}, IsEnabledMessageCompanion = {104}, ToggleMessage = {"L$0", "L$1", "J$0"}, ToggleMessageCompanion = {"block", "coroutine", "timeMillis"})
final class TimeoutKt$withTimeoutOrNull$1<T> extends ContinuationImpl {
    Object ColorUtils;
    long ColorUtilsCompanion;
    Object FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return TimeoutKt.ColorUtils(0L, (Function2) null, this);
    }

    TimeoutKt$withTimeoutOrNull$1(Continuation<? super TimeoutKt$withTimeoutOrNull$1> continuation) {
        super(continuation);
    }
}
