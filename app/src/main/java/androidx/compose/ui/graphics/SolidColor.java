package androidx.compose.ui.graphics;

import android.graphics.Shader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\u00020\u00028\u0007ø\u0001\u0001¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/SolidColor;", "Landroidx/compose/ui/graphics/Brush;", "Landroidx/compose/ui/graphics/Color;", "p0", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/ui/graphics/Paint;", "p1", "", "p2", "", "ColorUtils", "(JLandroidx/compose/ui/graphics/Paint;F)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "J", "IsEnabledMessage", "()J"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SolidColor extends Brush {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long IsEnabledMessage;

    private SolidColor(long j) {
        super(null);
        this.IsEnabledMessage = j;
    }

    @Override // androidx.compose.ui.graphics.Brush
    public final void ColorUtils(long p0, Paint p1, float p2) {
        long jFlutterError;
        p1.ColorUtils(1.0f);
        if (p2 == 1.0f) {
            jFlutterError = this.IsEnabledMessage;
        } else {
            long j = this.IsEnabledMessage;
            jFlutterError = Color.FlutterError(j, Color.ToggleMessage(j) * p2);
        }
        p1.IsEnabledMessage(jFlutterError);
        if (p1.ToggleMessageCompanion() != null) {
            p1.IsEnabledMessageCompanion((Shader) null);
        }
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof SolidColor) && Color.ColorUtils(this.IsEnabledMessage, ((SolidColor) p0).IsEnabledMessage);
    }

    public final int hashCode() {
        return Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessage);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SolidColor(value=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(this.IsEnabledMessage));
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final long getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public /* synthetic */ SolidColor(long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(j);
    }
}
