package androidx.media3.exoplayer.upstream;

import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.Loader;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.core.DefaultLoadControl;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultLoadErrorHandlingPolicy implements LoadErrorHandlingPolicy {
    private final int FlutterError;

    public DefaultLoadErrorHandlingPolicy() {
        this((byte) 0);
    }

    private DefaultLoadErrorHandlingPolicy(byte b) {
        this.FlutterError = -1;
    }

    @Override // androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy
    public final LoadErrorHandlingPolicy.FallbackSelection FlutterError(LoadErrorHandlingPolicy.FallbackOptions fallbackOptions, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo) {
        IOException iOException = loadErrorInfo.ColorUtils;
        if (iOException instanceof HttpDataSource.InvalidResponseCodeException) {
            HttpDataSource.InvalidResponseCodeException invalidResponseCodeException = (HttpDataSource.InvalidResponseCodeException) iOException;
            if (invalidResponseCodeException.WakelockPlusApiCompanion == 403 || invalidResponseCodeException.WakelockPlusApiCompanion == 404 || invalidResponseCodeException.WakelockPlusApiCompanion == 410 || invalidResponseCodeException.WakelockPlusApiCompanion == 416 || invalidResponseCodeException.WakelockPlusApiCompanion == 500 || invalidResponseCodeException.WakelockPlusApiCompanion == 503) {
                if (fallbackOptions.ColorUtilsCompanion(1)) {
                    return new LoadErrorHandlingPolicy.FallbackSelection(1, 300000L);
                }
                if (fallbackOptions.ColorUtilsCompanion(2)) {
                    return new LoadErrorHandlingPolicy.FallbackSelection(2, 60000L);
                }
                return null;
            }
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy
    public final long FlutterError(LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo) {
        IOException iOException = loadErrorInfo.ColorUtils;
        return ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource.CleartextNotPermittedException) || (iOException instanceof Loader.UnexpectedLoaderException) || DataSourceException.IsEnabledMessageCompanion(iOException)) ? C.TIME_UNSET : Math.min((loadErrorInfo.IsEnabledMessageCompanion - 1) * 1000, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS);
    }

    @Override // androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy
    public final /* synthetic */ void ColorUtils() {
        LoadErrorHandlingPolicy.CC.ColorUtilsCompanion();
    }

    @Override // androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy
    public final int ColorUtilsCompanion(int i) {
        int i2 = this.FlutterError;
        return i2 == -1 ? i == 7 ? 6 : 3 : i2;
    }
}
