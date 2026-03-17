package androidx.compose.material.pullrefresh;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class PullRefreshKt$pullRefresh$2$1 extends FunctionReferenceImpl implements Function1<Float, Float> {
    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Float invoke(Float f) {
        float fToggleMessageCompanion;
        float fFloatValue = f.floatValue();
        PullRefreshState pullRefreshState = (PullRefreshState) this.receiver;
        float f2 = 0.0f;
        if (!pullRefreshState.FlutterError()) {
            float fCoerceAtLeast = RangesKt.coerceAtLeast(pullRefreshState.ColorUtils() + fFloatValue, 0.0f);
            float fColorUtils = pullRefreshState.ColorUtils();
            pullRefreshState.IsEnabledMessage(fCoerceAtLeast);
            if (pullRefreshState.ColorUtilsCompanion() <= pullRefreshState.ToggleMessageCompanion()) {
                fToggleMessageCompanion = pullRefreshState.ColorUtilsCompanion();
            } else {
                float fCoerceIn = RangesKt.coerceIn(Math.abs(pullRefreshState.ColorUtilsCompanion() / pullRefreshState.ToggleMessageCompanion()) - 1.0f, 0.0f, 2.0f);
                fToggleMessageCompanion = pullRefreshState.ToggleMessageCompanion() + (pullRefreshState.ToggleMessageCompanion() * (fCoerceIn - (((float) Math.pow(fCoerceIn, 2.0d)) / 4.0f)));
            }
            pullRefreshState.FlutterError(fToggleMessageCompanion);
            f2 = fCoerceAtLeast - fColorUtils;
        }
        return Float.valueOf(f2);
    }
}
