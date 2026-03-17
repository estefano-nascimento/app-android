package androidx.compose.material.pullrefresh;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "onPreFling-QWom1Mo", ColorUtilsCompanion = "PullRefresh.kt", FlutterError = "androidx.compose.material.pullrefresh.PullRefreshNestedScrollConnection", IsEnabledMessage = {}, IsEnabledMessageCompanion = {117}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PullRefreshNestedScrollConnection$onPreFling$1 extends ContinuationImpl {
    float ColorUtils;
    final /* synthetic */ PullRefreshNestedScrollConnection FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.FlutterError.ColorUtils(0L, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PullRefreshNestedScrollConnection$onPreFling$1(PullRefreshNestedScrollConnection pullRefreshNestedScrollConnection, Continuation<? super PullRefreshNestedScrollConnection$onPreFling$1> continuation) {
        super(continuation);
        this.FlutterError = pullRefreshNestedScrollConnection;
    }
}
