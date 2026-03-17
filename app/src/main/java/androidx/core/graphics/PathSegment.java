package androidx.core.graphics;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes6.dex */
public final class PathSegment {
    private final float ColorUtilsCompanion;
    private final PointF FlutterError;
    private final PointF IsEnabledMessage;
    private final float IsEnabledMessageCompanion;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PathSegment)) {
            return false;
        }
        PathSegment pathSegment = (PathSegment) obj;
        return Float.compare(this.ColorUtilsCompanion, pathSegment.ColorUtilsCompanion) == 0 && Float.compare(this.IsEnabledMessageCompanion, pathSegment.IsEnabledMessageCompanion) == 0 && this.FlutterError.equals(pathSegment.FlutterError) && this.IsEnabledMessage.equals(pathSegment.IsEnabledMessage);
    }

    public final int hashCode() {
        int iHashCode = this.FlutterError.hashCode();
        float f = this.ColorUtilsCompanion;
        int iFloatToIntBits = f != 0.0f ? Float.floatToIntBits(f) : 0;
        int iHashCode2 = this.IsEnabledMessage.hashCode();
        float f2 = this.IsEnabledMessageCompanion;
        return (((((iHashCode * 31) + iFloatToIntBits) * 31) + iHashCode2) * 31) + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PathSegment{start=");
        sb.append(this.FlutterError);
        sb.append(", startFraction=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", end=");
        sb.append(this.IsEnabledMessage);
        sb.append(", endFraction=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append('}');
        return sb.toString();
    }
}
