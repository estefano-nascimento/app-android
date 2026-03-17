package io.flutter.plugins.camera;

import android.util.Log;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugins.camera.Messages;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes10.dex */
public class Messages {

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.METHOD})
    @Retention(RetentionPolicy.CLASS)
    @interface CanIgnoreReturnValue {
    }

    public interface NullableResult<T> {
        void error(Throwable th);

        void success(T t);
    }

    public interface Result<T> {
        void error(Throwable th);

        void success(T t);
    }

    public interface VoidResult {
        void error(Throwable th);

        void success();
    }

    public static class FlutterError extends RuntimeException {
        public final String code;
        public final Object details;

        public FlutterError(String str, String str2, Object obj) {
            super(str2);
            this.code = str;
            this.details = obj;
        }
    }

    protected static ArrayList<Object> wrapError(Throwable th) {
        ArrayList<Object> arrayList = new ArrayList<>(3);
        if (th instanceof FlutterError) {
            FlutterError flutterError = (FlutterError) th;
            arrayList.add(flutterError.code);
            arrayList.add(flutterError.getMessage());
            arrayList.add(flutterError.details);
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            StringBuilder sb = new StringBuilder("Cause: ");
            sb.append(th.getCause());
            sb.append(", Stacktrace: ");
            sb.append(Log.getStackTraceString(th));
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    protected static FlutterError createConnectionError(String str) {
        StringBuilder sb = new StringBuilder("Unable to establish connection on channel: ");
        sb.append(str);
        sb.append(".");
        return new FlutterError("channel-error", sb.toString(), "");
    }

    public enum PlatformCameraLensDirection {
        FRONT(0),
        BACK(1),
        EXTERNAL(2);

        final int index;

        PlatformCameraLensDirection(int i) {
            this.index = i;
        }
    }

    public enum PlatformDeviceOrientation {
        PORTRAIT_UP(0),
        PORTRAIT_DOWN(1),
        LANDSCAPE_LEFT(2),
        LANDSCAPE_RIGHT(3);

        final int index;

        PlatformDeviceOrientation(int i) {
            this.index = i;
        }
    }

    public enum PlatformExposureMode {
        AUTO(0),
        LOCKED(1);

        final int index;

        PlatformExposureMode(int i) {
            this.index = i;
        }
    }

    public enum PlatformFocusMode {
        AUTO(0),
        LOCKED(1);

        final int index;

        PlatformFocusMode(int i) {
            this.index = i;
        }
    }

    public enum PlatformResolutionPreset {
        LOW(0),
        MEDIUM(1),
        HIGH(2),
        VERY_HIGH(3),
        ULTRA_HIGH(4),
        MAX(5);

        final int index;

        PlatformResolutionPreset(int i) {
            this.index = i;
        }
    }

    public enum PlatformImageFormatGroup {
        YUV420(0),
        JPEG(1),
        NV21(2);

        final int index;

        PlatformImageFormatGroup(int i) {
            this.index = i;
        }
    }

    public enum PlatformFlashMode {
        OFF(0),
        AUTO(1),
        ALWAYS(2),
        TORCH(3);

        final int index;

        PlatformFlashMode(int i) {
            this.index = i;
        }
    }

    public static final class PlatformCameraDescription {
        private PlatformCameraLensDirection lensDirection;
        private String name;
        private Long sensorOrientation;

        public final void setName(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"name\" is null.");
            }
            this.name = str;
        }

        public final void setLensDirection(PlatformCameraLensDirection platformCameraLensDirection) {
            if (platformCameraLensDirection == null) {
                throw new IllegalStateException("Nonnull field \"lensDirection\" is null.");
            }
            this.lensDirection = platformCameraLensDirection;
        }

        public final void setSensorOrientation(Long l) {
            if (l == null) {
                throw new IllegalStateException("Nonnull field \"sensorOrientation\" is null.");
            }
            this.sensorOrientation = l;
        }

        PlatformCameraDescription() {
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            PlatformCameraDescription platformCameraDescription = (PlatformCameraDescription) obj;
            return this.name.equals(platformCameraDescription.name) && this.lensDirection.equals(platformCameraDescription.lensDirection) && this.sensorOrientation.equals(platformCameraDescription.sensorOrientation);
        }

        public final int hashCode() {
            return Objects.hash(this.name, this.lensDirection, this.sensorOrientation);
        }

        public static final class Builder {
            private PlatformCameraLensDirection lensDirection;
            private String name;
            private Long sensorOrientation;

            public final PlatformCameraDescription build() {
                PlatformCameraDescription platformCameraDescription = new PlatformCameraDescription();
                platformCameraDescription.setName(this.name);
                platformCameraDescription.setLensDirection(this.lensDirection);
                platformCameraDescription.setSensorOrientation(this.sensorOrientation);
                return platformCameraDescription;
            }

            public final Builder setSensorOrientation(Long l) {
                this.sensorOrientation = l;
                return this;
            }

            public final Builder setName(String str) {
                this.name = str;
                return this;
            }

            public final Builder setLensDirection(PlatformCameraLensDirection platformCameraLensDirection) {
                this.lensDirection = platformCameraLensDirection;
                return this;
            }
        }

        final ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(3);
            arrayList.add(this.name);
            arrayList.add(this.lensDirection);
            arrayList.add(this.sensorOrientation);
            return arrayList;
        }

        static PlatformCameraDescription fromList(ArrayList<Object> arrayList) {
            PlatformCameraDescription platformCameraDescription = new PlatformCameraDescription();
            platformCameraDescription.setName((String) arrayList.get(0));
            platformCameraDescription.setLensDirection((PlatformCameraLensDirection) arrayList.get(1));
            platformCameraDescription.setSensorOrientation((Long) arrayList.get(2));
            return platformCameraDescription;
        }

        public final Long getSensorOrientation() {
            return this.sensorOrientation;
        }

        public final String getName() {
            return this.name;
        }

        public final PlatformCameraLensDirection getLensDirection() {
            return this.lensDirection;
        }
    }

    public static final class PlatformCameraState {
        private PlatformExposureMode exposureMode;
        private Boolean exposurePointSupported;
        private PlatformFocusMode focusMode;
        private Boolean focusPointSupported;
        private PlatformSize previewSize;

        public final void setPreviewSize(PlatformSize platformSize) {
            if (platformSize == null) {
                throw new IllegalStateException("Nonnull field \"previewSize\" is null.");
            }
            this.previewSize = platformSize;
        }

        public final void setExposureMode(PlatformExposureMode platformExposureMode) {
            if (platformExposureMode == null) {
                throw new IllegalStateException("Nonnull field \"exposureMode\" is null.");
            }
            this.exposureMode = platformExposureMode;
        }

        public final void setFocusMode(PlatformFocusMode platformFocusMode) {
            if (platformFocusMode == null) {
                throw new IllegalStateException("Nonnull field \"focusMode\" is null.");
            }
            this.focusMode = platformFocusMode;
        }

        public final void setExposurePointSupported(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"exposurePointSupported\" is null.");
            }
            this.exposurePointSupported = bool;
        }

        public final void setFocusPointSupported(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"focusPointSupported\" is null.");
            }
            this.focusPointSupported = bool;
        }

        PlatformCameraState() {
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            PlatformCameraState platformCameraState = (PlatformCameraState) obj;
            return this.previewSize.equals(platformCameraState.previewSize) && this.exposureMode.equals(platformCameraState.exposureMode) && this.focusMode.equals(platformCameraState.focusMode) && this.exposurePointSupported.equals(platformCameraState.exposurePointSupported) && this.focusPointSupported.equals(platformCameraState.focusPointSupported);
        }

        public final int hashCode() {
            return Objects.hash(this.previewSize, this.exposureMode, this.focusMode, this.exposurePointSupported, this.focusPointSupported);
        }

        public static final class Builder {
            private PlatformExposureMode exposureMode;
            private Boolean exposurePointSupported;
            private PlatformFocusMode focusMode;
            private Boolean focusPointSupported;
            private PlatformSize previewSize;

            public final PlatformCameraState build() {
                PlatformCameraState platformCameraState = new PlatformCameraState();
                platformCameraState.setPreviewSize(this.previewSize);
                platformCameraState.setExposureMode(this.exposureMode);
                platformCameraState.setFocusMode(this.focusMode);
                platformCameraState.setExposurePointSupported(this.exposurePointSupported);
                platformCameraState.setFocusPointSupported(this.focusPointSupported);
                return platformCameraState;
            }

            public final Builder setPreviewSize(PlatformSize platformSize) {
                this.previewSize = platformSize;
                return this;
            }

            public final Builder setFocusPointSupported(Boolean bool) {
                this.focusPointSupported = bool;
                return this;
            }

            public final Builder setFocusMode(PlatformFocusMode platformFocusMode) {
                this.focusMode = platformFocusMode;
                return this;
            }

            public final Builder setExposurePointSupported(Boolean bool) {
                this.exposurePointSupported = bool;
                return this;
            }

            public final Builder setExposureMode(PlatformExposureMode platformExposureMode) {
                this.exposureMode = platformExposureMode;
                return this;
            }
        }

        final ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(5);
            arrayList.add(this.previewSize);
            arrayList.add(this.exposureMode);
            arrayList.add(this.focusMode);
            arrayList.add(this.exposurePointSupported);
            arrayList.add(this.focusPointSupported);
            return arrayList;
        }

        static PlatformCameraState fromList(ArrayList<Object> arrayList) {
            PlatformCameraState platformCameraState = new PlatformCameraState();
            platformCameraState.setPreviewSize((PlatformSize) arrayList.get(0));
            platformCameraState.setExposureMode((PlatformExposureMode) arrayList.get(1));
            platformCameraState.setFocusMode((PlatformFocusMode) arrayList.get(2));
            platformCameraState.setExposurePointSupported((Boolean) arrayList.get(3));
            platformCameraState.setFocusPointSupported((Boolean) arrayList.get(4));
            return platformCameraState;
        }

        public final PlatformSize getPreviewSize() {
            return this.previewSize;
        }

        public final Boolean getFocusPointSupported() {
            return this.focusPointSupported;
        }

        public final PlatformFocusMode getFocusMode() {
            return this.focusMode;
        }

        public final Boolean getExposurePointSupported() {
            return this.exposurePointSupported;
        }

        public final PlatformExposureMode getExposureMode() {
            return this.exposureMode;
        }
    }

    public static final class PlatformSize {
        private Double height;
        private Double width;

        public final void setWidth(Double d) {
            if (d == null) {
                throw new IllegalStateException("Nonnull field \"width\" is null.");
            }
            this.width = d;
        }

        public final void setHeight(Double d) {
            if (d == null) {
                throw new IllegalStateException("Nonnull field \"height\" is null.");
            }
            this.height = d;
        }

        PlatformSize() {
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            PlatformSize platformSize = (PlatformSize) obj;
            return this.width.equals(platformSize.width) && this.height.equals(platformSize.height);
        }

        public final int hashCode() {
            return Objects.hash(this.width, this.height);
        }

        public static final class Builder {
            private Double height;
            private Double width;

            public final PlatformSize build() {
                PlatformSize platformSize = new PlatformSize();
                platformSize.setWidth(this.width);
                platformSize.setHeight(this.height);
                return platformSize;
            }

            public final Builder setWidth(Double d) {
                this.width = d;
                return this;
            }

            public final Builder setHeight(Double d) {
                this.height = d;
                return this;
            }
        }

        final ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            arrayList.add(this.width);
            arrayList.add(this.height);
            return arrayList;
        }

        static PlatformSize fromList(ArrayList<Object> arrayList) {
            PlatformSize platformSize = new PlatformSize();
            platformSize.setWidth((Double) arrayList.get(0));
            platformSize.setHeight((Double) arrayList.get(1));
            return platformSize;
        }

        public final Double getWidth() {
            return this.width;
        }

        public final Double getHeight() {
            return this.height;
        }
    }

    public static final class PlatformPoint {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private Double f258x;
        private Double y;

        public final void setX(Double d) {
            if (d == null) {
                throw new IllegalStateException("Nonnull field \"x\" is null.");
            }
            this.f258x = d;
        }

        public final void setY(Double d) {
            if (d == null) {
                throw new IllegalStateException("Nonnull field \"y\" is null.");
            }
            this.y = d;
        }

        PlatformPoint() {
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            PlatformPoint platformPoint = (PlatformPoint) obj;
            return this.f258x.equals(platformPoint.f258x) && this.y.equals(platformPoint.y);
        }

        public final int hashCode() {
            return Objects.hash(this.f258x, this.y);
        }

        public static final class Builder {

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private Double f259x;
            private Double y;

            public final PlatformPoint build() {
                PlatformPoint platformPoint = new PlatformPoint();
                platformPoint.setX(this.f259x);
                platformPoint.setY(this.y);
                return platformPoint;
            }

            public final Builder setY(Double d) {
                this.y = d;
                return this;
            }

            public final Builder setX(Double d) {
                this.f259x = d;
                return this;
            }
        }

        final ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            arrayList.add(this.f258x);
            arrayList.add(this.y);
            return arrayList;
        }

        static PlatformPoint fromList(ArrayList<Object> arrayList) {
            PlatformPoint platformPoint = new PlatformPoint();
            platformPoint.setX((Double) arrayList.get(0));
            platformPoint.setY((Double) arrayList.get(1));
            return platformPoint;
        }

        public final Double getY() {
            return this.y;
        }

        public final Double getX() {
            return this.f258x;
        }
    }

    public static final class PlatformMediaSettings {
        private Long audioBitrate;
        private Boolean enableAudio;
        private Long fps;
        private PlatformResolutionPreset resolutionPreset;
        private Long videoBitrate;

        public final void setResolutionPreset(PlatformResolutionPreset platformResolutionPreset) {
            if (platformResolutionPreset == null) {
                throw new IllegalStateException("Nonnull field \"resolutionPreset\" is null.");
            }
            this.resolutionPreset = platformResolutionPreset;
        }

        public final void setEnableAudio(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"enableAudio\" is null.");
            }
            this.enableAudio = bool;
        }

        PlatformMediaSettings() {
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            PlatformMediaSettings platformMediaSettings = (PlatformMediaSettings) obj;
            return this.resolutionPreset.equals(platformMediaSettings.resolutionPreset) && Objects.equals(this.fps, platformMediaSettings.fps) && Objects.equals(this.videoBitrate, platformMediaSettings.videoBitrate) && Objects.equals(this.audioBitrate, platformMediaSettings.audioBitrate) && this.enableAudio.equals(platformMediaSettings.enableAudio);
        }

        public final int hashCode() {
            return Objects.hash(this.resolutionPreset, this.fps, this.videoBitrate, this.audioBitrate, this.enableAudio);
        }

        public static final class Builder {
            private Long audioBitrate;
            private Boolean enableAudio;
            private Long fps;
            private PlatformResolutionPreset resolutionPreset;
            private Long videoBitrate;

            public final PlatformMediaSettings build() {
                PlatformMediaSettings platformMediaSettings = new PlatformMediaSettings();
                platformMediaSettings.setResolutionPreset(this.resolutionPreset);
                platformMediaSettings.setFps(this.fps);
                platformMediaSettings.setVideoBitrate(this.videoBitrate);
                platformMediaSettings.setAudioBitrate(this.audioBitrate);
                platformMediaSettings.setEnableAudio(this.enableAudio);
                return platformMediaSettings;
            }

            public final Builder setVideoBitrate(Long l) {
                this.videoBitrate = l;
                return this;
            }

            public final Builder setResolutionPreset(PlatformResolutionPreset platformResolutionPreset) {
                this.resolutionPreset = platformResolutionPreset;
                return this;
            }

            public final Builder setFps(Long l) {
                this.fps = l;
                return this;
            }

            public final Builder setEnableAudio(Boolean bool) {
                this.enableAudio = bool;
                return this;
            }

            public final Builder setAudioBitrate(Long l) {
                this.audioBitrate = l;
                return this;
            }
        }

        final ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(5);
            arrayList.add(this.resolutionPreset);
            arrayList.add(this.fps);
            arrayList.add(this.videoBitrate);
            arrayList.add(this.audioBitrate);
            arrayList.add(this.enableAudio);
            return arrayList;
        }

        static PlatformMediaSettings fromList(ArrayList<Object> arrayList) {
            PlatformMediaSettings platformMediaSettings = new PlatformMediaSettings();
            platformMediaSettings.setResolutionPreset((PlatformResolutionPreset) arrayList.get(0));
            platformMediaSettings.setFps((Long) arrayList.get(1));
            platformMediaSettings.setVideoBitrate((Long) arrayList.get(2));
            platformMediaSettings.setAudioBitrate((Long) arrayList.get(3));
            platformMediaSettings.setEnableAudio((Boolean) arrayList.get(4));
            return platformMediaSettings;
        }

        public final void setVideoBitrate(Long l) {
            this.videoBitrate = l;
        }

        public final void setFps(Long l) {
            this.fps = l;
        }

        public final void setAudioBitrate(Long l) {
            this.audioBitrate = l;
        }

        public final Long getVideoBitrate() {
            return this.videoBitrate;
        }

        public final PlatformResolutionPreset getResolutionPreset() {
            return this.resolutionPreset;
        }

        public final Long getFps() {
            return this.fps;
        }

        public final Boolean getEnableAudio() {
            return this.enableAudio;
        }

        public final Long getAudioBitrate() {
            return this.audioBitrate;
        }
    }

    static class PigeonCodec extends StandardMessageCodec {
        public static final PigeonCodec INSTANCE = new PigeonCodec();

        private PigeonCodec() {
        }

        @Override // io.flutter.plugin.common.StandardMessageCodec
        public Object readValueOfType(byte b, ByteBuffer byteBuffer) {
            switch (b) {
                case -127:
                    Object value = readValue(byteBuffer);
                    if (value == null) {
                        return null;
                    }
                    return PlatformCameraLensDirection.values()[((Long) value).intValue()];
                case -126:
                    Object value2 = readValue(byteBuffer);
                    if (value2 == null) {
                        return null;
                    }
                    return PlatformDeviceOrientation.values()[((Long) value2).intValue()];
                case -125:
                    Object value3 = readValue(byteBuffer);
                    if (value3 == null) {
                        return null;
                    }
                    return PlatformExposureMode.values()[((Long) value3).intValue()];
                case -124:
                    Object value4 = readValue(byteBuffer);
                    if (value4 == null) {
                        return null;
                    }
                    return PlatformFocusMode.values()[((Long) value4).intValue()];
                case -123:
                    Object value5 = readValue(byteBuffer);
                    if (value5 == null) {
                        return null;
                    }
                    return PlatformResolutionPreset.values()[((Long) value5).intValue()];
                case -122:
                    Object value6 = readValue(byteBuffer);
                    if (value6 == null) {
                        return null;
                    }
                    return PlatformImageFormatGroup.values()[((Long) value6).intValue()];
                case -121:
                    Object value7 = readValue(byteBuffer);
                    if (value7 == null) {
                        return null;
                    }
                    return PlatformFlashMode.values()[((Long) value7).intValue()];
                case -120:
                    return PlatformCameraDescription.fromList((ArrayList) readValue(byteBuffer));
                case -119:
                    return PlatformCameraState.fromList((ArrayList) readValue(byteBuffer));
                case -118:
                    return PlatformSize.fromList((ArrayList) readValue(byteBuffer));
                case -117:
                    return PlatformPoint.fromList((ArrayList) readValue(byteBuffer));
                case PaymentManager.ERROR_SPAY_RESET /* -116 */:
                    return PlatformMediaSettings.fromList((ArrayList) readValue(byteBuffer));
                default:
                    return super.readValueOfType(b, byteBuffer);
            }
        }

        @Override // io.flutter.plugin.common.StandardMessageCodec
        public void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) throws IOException {
            if (obj instanceof PlatformCameraLensDirection) {
                byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_AC3);
                writeValue(byteArrayOutputStream, obj != null ? Integer.valueOf(((PlatformCameraLensDirection) obj).index) : null);
                return;
            }
            if (obj instanceof PlatformDeviceOrientation) {
                byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
                writeValue(byteArrayOutputStream, obj != null ? Integer.valueOf(((PlatformDeviceOrientation) obj).index) : null);
                return;
            }
            if (obj instanceof PlatformExposureMode) {
                byteArrayOutputStream.write(131);
                writeValue(byteArrayOutputStream, obj != null ? Integer.valueOf(((PlatformExposureMode) obj).index) : null);
                return;
            }
            if (obj instanceof PlatformFocusMode) {
                byteArrayOutputStream.write(132);
                writeValue(byteArrayOutputStream, obj != null ? Integer.valueOf(((PlatformFocusMode) obj).index) : null);
                return;
            }
            if (obj instanceof PlatformResolutionPreset) {
                byteArrayOutputStream.write(133);
                writeValue(byteArrayOutputStream, obj != null ? Integer.valueOf(((PlatformResolutionPreset) obj).index) : null);
                return;
            }
            if (obj instanceof PlatformImageFormatGroup) {
                byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO);
                writeValue(byteArrayOutputStream, obj != null ? Integer.valueOf(((PlatformImageFormatGroup) obj).index) : null);
                return;
            }
            if (obj instanceof PlatformFlashMode) {
                byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_E_AC3);
                writeValue(byteArrayOutputStream, obj != null ? Integer.valueOf(((PlatformFlashMode) obj).index) : null);
                return;
            }
            if (obj instanceof PlatformCameraDescription) {
                byteArrayOutputStream.write(136);
                writeValue(byteArrayOutputStream, ((PlatformCameraDescription) obj).toList());
                return;
            }
            if (obj instanceof PlatformCameraState) {
                byteArrayOutputStream.write(137);
                writeValue(byteArrayOutputStream, ((PlatformCameraState) obj).toList());
                return;
            }
            if (obj instanceof PlatformSize) {
                byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_DTS);
                writeValue(byteArrayOutputStream, ((PlatformSize) obj).toList());
            } else if (obj instanceof PlatformPoint) {
                byteArrayOutputStream.write(139);
                writeValue(byteArrayOutputStream, ((PlatformPoint) obj).toList());
            } else if (obj instanceof PlatformMediaSettings) {
                byteArrayOutputStream.write(140);
                writeValue(byteArrayOutputStream, ((PlatformMediaSettings) obj).toList());
            } else {
                super.writeValue(byteArrayOutputStream, obj);
            }
        }
    }

    public interface CameraApi {
        void create(String str, PlatformMediaSettings platformMediaSettings, Result<Long> result);

        void dispose();

        List<PlatformCameraDescription> getAvailableCameras();

        Double getExposureOffsetStepSize();

        Double getMaxExposureOffset();

        Double getMaxZoomLevel();

        Double getMinExposureOffset();

        Double getMinZoomLevel();

        void initialize(PlatformImageFormatGroup platformImageFormatGroup);

        void lockCaptureOrientation(PlatformDeviceOrientation platformDeviceOrientation);

        void pausePreview();

        void pauseVideoRecording();

        void resumePreview();

        void resumeVideoRecording();

        void setDescriptionWhileRecording(String str);

        void setExposureMode(PlatformExposureMode platformExposureMode, VoidResult voidResult);

        void setExposureOffset(Double d, Result<Double> result);

        void setExposurePoint(PlatformPoint platformPoint, VoidResult voidResult);

        void setFlashMode(PlatformFlashMode platformFlashMode, VoidResult voidResult);

        void setFocusMode(PlatformFocusMode platformFocusMode);

        void setFocusPoint(PlatformPoint platformPoint, VoidResult voidResult);

        void setZoomLevel(Double d, VoidResult voidResult);

        void startImageStream();

        void startVideoRecording(Boolean bool);

        void stopImageStream();

        String stopVideoRecording();

        void takePicture(Result<String> result);

        void unlockCaptureOrientation();

        /* JADX INFO: renamed from: io.flutter.plugins.camera.Messages$CameraApi$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static MessageCodec<Object> getCodec() {
                return PigeonCodec.INSTANCE;
            }

            public static void setUp(BinaryMessenger binaryMessenger, CameraApi cameraApi) {
                setUp(binaryMessenger, "", cameraApi);
            }

            public static void setUp(BinaryMessenger binaryMessenger, String str, final CameraApi cameraApi) {
                String string;
                if (str.isEmpty()) {
                    string = "";
                } else {
                    StringBuilder sb = new StringBuilder(".");
                    sb.append(str);
                    string = sb.toString();
                }
                StringBuilder sb2 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.getAvailableCameras");
                sb2.append(string);
                BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, sb2.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda0
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$0(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel.setMessageHandler(null);
                }
                StringBuilder sb3 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.create");
                sb3.append(string);
                BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, sb3.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda2
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$1(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel2.setMessageHandler(null);
                }
                StringBuilder sb4 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.initialize");
                sb4.append(string);
                BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, sb4.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda12
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$2(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel3.setMessageHandler(null);
                }
                StringBuilder sb5 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.dispose");
                sb5.append(string);
                BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, sb5.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda13
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$3(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel4.setMessageHandler(null);
                }
                StringBuilder sb6 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.lockCaptureOrientation");
                sb6.append(string);
                BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, sb6.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda14
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$4(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel5.setMessageHandler(null);
                }
                StringBuilder sb7 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.unlockCaptureOrientation");
                sb7.append(string);
                BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, sb7.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda15
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$5(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel6.setMessageHandler(null);
                }
                StringBuilder sb8 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.takePicture");
                sb8.append(string);
                BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, sb8.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda16
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$6(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel7.setMessageHandler(null);
                }
                StringBuilder sb9 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.startVideoRecording");
                sb9.append(string);
                BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, sb9.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda17
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$7(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel8.setMessageHandler(null);
                }
                StringBuilder sb10 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.stopVideoRecording");
                sb10.append(string);
                BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, sb10.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda18
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$8(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel9.setMessageHandler(null);
                }
                StringBuilder sb11 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.pauseVideoRecording");
                sb11.append(string);
                BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, sb11.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda19
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$9(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel10.setMessageHandler(null);
                }
                StringBuilder sb12 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.resumeVideoRecording");
                sb12.append(string);
                BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, sb12.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel11.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda11
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$10(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel11.setMessageHandler(null);
                }
                StringBuilder sb13 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.startImageStream");
                sb13.append(string);
                BasicMessageChannel basicMessageChannel12 = new BasicMessageChannel(binaryMessenger, sb13.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel12.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda20
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$11(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel12.setMessageHandler(null);
                }
                StringBuilder sb14 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.stopImageStream");
                sb14.append(string);
                BasicMessageChannel basicMessageChannel13 = new BasicMessageChannel(binaryMessenger, sb14.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel13.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda21
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$12(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel13.setMessageHandler(null);
                }
                StringBuilder sb15 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.setFlashMode");
                sb15.append(string);
                BasicMessageChannel basicMessageChannel14 = new BasicMessageChannel(binaryMessenger, sb15.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel14.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda22
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$13(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel14.setMessageHandler(null);
                }
                StringBuilder sb16 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.setExposureMode");
                sb16.append(string);
                BasicMessageChannel basicMessageChannel15 = new BasicMessageChannel(binaryMessenger, sb16.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel15.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda23
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$14(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel15.setMessageHandler(null);
                }
                StringBuilder sb17 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.setExposurePoint");
                sb17.append(string);
                BasicMessageChannel basicMessageChannel16 = new BasicMessageChannel(binaryMessenger, sb17.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel16.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda24
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$15(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel16.setMessageHandler(null);
                }
                StringBuilder sb18 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.getMinExposureOffset");
                sb18.append(string);
                BasicMessageChannel basicMessageChannel17 = new BasicMessageChannel(binaryMessenger, sb18.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel17.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda25
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$16(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel17.setMessageHandler(null);
                }
                StringBuilder sb19 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.getMaxExposureOffset");
                sb19.append(string);
                BasicMessageChannel basicMessageChannel18 = new BasicMessageChannel(binaryMessenger, sb19.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel18.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda26
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$17(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel18.setMessageHandler(null);
                }
                StringBuilder sb20 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.getExposureOffsetStepSize");
                sb20.append(string);
                BasicMessageChannel basicMessageChannel19 = new BasicMessageChannel(binaryMessenger, sb20.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel19.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda27
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$18(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel19.setMessageHandler(null);
                }
                StringBuilder sb21 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.setExposureOffset");
                sb21.append(string);
                BasicMessageChannel basicMessageChannel20 = new BasicMessageChannel(binaryMessenger, sb21.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel20.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda1
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$19(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel20.setMessageHandler(null);
                }
                StringBuilder sb22 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.setFocusMode");
                sb22.append(string);
                BasicMessageChannel basicMessageChannel21 = new BasicMessageChannel(binaryMessenger, sb22.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel21.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda3
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$20(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel21.setMessageHandler(null);
                }
                StringBuilder sb23 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.setFocusPoint");
                sb23.append(string);
                BasicMessageChannel basicMessageChannel22 = new BasicMessageChannel(binaryMessenger, sb23.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel22.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda4
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$21(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel22.setMessageHandler(null);
                }
                StringBuilder sb24 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.getMaxZoomLevel");
                sb24.append(string);
                BasicMessageChannel basicMessageChannel23 = new BasicMessageChannel(binaryMessenger, sb24.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel23.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda5
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$22(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel23.setMessageHandler(null);
                }
                StringBuilder sb25 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.getMinZoomLevel");
                sb25.append(string);
                BasicMessageChannel basicMessageChannel24 = new BasicMessageChannel(binaryMessenger, sb25.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel24.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda6
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$23(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel24.setMessageHandler(null);
                }
                StringBuilder sb26 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.setZoomLevel");
                sb26.append(string);
                BasicMessageChannel basicMessageChannel25 = new BasicMessageChannel(binaryMessenger, sb26.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel25.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda7
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$24(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel25.setMessageHandler(null);
                }
                StringBuilder sb27 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.pausePreview");
                sb27.append(string);
                BasicMessageChannel basicMessageChannel26 = new BasicMessageChannel(binaryMessenger, sb27.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel26.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda8
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$25(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel26.setMessageHandler(null);
                }
                StringBuilder sb28 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.resumePreview");
                sb28.append(string);
                BasicMessageChannel basicMessageChannel27 = new BasicMessageChannel(binaryMessenger, sb28.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel27.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda9
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$26(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel27.setMessageHandler(null);
                }
                StringBuilder sb29 = new StringBuilder("dev.flutter.pigeon.camera_android.CameraApi.setDescriptionWhileRecording");
                sb29.append(string);
                BasicMessageChannel basicMessageChannel28 = new BasicMessageChannel(binaryMessenger, sb29.toString(), getCodec());
                if (cameraApi != null) {
                    basicMessageChannel28.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.Messages$CameraApi$$ExternalSyntheticLambda10
                        @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.CameraApi.CC.lambda$setUp$27(cameraApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel28.setMessageHandler(null);
                }
            }

            public static /* synthetic */ void lambda$setUp$0(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
                ArrayList<Object> arrayList = new ArrayList<>();
                try {
                    arrayList.add(0, cameraApi.getAvailableCameras());
                } catch (Throwable th) {
                    arrayList = Messages.wrapError(th);
                }
                reply.reply(arrayList);
            }

            public static /* synthetic */ void lambda$setUp$1(CameraApi cameraApi, Object obj, final BasicMessageChannel.Reply reply) {
                final ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = (ArrayList) obj;
                cameraApi.create((String) arrayList2.get(0), (PlatformMediaSettings) arrayList2.get(1), new Result<Long>() { // from class: io.flutter.plugins.camera.Messages.CameraApi.1
                    @Override // io.flutter.plugins.camera.Messages.Result
                    public void success(Long l) {
                        arrayList.add(0, l);
                        reply.reply(arrayList);
                    }

                    @Override // io.flutter.plugins.camera.Messages.Result
                    public void error(Throwable th) {
                        reply.reply(Messages.wrapError(th));
                    }
                });
            }

            public static /* synthetic */ void lambda$setUp$2(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
                ArrayList<Object> arrayList = new ArrayList<>();
                try {
                    cameraApi.initialize((PlatformImageFormatGroup) ((ArrayList) obj).get(0));
                    arrayList.add(0, null);
                } catch (Throwable th) {
                    arrayList = Messages.wrapError(th);
                }
                reply.reply(arrayList);
            }

            public static /* synthetic */ void lambda$setUp$3(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
                ArrayList<Object> arrayList = new ArrayList<>();
                try {
                    cameraApi.dispose();
                    arrayList.add(0, null);
                } catch (Throwable th) {
                    arrayList = Messages.wrapError(th);
                }
                reply.reply(arrayList);
            }

            public static /* synthetic */ void lambda$setUp$4(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
                ArrayList<Object> arrayList = new ArrayList<>();
                try {
                    cameraApi.lockCaptureOrientation((PlatformDeviceOrientation) ((ArrayList) obj).get(0));
                    arrayList.add(0, null);
                } catch (Throwable th) {
                    arrayList = Messages.wrapError(th);
                }
                reply.reply(arrayList);
            }

            public static /* synthetic */ void lambda$setUp$5(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
                ArrayList<Object> arrayList = new ArrayList<>();
                try {
                    cameraApi.unlockCaptureOrientation();
                    arrayList.add(0, null);
                } catch (Throwable th) {
                    arrayList = Messages.wrapError(th);
                }
                reply.reply(arrayList);
            }

            public static /* synthetic */ void lambda$setUp$6(CameraApi cameraApi, Object obj, final BasicMessageChannel.Reply reply) {
                final ArrayList arrayList = new ArrayList();
                cameraApi.takePicture(new Result<String>() { // from class: io.flutter.plugins.camera.Messages.CameraApi.2
                    @Override // io.flutter.plugins.camera.Messages.Result
                    public void success(String str) {
                        arrayList.add(0, str);
                        reply.reply(arrayList);
                    }

                    @Override // io.flutter.plugins.camera.Messages.Result
                    public void error(Throwable th) {
                        reply.reply(Messages.wrapError(th));
                    }
                });
            }

            public static /* synthetic */ void lambda$setUp$7(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
                ArrayList<Object> arrayList = new ArrayList<>();
                try {
                    cameraApi.startVideoRecording((Boolean) ((ArrayList) obj).get(0));
                    arrayList.add(0, null);
                } catch (Throwable th) {
                    arrayList = Messages.wrapError(th);
                }
                reply.reply(arrayList);
            }

            public static /* synthetic */ void lambda$setUp$8(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
                ArrayList<Object> arrayList = new ArrayList<>();
                try {
                    arrayList.add(0, cameraApi.stopVideoRecording());
                } catch (Throwable th) {
                    arrayList = Messages.wrapError(th);
                }
                reply.reply(arrayList);
            }

            public static /* synthetic */ void lambda$setUp$9(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
                ArrayList<Object> arrayList = new ArrayList<>();
                try {
                    cameraApi.pauseVideoRecording();
                    arrayList.add(0, null);
                } catch (Throwable th) {
                    arrayList = Messages.wrapError(th);
                }
                reply.reply(arrayList);
            }

            public static /* synthetic */ void lambda$setUp$10(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
                ArrayList<Object> arrayList = new ArrayList<>();
                try {
                    cameraApi.resumeVideoRecording();
                    arrayList.add(0, null);
                } catch (Throwable th) {
                    arrayList = Messages.wrapError(th);
                }
                reply.reply(arrayList);
            }

            public static /* synthetic */ void lambda$setUp$11(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
                ArrayList<Object> arrayList = new ArrayList<>();
                try {
                    cameraApi.startImageStream();
                    arrayList.add(0, null);
                } catch (Throwable th) {
                    arrayList = Messages.wrapError(th);
                }
                reply.reply(arrayList);
            }

            public static /* synthetic */ void lambda$setUp$12(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
                ArrayList<Object> arrayList = new ArrayList<>();
                try {
                    cameraApi.stopImageStream();
                    arrayList.add(0, null);
                } catch (Throwable th) {
                    arrayList = Messages.wrapError(th);
                }
                reply.reply(arrayList);
            }

            public static /* synthetic */ void lambda$setUp$13(CameraApi cameraApi, Object obj, final BasicMessageChannel.Reply reply) {
                final ArrayList arrayList = new ArrayList();
                cameraApi.setFlashMode((PlatformFlashMode) ((ArrayList) obj).get(0), new VoidResult() { // from class: io.flutter.plugins.camera.Messages.CameraApi.3
                    @Override // io.flutter.plugins.camera.Messages.VoidResult
                    public void success() {
                        arrayList.add(0, null);
                        reply.reply(arrayList);
                    }

                    @Override // io.flutter.plugins.camera.Messages.VoidResult
                    public void error(Throwable th) {
                        reply.reply(Messages.wrapError(th));
                    }
                });
            }

            public static /* synthetic */ void lambda$setUp$14(CameraApi cameraApi, Object obj, final BasicMessageChannel.Reply reply) {
                final ArrayList arrayList = new ArrayList();
                cameraApi.setExposureMode((PlatformExposureMode) ((ArrayList) obj).get(0), new VoidResult() { // from class: io.flutter.plugins.camera.Messages.CameraApi.4
                    @Override // io.flutter.plugins.camera.Messages.VoidResult
                    public void success() {
                        arrayList.add(0, null);
                        reply.reply(arrayList);
                    }

                    @Override // io.flutter.plugins.camera.Messages.VoidResult
                    public void error(Throwable th) {
                        reply.reply(Messages.wrapError(th));
                    }
                });
            }

            public static /* synthetic */ void lambda$setUp$15(CameraApi cameraApi, Object obj, final BasicMessageChannel.Reply reply) {
                final ArrayList arrayList = new ArrayList();
                cameraApi.setExposurePoint((PlatformPoint) ((ArrayList) obj).get(0), new VoidResult() { // from class: io.flutter.plugins.camera.Messages.CameraApi.5
                    @Override // io.flutter.plugins.camera.Messages.VoidResult
                    public void success() {
                        arrayList.add(0, null);
                        reply.reply(arrayList);
                    }

                    @Override // io.flutter.plugins.camera.Messages.VoidResult
                    public void error(Throwable th) {
                        reply.reply(Messages.wrapError(th));
                    }
                });
            }

            public static /* synthetic */ void lambda$setUp$16(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
                ArrayList<Object> arrayList = new ArrayList<>();
                try {
                    arrayList.add(0, cameraApi.getMinExposureOffset());
                } catch (Throwable th) {
                    arrayList = Messages.wrapError(th);
                }
                reply.reply(arrayList);
            }

            public static /* synthetic */ void lambda$setUp$17(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
                ArrayList<Object> arrayList = new ArrayList<>();
                try {
                    arrayList.add(0, cameraApi.getMaxExposureOffset());
                } catch (Throwable th) {
                    arrayList = Messages.wrapError(th);
                }
                reply.reply(arrayList);
            }

            public static /* synthetic */ void lambda$setUp$18(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
                ArrayList<Object> arrayList = new ArrayList<>();
                try {
                    arrayList.add(0, cameraApi.getExposureOffsetStepSize());
                } catch (Throwable th) {
                    arrayList = Messages.wrapError(th);
                }
                reply.reply(arrayList);
            }

            public static /* synthetic */ void lambda$setUp$19(CameraApi cameraApi, Object obj, final BasicMessageChannel.Reply reply) {
                final ArrayList arrayList = new ArrayList();
                cameraApi.setExposureOffset((Double) ((ArrayList) obj).get(0), new Result<Double>() { // from class: io.flutter.plugins.camera.Messages.CameraApi.6
                    @Override // io.flutter.plugins.camera.Messages.Result
                    public void success(Double d) {
                        arrayList.add(0, d);
                        reply.reply(arrayList);
                    }

                    @Override // io.flutter.plugins.camera.Messages.Result
                    public void error(Throwable th) {
                        reply.reply(Messages.wrapError(th));
                    }
                });
            }

            public static /* synthetic */ void lambda$setUp$20(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
                ArrayList<Object> arrayList = new ArrayList<>();
                try {
                    cameraApi.setFocusMode((PlatformFocusMode) ((ArrayList) obj).get(0));
                    arrayList.add(0, null);
                } catch (Throwable th) {
                    arrayList = Messages.wrapError(th);
                }
                reply.reply(arrayList);
            }

            public static /* synthetic */ void lambda$setUp$21(CameraApi cameraApi, Object obj, final BasicMessageChannel.Reply reply) {
                final ArrayList arrayList = new ArrayList();
                cameraApi.setFocusPoint((PlatformPoint) ((ArrayList) obj).get(0), new VoidResult() { // from class: io.flutter.plugins.camera.Messages.CameraApi.7
                    @Override // io.flutter.plugins.camera.Messages.VoidResult
                    public void success() {
                        arrayList.add(0, null);
                        reply.reply(arrayList);
                    }

                    @Override // io.flutter.plugins.camera.Messages.VoidResult
                    public void error(Throwable th) {
                        reply.reply(Messages.wrapError(th));
                    }
                });
            }

            public static /* synthetic */ void lambda$setUp$22(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
                ArrayList<Object> arrayList = new ArrayList<>();
                try {
                    arrayList.add(0, cameraApi.getMaxZoomLevel());
                } catch (Throwable th) {
                    arrayList = Messages.wrapError(th);
                }
                reply.reply(arrayList);
            }

            public static /* synthetic */ void lambda$setUp$23(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
                ArrayList<Object> arrayList = new ArrayList<>();
                try {
                    arrayList.add(0, cameraApi.getMinZoomLevel());
                } catch (Throwable th) {
                    arrayList = Messages.wrapError(th);
                }
                reply.reply(arrayList);
            }

            public static /* synthetic */ void lambda$setUp$24(CameraApi cameraApi, Object obj, final BasicMessageChannel.Reply reply) {
                final ArrayList arrayList = new ArrayList();
                cameraApi.setZoomLevel((Double) ((ArrayList) obj).get(0), new VoidResult() { // from class: io.flutter.plugins.camera.Messages.CameraApi.8
                    @Override // io.flutter.plugins.camera.Messages.VoidResult
                    public void success() {
                        arrayList.add(0, null);
                        reply.reply(arrayList);
                    }

                    @Override // io.flutter.plugins.camera.Messages.VoidResult
                    public void error(Throwable th) {
                        reply.reply(Messages.wrapError(th));
                    }
                });
            }

            public static /* synthetic */ void lambda$setUp$25(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
                ArrayList<Object> arrayList = new ArrayList<>();
                try {
                    cameraApi.pausePreview();
                    arrayList.add(0, null);
                } catch (Throwable th) {
                    arrayList = Messages.wrapError(th);
                }
                reply.reply(arrayList);
            }

            public static /* synthetic */ void lambda$setUp$26(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
                ArrayList<Object> arrayList = new ArrayList<>();
                try {
                    cameraApi.resumePreview();
                    arrayList.add(0, null);
                } catch (Throwable th) {
                    arrayList = Messages.wrapError(th);
                }
                reply.reply(arrayList);
            }

            public static /* synthetic */ void lambda$setUp$27(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
                ArrayList<Object> arrayList = new ArrayList<>();
                try {
                    cameraApi.setDescriptionWhileRecording((String) ((ArrayList) obj).get(0));
                    arrayList.add(0, null);
                } catch (Throwable th) {
                    arrayList = Messages.wrapError(th);
                }
                reply.reply(arrayList);
            }
        }
    }

    public static class CameraGlobalEventApi {
        private final BinaryMessenger binaryMessenger;
        private final String messageChannelSuffix;

        public CameraGlobalEventApi(BinaryMessenger binaryMessenger) {
            this(binaryMessenger, "");
        }

        public CameraGlobalEventApi(BinaryMessenger binaryMessenger, String str) {
            String string;
            this.binaryMessenger = binaryMessenger;
            if (str.isEmpty()) {
                string = "";
            } else {
                StringBuilder sb = new StringBuilder(".");
                sb.append(str);
                string = sb.toString();
            }
            this.messageChannelSuffix = string;
        }

        static MessageCodec<Object> getCodec() {
            return PigeonCodec.INSTANCE;
        }

        public void deviceOrientationChanged(PlatformDeviceOrientation platformDeviceOrientation, final VoidResult voidResult) {
            StringBuilder sb = new StringBuilder("dev.flutter.pigeon.camera_android.CameraGlobalEventApi.deviceOrientationChanged");
            sb.append(this.messageChannelSuffix);
            final String string = sb.toString();
            new BasicMessageChannel(this.binaryMessenger, string, getCodec()).send(new ArrayList(Collections.singletonList(platformDeviceOrientation)), new BasicMessageChannel.Reply() { // from class: io.flutter.plugins.camera.Messages$CameraGlobalEventApi$$ExternalSyntheticLambda0
                @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
                public final void reply(Object obj) {
                    Messages.CameraGlobalEventApi.lambda$deviceOrientationChanged$0(voidResult, string, obj);
                }
            });
        }

        static /* synthetic */ void lambda$deviceOrientationChanged$0(VoidResult voidResult, String str, Object obj) {
            if (obj instanceof List) {
                List list = (List) obj;
                if (list.size() > 1) {
                    voidResult.error(new FlutterError((String) list.get(0), (String) list.get(1), list.get(2)));
                    return;
                } else {
                    voidResult.success();
                    return;
                }
            }
            voidResult.error(Messages.createConnectionError(str));
        }
    }

    public static class CameraEventApi {
        private final BinaryMessenger binaryMessenger;
        private final String messageChannelSuffix;

        public CameraEventApi(BinaryMessenger binaryMessenger) {
            this(binaryMessenger, "");
        }

        public CameraEventApi(BinaryMessenger binaryMessenger, String str) {
            String string;
            this.binaryMessenger = binaryMessenger;
            if (str.isEmpty()) {
                string = "";
            } else {
                StringBuilder sb = new StringBuilder(".");
                sb.append(str);
                string = sb.toString();
            }
            this.messageChannelSuffix = string;
        }

        static MessageCodec<Object> getCodec() {
            return PigeonCodec.INSTANCE;
        }

        public void initialized(PlatformCameraState platformCameraState, final VoidResult voidResult) {
            StringBuilder sb = new StringBuilder("dev.flutter.pigeon.camera_android.CameraEventApi.initialized");
            sb.append(this.messageChannelSuffix);
            final String string = sb.toString();
            new BasicMessageChannel(this.binaryMessenger, string, getCodec()).send(new ArrayList(Collections.singletonList(platformCameraState)), new BasicMessageChannel.Reply() { // from class: io.flutter.plugins.camera.Messages$CameraEventApi$$ExternalSyntheticLambda1
                @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
                public final void reply(Object obj) {
                    Messages.CameraEventApi.lambda$initialized$0(voidResult, string, obj);
                }
            });
        }

        static /* synthetic */ void lambda$initialized$0(VoidResult voidResult, String str, Object obj) {
            if (obj instanceof List) {
                List list = (List) obj;
                if (list.size() > 1) {
                    voidResult.error(new FlutterError((String) list.get(0), (String) list.get(1), list.get(2)));
                    return;
                } else {
                    voidResult.success();
                    return;
                }
            }
            voidResult.error(Messages.createConnectionError(str));
        }

        public void error(String str, final VoidResult voidResult) {
            StringBuilder sb = new StringBuilder("dev.flutter.pigeon.camera_android.CameraEventApi.error");
            sb.append(this.messageChannelSuffix);
            final String string = sb.toString();
            new BasicMessageChannel(this.binaryMessenger, string, getCodec()).send(new ArrayList(Collections.singletonList(str)), new BasicMessageChannel.Reply() { // from class: io.flutter.plugins.camera.Messages$CameraEventApi$$ExternalSyntheticLambda2
                @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
                public final void reply(Object obj) {
                    Messages.CameraEventApi.lambda$error$1(voidResult, string, obj);
                }
            });
        }

        static /* synthetic */ void lambda$error$1(VoidResult voidResult, String str, Object obj) {
            if (obj instanceof List) {
                List list = (List) obj;
                if (list.size() > 1) {
                    voidResult.error(new FlutterError((String) list.get(0), (String) list.get(1), list.get(2)));
                    return;
                } else {
                    voidResult.success();
                    return;
                }
            }
            voidResult.error(Messages.createConnectionError(str));
        }

        public void closed(final VoidResult voidResult) {
            StringBuilder sb = new StringBuilder("dev.flutter.pigeon.camera_android.CameraEventApi.closed");
            sb.append(this.messageChannelSuffix);
            final String string = sb.toString();
            new BasicMessageChannel(this.binaryMessenger, string, getCodec()).send(null, new BasicMessageChannel.Reply() { // from class: io.flutter.plugins.camera.Messages$CameraEventApi$$ExternalSyntheticLambda0
                @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
                public final void reply(Object obj) {
                    Messages.CameraEventApi.lambda$closed$2(voidResult, string, obj);
                }
            });
        }

        static /* synthetic */ void lambda$closed$2(VoidResult voidResult, String str, Object obj) {
            if (obj instanceof List) {
                List list = (List) obj;
                if (list.size() > 1) {
                    voidResult.error(new FlutterError((String) list.get(0), (String) list.get(1), list.get(2)));
                    return;
                } else {
                    voidResult.success();
                    return;
                }
            }
            voidResult.error(Messages.createConnectionError(str));
        }
    }
}
