package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00128\u0002X\u0082\u0004ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0017\u001a\u00020\u00028WX\u0096\u0004ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00158\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0017\u0010 \u001a\u00020\u001e8\u0002X\u0083\u0004ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0006\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/RadialGradient;", "Landroidx/compose/ui/graphics/ShaderBrush;", "Landroidx/compose/ui/geometry/Size;", "p0", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/ColorUtils;", "IsEnabledMessageCompanion", "(J)Landroid/graphics/Shader;", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/geometry/Offset;", "ColorUtilsCompanion", "J", "", "Landroidx/compose/ui/graphics/Color;", "ColorUtils", "Ljava/util/List;", "FlutterError", "()J", "", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "Landroidx/compose/ui/graphics/TileMode;", "I", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RadialGradient extends ShaderBrush {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<Color> FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final List<Float> ColorUtilsCompanion;
    private final float IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int WakelockPlusApi;

    @Override // androidx.compose.ui.graphics.Brush
    /* JADX INFO: renamed from: ColorUtils */
    public final long getIsEnabledMessage() {
        float f = this.IsEnabledMessage;
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            Size.Companion companion = Size.INSTANCE;
            return Size.Companion.IsEnabledMessage();
        }
        float f2 = this.IsEnabledMessage * 2.0f;
        return SizeKt.ColorUtils(f2, f2);
    }

    @Override // androidx.compose.ui.graphics.ShaderBrush
    public final Shader IsEnabledMessageCompanion(long p0) {
        float fIsEnabledMessage;
        float fFlutterError;
        if (OffsetKt.ColorUtilsCompanion(this.IsEnabledMessageCompanion)) {
            long jIsEnabledMessageCompanion = SizeKt.IsEnabledMessageCompanion(p0);
            fIsEnabledMessage = Offset.ToggleMessage(jIsEnabledMessageCompanion);
            fFlutterError = Offset.Messages_gKt(jIsEnabledMessageCompanion);
        } else {
            fIsEnabledMessage = Offset.ToggleMessage(this.IsEnabledMessageCompanion) == Float.POSITIVE_INFINITY ? Size.IsEnabledMessage(p0) : Offset.ToggleMessage(this.IsEnabledMessageCompanion);
            fFlutterError = Offset.Messages_gKt(this.IsEnabledMessageCompanion) == Float.POSITIVE_INFINITY ? Size.FlutterError(p0) : Offset.Messages_gKt(this.IsEnabledMessageCompanion);
        }
        List<Color> list = this.FlutterError;
        List<Float> list2 = this.ColorUtilsCompanion;
        long jColorUtils = OffsetKt.ColorUtils(fIsEnabledMessage, fFlutterError);
        float f = this.IsEnabledMessage;
        return ShaderKt.ColorUtils(jColorUtils, f == Float.POSITIVE_INFINITY ? Size.ColorUtilsCompanion(p0) / 2.0f : f, list, list2, this.WakelockPlusApi);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof RadialGradient)) {
            return false;
        }
        RadialGradient radialGradient = (RadialGradient) p0;
        return Intrinsics.areEqual(this.FlutterError, radialGradient.FlutterError) && Intrinsics.areEqual(this.ColorUtilsCompanion, radialGradient.ColorUtilsCompanion) && Offset.FlutterError(this.IsEnabledMessageCompanion, radialGradient.IsEnabledMessageCompanion) && this.IsEnabledMessage == radialGradient.IsEnabledMessage && TileMode.FlutterError(this.WakelockPlusApi, radialGradient.WakelockPlusApi);
    }

    public final int hashCode() {
        int iHashCode = this.FlutterError.hashCode();
        List<Float> list = this.ColorUtilsCompanion;
        int iHashCode2 = list != null ? list.hashCode() : 0;
        return (((((((iHashCode * 31) + iHashCode2) * 31) + Offset.WakelockPlusApi(this.IsEnabledMessageCompanion)) * 31) + Float.floatToIntBits(this.IsEnabledMessage)) * 31) + TileMode.FlutterError(this.WakelockPlusApi);
    }

    public final String toString() {
        String string;
        String string2 = "";
        if (OffsetKt.IsEnabledMessage(this.IsEnabledMessageCompanion)) {
            StringBuilder sb = new StringBuilder("center=");
            sb.append((Object) Offset.ArtificialStackFrames(this.IsEnabledMessageCompanion));
            sb.append(", ");
            string = sb.toString();
        } else {
            string = "";
        }
        float f = this.IsEnabledMessage;
        if (!Float.isInfinite(f) && !Float.isNaN(f)) {
            StringBuilder sb2 = new StringBuilder("radius=");
            sb2.append(this.IsEnabledMessage);
            sb2.append(", ");
            string2 = sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder("RadialGradient(colors=");
        sb3.append(this.FlutterError);
        sb3.append(", stops=");
        sb3.append(this.ColorUtilsCompanion);
        sb3.append(", ");
        sb3.append(string);
        sb3.append(string2);
        sb3.append("tileMode=");
        sb3.append((Object) TileMode.IsEnabledMessage(this.WakelockPlusApi));
        sb3.append(')');
        return sb3.toString();
    }
}
