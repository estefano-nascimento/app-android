package androidx.camera.lifecycle;

import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.camera.lifecycle.LifecycleCameraRepository;
import androidx.view.LifecycleOwner;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_LifecycleCameraRepository_Key extends LifecycleCameraRepository.Key {
    private final LifecycleOwner ColorUtils;
    private final CameraUseCaseAdapter.CameraId ColorUtilsCompanion;

    AutoValue_LifecycleCameraRepository_Key(LifecycleOwner lifecycleOwner, CameraUseCaseAdapter.CameraId cameraId) {
        if (lifecycleOwner == null) {
            throw new NullPointerException("Null lifecycleOwner");
        }
        this.ColorUtils = lifecycleOwner;
        if (cameraId == null) {
            throw new NullPointerException("Null cameraId");
        }
        this.ColorUtilsCompanion = cameraId;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Key{lifecycleOwner=");
        sb.append(this.ColorUtils);
        sb.append(", cameraId=");
        sb.append(this.ColorUtilsCompanion);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LifecycleCameraRepository.Key)) {
            return false;
        }
        LifecycleCameraRepository.Key key = (LifecycleCameraRepository.Key) obj;
        return this.ColorUtils.equals(key.FlutterError()) && this.ColorUtilsCompanion.equals(key.IsEnabledMessage());
    }

    public final int hashCode() {
        return ((this.ColorUtils.hashCode() ^ 1000003) * 1000003) ^ this.ColorUtilsCompanion.hashCode();
    }

    @Override // androidx.camera.lifecycle.LifecycleCameraRepository.Key
    public final LifecycleOwner FlutterError() {
        return this.ColorUtils;
    }

    @Override // androidx.camera.lifecycle.LifecycleCameraRepository.Key
    public final CameraUseCaseAdapter.CameraId IsEnabledMessage() {
        return this.ColorUtilsCompanion;
    }
}
