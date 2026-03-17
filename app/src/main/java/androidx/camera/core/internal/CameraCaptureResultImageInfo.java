package androidx.camera.core.internal;

import androidx.camera.core.ImageInfo;
import androidx.camera.core.impl.CameraCaptureResult;
import androidx.camera.core.impl.TagBundle;
import androidx.camera.core.impl.utils.ExifData;

/* JADX INFO: loaded from: classes6.dex */
public final class CameraCaptureResultImageInfo implements ImageInfo {
    private final CameraCaptureResult ColorUtilsCompanion;

    @Override // androidx.camera.core.ImageInfo
    public final int IsEnabledMessageCompanion() {
        return 0;
    }

    public CameraCaptureResultImageInfo(CameraCaptureResult cameraCaptureResult) {
        this.ColorUtilsCompanion = cameraCaptureResult;
    }

    @Override // androidx.camera.core.ImageInfo
    public final TagBundle ColorUtils() {
        return this.ColorUtilsCompanion.Messages_gKt();
    }

    @Override // androidx.camera.core.ImageInfo
    public final long FlutterError() {
        return this.ColorUtilsCompanion.ToggleMessageCompanion();
    }

    @Override // androidx.camera.core.ImageInfo
    public final void FlutterError(ExifData.Builder builder) {
        this.ColorUtilsCompanion.FlutterError(builder);
    }
}
