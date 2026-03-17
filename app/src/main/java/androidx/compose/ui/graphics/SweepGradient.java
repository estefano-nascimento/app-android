package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/SweepGradient;", "Landroidx/compose/ui/graphics/ShaderBrush;", "Landroidx/compose/ui/geometry/Size;", "p0", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/ColorUtils;", "IsEnabledMessageCompanion", "(J)Landroid/graphics/Shader;", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/geometry/Offset;", "ColorUtils", "J", "FlutterError", "", "Landroidx/compose/ui/graphics/Color;", "IsEnabledMessage", "Ljava/util/List;", ""}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SweepGradient extends ShaderBrush {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final long FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final List<Float> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<Color> ColorUtils;

    @Override // androidx.compose.ui.graphics.ShaderBrush
    public final Shader IsEnabledMessageCompanion(long p0) {
        long jColorUtils;
        if (OffsetKt.ColorUtilsCompanion(this.FlutterError)) {
            jColorUtils = SizeKt.IsEnabledMessageCompanion(p0);
        } else {
            jColorUtils = OffsetKt.ColorUtils(Offset.ToggleMessage(this.FlutterError) == Float.POSITIVE_INFINITY ? Size.IsEnabledMessage(p0) : Offset.ToggleMessage(this.FlutterError), Offset.Messages_gKt(this.FlutterError) == Float.POSITIVE_INFINITY ? Size.FlutterError(p0) : Offset.Messages_gKt(this.FlutterError));
        }
        return ShaderKt.IsEnabledMessageCompanion(jColorUtils, this.ColorUtils, this.IsEnabledMessage);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SweepGradient)) {
            return false;
        }
        SweepGradient sweepGradient = (SweepGradient) p0;
        return Offset.FlutterError(this.FlutterError, sweepGradient.FlutterError) && Intrinsics.areEqual(this.ColorUtils, sweepGradient.ColorUtils) && Intrinsics.areEqual(this.IsEnabledMessage, sweepGradient.IsEnabledMessage);
    }

    public final int hashCode() {
        int iWakelockPlusApi = Offset.WakelockPlusApi(this.FlutterError);
        int iHashCode = this.ColorUtils.hashCode();
        List<Float> list = this.IsEnabledMessage;
        return (((iWakelockPlusApi * 31) + iHashCode) * 31) + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String string;
        if (OffsetKt.IsEnabledMessage(this.FlutterError)) {
            StringBuilder sb = new StringBuilder("center=");
            sb.append((Object) Offset.ArtificialStackFrames(this.FlutterError));
            sb.append(", ");
            string = sb.toString();
        } else {
            string = "";
        }
        StringBuilder sb2 = new StringBuilder("SweepGradient(");
        sb2.append(string);
        sb2.append("colors=");
        sb2.append(this.ColorUtils);
        sb2.append(", stops=");
        sb2.append(this.IsEnabledMessage);
        sb2.append(')');
        return sb2.toString();
    }
}
