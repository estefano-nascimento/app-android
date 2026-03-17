package androidx.compose.material3.pulltorefresh;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "onRelease", ColorUtilsCompanion = "PullToRefresh.kt", FlutterError = "androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {364}, ToggleMessage = {"L$0", "F$0"}, ToggleMessageCompanion = {"this", "velocity"})
final class PullToRefreshStateImpl$onRelease$1 extends ContinuationImpl {
    Object ColorUtils;
    int ColorUtilsCompanion;
    final /* synthetic */ PullToRefreshStateImpl FlutterError;
    float IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return this.FlutterError.ColorUtilsCompanion(0.0f, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PullToRefreshStateImpl$onRelease$1(PullToRefreshStateImpl pullToRefreshStateImpl, Continuation<? super PullToRefreshStateImpl$onRelease$1> continuation) {
        super(continuation);
        this.FlutterError = pullToRefreshStateImpl;
    }
}
