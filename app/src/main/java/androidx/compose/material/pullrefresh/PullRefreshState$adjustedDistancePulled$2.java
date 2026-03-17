package androidx.compose.material.pullrefresh;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "IsEnabledMessageCompanion", "()Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class PullRefreshState$adjustedDistancePulled$2 extends Lambda implements Function0<Float> {
    final /* synthetic */ PullRefreshState FlutterError;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
    public final Float invoke() {
        return Float.valueOf(this.FlutterError.ColorUtils() * 0.5f);
    }
}
