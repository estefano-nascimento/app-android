package androidx.media3.common;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public final class DeviceInfo {
    public static final DeviceInfo ColorUtils;
    private static final String Messages_gKt;
    private static final String ToggleMessageCompanion;
    private static final String WakelockPlusApi;
    private static final String WakelockPlusApiCompanion;
    public final int ColorUtilsCompanion;
    public final int FlutterError;
    public final String IsEnabledMessage;
    public final int IsEnabledMessageCompanion;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlaybackType {
    }

    public /* synthetic */ DeviceInfo(Builder builder, byte b) {
        this(builder);
    }

    static {
        Builder builder = new Builder();
        byte b = 0;
        Assertions.ColorUtilsCompanion(builder.ColorUtils <= builder.IsEnabledMessage);
        ColorUtils = new DeviceInfo(builder, b);
        ToggleMessageCompanion = Util.WakelockPlusApi(0);
        WakelockPlusApiCompanion = Util.WakelockPlusApi(1);
        WakelockPlusApi = Util.WakelockPlusApi(2);
        Messages_gKt = Util.WakelockPlusApi(3);
    }

    public static final class Builder {
        public int ColorUtils;
        private final int FlutterError = 0;
        public int IsEnabledMessage;
        private String IsEnabledMessageCompanion;
    }

    private DeviceInfo(Builder builder) {
        this.FlutterError = builder.FlutterError;
        this.IsEnabledMessageCompanion = builder.ColorUtils;
        this.ColorUtilsCompanion = builder.IsEnabledMessage;
        this.IsEnabledMessage = builder.IsEnabledMessageCompanion;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) obj;
        return this.FlutterError == deviceInfo.FlutterError && this.IsEnabledMessageCompanion == deviceInfo.IsEnabledMessageCompanion && this.ColorUtilsCompanion == deviceInfo.ColorUtilsCompanion && Util.IsEnabledMessageCompanion(this.IsEnabledMessage, deviceInfo.IsEnabledMessage);
    }

    public final int hashCode() {
        int i = this.FlutterError;
        int i2 = this.IsEnabledMessageCompanion;
        int i3 = this.ColorUtilsCompanion;
        String str = this.IsEnabledMessage;
        return ((((((i + 527) * 31) + i2) * 31) + i3) * 31) + (str == null ? 0 : str.hashCode());
    }
}
