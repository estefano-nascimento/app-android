package androidx.media3.exoplayer.upstream;

import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public interface LoadErrorHandlingPolicy {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void ColorUtilsCompanion() {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FallbackType {
    }

    void ColorUtils();

    int ColorUtilsCompanion(int i);

    long FlutterError(LoadErrorInfo loadErrorInfo);

    FallbackSelection FlutterError(FallbackOptions fallbackOptions, LoadErrorInfo loadErrorInfo);

    public static final class LoadErrorInfo {
        public final IOException ColorUtils;
        public final LoadEventInfo ColorUtilsCompanion;
        public final MediaLoadData FlutterError;
        public final int IsEnabledMessageCompanion;

        public LoadErrorInfo(LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, int i) {
            this.ColorUtilsCompanion = loadEventInfo;
            this.FlutterError = mediaLoadData;
            this.ColorUtils = iOException;
            this.IsEnabledMessageCompanion = i;
        }
    }

    public static final class FallbackOptions {
        public final int ColorUtilsCompanion;
        public final int FlutterError;
        public final int IsEnabledMessage;
        public final int IsEnabledMessageCompanion;

        public FallbackOptions(int i, int i2, int i3, int i4) {
            this.IsEnabledMessage = i;
            this.IsEnabledMessageCompanion = i2;
            this.FlutterError = i3;
            this.ColorUtilsCompanion = i4;
        }

        public final boolean ColorUtilsCompanion(int i) {
            if (i == 1) {
                if (this.IsEnabledMessage - this.IsEnabledMessageCompanion > 1) {
                    return true;
                }
            } else if (this.FlutterError - this.ColorUtilsCompanion > 1) {
                return true;
            }
            return false;
        }
    }

    public static final class FallbackSelection {
        public final int ColorUtils;
        public final long IsEnabledMessage;

        public FallbackSelection(int i, long j) {
            Assertions.ColorUtilsCompanion(j >= 0);
            this.ColorUtils = i;
            this.IsEnabledMessage = j;
        }
    }
}
