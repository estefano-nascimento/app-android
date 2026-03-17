package okhttp3.logging;

import com.google.common.net.HttpHeaders;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Connection;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.BufferedSource;
import okio.GzipSource;

/* JADX INFO: loaded from: classes5.dex */
public final class HttpLoggingInterceptor implements Interceptor {
    private static final Charset UTF8 = Charset.forName("UTF-8");
    private volatile Set<String> headersToRedact;
    private volatile Level level;
    private final Logger logger;

    /* JADX INFO: loaded from: classes.dex */
    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    public interface Logger {
        public static final Logger DEFAULT = new Logger() { // from class: okhttp3.logging.HttpLoggingInterceptor$Logger$$ExternalSyntheticLambda0
            @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
            public final void log(String str) {
                Platform.get().log(4, str, null);
            }
        };

        void log(String str);

        /* JADX INFO: renamed from: okhttp3.logging.HttpLoggingInterceptor$Logger$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            static {
                Logger logger = Logger.DEFAULT;
            }
        }
    }

    public HttpLoggingInterceptor() {
        this(Logger.DEFAULT);
    }

    public HttpLoggingInterceptor(Logger logger) {
        this.headersToRedact = Collections.emptySet();
        this.level = Level.NONE;
        this.logger = logger;
    }

    public final void redactHeader(String str) {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        treeSet.addAll(this.headersToRedact);
        treeSet.add(str);
        this.headersToRedact = treeSet;
    }

    public final HttpLoggingInterceptor setLevel(Level level) {
        if (level == null) {
            throw new NullPointerException("level == null. Use Level.NONE instead.");
        }
        this.level = level;
        return this;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws Exception {
        String string;
        String str;
        String string2;
        long j;
        String string3;
        String string4;
        Long lValueOf;
        Level level = this.level;
        Request request = chain.request();
        if (level == Level.NONE) {
            return chain.proceed(request);
        }
        boolean z = level == Level.BODY;
        boolean z2 = z || level == Level.HEADERS;
        RequestBody requestBodyBody = request.body();
        boolean z3 = requestBodyBody != null;
        Connection connection = chain.connection();
        StringBuilder sb = new StringBuilder("--> ");
        sb.append(request.method());
        sb.append(' ');
        sb.append(request.url());
        if (connection != null) {
            StringBuilder sb2 = new StringBuilder(" ");
            sb2.append(connection.protocol());
            string = sb2.toString();
        } else {
            string = "";
        }
        sb.append(string);
        String string5 = sb.toString();
        if (z2 || !z3) {
            str = " ";
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string5);
            sb3.append(" (");
            str = " ";
            sb3.append(requestBodyBody.contentLength());
            sb3.append("-byte body)");
            string5 = sb3.toString();
        }
        this.logger.log(string5);
        if (z2) {
            if (z3) {
                if (requestBodyBody.contentType() != null) {
                    Logger logger = this.logger;
                    StringBuilder sb4 = new StringBuilder("Content-Type: ");
                    sb4.append(requestBodyBody.contentType());
                    logger.log(sb4.toString());
                }
                if (requestBodyBody.contentLength() != -1) {
                    Logger logger2 = this.logger;
                    StringBuilder sb5 = new StringBuilder("Content-Length: ");
                    sb5.append(requestBodyBody.contentLength());
                    logger2.log(sb5.toString());
                }
            }
            Headers headers = request.headers();
            int size = headers.size();
            for (int i = 0; i < size; i++) {
                String strName = headers.name(i);
                if (!"Content-Type".equalsIgnoreCase(strName) && !HttpHeaders.CONTENT_LENGTH.equalsIgnoreCase(strName)) {
                    logHeader(headers, i);
                }
            }
            if (!z || !z3) {
                Logger logger3 = this.logger;
                StringBuilder sb6 = new StringBuilder("--> END ");
                sb6.append(request.method());
                logger3.log(sb6.toString());
            } else if (bodyHasUnknownEncoding(request.headers())) {
                Logger logger4 = this.logger;
                StringBuilder sb7 = new StringBuilder("--> END ");
                sb7.append(request.method());
                sb7.append(" (encoded body omitted)");
                logger4.log(sb7.toString());
            } else if (requestBodyBody.isDuplex()) {
                Logger logger5 = this.logger;
                StringBuilder sb8 = new StringBuilder("--> END ");
                sb8.append(request.method());
                sb8.append(" (duplex request body omitted)");
                logger5.log(sb8.toString());
            } else {
                Buffer buffer = new Buffer();
                requestBodyBody.writeTo(buffer);
                Charset charset = UTF8;
                MediaType mediaTypeContentType = requestBodyBody.contentType();
                if (mediaTypeContentType != null) {
                    charset = mediaTypeContentType.charset(charset);
                }
                this.logger.log("");
                if (isPlaintext(buffer)) {
                    Logger logger6 = this.logger;
                    Intrinsics.checkNotNullParameter(charset, "");
                    logger6.log(buffer.IsEnabledMessageCompanion(buffer.size, charset));
                    Logger logger7 = this.logger;
                    StringBuilder sb9 = new StringBuilder("--> END ");
                    sb9.append(request.method());
                    sb9.append(" (");
                    sb9.append(requestBodyBody.contentLength());
                    sb9.append("-byte body)");
                    logger7.log(sb9.toString());
                } else {
                    Logger logger8 = this.logger;
                    StringBuilder sb10 = new StringBuilder("--> END ");
                    sb10.append(request.method());
                    sb10.append(" (binary ");
                    sb10.append(requestBodyBody.contentLength());
                    sb10.append("-byte body omitted)");
                    logger8.log(sb10.toString());
                }
            }
        }
        long jNanoTime = System.nanoTime();
        try {
            Response responseProceed = chain.proceed(request);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            ResponseBody responseBodyBody = responseProceed.body();
            long jContentLength = responseBodyBody.contentLength();
            if (jContentLength != -1) {
                StringBuilder sb11 = new StringBuilder();
                sb11.append(jContentLength);
                sb11.append("-byte");
                string2 = sb11.toString();
            } else {
                string2 = "unknown-length";
            }
            Logger logger9 = this.logger;
            StringBuilder sb12 = new StringBuilder("<-- ");
            sb12.append(responseProceed.code());
            if (responseProceed.message().isEmpty()) {
                j = jContentLength;
                string3 = "";
            } else {
                j = jContentLength;
                StringBuilder sb13 = new StringBuilder(str);
                sb13.append(responseProceed.message());
                string3 = sb13.toString();
            }
            sb12.append(string3);
            sb12.append(' ');
            sb12.append(responseProceed.request().url());
            sb12.append(" (");
            sb12.append(millis);
            sb12.append("ms");
            if (z2) {
                string4 = "";
            } else {
                StringBuilder sb14 = new StringBuilder(", ");
                sb14.append(string2);
                sb14.append(" body");
                string4 = sb14.toString();
            }
            sb12.append(string4);
            sb12.append(')');
            logger9.log(sb12.toString());
            if (z2) {
                Headers headers2 = responseProceed.headers();
                int size2 = headers2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    logHeader(headers2, i2);
                }
                if (!z || !okhttp3.internal.http.HttpHeaders.hasBody(responseProceed)) {
                    this.logger.log("<-- END HTTP");
                } else if (bodyHasUnknownEncoding(responseProceed.headers())) {
                    this.logger.log("<-- END HTTP (encoded body omitted)");
                } else {
                    BufferedSource bufferedSourceSource = responseBodyBody.source();
                    bufferedSourceSource.ToggleMessage(Long.MAX_VALUE);
                    Buffer bufferWakelockPlusApi = bufferedSourceSource.WakelockPlusApi();
                    if ("gzip".equalsIgnoreCase(headers2.get(HttpHeaders.CONTENT_ENCODING))) {
                        lValueOf = Long.valueOf(bufferWakelockPlusApi.size);
                        GzipSource gzipSource = new GzipSource(bufferWakelockPlusApi.clone());
                        try {
                            bufferWakelockPlusApi = new Buffer();
                            bufferWakelockPlusApi.IsEnabledMessageCompanion(gzipSource);
                            gzipSource.close();
                        } finally {
                        }
                    } else {
                        lValueOf = null;
                    }
                    Charset charset2 = UTF8;
                    MediaType mediaTypeContentType2 = responseBodyBody.contentType();
                    if (mediaTypeContentType2 != null) {
                        charset2 = mediaTypeContentType2.charset(charset2);
                    }
                    if (!isPlaintext(bufferWakelockPlusApi)) {
                        this.logger.log("");
                        Logger logger10 = this.logger;
                        StringBuilder sb15 = new StringBuilder("<-- END HTTP (binary ");
                        sb15.append(bufferWakelockPlusApi.size);
                        sb15.append("-byte body omitted)");
                        logger10.log(sb15.toString());
                        return responseProceed;
                    }
                    if (j != 0) {
                        this.logger.log("");
                        Logger logger11 = this.logger;
                        Buffer bufferClone = bufferWakelockPlusApi.clone();
                        Intrinsics.checkNotNullParameter(charset2, "");
                        logger11.log(bufferClone.IsEnabledMessageCompanion(bufferClone.size, charset2));
                    }
                    if (lValueOf != null) {
                        Logger logger12 = this.logger;
                        StringBuilder sb16 = new StringBuilder("<-- END HTTP (");
                        sb16.append(bufferWakelockPlusApi.size);
                        sb16.append("-byte, ");
                        sb16.append(lValueOf);
                        sb16.append("-gzipped-byte body)");
                        logger12.log(sb16.toString());
                    } else {
                        Logger logger13 = this.logger;
                        StringBuilder sb17 = new StringBuilder("<-- END HTTP (");
                        sb17.append(bufferWakelockPlusApi.size);
                        sb17.append("-byte body)");
                        logger13.log(sb17.toString());
                    }
                }
            }
            return responseProceed;
        } catch (Exception e) {
            Logger logger14 = this.logger;
            StringBuilder sb18 = new StringBuilder("<-- HTTP FAILED: ");
            sb18.append(e);
            logger14.log(sb18.toString());
            throw e;
        }
    }

    private void logHeader(Headers headers, int i) {
        String strValue = this.headersToRedact.contains(headers.name(i)) ? "██" : headers.value(i);
        Logger logger = this.logger;
        StringBuilder sb = new StringBuilder();
        sb.append(headers.name(i));
        sb.append(": ");
        sb.append(strValue);
        logger.log(sb.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ea, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static boolean isPlaintext(okio.Buffer r14) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.logging.HttpLoggingInterceptor.isPlaintext(okio.Buffer):boolean");
    }

    private static boolean bodyHasUnknownEncoding(Headers headers) {
        String str = headers.get(HttpHeaders.CONTENT_ENCODING);
        return (str == null || str.equalsIgnoreCase("identity") || str.equalsIgnoreCase("gzip")) ? false : true;
    }

    public final Level getLevel() {
        return this.level;
    }
}
