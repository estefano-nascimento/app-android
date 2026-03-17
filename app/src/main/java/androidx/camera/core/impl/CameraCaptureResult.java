package androidx.camera.core.impl;

import androidx.camera.core.Logger;
import androidx.camera.core.impl.CameraCaptureMetaData;
import androidx.camera.core.impl.utils.ExifData;

/* JADX INFO: loaded from: classes6.dex */
public interface CameraCaptureResult {
    CameraCaptureMetaData.AwbState ColorUtils();

    CameraCaptureMetaData.FlashState ColorUtilsCompanion();

    CameraCaptureMetaData.AeState FlutterError();

    void FlutterError(ExifData.Builder builder);

    CameraCaptureMetaData.AfState IsEnabledMessage();

    CameraCaptureMetaData.AfMode IsEnabledMessageCompanion();

    TagBundle Messages_gKt();

    long ToggleMessageCompanion();

    /* JADX INFO: renamed from: androidx.camera.core.impl.CameraCaptureResult$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void IsEnabledMessageCompanion(CameraCaptureResult cameraCaptureResult, ExifData.Builder builder) {
            int i;
            CameraCaptureMetaData.FlashState flashStateColorUtilsCompanion = cameraCaptureResult.ColorUtilsCompanion();
            if (flashStateColorUtilsCompanion != CameraCaptureMetaData.FlashState.UNKNOWN) {
                int i2 = ExifData.AnonymousClass1.ColorUtilsCompanion[flashStateColorUtilsCompanion.ordinal()];
                if (i2 == 1) {
                    i = 0;
                } else if (i2 == 2) {
                    i = 32;
                } else {
                    if (i2 != 3) {
                        Logger.IsEnabledMessageCompanion();
                        return;
                    }
                    i = 1;
                }
                if ((i & 1) == 1) {
                    builder.ColorUtils("LightSource", "4");
                }
                builder.ColorUtils("Flash", String.valueOf(i));
            }
        }
    }

    public static final class EmptyCameraCaptureResult implements CameraCaptureResult {
        @Override // androidx.camera.core.impl.CameraCaptureResult
        public final long ToggleMessageCompanion() {
            return -1L;
        }

        public static CameraCaptureResult WakelockPlusApiCompanion() {
            return new EmptyCameraCaptureResult();
        }

        @Override // androidx.camera.core.impl.CameraCaptureResult
        public final CameraCaptureMetaData.AfMode IsEnabledMessageCompanion() {
            return CameraCaptureMetaData.AfMode.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.CameraCaptureResult
        public final CameraCaptureMetaData.AfState IsEnabledMessage() {
            return CameraCaptureMetaData.AfState.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.CameraCaptureResult
        public final CameraCaptureMetaData.AeState FlutterError() {
            return CameraCaptureMetaData.AeState.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.CameraCaptureResult
        public final CameraCaptureMetaData.AwbState ColorUtils() {
            return CameraCaptureMetaData.AwbState.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.CameraCaptureResult
        public final CameraCaptureMetaData.FlashState ColorUtilsCompanion() {
            return CameraCaptureMetaData.FlashState.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.CameraCaptureResult
        public final TagBundle Messages_gKt() {
            return TagBundle.IsEnabledMessageCompanion();
        }

        @Override // androidx.camera.core.impl.CameraCaptureResult
        public final /* synthetic */ void FlutterError(ExifData.Builder builder) {
            CC.IsEnabledMessageCompanion(this, builder);
        }
    }
}
