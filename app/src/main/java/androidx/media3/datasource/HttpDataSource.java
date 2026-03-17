package androidx.media3.datasource;

import android.text.TextUtils;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.HttpDataSource;
import br.com.xp.push.summary.domain.model.PendingItemContent;
import com.appsamurai.storyly.exoplayer2.common.PlaybackException;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.google.common.base.Ascii;
import com.google.common.base.Predicate;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpDataSource extends DataSource {
    public static final Predicate<String> ColorUtils = new Predicate() { // from class: androidx.media3.datasource.HttpDataSource$$ExternalSyntheticLambda0
        @Override // com.google.common.base.Predicate
        public final boolean apply(Object obj) {
            return HttpDataSource.CC.IsEnabledMessage((String) obj);
        }
    };

    public static abstract class BaseFactory implements Factory {
        private final RequestProperties IsEnabledMessage = new RequestProperties();
    }

    public interface Factory extends DataSource.Factory {
    }

    public static final class RequestProperties {
        Map<String, String> IsEnabledMessage;
        final Map<String, String> IsEnabledMessageCompanion = new HashMap();

        public final Map<String, String> IsEnabledMessageCompanion() {
            Map<String, String> map;
            synchronized (this) {
                if (this.IsEnabledMessage == null) {
                    this.IsEnabledMessage = Collections.unmodifiableMap(new HashMap(this.IsEnabledMessageCompanion));
                }
                map = this.IsEnabledMessage;
            }
            return map;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.datasource.HttpDataSource$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ boolean IsEnabledMessage(String str) {
            if (str == null) {
                return false;
            }
            String lowerCase = Ascii.toLowerCase(str);
            if (TextUtils.isEmpty(lowerCase)) {
                return false;
            }
            return ((lowerCase.contains("text") && !lowerCase.contains(MimeTypes.TEXT_VTT)) || lowerCase.contains(PendingItemContent.TYPE_HTML) || lowerCase.contains("xml")) ? false : true;
        }

        static {
            Predicate<String> predicate = HttpDataSource.ColorUtils;
        }
    }

    public static class HttpDataSourceException extends DataSourceException {
        public final DataSpec ColorUtils;
        public final int ColorUtilsCompanion;

        /* JADX INFO: loaded from: classes2.dex */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Type {
        }

        public static HttpDataSourceException ColorUtilsCompanion(IOException iOException, DataSpec dataSpec, int i) {
            int i2;
            String message = iOException.getMessage();
            if (iOException instanceof SocketTimeoutException) {
                i2 = PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT;
            } else if (iOException instanceof InterruptedIOException) {
                i2 = 1004;
            } else {
                i2 = (message == null || !Ascii.toLowerCase(message).matches("cleartext.*not permitted.*")) ? PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED : 2007;
            }
            if (i2 == 2007) {
                return new CleartextNotPermittedException(iOException, dataSpec);
            }
            return new HttpDataSourceException(iOException, dataSpec, i2, i);
        }

        public HttpDataSourceException(DataSpec dataSpec, int i) {
            super(2008);
            this.ColorUtils = dataSpec;
            this.ColorUtilsCompanion = 1;
        }

        public HttpDataSourceException(String str, DataSpec dataSpec, int i) {
            super(str, i == 2000 ? PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED : i);
            this.ColorUtils = dataSpec;
            this.ColorUtilsCompanion = 1;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public HttpDataSourceException(IOException iOException, DataSpec dataSpec, int i, int i2) {
            if (i == 2000 && i2 == 1) {
                i = PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED;
            }
            super(iOException, i);
            this.ColorUtils = dataSpec;
            this.ColorUtilsCompanion = i2;
        }

        public HttpDataSourceException(String str, IOException iOException, DataSpec dataSpec, int i) {
            super(str, iOException, i == 2000 ? PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED : i);
            this.ColorUtils = dataSpec;
            this.ColorUtilsCompanion = 1;
        }
    }

    public static final class CleartextNotPermittedException extends HttpDataSourceException {
        public CleartextNotPermittedException(IOException iOException, DataSpec dataSpec) {
            super("Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted", iOException, dataSpec, PlaybackException.ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED);
        }
    }

    public static final class InvalidContentTypeException extends HttpDataSourceException {
        public final String FlutterError;

        public InvalidContentTypeException(String str, DataSpec dataSpec) {
            StringBuilder sb = new StringBuilder("Invalid content type: ");
            sb.append(str);
            super(sb.toString(), dataSpec, PlaybackException.ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE);
            this.FlutterError = str;
        }
    }

    public static final class InvalidResponseCodeException extends HttpDataSourceException {
        public final Map<String, List<String>> FlutterError;
        public final byte[] IsEnabledMessage;
        public final String ToggleMessage;
        public final int WakelockPlusApiCompanion;

        public InvalidResponseCodeException(int i, String str, IOException iOException, Map<String, List<String>> map, DataSpec dataSpec, byte[] bArr) {
            StringBuilder sb = new StringBuilder("Response code: ");
            sb.append(i);
            super(sb.toString(), iOException, dataSpec, PlaybackException.ERROR_CODE_IO_BAD_HTTP_STATUS);
            this.WakelockPlusApiCompanion = i;
            this.ToggleMessage = str;
            this.FlutterError = map;
            this.IsEnabledMessage = bArr;
        }
    }
}
