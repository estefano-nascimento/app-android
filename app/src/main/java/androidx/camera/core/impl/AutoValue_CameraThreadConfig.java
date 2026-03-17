package androidx.camera.core.impl;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_CameraThreadConfig extends CameraThreadConfig {
    private final Executor ColorUtils;
    private final Handler IsEnabledMessageCompanion;

    AutoValue_CameraThreadConfig(Executor executor, Handler handler) {
        if (executor == null) {
            throw new NullPointerException("Null cameraExecutor");
        }
        this.ColorUtils = executor;
        if (handler == null) {
            throw new NullPointerException("Null schedulerHandler");
        }
        this.IsEnabledMessageCompanion = handler;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CameraThreadConfig{cameraExecutor=");
        sb.append(this.ColorUtils);
        sb.append(", schedulerHandler=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CameraThreadConfig)) {
            return false;
        }
        CameraThreadConfig cameraThreadConfig = (CameraThreadConfig) obj;
        return this.ColorUtils.equals(cameraThreadConfig.IsEnabledMessage()) && this.IsEnabledMessageCompanion.equals(cameraThreadConfig.IsEnabledMessageCompanion());
    }

    public final int hashCode() {
        return ((this.ColorUtils.hashCode() ^ 1000003) * 1000003) ^ this.IsEnabledMessageCompanion.hashCode();
    }

    @Override // androidx.camera.core.impl.CameraThreadConfig
    public final Handler IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.camera.core.impl.CameraThreadConfig
    public final Executor IsEnabledMessage() {
        return this.ColorUtils;
    }
}
