package io.flutter.plugins.camera.features.noisereduction;

import android.hardware.camera2.CaptureRequest;
import io.flutter.plugins.camera.CameraProperties;
import io.flutter.plugins.camera.SdkCapabilityChecker;
import io.flutter.plugins.camera.features.CameraFeature;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class NoiseReductionFeature extends CameraFeature<NoiseReductionMode> {
    private final HashMap<NoiseReductionMode, Integer> NOISE_REDUCTION_MODES;
    private NoiseReductionMode currentSetting;

    public NoiseReductionFeature(CameraProperties cameraProperties) {
        super(cameraProperties);
        this.currentSetting = NoiseReductionMode.fast;
        HashMap<NoiseReductionMode, Integer> map = new HashMap<>();
        this.NOISE_REDUCTION_MODES = map;
        map.put(NoiseReductionMode.off, 0);
        map.put(NoiseReductionMode.fast, 1);
        map.put(NoiseReductionMode.highQuality, 2);
        if (SdkCapabilityChecker.supportsMarshmallowNoiseReductionModes()) {
            map.put(NoiseReductionMode.minimal, 3);
            map.put(NoiseReductionMode.zeroShutterLag, 4);
        }
    }

    @Override // io.flutter.plugins.camera.features.CameraFeature
    public boolean checkIsSupported() {
        int[] availableNoiseReductionModes = this.cameraProperties.getAvailableNoiseReductionModes();
        return availableNoiseReductionModes != null && availableNoiseReductionModes.length > 0;
    }

    @Override // io.flutter.plugins.camera.features.CameraFeature
    public void updateBuilder(CaptureRequest.Builder builder) {
        if (checkIsSupported()) {
            builder.set(CaptureRequest.NOISE_REDUCTION_MODE, this.NOISE_REDUCTION_MODES.get(this.currentSetting));
        }
    }

    @Override // io.flutter.plugins.camera.features.CameraFeature
    public void setValue(NoiseReductionMode noiseReductionMode) {
        this.currentSetting = noiseReductionMode;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.flutter.plugins.camera.features.CameraFeature
    public NoiseReductionMode getValue() {
        return this.currentSetting;
    }

    @Override // io.flutter.plugins.camera.features.CameraFeature
    public String getDebugName() {
        return "NoiseReductionFeature";
    }
}
