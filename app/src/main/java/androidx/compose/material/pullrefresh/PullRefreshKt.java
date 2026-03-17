package androidx.compose.material.pullrefresh;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PullRefreshKt {
    public static final /* synthetic */ Object IsEnabledMessageCompanion(PullRefreshState pullRefreshState, float f) {
        float f2 = 0.0f;
        if (!pullRefreshState.FlutterError()) {
            if (pullRefreshState.ColorUtilsCompanion() > pullRefreshState.ToggleMessageCompanion()) {
                pullRefreshState.WakelockPlusApiCompanion.getIsEnabledMessage().invoke();
            }
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(pullRefreshState.WakelockPlusApi, null, null, new PullRefreshState$animateIndicatorTo$1(pullRefreshState, 0.0f, null), 3, null);
            if (pullRefreshState.ColorUtils() == 0.0f || f < 0.0f) {
                f = 0.0f;
            }
            pullRefreshState.IsEnabledMessage(0.0f);
            f2 = f;
        }
        return Boxing.boxFloat(f2);
    }
}
