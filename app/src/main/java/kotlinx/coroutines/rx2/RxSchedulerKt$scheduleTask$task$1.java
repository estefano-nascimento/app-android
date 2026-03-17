package kotlinx.coroutines.rx2;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "scheduleTask$task", ColorUtilsCompanion = "RxScheduler.kt", FlutterError = "kotlinx.coroutines.rx2.RxSchedulerKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {126}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"ctx"})
final class RxSchedulerKt$scheduleTask$task$1 extends ContinuationImpl {
    int ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    Object IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return RxSchedulerKt.IsEnabledMessageCompanion(null, null, null, this);
    }

    RxSchedulerKt$scheduleTask$task$1(Continuation<? super RxSchedulerKt$scheduleTask$task$1> continuation) {
        super(continuation);
    }
}
