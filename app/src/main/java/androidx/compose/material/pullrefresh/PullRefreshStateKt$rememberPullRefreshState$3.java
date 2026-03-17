package androidx.compose.material.pullrefresh;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "IsEnabledMessageCompanion", "()V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class PullRefreshStateKt$rememberPullRefreshState$3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $ColorUtils;
    final /* synthetic */ PullRefreshState $ColorUtilsCompanion;
    final /* synthetic */ Ref.FloatRef $FlutterError;
    final /* synthetic */ Ref.FloatRef $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        IsEnabledMessageCompanion();
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessageCompanion() {
        PullRefreshState pullRefreshState = this.$ColorUtilsCompanion;
        boolean z = this.$ColorUtils;
        if (pullRefreshState.FlutterError() != z) {
            pullRefreshState.FlutterError(z);
            pullRefreshState.IsEnabledMessage(0.0f);
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(pullRefreshState.WakelockPlusApi, null, null, new PullRefreshState$animateIndicatorTo$1(pullRefreshState, z ? pullRefreshState.IsEnabledMessageCompanion() : 0.0f, null), 3, null);
        }
        this.$ColorUtilsCompanion.IsEnabledMessageCompanion(this.$FlutterError.element);
        PullRefreshState pullRefreshState2 = this.$ColorUtilsCompanion;
        float f = this.$IsEnabledMessageCompanion.element;
        if (pullRefreshState2.IsEnabledMessageCompanion() != f) {
            pullRefreshState2.ColorUtils(f);
            if (pullRefreshState2.FlutterError()) {
                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(pullRefreshState2.WakelockPlusApi, null, null, new PullRefreshState$animateIndicatorTo$1(pullRefreshState2, f, null), 3, null);
            }
        }
    }
}
