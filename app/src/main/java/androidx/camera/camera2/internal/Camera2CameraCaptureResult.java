package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CaptureResult;
import android.os.Build;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.CameraCaptureMetaData;
import androidx.camera.core.impl.CameraCaptureResult;
import androidx.camera.core.impl.TagBundle;
import androidx.camera.core.impl.utils.ExifData;
import androidx.camera.core.impl.utils.LongRational;
import com.dynatrace.android.agent.AdkSettings;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class Camera2CameraCaptureResult implements CameraCaptureResult {
    private final TagBundle IsEnabledMessage;
    private final CaptureResult IsEnabledMessageCompanion;

    public Camera2CameraCaptureResult(TagBundle tagBundle, CaptureResult captureResult) {
        this.IsEnabledMessage = tagBundle;
        this.IsEnabledMessageCompanion = captureResult;
    }

    @Override // androidx.camera.core.impl.CameraCaptureResult
    public final CameraCaptureMetaData.AfMode IsEnabledMessageCompanion() {
        Integer num = (Integer) this.IsEnabledMessageCompanion.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return CameraCaptureMetaData.AfMode.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2) {
                return CameraCaptureMetaData.AfMode.ON_MANUAL_AUTO;
            }
            if (iIntValue == 3 || iIntValue == 4) {
                return CameraCaptureMetaData.AfMode.ON_CONTINUOUS_AUTO;
            }
            if (iIntValue != 5) {
                Logger.FlutterError();
                return CameraCaptureMetaData.AfMode.UNKNOWN;
            }
        }
        return CameraCaptureMetaData.AfMode.OFF;
    }

    @Override // androidx.camera.core.impl.CameraCaptureResult
    public final CameraCaptureMetaData.AfState IsEnabledMessage() {
        Integer num = (Integer) this.IsEnabledMessageCompanion.get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return CameraCaptureMetaData.AfState.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                break;
            case 1:
            case 3:
                break;
            case 2:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            default:
                Logger.FlutterError();
                break;
        }
        return CameraCaptureMetaData.AfState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.CameraCaptureResult
    public final CameraCaptureMetaData.AeState FlutterError() {
        Integer num = (Integer) this.IsEnabledMessageCompanion.get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return CameraCaptureMetaData.AeState.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return CameraCaptureMetaData.AeState.INACTIVE;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return CameraCaptureMetaData.AeState.CONVERGED;
            }
            if (iIntValue == 3) {
                return CameraCaptureMetaData.AeState.LOCKED;
            }
            if (iIntValue == 4) {
                return CameraCaptureMetaData.AeState.FLASH_REQUIRED;
            }
            if (iIntValue != 5) {
                Logger.FlutterError();
                return CameraCaptureMetaData.AeState.UNKNOWN;
            }
        }
        return CameraCaptureMetaData.AeState.SEARCHING;
    }

    @Override // androidx.camera.core.impl.CameraCaptureResult
    public final CameraCaptureMetaData.AwbState ColorUtils() {
        Integer num = (Integer) this.IsEnabledMessageCompanion.get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return CameraCaptureMetaData.AwbState.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return CameraCaptureMetaData.AwbState.INACTIVE;
        }
        if (iIntValue == 1) {
            return CameraCaptureMetaData.AwbState.METERING;
        }
        if (iIntValue == 2) {
            return CameraCaptureMetaData.AwbState.CONVERGED;
        }
        if (iIntValue == 3) {
            return CameraCaptureMetaData.AwbState.LOCKED;
        }
        Logger.FlutterError();
        return CameraCaptureMetaData.AwbState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.CameraCaptureResult
    public final CameraCaptureMetaData.FlashState ColorUtilsCompanion() {
        Integer num = (Integer) this.IsEnabledMessageCompanion.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return CameraCaptureMetaData.FlashState.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return CameraCaptureMetaData.FlashState.NONE;
        }
        if (iIntValue == 2) {
            return CameraCaptureMetaData.FlashState.READY;
        }
        if (iIntValue == 3 || iIntValue == 4) {
            return CameraCaptureMetaData.FlashState.FIRED;
        }
        Logger.FlutterError();
        return CameraCaptureMetaData.FlashState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.CameraCaptureResult
    public final long ToggleMessageCompanion() {
        Long l = (Long) this.IsEnabledMessageCompanion.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l == null) {
            return -1L;
        }
        return l.longValue();
    }

    @Override // androidx.camera.core.impl.CameraCaptureResult
    public final void FlutterError(ExifData.Builder builder) {
        String str;
        Integer num;
        CameraCaptureResult.CC.IsEnabledMessageCompanion(this, builder);
        Rect rect = (Rect) this.IsEnabledMessageCompanion.get(CaptureResult.SCALER_CROP_REGION);
        if (rect != null) {
            builder.ColorUtils("ImageWidth", String.valueOf(rect.width())).ColorUtils("ImageLength", String.valueOf(rect.height()));
        }
        Integer num2 = (Integer) this.IsEnabledMessageCompanion.get(CaptureResult.JPEG_ORIENTATION);
        if (num2 != null) {
            builder.FlutterError(num2.intValue());
        }
        if (((Long) this.IsEnabledMessageCompanion.get(CaptureResult.SENSOR_EXPOSURE_TIME)) != null) {
            builder.ColorUtils("ExposureTime", String.valueOf(r0.longValue() / TimeUnit.SECONDS.toNanos(1L)));
        }
        Float f = (Float) this.IsEnabledMessageCompanion.get(CaptureResult.LENS_APERTURE);
        if (f != null) {
            builder.ColorUtils("FNumber", String.valueOf(f.floatValue()));
        }
        Integer numValueOf = (Integer) this.IsEnabledMessageCompanion.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            if (Build.VERSION.SDK_INT >= 24 && (num = (Integer) this.IsEnabledMessageCompanion.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST)) != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (num.intValue() / 100.0f)));
            }
            builder.ColorUtils("SensitivityType", "3").ColorUtils("PhotographicSensitivity", String.valueOf(Math.min(65535, numValueOf.intValue())));
        }
        Float f2 = (Float) this.IsEnabledMessageCompanion.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f2 != null) {
            builder.ColorUtils("FocalLength", new LongRational((long) (f2.floatValue() * 1000.0f), 1000L).toString());
        }
        Integer num3 = (Integer) this.IsEnabledMessageCompanion.get(CaptureResult.CONTROL_AWB_MODE);
        if (num3 != null) {
            ExifData.WhiteBalanceMode whiteBalanceMode = ExifData.WhiteBalanceMode.AUTO;
            if (num3.intValue() == 0) {
                whiteBalanceMode = ExifData.WhiteBalanceMode.MANUAL;
            }
            int i = ExifData.AnonymousClass1.ColorUtils[whiteBalanceMode.ordinal()];
            if (i == 1) {
                str = AdkSettings.PLATFORM_TYPE_MOBILE;
            } else {
                str = i != 2 ? null : "1";
            }
            builder.ColorUtils("WhiteBalance", str);
        }
    }

    @Override // androidx.camera.core.impl.CameraCaptureResult
    public final TagBundle Messages_gKt() {
        return this.IsEnabledMessage;
    }
}
