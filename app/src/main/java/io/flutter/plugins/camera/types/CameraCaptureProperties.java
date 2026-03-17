package io.flutter.plugins.camera.types;

/* JADX INFO: loaded from: classes10.dex */
public class CameraCaptureProperties {
    private Float lastLensAperture;
    private Long lastSensorExposureTime;
    private Integer lastSensorSensitivity;

    public void setLastSensorSensitivity(Integer num) {
        this.lastSensorSensitivity = num;
    }

    public void setLastSensorExposureTime(Long l) {
        this.lastSensorExposureTime = l;
    }

    public void setLastLensAperture(Float f) {
        this.lastLensAperture = f;
    }

    public Integer getLastSensorSensitivity() {
        return this.lastSensorSensitivity;
    }

    public Long getLastSensorExposureTime() {
        return this.lastSensorExposureTime;
    }

    public Float getLastLensAperture() {
        return this.lastLensAperture;
    }
}
