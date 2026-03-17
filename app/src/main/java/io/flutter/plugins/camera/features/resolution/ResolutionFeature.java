package io.flutter.plugins.camera.features.resolution;

import android.hardware.camera2.CaptureRequest;
import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.util.Size;
import com.tencent.turingcam.YmjBd$$ExternalSyntheticApiModelOutline0;
import io.flutter.plugins.camera.CameraProperties;
import io.flutter.plugins.camera.SdkCapabilityChecker;
import io.flutter.plugins.camera.features.CameraFeature;

/* JADX INFO: loaded from: classes10.dex */
public class ResolutionFeature extends CameraFeature<ResolutionPreset> {
    private int cameraId;
    private Size captureSize;
    private ResolutionPreset currentSetting;
    private Size previewSize;
    private EncoderProfiles recordingProfile;
    private CamcorderProfile recordingProfileLegacy;

    @Override // io.flutter.plugins.camera.features.CameraFeature
    public void updateBuilder(CaptureRequest.Builder builder) {
    }

    public ResolutionFeature(CameraProperties cameraProperties, ResolutionPreset resolutionPreset, String str) {
        super(cameraProperties);
        this.currentSetting = resolutionPreset;
        try {
            int i = Integer.parseInt(str, 10);
            this.cameraId = i;
            configureResolution(resolutionPreset, i);
        } catch (NumberFormatException unused) {
            this.cameraId = -1;
        }
    }

    @Override // io.flutter.plugins.camera.features.CameraFeature
    public void setValue(ResolutionPreset resolutionPreset) {
        this.currentSetting = resolutionPreset;
        configureResolution(resolutionPreset, this.cameraId);
    }

    static Size computeBestPreviewSize(int i, ResolutionPreset resolutionPreset) throws IndexOutOfBoundsException {
        EncoderProfiles.VideoProfile videoProfileM1307m;
        if (resolutionPreset.ordinal() > ResolutionPreset.high.ordinal()) {
            resolutionPreset = ResolutionPreset.high;
        }
        if (SdkCapabilityChecker.supportsEncoderProfiles() && (videoProfileM1307m = YmjBd$$ExternalSyntheticApiModelOutline0.m1307m(getBestAvailableCamcorderProfileForResolutionPreset(i, resolutionPreset).getVideoProfiles().get(0))) != null) {
            return new Size(videoProfileM1307m.getWidth(), videoProfileM1307m.getHeight());
        }
        CamcorderProfile bestAvailableCamcorderProfileForResolutionPresetLegacy = getBestAvailableCamcorderProfileForResolutionPresetLegacy(i, resolutionPreset);
        return new Size(bestAvailableCamcorderProfileForResolutionPresetLegacy.videoFrameWidth, bestAvailableCamcorderProfileForResolutionPresetLegacy.videoFrameHeight);
    }

