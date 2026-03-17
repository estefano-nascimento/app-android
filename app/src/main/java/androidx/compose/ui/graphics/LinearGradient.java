package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001BC\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0011\u001a\u00060\u000fj\u0002`\u00102\u0006\u0010\u0004\u001a\u00020\u000eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0004\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\u00020\u00078\u0002X\u0082\u0004ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0017\u0010\u0011\u001a\u00020\u000e8WX\u0096\u0004ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0017\u0010!\u001a\u00020\u00078\u0002X\u0083\u0004ø\u0001\u0001¢\u0006\u0006\n\u0004\b!\u0010 R\u001c\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR\u0017\u0010%\u001a\u00020\n8\u0002X\u0083\u0004ø\u0001\u0001¢\u0006\u0006\n\u0004\b#\u0010$\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/LinearGradient;", "Landroidx/compose/ui/graphics/ShaderBrush;", "", "Landroidx/compose/ui/graphics/Color;", "p0", "", "p1", "Landroidx/compose/ui/geometry/Offset;", "p2", "p3", "Landroidx/compose/ui/graphics/TileMode;", "p4", "<init>", "(Ljava/util/List;Ljava/util/List;JJILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/geometry/Size;", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/ColorUtils;", "IsEnabledMessageCompanion", "(J)Landroid/graphics/Shader;", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/util/List;", "ColorUtilsCompanion", "J", "ColorUtils", "()J", "IsEnabledMessage", "I", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LinearGradient extends ShaderBrush {
    private final long ColorUtils;
    private final long ColorUtilsCompanion;
    private final List<Color> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final List<Float> IsEnabledMessage;

    private LinearGradient(List<Color> list, List<Float> list2, long j, long j2, int i) {
        this.FlutterError = list;
        this.IsEnabledMessage = list2;
        this.ColorUtils = j;
        this.ColorUtilsCompanion = j2;
        this.WakelockPlusApiCompanion = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0038  */
    @Override // androidx.compose.ui.graphics.Brush
    /* JADX INFO: renamed from: ColorUtils */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long getIsEnabledMessage() {
        /*
            r5 = this;
            long r0 = r5.ColorUtils
            float r0 = androidx.compose.ui.geometry.Offset.ToggleMessage(r0)
            boolean r1 = java.lang.Float.isInfinite(r0)
            r2 = 2143289344(0x7fc00000, float:NaN)
            if (r1 != 0) goto L38
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L38
            long r0 = r5.ColorUtilsCompanion
            float r0 = androidx.compose.ui.geometry.Offset.ToggleMessage(r0)
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L38
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L38
            long r0 = r5.ColorUtils
            float r0 = androidx.compose.ui.geometry.Offset.ToggleMessage(r0)
            long r3 = r5.ColorUtilsCompanion
            float r1 = androidx.compose.ui.geometry.Offset.ToggleMessage(r3)
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            goto L39
        L38:
            r0 = r2
        L39:
            long r3 = r5.ColorUtils
            float r1 = androidx.compose.ui.geometry.Offset.Messages_gKt(r3)
            boolean r3 = java.lang.Float.isInfinite(r1)
            if (r3 != 0) goto L6e
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L6e
            long r3 = r5.ColorUtilsCompanion
            float r1 = androidx.compose.ui.geometry.Offset.Messages_gKt(r3)
            boolean r3 = java.lang.Float.isInfinite(r1)
            if (r3 != 0) goto L6e
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L6e
            long r1 = r5.ColorUtils
            float r1 = androidx.compose.ui.geometry.Offset.Messages_gKt(r1)
            long r2 = r5.ColorUtilsCompanion
            float r2 = androidx.compose.ui.geometry.Offset.Messages_gKt(r2)
            float r1 = r1 - r2
            float r2 = java.lang.Math.abs(r1)
        L6e:
            long r0 = androidx.compose.ui.geometry.SizeKt.ColorUtils(r0, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.LinearGradient.getIsEnabledMessage():long");
    }

    @Override // androidx.compose.ui.graphics.ShaderBrush
    public final Shader IsEnabledMessageCompanion(long p0) {
        return ShaderKt.ColorUtilsCompanion(OffsetKt.ColorUtils(Offset.ToggleMessage(this.ColorUtils) == Float.POSITIVE_INFINITY ? Size.IsEnabledMessage(p0) : Offset.ToggleMessage(this.ColorUtils), Offset.Messages_gKt(this.ColorUtils) == Float.POSITIVE_INFINITY ? Size.FlutterError(p0) : Offset.Messages_gKt(this.ColorUtils)), OffsetKt.ColorUtils(Offset.ToggleMessage(this.ColorUtilsCompanion) == Float.POSITIVE_INFINITY ? Size.IsEnabledMessage(p0) : Offset.ToggleMessage(this.ColorUtilsCompanion), Offset.Messages_gKt(this.ColorUtilsCompanion) == Float.POSITIVE_INFINITY ? Size.FlutterError(p0) : Offset.Messages_gKt(this.ColorUtilsCompanion)), this.FlutterError, this.IsEnabledMessage, this.WakelockPlusApiCompanion);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof LinearGradient)) {
            return false;
        }
        LinearGradient linearGradient = (LinearGradient) p0;
        return Intrinsics.areEqual(this.FlutterError, linearGradient.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessage, linearGradient.IsEnabledMessage) && Offset.FlutterError(this.ColorUtils, linearGradient.ColorUtils) && Offset.FlutterError(this.ColorUtilsCompanion, linearGradient.ColorUtilsCompanion) && TileMode.FlutterError(this.WakelockPlusApiCompanion, linearGradient.WakelockPlusApiCompanion);
    }

    public final int hashCode() {
        int iHashCode = this.FlutterError.hashCode();
        List<Float> list = this.IsEnabledMessage;
        int iHashCode2 = list != null ? list.hashCode() : 0;
        return (((((((iHashCode * 31) + iHashCode2) * 31) + Offset.WakelockPlusApi(this.ColorUtils)) * 31) + Offset.WakelockPlusApi(this.ColorUtilsCompanion)) * 31) + TileMode.FlutterError(this.WakelockPlusApiCompanion);
    }

    public final String toString() {
        String string;
        String string2 = "";
        if (OffsetKt.ColorUtils(this.ColorUtils)) {
            StringBuilder sb = new StringBuilder("start=");
            sb.append((Object) Offset.ArtificialStackFrames(this.ColorUtils));
            sb.append(", ");
            string = sb.toString();
        } else {
            string = "";
        }
        if (OffsetKt.ColorUtils(this.ColorUtilsCompanion)) {
            StringBuilder sb2 = new StringBuilder("end=");
            sb2.append((Object) Offset.ArtificialStackFrames(this.ColorUtilsCompanion));
            sb2.append(", ");
            string2 = sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder("LinearGradient(colors=");
        sb3.append(this.FlutterError);
        sb3.append(", stops=");
        sb3.append(this.IsEnabledMessage);
        sb3.append(", ");
        sb3.append(string);
        sb3.append(string2);
        sb3.append("tileMode=");
        sb3.append((Object) TileMode.IsEnabledMessage(this.WakelockPlusApiCompanion));
        sb3.append(')');
        return sb3.toString();
    }

    public /* synthetic */ LinearGradient(List list, List list2, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, j, j2, i);
    }
}
