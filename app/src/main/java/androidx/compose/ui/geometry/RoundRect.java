package androidx.compose.ui.geometry;

import androidx.compose.ui.geometry.CornerRadius;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001%BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001d\u001a\u00020\u00078\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010 \u001a\u00020\u00078\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u0017\u0010\u001eR\u001a\u0010!\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b \u0010\u001aR\u001a\u0010\u0019\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b!\u0010\u001aR\u001a\u0010#\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001aR\u001d\u0010\"\u001a\u00020\u00078\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b$\u0010\u001eR\u001d\u0010$\u001a\u00020\u00078\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b\u001f\u0010\u001e\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/geometry/RoundRect;", "", "", "p0", "p1", "p2", "p3", "Landroidx/compose/ui/geometry/CornerRadius;", "p4", "p5", "p6", "p7", "<init>", "(FFFFJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "()F", "ToggleMessage", "J", "ColorUtils", "()J", "WakelockPlusApiCompanion", "FlutterError", "IsEnabledMessage", "WakelockPlusApi", "ToggleMessageCompanion", "Messages_gKt", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class RoundRect {
    private static final RoundRect FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final float IsEnabledMessage;
    public final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final float ToggleMessageCompanion;
    public final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final long WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final long ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final long Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final long FlutterError;

    private RoundRect(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.IsEnabledMessage = f;
        this.ToggleMessageCompanion = f2;
        this.IsEnabledMessageCompanion = f3;
        this.ColorUtilsCompanion = f4;
        this.WakelockPlusApi = j;
        this.Messages_gKt = j2;
        this.FlutterError = j3;
        this.ColorUtils = j4;
    }

    public final String toString() {
        long j = this.WakelockPlusApi;
        long j2 = this.Messages_gKt;
        long j3 = this.FlutterError;
        long j4 = this.ColorUtils;
        StringBuilder sb = new StringBuilder();
        sb.append(GeometryUtilsKt.IsEnabledMessageCompanion(this.IsEnabledMessage));
        sb.append(", ");
        sb.append(GeometryUtilsKt.IsEnabledMessageCompanion(this.ToggleMessageCompanion));
        sb.append(", ");
        sb.append(GeometryUtilsKt.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion));
        sb.append(", ");
        sb.append(GeometryUtilsKt.IsEnabledMessageCompanion(this.ColorUtilsCompanion));
        String string = sb.toString();
        if (!CornerRadius.ColorUtils(j, j2) || !CornerRadius.ColorUtils(j2, j3) || !CornerRadius.ColorUtils(j3, j4)) {
            StringBuilder sb2 = new StringBuilder("RoundRect(rect=");
            sb2.append(string);
            sb2.append(", topLeft=");
            sb2.append((Object) CornerRadius.IsEnabledMessageCompanion(j));
            sb2.append(", topRight=");
            sb2.append((Object) CornerRadius.IsEnabledMessageCompanion(j2));
            sb2.append(", bottomRight=");
            sb2.append((Object) CornerRadius.IsEnabledMessageCompanion(j3));
            sb2.append(", bottomLeft=");
            sb2.append((Object) CornerRadius.IsEnabledMessageCompanion(j4));
            sb2.append(')');
            return sb2.toString();
        }
        if (CornerRadius.ColorUtils(j) == CornerRadius.IsEnabledMessage(j)) {
            StringBuilder sb3 = new StringBuilder("RoundRect(rect=");
            sb3.append(string);
            sb3.append(", radius=");
            sb3.append(GeometryUtilsKt.IsEnabledMessageCompanion(CornerRadius.ColorUtils(j)));
            sb3.append(')');
            return sb3.toString();
        }
        StringBuilder sb4 = new StringBuilder("RoundRect(rect=");
        sb4.append(string);
        sb4.append(", x=");
        sb4.append(GeometryUtilsKt.IsEnabledMessageCompanion(CornerRadius.ColorUtils(j)));
        sb4.append(", y=");
        sb4.append(GeometryUtilsKt.IsEnabledMessageCompanion(CornerRadius.IsEnabledMessage(j)));
        sb4.append(')');
        return sb4.toString();
    }

    static {
        CornerRadius.Companion companion = CornerRadius.INSTANCE;
        FlutterError = RoundRectKt.ColorUtils(0.0f, 0.0f, 0.0f, 0.0f, CornerRadius.Companion.IsEnabledMessage());
    }

    public final int hashCode() {
        return (((((((((((((Float.floatToIntBits(this.IsEnabledMessage) * 31) + Float.floatToIntBits(this.ToggleMessageCompanion)) * 31) + Float.floatToIntBits(this.IsEnabledMessageCompanion)) * 31) + Float.floatToIntBits(this.ColorUtilsCompanion)) * 31) + CornerRadius.FlutterError(this.WakelockPlusApi)) * 31) + CornerRadius.FlutterError(this.Messages_gKt)) * 31) + CornerRadius.FlutterError(this.FlutterError)) * 31) + CornerRadius.FlutterError(this.ColorUtils);
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final long getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final long getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final float getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final float getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final float getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final long getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final long getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final float getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof RoundRect)) {
            return false;
        }
        RoundRect roundRect = (RoundRect) p0;
        return Float.compare(this.IsEnabledMessage, roundRect.IsEnabledMessage) == 0 && Float.compare(this.ToggleMessageCompanion, roundRect.ToggleMessageCompanion) == 0 && Float.compare(this.IsEnabledMessageCompanion, roundRect.IsEnabledMessageCompanion) == 0 && Float.compare(this.ColorUtilsCompanion, roundRect.ColorUtilsCompanion) == 0 && CornerRadius.ColorUtils(this.WakelockPlusApi, roundRect.WakelockPlusApi) && CornerRadius.ColorUtils(this.Messages_gKt, roundRect.Messages_gKt) && CornerRadius.ColorUtils(this.FlutterError, roundRect.FlutterError) && CornerRadius.ColorUtils(this.ColorUtils, roundRect.ColorUtils);
    }

    public /* synthetic */ RoundRect(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, j, j2, j3, j4);
    }
}
