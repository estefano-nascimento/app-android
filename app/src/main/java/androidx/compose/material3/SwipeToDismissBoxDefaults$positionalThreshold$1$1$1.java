package androidx.compose.material3;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "p0", "ColorUtils", "(F)Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class SwipeToDismissBoxDefaults$positionalThreshold$1$1$1 extends Lambda implements Function1<Float, Float> {
    final /* synthetic */ Density $IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Float invoke(Float f) {
        return ColorUtils(f.floatValue());
    }

    public final Float ColorUtils(float f) {
        return Float.valueOf(this.$IsEnabledMessage.IsEnabledMessageCompanion(Dp.FlutterError(56.0f)));
    }
}
