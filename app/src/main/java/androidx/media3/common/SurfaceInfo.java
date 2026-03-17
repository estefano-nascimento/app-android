package androidx.media3.common;

import android.view.Surface;
import androidx.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes6.dex */
public final class SurfaceInfo {
    public final int ColorUtilsCompanion;
    public final int FlutterError;
    public final int IsEnabledMessage;
    public final Surface IsEnabledMessageCompanion;

    public SurfaceInfo(Surface surface, int i, int i2) {
        this(surface, i, i2, (byte) 0);
    }

    private SurfaceInfo(Surface surface, int i, int i2, byte b) {
        Assertions.FlutterError(true, (Object) "orientationDegrees must be 0, 90, 180, or 270");
        this.IsEnabledMessageCompanion = surface;
        this.ColorUtilsCompanion = i;
        this.FlutterError = i2;
        this.IsEnabledMessage = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SurfaceInfo)) {
            return false;
        }
        SurfaceInfo surfaceInfo = (SurfaceInfo) obj;
        return this.ColorUtilsCompanion == surfaceInfo.ColorUtilsCompanion && this.FlutterError == surfaceInfo.FlutterError && this.IsEnabledMessage == surfaceInfo.IsEnabledMessage && this.IsEnabledMessageCompanion.equals(surfaceInfo.IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        return (((((this.IsEnabledMessageCompanion.hashCode() * 31) + this.ColorUtilsCompanion) * 31) + this.FlutterError) * 31) + this.IsEnabledMessage;
    }
}
