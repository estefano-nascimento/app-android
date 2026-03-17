package io.grpc.okhttp;

import com.google.common.base.Preconditions;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.grpc.okhttp.internal.framed.ErrorCode;
import io.grpc.okhttp.internal.framed.Header;
import io.grpc.okhttp.internal.framed.Settings;
import java.util.EnumMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
class OkHttpFrameLogger {
    final Logger ColorUtils;
    final Level ColorUtilsCompanion;

    enum Direction {
        INBOUND,
        OUTBOUND
    }

    OkHttpFrameLogger(Level level, Class<?> cls) {
        this(level, Logger.getLogger(cls.getName()));
    }

    private OkHttpFrameLogger(Level level, Logger logger) {
        this.ColorUtilsCompanion = (Level) Preconditions.checkNotNull(level, FirebaseAnalytics.Param.LEVEL);
        this.ColorUtils = (Logger) Preconditions.checkNotNull(logger, "logger");
    }

    private static String FlutterError(Settings settings) {
        EnumMap enumMap = new EnumMap(SettingParams.class);
        for (SettingParams settingParams : SettingParams.values()) {
            if (((1 << settingParams.ToggleMessage) & settings.ColorUtils) != 0) {
                enumMap.put(settingParams, Integer.valueOf(settings.IsEnabledMessage[settingParams.ToggleMessage]));
            }
        }
        return enumMap.toString();
    }

    final void FlutterError(Direction direction, int i, Buffer buffer, int i2, boolean z) {
        if (this.ColorUtils.isLoggable(this.ColorUtilsCompanion)) {
            Logger logger = this.ColorUtils;
            Level level = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder();
            sb.append(direction);
            sb.append(" DATA: streamId=");
            sb.append(i);
            sb.append(" endStream=");
            sb.append(z);
            sb.append(" length=");
            sb.append(i2);
            sb.append(" bytes=");
            sb.append(FlutterError(buffer));
            logger.log(level, sb.toString());
        }
    }

    final void FlutterError(Direction direction, int i, List<Header> list, boolean z) {
        if (this.ColorUtils.isLoggable(this.ColorUtilsCompanion)) {
            Logger logger = this.ColorUtils;
            Level level = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder();
            sb.append(direction);
            sb.append(" HEADERS: streamId=");
            sb.append(i);
            sb.append(" headers=");
            sb.append(list);
            sb.append(" endStream=");
            sb.append(z);
            logger.log(level, sb.toString());
        }
    }

    final void ColorUtils(Direction direction, int i, ErrorCode errorCode) {
        if (this.ColorUtils.isLoggable(this.ColorUtilsCompanion)) {
            Logger logger = this.ColorUtils;
            Level level = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder();
            sb.append(direction);
            sb.append(" RST_STREAM: streamId=");
            sb.append(i);
            sb.append(" errorCode=");
            sb.append(errorCode);
            logger.log(level, sb.toString());
        }
    }

    final void ColorUtils(Direction direction, Settings settings) {
        if (this.ColorUtils.isLoggable(this.ColorUtilsCompanion)) {
            Logger logger = this.ColorUtils;
            Level level = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder();
            sb.append(direction);
            sb.append(" SETTINGS: ack=false settings=");
            sb.append(FlutterError(settings));
            logger.log(level, sb.toString());
        }
    }

    final void ColorUtilsCompanion(Direction direction, long j) {
        if (this.ColorUtils.isLoggable(this.ColorUtilsCompanion)) {
            Logger logger = this.ColorUtils;
            Level level = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder();
            sb.append(direction);
            sb.append(" PING: ack=false bytes=");
            sb.append(j);
            logger.log(level, sb.toString());
        }
    }

    final void IsEnabledMessage(Direction direction, long j) {
        if (this.ColorUtils.isLoggable(this.ColorUtilsCompanion)) {
            Logger logger = this.ColorUtils;
            Level level = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder();
            sb.append(direction);
            sb.append(" PING: ack=true bytes=");
            sb.append(j);
            logger.log(level, sb.toString());
        }
    }

    final void ColorUtils(Direction direction, int i, int i2, List<Header> list) {
        if (this.ColorUtils.isLoggable(this.ColorUtilsCompanion)) {
            Logger logger = this.ColorUtils;
            Level level = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder();
            sb.append(direction);
            sb.append(" PUSH_PROMISE: streamId=");
            sb.append(i);
            sb.append(" promisedStreamId=");
            sb.append(i2);
            sb.append(" headers=");
            sb.append(list);
            logger.log(level, sb.toString());
        }
    }

    final void ColorUtilsCompanion(Direction direction, int i, ErrorCode errorCode, ByteString byteString) {
        if (this.ColorUtils.isLoggable(this.ColorUtilsCompanion)) {
            Logger logger = this.ColorUtils;
            Level level = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder();
            sb.append(direction);
            sb.append(" GO_AWAY: lastStreamId=");
            sb.append(i);
            sb.append(" errorCode=");
            sb.append(errorCode);
            sb.append(" length=");
            sb.append(byteString.ColorUtilsCompanion());
            sb.append(" bytes=");
            Buffer buffer = new Buffer();
            Intrinsics.checkNotNullParameter(byteString, "");
            byteString.ColorUtils(buffer, 0, byteString.ColorUtilsCompanion());
            sb.append(FlutterError(buffer));
            logger.log(level, sb.toString());
        }
    }

    final void ColorUtilsCompanion(Direction direction, int i, long j) {
        if (this.ColorUtils.isLoggable(this.ColorUtilsCompanion)) {
            Logger logger = this.ColorUtils;
            Level level = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder();
            sb.append(direction);
            sb.append(" WINDOW_UPDATE: streamId=");
            sb.append(i);
            sb.append(" windowSizeIncrement=");
            sb.append(j);
            logger.log(level, sb.toString());
        }
    }

    enum SettingParams {
        HEADER_TABLE_SIZE(1),
        ENABLE_PUSH(2),
        MAX_CONCURRENT_STREAMS(4),
        MAX_FRAME_SIZE(5),
        MAX_HEADER_LIST_SIZE(6),
        INITIAL_WINDOW_SIZE(7);

        final int ToggleMessage;

        SettingParams(int i) {
            this.ToggleMessage = i;
        }
    }

    private static String FlutterError(Buffer buffer) {
        if (buffer.size <= 64) {
            return buffer.ICustomTabsCallback().FlutterError();
        }
        int iMin = (int) Math.min(buffer.size, 64L);
        StringBuilder sb = new StringBuilder();
        sb.append(buffer.IsEnabledMessage(iMin).FlutterError());
        sb.append("...");
        return sb.toString();
    }
}
