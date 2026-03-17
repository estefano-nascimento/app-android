package androidx.compose.ui.geometry;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u000f\u0010\u001bR\u0014\u0010\u0019\u001a\u00020\u00168Gø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u001cR\u001a\u0010\u0017\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u001bR\u001a\u0010\u0011\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001e\u0010\u001b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/geometry/Rect;", "", "", "p0", "p1", "p2", "p3", "<init>", "(FFFF)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "IsEnabledMessage", "(Landroidx/compose/ui/geometry/Rect;)Landroidx/compose/ui/geometry/Rect;", "FlutterError", "(Landroidx/compose/ui/geometry/Rect;)Z", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/geometry/Offset;", "ColorUtils", "(J)Landroidx/compose/ui/geometry/Rect;", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "()F", "()J", "IsEnabledMessageCompanion", "ToggleMessageCompanion", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Rect {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Rect IsEnabledMessage = new Rect(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final float FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final float IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final float ColorUtils;
    public final float IsEnabledMessageCompanion;

    public Rect(float f, float f2, float f3, float f4) {
        this.ColorUtils = f;
        this.FlutterError = f2;
        this.IsEnabledMessageCompanion = f3;
        this.IsEnabledMessage = f4;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/geometry/Rect$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/geometry/Rect;", "IsEnabledMessage", "Landroidx/compose/ui/geometry/Rect;", "ColorUtilsCompanion", "()Landroidx/compose/ui/geometry/Rect;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Rect ColorUtilsCompanion() {
            return Rect.IsEnabledMessage;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final Rect ColorUtils(long p0) {
        return new Rect(this.ColorUtils + Offset.ToggleMessage(p0), this.FlutterError + Offset.Messages_gKt(p0), this.IsEnabledMessageCompanion + Offset.ToggleMessage(p0), this.IsEnabledMessage + Offset.Messages_gKt(p0));
    }

    public final Rect IsEnabledMessage(Rect p0) {
        return new Rect(Math.max(this.ColorUtils, p0.ColorUtils), Math.max(this.FlutterError, p0.FlutterError), Math.min(this.IsEnabledMessageCompanion, p0.IsEnabledMessageCompanion), Math.min(this.IsEnabledMessage, p0.IsEnabledMessage));
    }

    public final boolean FlutterError(Rect p0) {
        return this.IsEnabledMessageCompanion > p0.ColorUtils && p0.IsEnabledMessageCompanion > this.ColorUtils && this.IsEnabledMessage > p0.FlutterError && p0.IsEnabledMessage > this.FlutterError;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rect.fromLTRB(");
        sb.append(GeometryUtilsKt.IsEnabledMessageCompanion(this.ColorUtils));
        sb.append(", ");
        sb.append(GeometryUtilsKt.IsEnabledMessageCompanion(this.FlutterError));
        sb.append(", ");
        sb.append(GeometryUtilsKt.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion));
        sb.append(", ");
        sb.append(GeometryUtilsKt.IsEnabledMessageCompanion(this.IsEnabledMessage));
        sb.append(')');
        return sb.toString();
    }

    public static /* synthetic */ Rect IsEnabledMessageCompanion(Rect rect, float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = rect.ColorUtils;
        }
        if ((i & 2) != 0) {
            f2 = rect.FlutterError;
        }
        if ((i & 4) != 0) {
            f3 = rect.IsEnabledMessageCompanion;
        }
        if ((i & 8) != 0) {
            f4 = rect.IsEnabledMessage;
        }
        return new Rect(f, f2, f3, f4);
    }

    public final long FlutterError() {
        float f = this.ColorUtils;
        float f2 = f + ((this.IsEnabledMessageCompanion - f) / 2.0f);
        float f3 = this.FlutterError;
        return OffsetKt.ColorUtils(f2, f3 + ((this.IsEnabledMessage - f3) / 2.0f));
    }

    public final int hashCode() {
        return (((((Float.floatToIntBits(this.ColorUtils) * 31) + Float.floatToIntBits(this.FlutterError)) * 31) + Float.floatToIntBits(this.IsEnabledMessageCompanion)) * 31) + Float.floatToIntBits(this.IsEnabledMessage);
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final float getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final float getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final float getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final float getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof Rect)) {
            return false;
        }
        Rect rect = (Rect) p0;
        return Float.compare(this.ColorUtils, rect.ColorUtils) == 0 && Float.compare(this.FlutterError, rect.FlutterError) == 0 && Float.compare(this.IsEnabledMessageCompanion, rect.IsEnabledMessageCompanion) == 0 && Float.compare(this.IsEnabledMessage, rect.IsEnabledMessage) == 0;
    }
}
