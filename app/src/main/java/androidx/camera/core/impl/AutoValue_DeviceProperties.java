package androidx.camera.core.impl;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_DeviceProperties extends DeviceProperties {
    private final String FlutterError;
    private final int IsEnabledMessage;
    private final String IsEnabledMessageCompanion;

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceProperties{manufacturer=");
        sb.append(this.FlutterError);
        sb.append(", model=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", sdkVersion=");
        sb.append(this.IsEnabledMessage);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DeviceProperties)) {
            return false;
        }
        DeviceProperties deviceProperties = (DeviceProperties) obj;
        return this.FlutterError.equals(deviceProperties.IsEnabledMessageCompanion()) && this.IsEnabledMessageCompanion.equals(deviceProperties.ColorUtilsCompanion()) && this.IsEnabledMessage == deviceProperties.ColorUtils();
    }

    public final int hashCode() {
        return ((((this.FlutterError.hashCode() ^ 1000003) * 1000003) ^ this.IsEnabledMessageCompanion.hashCode()) * 1000003) ^ this.IsEnabledMessage;
    }

    @Override // androidx.camera.core.impl.DeviceProperties
    public final int ColorUtils() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.camera.core.impl.DeviceProperties
    public final String ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.camera.core.impl.DeviceProperties
    public final String IsEnabledMessageCompanion() {
        return this.FlutterError;
    }
}
