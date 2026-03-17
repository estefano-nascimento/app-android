package androidx.camera.camera2.internal;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_CameraDeviceId extends CameraDeviceId {
    private final String ColorUtils;
    private final String ColorUtilsCompanion;
    private final String IsEnabledMessage;
    private final String IsEnabledMessageCompanion;

    public final String toString() {
        StringBuilder sb = new StringBuilder("CameraDeviceId{brand=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", device=");
        sb.append(this.ColorUtils);
        sb.append(", model=");
        sb.append(this.IsEnabledMessage);
        sb.append(", cameraId=");
        sb.append(this.ColorUtilsCompanion);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CameraDeviceId)) {
            return false;
        }
        CameraDeviceId cameraDeviceId = (CameraDeviceId) obj;
        return this.IsEnabledMessageCompanion.equals(cameraDeviceId.IsEnabledMessage()) && this.ColorUtils.equals(cameraDeviceId.ColorUtilsCompanion()) && this.IsEnabledMessage.equals(cameraDeviceId.FlutterError()) && this.ColorUtilsCompanion.equals(cameraDeviceId.IsEnabledMessageCompanion());
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        int iHashCode2 = this.ColorUtils.hashCode();
        return ((((((iHashCode ^ 1000003) * 1000003) ^ iHashCode2) * 1000003) ^ this.IsEnabledMessage.hashCode()) * 1000003) ^ this.ColorUtilsCompanion.hashCode();
    }

    @Override // androidx.camera.camera2.internal.CameraDeviceId
    public final String FlutterError() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.camera.camera2.internal.CameraDeviceId
    public final String ColorUtilsCompanion() {
        return this.ColorUtils;
    }

    @Override // androidx.camera.camera2.internal.CameraDeviceId
    public final String IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.camera.camera2.internal.CameraDeviceId
    public final String IsEnabledMessage() {
        return this.IsEnabledMessageCompanion;
    }
}
