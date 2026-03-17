package androidx.compose.material.ripple;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a&\u0010\b\u001a\u00020\u0002*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\u0003\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/geometry/Size;", "p0", "", "ColorUtils", "(J)F", "Landroidx/compose/ui/unit/Density;", "", "p1", "IsEnabledMessage", "(Landroidx/compose/ui/unit/Density;ZJ)F", "Landroidx/compose/ui/unit/Dp;", CoreConstants.Wrapper.Type.FLUTTER}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RippleAnimationKt {
    private static final float IsEnabledMessage = Dp.FlutterError(10.0f);

    public static final float ColorUtils(long j) {
        return Math.max(Size.IsEnabledMessage(j), Size.FlutterError(j)) * 0.3f;
    }

    public static final float IsEnabledMessage(Density density, boolean z, long j) {
        float fFlutterError = Offset.FlutterError(OffsetKt.ColorUtils(Size.IsEnabledMessage(j), Size.FlutterError(j))) / 2.0f;
        return z ? fFlutterError + density.IsEnabledMessageCompanion(IsEnabledMessage) : fFlutterError;
    }
}
