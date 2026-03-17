package androidx.media3.exoplayer;

import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class LoadingInfo {
    public final long ColorUtils;
    public final long ColorUtilsCompanion;
    public final float IsEnabledMessage;

    public /* synthetic */ LoadingInfo(Builder builder, byte b) {
        this(builder);
    }

    public static final class Builder {
        public long ColorUtils;
        float FlutterError;
        long IsEnabledMessage;

        public /* synthetic */ Builder(LoadingInfo loadingInfo, byte b) {
            this(loadingInfo);
        }

        public Builder() {
            this.ColorUtils = C.TIME_UNSET;
            this.FlutterError = -3.4028235E38f;
            this.IsEnabledMessage = C.TIME_UNSET;
        }

        private Builder(LoadingInfo loadingInfo) {
            this.ColorUtils = loadingInfo.ColorUtilsCompanion;
            this.FlutterError = loadingInfo.IsEnabledMessage;
            this.IsEnabledMessage = loadingInfo.ColorUtils;
        }
    }

    private LoadingInfo(Builder builder) {
        this.ColorUtilsCompanion = builder.ColorUtils;
        this.IsEnabledMessage = builder.FlutterError;
        this.ColorUtils = builder.IsEnabledMessage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoadingInfo)) {
            return false;
        }
        LoadingInfo loadingInfo = (LoadingInfo) obj;
        return this.ColorUtilsCompanion == loadingInfo.ColorUtilsCompanion && this.IsEnabledMessage == loadingInfo.IsEnabledMessage && this.ColorUtils == loadingInfo.ColorUtils;
    }

    public final int hashCode() {
        return Objects.hashCode(Long.valueOf(this.ColorUtilsCompanion), Float.valueOf(this.IsEnabledMessage), Long.valueOf(this.ColorUtils));
    }

    public final boolean FlutterError(long j) {
        long j2 = this.ColorUtils;
        return (j2 == C.TIME_UNSET || j == C.TIME_UNSET || j2 < j) ? false : true;
    }
}
