package androidx.view;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
@DebugMetadata(ColorUtils = "reportWhenComplete", ColorUtilsCompanion = "FullyDrawnReporter.kt", FlutterError = "androidx.activity.FullyDrawnReporterKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {185}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$reportWhenComplete"})
final class FullyDrawnReporterKt$reportWhenComplete$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtilsCompanion;
    int FlutterError;
    Object IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return FullyDrawnReporterKt.ColorUtils(this);
    }

    FullyDrawnReporterKt$reportWhenComplete$1(Continuation<? super FullyDrawnReporterKt$reportWhenComplete$1> continuation) {
        super(continuation);
    }
}
