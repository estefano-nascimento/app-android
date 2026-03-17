package androidx.compose.material;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Material's Swipeable has been replaced by Foundation's AnchoredDraggable APIs. Please see developer.android.com for an overview of the changes and a migration guide.")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012"}, d2 = {"Landroidx/compose/material/ResistanceConfig;", "", "", "p0", "p1", "p2", "<init>", "(FFF)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "ColorUtils", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ResistanceConfig {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final float ColorUtils;
    final float IsEnabledMessage;

    public ResistanceConfig(float f, float f2, float f3) {
        this.IsEnabledMessage = f;
        this.IsEnabledMessageCompanion = f2;
        this.ColorUtils = f3;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof ResistanceConfig)) {
            return false;
        }
        ResistanceConfig resistanceConfig = (ResistanceConfig) p0;
        return this.IsEnabledMessage == resistanceConfig.IsEnabledMessage && this.IsEnabledMessageCompanion == resistanceConfig.IsEnabledMessageCompanion && this.ColorUtils == resistanceConfig.ColorUtils;
    }

    public final int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.IsEnabledMessage);
        return (((iFloatToIntBits * 31) + Float.floatToIntBits(this.IsEnabledMessageCompanion)) * 31) + Float.floatToIntBits(this.ColorUtils);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResistanceConfig(basis=");
        sb.append(this.IsEnabledMessage);
        sb.append(", factorAtMin=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", factorAtMax=");
        sb.append(this.ColorUtils);
        sb.append(')');
        return sb.toString();
    }
}
