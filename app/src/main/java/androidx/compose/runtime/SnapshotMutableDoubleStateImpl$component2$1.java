package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "ColorUtils", "(D)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class SnapshotMutableDoubleStateImpl$component2$1 extends Lambda implements Function1<Double, Unit> {
    final /* synthetic */ SnapshotMutableDoubleStateImpl IsEnabledMessage;

    public final void ColorUtils(double d) {
        this.IsEnabledMessage.ColorUtilsCompanion(d);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Double d) {
        ColorUtils(d.doubleValue());
        return Unit.INSTANCE;
    }
}
