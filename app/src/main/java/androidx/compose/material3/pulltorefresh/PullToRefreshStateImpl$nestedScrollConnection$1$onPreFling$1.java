package androidx.compose.material3.pulltorefresh;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "onPreFling-QWom1Mo", ColorUtilsCompanion = "PullToRefresh.kt", FlutterError = "androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$nestedScrollConnection$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {341}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1 extends ContinuationImpl {
    final /* synthetic */ PullToRefreshStateImpl$nestedScrollConnection$1 ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    float IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.ColorUtils.ColorUtils(0L, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1(PullToRefreshStateImpl$nestedScrollConnection$1 pullToRefreshStateImpl$nestedScrollConnection$1, Continuation<? super PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1> continuation) {
        super(continuation);
        this.ColorUtils = pullToRefreshStateImpl$nestedScrollConnection$1;
    }
}
