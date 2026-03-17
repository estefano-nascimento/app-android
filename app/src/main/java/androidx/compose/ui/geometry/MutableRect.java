package androidx.compose.ui.geometry;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u00028\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\u00118G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0012\u001a\u00020\u00028\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u000fR\u0016\u0010\u0015\u001a\u00020\u00028\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0016\u0010\n\u001a\u00020\u00028\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u0014\u0010\u000f"}, d2 = {"Landroidx/compose/ui/geometry/MutableRect;", "", "", "p0", "p1", "p2", "p3", "<init>", "()V", "", "IsEnabledMessage", "(FFFF)V", "", "toString", "()Ljava/lang/String;", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion", "", "FlutterError", "()Z", "ColorUtils", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MutableRect {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public float FlutterError = 0.0f;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public float IsEnabledMessage = 0.0f;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public float IsEnabledMessageCompanion = 0.0f;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public float ColorUtilsCompanion = 0.0f;

    public final void IsEnabledMessage(float p0, float p1, float p2, float p3) {
        this.FlutterError = Math.max(p0, this.FlutterError);
        this.IsEnabledMessage = Math.max(p1, this.IsEnabledMessage);
        this.IsEnabledMessageCompanion = Math.min(p2, this.IsEnabledMessageCompanion);
        this.ColorUtilsCompanion = Math.min(p3, this.ColorUtilsCompanion);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MutableRect(");
        sb.append(GeometryUtilsKt.IsEnabledMessageCompanion(this.FlutterError));
        sb.append(", ");
        sb.append(GeometryUtilsKt.IsEnabledMessageCompanion(this.IsEnabledMessage));
        sb.append(", ");
        sb.append(GeometryUtilsKt.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion));
        sb.append(", ");
        sb.append(GeometryUtilsKt.IsEnabledMessageCompanion(this.ColorUtilsCompanion));
        sb.append(')');
        return sb.toString();
    }

    public final boolean FlutterError() {
        return this.FlutterError >= this.IsEnabledMessageCompanion || this.IsEnabledMessage >= this.ColorUtilsCompanion;
    }
}
