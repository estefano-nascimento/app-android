package com.tencent.cloud.ai.network.okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ResponseBody implements Closeable {
    @Nullable
    public abstract MediaType ColorUtils();

    public final String ColorUtilsCompanion() {
        com.tencent.cloud.ai.network.okio.g gVarFlutterError = FlutterError();
        try {
            MediaType mediaTypeColorUtils = ColorUtils();
            String strIsEnabledMessage = gVarFlutterError.IsEnabledMessage(com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion(gVarFlutterError, mediaTypeColorUtils != null ? mediaTypeColorUtils.IsEnabledMessage(StandardCharsets.UTF_8) : StandardCharsets.UTF_8));
            gVarFlutterError.close();
            return strIsEnabledMessage;
        } catch (Throwable th) {
            if (gVarFlutterError != null) {
                try {
                    gVarFlutterError.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public abstract com.tencent.cloud.ai.network.okio.g FlutterError();

    public abstract long IsEnabledMessage();

    public final byte[] IsEnabledMessageCompanion() throws IOException {
        long jIsEnabledMessage = IsEnabledMessage();
        if (jIsEnabledMessage > 2147483647L) {
            StringBuilder sb = new StringBuilder("Cannot buffer entire body for content length: ");
            sb.append(jIsEnabledMessage);
            throw new IOException(sb.toString());
        }
        com.tencent.cloud.ai.network.okio.g gVarFlutterError = FlutterError();
        try {
            byte[] bArrToggleMessage = gVarFlutterError.ToggleMessage();
            gVarFlutterError.close();
            if (jIsEnabledMessage == -1 || jIsEnabledMessage == bArrToggleMessage.length) {
                return bArrToggleMessage;
            }
            StringBuilder sb2 = new StringBuilder("Content-Length (");
            sb2.append(jIsEnabledMessage);
            sb2.append(") and stream length (");
            sb2.append(bArrToggleMessage.length);
            sb2.append(") disagree");
            throw new IOException(sb2.toString());
        } catch (Throwable th) {
            if (gVarFlutterError != null) {
                try {
                    gVarFlutterError.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        com.tencent.cloud.ai.network.okhttp3.internal.c.ColorUtils(FlutterError());
    }

    public static final class b extends Reader {
        public boolean ColorUtils;
        public final com.tencent.cloud.ai.network.okio.g ColorUtilsCompanion;
        public final Charset FlutterError;

        @Nullable
        public Reader IsEnabledMessageCompanion;

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            this.ColorUtils = true;
            Reader reader = this.IsEnabledMessageCompanion;
            if (reader != null) {
                reader.close();
            } else {
                this.ColorUtilsCompanion.close();
            }
        }

        @Override // java.io.Reader
        public final int read(char[] cArr, int i, int i2) throws IOException {
            if (!this.ColorUtils) {
                Reader reader = this.IsEnabledMessageCompanion;
                if (reader == null) {
                    InputStreamReader inputStreamReader = new InputStreamReader(this.ColorUtilsCompanion.WakelockPlusApi(), com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.FlutterError));
                    this.IsEnabledMessageCompanion = inputStreamReader;
                    reader = inputStreamReader;
                }
                return reader.read(cArr, i, i2);
            }
            throw new IOException("Stream closed");
        }
    }

    public static ResponseBody ColorUtilsCompanion(byte[] bArr) {
        com.tencent.cloud.ai.network.okio.e eVar = new com.tencent.cloud.ai.network.okio.e();
        if (bArr != null) {
            return new a(null, bArr.length, eVar.ColorUtils(bArr, 0, bArr.length));
        }
        throw new IllegalArgumentException("source == null");
    }

    public class a extends ResponseBody {
        public final /* synthetic */ MediaType ColorUtils = null;
        public final /* synthetic */ long FlutterError;
        public final /* synthetic */ com.tencent.cloud.ai.network.okio.g IsEnabledMessageCompanion;

        public a(MediaType mediaType, long j, com.tencent.cloud.ai.network.okio.g gVar) {
            this.FlutterError = j;
            this.IsEnabledMessageCompanion = gVar;
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.ResponseBody
        public final com.tencent.cloud.ai.network.okio.g FlutterError() {
            return this.IsEnabledMessageCompanion;
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.ResponseBody
        @Nullable
        public final MediaType ColorUtils() {
            return this.ColorUtils;
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.ResponseBody
        public final long IsEnabledMessage() {
            return this.FlutterError;
        }
    }
}
