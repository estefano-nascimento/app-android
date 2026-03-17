package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.annotation.Nullable;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public abstract class ResponseBody implements Closeable {

    @Nullable
    private Reader reader;

    public abstract long contentLength();

    @Nullable
    public abstract MediaType contentType();

    public abstract BufferedSource source();

    public final InputStream byteStream() {
        return source().ToggleMessage();
    }

    public final byte[] bytes() throws Exception {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            StringBuilder sb = new StringBuilder("Cannot buffer entire body for content length: ");
            sb.append(jContentLength);
            throw new IOException(sb.toString());
        }
        BufferedSource bufferedSourceSource = source();
        try {
            byte[] bArrWakelockPlusApiCompanionExternalSyntheticLambda1 = bufferedSourceSource.WakelockPlusApiCompanionExternalSyntheticLambda1();
            if (bufferedSourceSource != null) {
                $closeResource(null, bufferedSourceSource);
            }
            if (jContentLength == -1 || jContentLength == bArrWakelockPlusApiCompanionExternalSyntheticLambda1.length) {
                return bArrWakelockPlusApiCompanionExternalSyntheticLambda1;
            }
            StringBuilder sb2 = new StringBuilder("Content-Length (");
            sb2.append(jContentLength);
            sb2.append(") and stream length (");
            sb2.append(bArrWakelockPlusApiCompanionExternalSyntheticLambda1.length);
            sb2.append(") disagree");
            throw new IOException(sb2.toString());
        } finally {
        }
    }

    private static /* synthetic */ void $closeResource(Throwable th, AutoCloseable autoCloseable) throws Exception {
        if (th == null) {
            autoCloseable.close();
            return;
        }
        try {
            autoCloseable.close();
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
    }

    public final Reader charStream() {
        Reader reader = this.reader;
        if (reader != null) {
            return reader;
        }
        BomAwareReader bomAwareReader = new BomAwareReader(source(), charset());
        this.reader = bomAwareReader;
        return bomAwareReader;
    }

    public final String string() throws Exception {
        BufferedSource bufferedSourceSource = source();
        try {
            String strIsEnabledMessage = bufferedSourceSource.IsEnabledMessage(Util.bomAwareCharset(bufferedSourceSource, charset()));
            if (bufferedSourceSource != null) {
                $closeResource(null, bufferedSourceSource);
            }
            return strIsEnabledMessage;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (bufferedSourceSource != null) {
                    $closeResource(th, bufferedSourceSource);
                }
                throw th2;
            }
        }
    }

    private Charset charset() {
        MediaType mediaTypeContentType = contentType();
        return mediaTypeContentType != null ? mediaTypeContentType.charset(StandardCharsets.UTF_8) : StandardCharsets.UTF_8;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Util.closeQuietly(source());
    }

    public static ResponseBody create(@Nullable MediaType mediaType, String str) {
        Charset charset = StandardCharsets.UTF_8;
        if (mediaType != null && (charset = mediaType.charset()) == null) {
            charset = StandardCharsets.UTF_8;
            StringBuilder sb = new StringBuilder();
            sb.append(mediaType);
            sb.append("; charset=utf-8");
            mediaType = MediaType.parse(sb.toString());
        }
        Buffer buffer = new Buffer();
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(charset, "");
        Buffer bufferIsEnabledMessageCompanion = buffer.IsEnabledMessageCompanion(str, 0, str.length(), charset);
        return create(mediaType, bufferIsEnabledMessageCompanion.size, bufferIsEnabledMessageCompanion);
    }

    public static ResponseBody create(@Nullable MediaType mediaType, byte[] bArr) {
        Buffer buffer = new Buffer();
        Intrinsics.checkNotNullParameter(bArr, "");
        return create(mediaType, bArr.length, buffer.ColorUtils(bArr, 0, bArr.length));
    }

    public static ResponseBody create(@Nullable MediaType mediaType, ByteString byteString) {
        Buffer buffer = new Buffer();
        Intrinsics.checkNotNullParameter(byteString, "");
        byteString.ColorUtils(buffer, 0, byteString.ColorUtilsCompanion());
        return create(mediaType, byteString.ColorUtilsCompanion(), buffer);
    }

    public static ResponseBody create(@Nullable final MediaType mediaType, final long j, final BufferedSource bufferedSource) {
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        return new ResponseBody() { // from class: okhttp3.ResponseBody.1
            @Override // okhttp3.ResponseBody
            public BufferedSource source() {
                return bufferedSource;
            }

            @Override // okhttp3.ResponseBody
            @Nullable
            public MediaType contentType() {
                return mediaType;
            }

            @Override // okhttp3.ResponseBody
            public long contentLength() {
                return j;
            }
        };
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class BomAwareReader extends Reader {
        private final Charset charset;
        private boolean closed;

        @Nullable
        private Reader delegate;
        private final BufferedSource source;

        BomAwareReader(BufferedSource bufferedSource, Charset charset) {
            this.source = bufferedSource;
            this.charset = charset;
        }

        @Override // java.io.Reader
        public final int read(char[] cArr, int i, int i2) throws IOException {
            if (this.closed) {
                throw new IOException("Stream closed");
            }
            Reader reader = this.delegate;
            if (reader == null) {
                InputStreamReader inputStreamReader = new InputStreamReader(this.source.ToggleMessage(), Util.bomAwareCharset(this.source, this.charset));
                this.delegate = inputStreamReader;
                reader = inputStreamReader;
            }
            return reader.read(cArr, i, i2);
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            this.closed = true;
            Reader reader = this.delegate;
            if (reader != null) {
                reader.close();
            } else {
                this.source.close();
            }
        }
    }
}