    /* JADX INFO: renamed from: io.flutter.plugins.camera.features.resolution.ResolutionFeature$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$camera$features$resolution$ResolutionPreset;

        static {
            int[] iArr = new int[ResolutionPreset.values().length];
            $SwitchMap$io$flutter$plugins$camera$features$resolution$ResolutionPreset = iArr;
            try {
                iArr[ResolutionPreset.max.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$flutter$plugins$camera$features$resolution$ResolutionPreset[ResolutionPreset.ultraHigh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$flutter$plugins$camera$features$resolution$ResolutionPreset[ResolutionPreset.veryHigh.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$flutter$plugins$camera$features$resolution$ResolutionPreset[ResolutionPreset.high.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$flutter$plugins$camera$features$resolution$ResolutionPreset[ResolutionPreset.medium.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$flutter$plugins$camera$features$resolution$ResolutionPreset[ResolutionPreset.low.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static CamcorderProfile getBestAvailableCamcorderProfileForResolutionPresetLegacy(int i, ResolutionPreset resolutionPreset) {
        if (i < 0) {
            throw new AssertionError("getBestAvailableCamcorderProfileForResolutionPreset can only be used with valid (>=0) camera identifiers.");
        }
        switch (AnonymousClass1.$SwitchMap$io$flutter$plugins$camera$features$resolution$ResolutionPreset[resolutionPreset.ordinal()]) {
            case 1:
                if (CamcorderProfile.hasProfile(i, 1)) {
                    return CamcorderProfile.get(i, 1);
                }
            case 2:
                if (CamcorderProfile.hasProfile(i, 8)) {
                    return CamcorderProfile.get(i, 8);
                }
            case 3:
                if (CamcorderProfile.hasProfile(i, 6)) {
                    return CamcorderProfile.get(i, 6);
                }
            case 4:
                if (CamcorderProfile.hasProfile(i, 5)) {
                    return CamcorderProfile.get(i, 5);
                }
            case 5:
                if (CamcorderProfile.hasProfile(i, 4)) {
                    return CamcorderProfile.get(i, 4);
                }
            case 6:
                if (CamcorderProfile.hasProfile(i, 7)) {
                    return CamcorderProfile.get(i, 7);
                }
            default:
                if (CamcorderProfile.hasProfile(i, 0)) {
                    return CamcorderProfile.get(i, 0);
                }
                throw new IllegalArgumentException("No capture session available for current capture session.");
        }
    }

    public static EncoderProfiles getBestAvailableCamcorderProfileForResolutionPreset(int i, ResolutionPreset resolutionPreset) {
        if (i < 0) {
            throw new AssertionError("getBestAvailableCamcorderProfileForResolutionPreset can only be used with valid (>=0) camera identifiers.");
        }
        String string = Integer.toString(i);
        switch (AnonymousClass1.$SwitchMap$io$flutter$plugins$camera$features$resolution$ResolutionPreset[resolutionPreset.ordinal()]) {
            case 1:
                if (CamcorderProfile.hasProfile(i, 1)) {
                    return CamcorderProfile.getAll(string, 1);
                }
            case 2:
                if (CamcorderProfile.hasProfile(i, 8)) {
                    return CamcorderProfile.getAll(string, 8);
                }
            case 3:
                if (CamcorderProfile.hasProfile(i, 6)) {
                    return CamcorderProfile.getAll(string, 6);
                }
            case 4:
                if (CamcorderProfile.hasProfile(i, 5)) {
                    return CamcorderProfile.getAll(string, 5);
                }
            case 5:
                if (CamcorderProfile.hasProfile(i, 4)) {
                    return CamcorderProfile.getAll(string, 4);
                }
            case 6:
                if (CamcorderProfile.hasProfile(i, 7)) {
                    return CamcorderProfile.getAll(string, 7);
                }
            default:
                if (!CamcorderProfile.hasProfile(i, 0)) {
                    throw new IllegalArgumentException("No capture session available for current capture session.");
                }
                return CamcorderProfile.getAll(string, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void configureResolution(io.flutter.plugins.camera.features.resolution.ResolutionPreset r4, int r5) throws java.lang.IndexOutOfBoundsException {
        /*
            r3 = this;
            boolean r0 = r3.checkIsSupported()
            if (r0 != 0) goto L7
            return
        L7:
            boolean r0 = io.flutter.plugins.camera.SdkCapabilityChecker.supportsEncoderProfiles()
            r1 = 0
            if (r0 == 0) goto L35
            r3.recordingProfileLegacy = r1
            android.media.EncoderProfiles r0 = getBestAvailableCamcorderProfileForResolutionPreset(r5, r4)
            r3.recordingProfile = r0
            java.util.List r0 = com.tencent.turingcam.YmjBd$$ExternalSyntheticApiModelOutline0.m(r0)
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            android.media.EncoderProfiles$VideoProfile r0 = com.tencent.turingcam.YmjBd$$ExternalSyntheticApiModelOutline0.m1307m(r0)
            if (r0 == 0) goto L35
            android.util.Size r1 = new android.util.Size
            int r2 = io.ktor.util.NioPathKt$$ExternalSyntheticApiModelOutline0.m(r0)
            int r0 = io.ktor.util.NioPathKt$$ExternalSyntheticApiModelOutline0.m$1(r0)
            r1.<init>(r2, r0)
            r3.captureSize = r1
            goto L4c
        L35:
            r3.recordingProfile = r1
            android.media.CamcorderProfile r0 = getBestAvailableCamcorderProfileForResolutionPresetLegacy(r5, r4)
            r3.recordingProfileLegacy = r0
            android.util.Size r0 = new android.util.Size
            android.media.CamcorderProfile r1 = r3.recordingProfileLegacy
            int r1 = r1.videoFrameWidth
            android.media.CamcorderProfile r2 = r3.recordingProfileLegacy
            int r2 = r2.videoFrameHeight
            r0.<init>(r1, r2)
            r3.captureSize = r0
        L4c:
            android.util.Size r4 = computeBestPreviewSize(r5, r4)
            r3.previewSize = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.camera.features.resolution.ResolutionFeature.configureResolution(io.flutter.plugins.camera.features.resolution.ResolutionPreset, int):void");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.flutter.plugins.camera.features.CameraFeature
    public ResolutionPreset getValue() {
        return this.currentSetting;
    }

    public CamcorderProfile getRecordingProfileLegacy() {
        return this.recordingProfileLegacy;
    }

    public EncoderProfiles getRecordingProfile() {
        return this.recordingProfile;
    }

    public Size getPreviewSize() {
        return this.previewSize;
    }

    @Override // io.flutter.plugins.camera.features.CameraFeature
    public String getDebugName() {
        return "ResolutionFeature";
    }

    public Size getCaptureSize() {
        return this.captureSize;
    }

    @Override // io.flutter.plugins.camera.features.CameraFeature
    public boolean checkIsSupported() {
        return this.cameraId >= 0;
    }
}
