package com.tencent.cloud.ai.network.okhttp3.internal.http1;

import android.support.v4.media.session.PlaybackStateCompat;
import com.dynatrace.android.agent.Global;
import com.google.common.net.HttpHeaders;
import com.tencent.cloud.ai.network.okhttp3.OkHttpClient;
import com.tencent.cloud.ai.network.okhttp3.Request;
import com.tencent.cloud.ai.network.okhttp3.RequestBody;
import com.tencent.cloud.ai.network.okhttp3.Response;
import com.tencent.cloud.ai.network.okhttp3.o;
import com.tencent.cloud.ai.network.okhttp3.p;
import com.tencent.cloud.ai.network.okio.j;
import com.tencent.cloud.ai.network.okio.v;
import com.tencent.cloud.ai.network.okio.w;
import com.tencent.cloud.ai.network.okio.x;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements com.tencent.cloud.ai.network.okhttp3.internal.http.a {
    public final OkHttpClient ColorUtilsCompanion;
    public final com.tencent.cloud.ai.network.okhttp3.internal.connection.e FlutterError;
    public final com.tencent.cloud.ai.network.okio.f IsEnabledMessage;
    public final com.tencent.cloud.ai.network.okio.g IsEnabledMessageCompanion;
    public o Messages_gKt;
    public int ColorUtils = 0;
    public long ToggleMessageCompanion = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;

    public abstract class b implements w {
        public final j ColorUtilsCompanion;
        public boolean IsEnabledMessage;

        private b() {
            this.ColorUtilsCompanion = new j(a.this.IsEnabledMessageCompanion.IsEnabledMessage());
        }

        @Override // com.tencent.cloud.ai.network.okio.w
        public long ColorUtilsCompanion(com.tencent.cloud.ai.network.okio.e eVar, long j) throws IOException {
            try {
                return a.this.IsEnabledMessageCompanion.ColorUtilsCompanion(eVar, j);
            } catch (IOException e) {
                a.this.FlutterError.ColorUtils();
                ColorUtilsCompanion();
                throw e;
            }
        }

        public final void ColorUtilsCompanion() {
            int i = a.this.ColorUtils;
            if (i == 6) {
                return;
            }
            if (i == 5) {
                a.ColorUtils(this.ColorUtilsCompanion);
                a.this.ColorUtils = 6;
            } else {
                StringBuilder sb = new StringBuilder("state: ");
                sb.append(a.this.ColorUtils);
                throw new IllegalStateException(sb.toString());
            }
        }

        public /* synthetic */ b(a aVar, byte b) {
            this();
        }

        @Override // com.tencent.cloud.ai.network.okio.w
        public final x IsEnabledMessage() {
            return this.ColorUtilsCompanion;
        }
    }

    public class d extends b {
        public long ColorUtils;
        public final p IsEnabledMessageCompanion;
        public boolean WakelockPlusApiCompanion;

        public d(p pVar) {
            super(a.this, (byte) 0);
            this.ColorUtils = -1L;
            this.WakelockPlusApiCompanion = true;
            this.IsEnabledMessageCompanion = pVar;
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.internal.http1.a.b, com.tencent.cloud.ai.network.okio.w
        public final long ColorUtilsCompanion(com.tencent.cloud.ai.network.okio.e eVar, long j) throws IOException {
            if (j < 0) {
                StringBuilder sb = new StringBuilder("byteCount < 0: ");
                sb.append(j);
                throw new IllegalArgumentException(sb.toString());
            }
            if (this.IsEnabledMessage) {
                throw new IllegalStateException("closed");
            }
            if (!this.WakelockPlusApiCompanion) {
                return -1L;
            }
            long j2 = this.ColorUtils;
            if (j2 == 0 || j2 == -1) {
                if (j2 != -1) {
                    a.this.IsEnabledMessageCompanion.Messages_gKt();
                }
                try {
                    this.ColorUtils = a.this.IsEnabledMessageCompanion.ColorUtilsCompanion();
                    String strTrim = a.this.IsEnabledMessageCompanion.Messages_gKt().trim();
                    if (this.ColorUtils < 0 || !(strTrim.isEmpty() || strTrim.startsWith(Global.SEMICOLON))) {
                        StringBuilder sb2 = new StringBuilder("expected chunk size and optional extensions but was \"");
                        sb2.append(this.ColorUtils);
                        sb2.append(strTrim);
                        sb2.append("\"");
                        throw new ProtocolException(sb2.toString());
                    }
                    if (this.ColorUtils == 0) {
                        this.WakelockPlusApiCompanion = false;
                        a aVar = a.this;
                        aVar.Messages_gKt = aVar.ColorUtilsCompanion();
                        com.tencent.cloud.ai.network.okhttp3.internal.http.c.IsEnabledMessage(a.this.ColorUtilsCompanion.ArtificialStackFrames, this.IsEnabledMessageCompanion, a.this.Messages_gKt);
                        ColorUtilsCompanion();
                    }
                    if (!this.WakelockPlusApiCompanion) {
                        return -1L;
                    }
                } catch (NumberFormatException e) {
                    throw new ProtocolException(e.getMessage());
                }
            }
            long jColorUtilsCompanion = super.ColorUtilsCompanion(eVar, Math.min(j, this.ColorUtils));
            if (jColorUtilsCompanion != -1) {
                this.ColorUtils -= jColorUtilsCompanion;
                return jColorUtilsCompanion;
            }
            a.this.FlutterError.ColorUtils();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            ColorUtilsCompanion();
            throw protocolException;
        }

        @Override // com.tencent.cloud.ai.network.okio.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.IsEnabledMessage) {
                return;
            }
            if (this.WakelockPlusApiCompanion && !com.tencent.cloud.ai.network.okhttp3.internal.c.FlutterError(this, TimeUnit.MILLISECONDS)) {
                a.this.FlutterError.ColorUtils();
                ColorUtilsCompanion();
            }
            this.IsEnabledMessage = true;
        }
    }

    public class e extends b {
        public long IsEnabledMessageCompanion;

        public e(long j) {
            super(a.this, (byte) 0);
            this.IsEnabledMessageCompanion = j;
            if (j == 0) {
                ColorUtilsCompanion();
            }
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.internal.http1.a.b, com.tencent.cloud.ai.network.okio.w
        public final long ColorUtilsCompanion(com.tencent.cloud.ai.network.okio.e eVar, long j) throws IOException {
            if (j < 0) {
                StringBuilder sb = new StringBuilder("byteCount < 0: ");
                sb.append(j);
                throw new IllegalArgumentException(sb.toString());
            }
            if (this.IsEnabledMessage) {
                throw new IllegalStateException("closed");
            }
            long j2 = this.IsEnabledMessageCompanion;
            if (j2 == 0) {
                return -1L;
            }
            long jColorUtilsCompanion = super.ColorUtilsCompanion(eVar, Math.min(j2, j));
            if (jColorUtilsCompanion == -1) {
                a.this.FlutterError.ColorUtils();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                ColorUtilsCompanion();
                throw protocolException;
            }
            long j3 = this.IsEnabledMessageCompanion - jColorUtilsCompanion;
            this.IsEnabledMessageCompanion = j3;
            if (j3 == 0) {
                ColorUtilsCompanion();
            }
            return jColorUtilsCompanion;
        }

        @Override // com.tencent.cloud.ai.network.okio.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.IsEnabledMessage) {
                return;
            }
            if (this.IsEnabledMessageCompanion != 0 && !com.tencent.cloud.ai.network.okhttp3.internal.c.FlutterError(this, TimeUnit.MILLISECONDS)) {
                a.this.FlutterError.ColorUtils();
                ColorUtilsCompanion();
            }
            this.IsEnabledMessage = true;
        }
    }

    public final class f implements v {
        public final j ColorUtilsCompanion;
        public boolean FlutterError;

        public f() {
            this.ColorUtilsCompanion = new j(a.this.IsEnabledMessage.IsEnabledMessage());
        }

        @Override // com.tencent.cloud.ai.network.okio.v
        public final void FlutterError(com.tencent.cloud.ai.network.okio.e eVar, long j) {
            if (this.FlutterError) {
                throw new IllegalStateException("closed");
            }
            com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion(eVar.IsEnabledMessage, 0L, j);
            a.this.IsEnabledMessage.FlutterError(eVar, j);
        }

        @Override // com.tencent.cloud.ai.network.okio.v, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            a.ColorUtils(this.ColorUtilsCompanion);
            a.this.ColorUtils = 3;
        }

        @Override // com.tencent.cloud.ai.network.okio.v, java.io.Flushable
        public final void flush() {
            if (this.FlutterError) {
                return;
            }
            a.this.IsEnabledMessage.flush();
        }

        @Override // com.tencent.cloud.ai.network.okio.v
        public final x IsEnabledMessage() {
            return this.ColorUtilsCompanion;
        }
    }

    public class g extends b {
        public boolean ColorUtils;

        public g(a aVar) {
            super(aVar, (byte) 0);
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.internal.http1.a.b, com.tencent.cloud.ai.network.okio.w
        public final long ColorUtilsCompanion(com.tencent.cloud.ai.network.okio.e eVar, long j) throws IOException {
            if (j < 0) {
                StringBuilder sb = new StringBuilder("byteCount < 0: ");
                sb.append(j);
                throw new IllegalArgumentException(sb.toString());
            }
            if (this.IsEnabledMessage) {
                throw new IllegalStateException("closed");
            }
            if (this.ColorUtils) {
                return -1L;
            }
            long jColorUtilsCompanion = super.ColorUtilsCompanion(eVar, j);
            if (jColorUtilsCompanion != -1) {
                return jColorUtilsCompanion;
            }
            this.ColorUtils = true;
            ColorUtilsCompanion();
            return -1L;
        }

        @Override // com.tencent.cloud.ai.network.okio.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.IsEnabledMessage) {
                return;
            }
            if (!this.ColorUtils) {
                ColorUtilsCompanion();
            }
            this.IsEnabledMessage = true;
        }
    }

    public a(OkHttpClient okHttpClient, com.tencent.cloud.ai.network.okhttp3.internal.connection.e eVar, com.tencent.cloud.ai.network.okio.g gVar, com.tencent.cloud.ai.network.okio.f fVar) {
        this.ColorUtilsCompanion = okHttpClient;
        this.FlutterError = eVar;
        this.IsEnabledMessageCompanion = gVar;
        this.IsEnabledMessage = fVar;
    }

    public static void ColorUtils(j jVar) {
        x xVar = jVar.FlutterError;
        jVar.FlutterError = x.ToggleMessage;
        xVar.L_();
        xVar.M_();
    }

    public final o ColorUtilsCompanion() {
        o.a aVar = new o.a();
        while (true) {
            String strColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(this.ToggleMessageCompanion);
            this.ToggleMessageCompanion -= (long) strColorUtilsCompanion.length();
            if (strColorUtilsCompanion.length() == 0) {
                return new o(aVar);
            }
            int iIndexOf = strColorUtilsCompanion.indexOf(Global.COLON, 1);
            if (iIndexOf != -1) {
                String strSubstring = strColorUtilsCompanion.substring(0, iIndexOf);
                String strSubstring2 = strColorUtilsCompanion.substring(iIndexOf + 1);
                aVar.ColorUtils.add(strSubstring);
                aVar.ColorUtils.add(strSubstring2.trim());
            } else if (strColorUtilsCompanion.startsWith(Global.COLON)) {
                String strSubstring3 = strColorUtilsCompanion.substring(1);
                aVar.ColorUtils.add("");
                aVar.ColorUtils.add(strSubstring3.trim());
            } else {
                aVar.ColorUtils.add("");
                aVar.ColorUtils.add(strColorUtilsCompanion.trim());
            }
        }
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.http.a
    public final void IsEnabledMessage() {
        this.IsEnabledMessage.flush();
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.http.a
    public final w ColorUtilsCompanion(Response response) {
        if (!com.tencent.cloud.ai.network.okhttp3.internal.http.c.ColorUtilsCompanion(response)) {
            return ColorUtilsCompanion(0L);
        }
        String strColorUtils = response.Messages_gKt.ColorUtils(HttpHeaders.TRANSFER_ENCODING);
        if (strColorUtils == null) {
            strColorUtils = null;
        }
        if ("chunked".equalsIgnoreCase(strColorUtils)) {
            p pVar = response.FlutterError.ColorUtils;
            if (this.ColorUtils == 4) {
                this.ColorUtils = 5;
                return new d(pVar);
            }
            StringBuilder sb = new StringBuilder("state: ");
            sb.append(this.ColorUtils);
            throw new IllegalStateException(sb.toString());
        }
        long jIsEnabledMessageCompanion = com.tencent.cloud.ai.network.okhttp3.internal.http.c.IsEnabledMessageCompanion(response);
        if (jIsEnabledMessageCompanion != -1) {
            return ColorUtilsCompanion(jIsEnabledMessageCompanion);
        }
        if (this.ColorUtils == 4) {
            this.ColorUtils = 5;
            this.FlutterError.ColorUtils();
            return new g(this);
        }
        StringBuilder sb2 = new StringBuilder("state: ");
        sb2.append(this.ColorUtils);
        throw new IllegalStateException(sb2.toString());
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.http.a
    public final void IsEnabledMessageCompanion() {
        com.tencent.cloud.ai.network.okhttp3.internal.connection.e eVar = this.FlutterError;
        if (eVar != null) {
            com.tencent.cloud.ai.network.okhttp3.internal.c.FlutterError(eVar.ColorUtils);
        }
    }

    public final class c implements v {
        public final j ColorUtilsCompanion;
        public boolean IsEnabledMessageCompanion;

        public c() {
            this.ColorUtilsCompanion = new j(a.this.IsEnabledMessage.IsEnabledMessage());
        }

        @Override // com.tencent.cloud.ai.network.okio.v, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            synchronized (this) {
                if (this.IsEnabledMessageCompanion) {
                    return;
                }
                this.IsEnabledMessageCompanion = true;
                a.this.IsEnabledMessage.IsEnabledMessageCompanion("0\r\n\r\n");
                a.ColorUtils(this.ColorUtilsCompanion);
                a.this.ColorUtils = 3;
            }
        }

        @Override // com.tencent.cloud.ai.network.okio.v, java.io.Flushable
        public final void flush() {
            synchronized (this) {
                if (this.IsEnabledMessageCompanion) {
                    return;
                }
                a.this.IsEnabledMessage.flush();
            }
        }

        @Override // com.tencent.cloud.ai.network.okio.v
        public final void FlutterError(com.tencent.cloud.ai.network.okio.e eVar, long j) {
            if (this.IsEnabledMessageCompanion) {
                throw new IllegalStateException("closed");
            }
            if (j == 0) {
                return;
            }
            a.this.IsEnabledMessage.FlutterError(j);
            a.this.IsEnabledMessage.IsEnabledMessageCompanion("\r\n");
            a.this.IsEnabledMessage.FlutterError(eVar, j);
            a.this.IsEnabledMessage.IsEnabledMessageCompanion("\r\n");
        }

        @Override // com.tencent.cloud.ai.network.okio.v
        public final x IsEnabledMessage() {
            return this.ColorUtilsCompanion;
        }
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.http.a
    public final void ColorUtils() {
        this.IsEnabledMessage.flush();
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.http.a
    public final void FlutterError(Request request) {
        Proxy.Type type = this.FlutterError.FlutterError.IsEnabledMessageCompanion.type();
        StringBuilder sb = new StringBuilder();
        sb.append(request.ColorUtilsCompanion);
        sb.append(' ');
        if (!request.ColorUtils.FlutterError.equals("https") && type == Proxy.Type.HTTP) {
            sb.append(request.ColorUtils);
        } else {
            sb.append(com.tencent.cloud.ai.network.okhttp3.internal.d.IsEnabledMessageCompanion(request.ColorUtils));
        }
        sb.append(" HTTP/1.1");
        ColorUtilsCompanion(request.IsEnabledMessage, sb.toString());
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.http.a
    public final long ColorUtils(Response response) {
        if (!com.tencent.cloud.ai.network.okhttp3.internal.http.c.ColorUtilsCompanion(response)) {
            return 0L;
        }
        String strColorUtils = response.Messages_gKt.ColorUtils(HttpHeaders.TRANSFER_ENCODING);
        if (strColorUtils == null) {
            strColorUtils = null;
        }
        if ("chunked".equalsIgnoreCase(strColorUtils)) {
            return -1L;
        }
        return com.tencent.cloud.ai.network.okhttp3.internal.http.c.IsEnabledMessageCompanion(response);
    }

    public final void ColorUtilsCompanion(o oVar, String str) {
        if (this.ColorUtils == 0) {
            this.IsEnabledMessage.IsEnabledMessageCompanion(str).IsEnabledMessageCompanion("\r\n");
            int length = oVar.IsEnabledMessage.length / 2;
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                this.IsEnabledMessage.IsEnabledMessageCompanion(oVar.IsEnabledMessage[i2]).IsEnabledMessageCompanion(": ").IsEnabledMessageCompanion(oVar.IsEnabledMessage[i2 + 1]).IsEnabledMessageCompanion("\r\n");
            }
            this.IsEnabledMessage.IsEnabledMessageCompanion("\r\n");
            this.ColorUtils = 1;
            return;
        }
        StringBuilder sb = new StringBuilder("state: ");
        sb.append(this.ColorUtils);
        throw new IllegalStateException(sb.toString());
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.http.a
    public final Response.Builder ColorUtilsCompanion(boolean z) {
        int i = this.ColorUtils;
        if (i != 1 && i != 3) {
            StringBuilder sb = new StringBuilder("state: ");
            sb.append(this.ColorUtils);
            throw new IllegalStateException(sb.toString());
        }
        try {
            String strColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(this.ToggleMessageCompanion);
            this.ToggleMessageCompanion -= (long) strColorUtilsCompanion.length();
            com.tencent.cloud.ai.network.okhttp3.internal.http.e eVarColorUtilsCompanion = com.tencent.cloud.ai.network.okhttp3.internal.http.e.ColorUtilsCompanion(strColorUtilsCompanion);
            Response.Builder builder = new Response.Builder();
            builder.Messages_gKt = eVarColorUtilsCompanion.FlutterError;
            builder.ColorUtils = eVarColorUtilsCompanion.ColorUtils;
            builder.ToggleMessage = eVarColorUtilsCompanion.IsEnabledMessage;
            o oVarColorUtilsCompanion = ColorUtilsCompanion();
            o.a aVar = new o.a();
            Collections.addAll(aVar.ColorUtils, oVarColorUtilsCompanion.IsEnabledMessage);
            builder.WakelockPlusApi = aVar;
            if (z && eVarColorUtilsCompanion.ColorUtils == 100) {
                return null;
            }
            if (eVarColorUtilsCompanion.ColorUtils == 100) {
                this.ColorUtils = 3;
                return builder;
            }
            this.ColorUtils = 4;
            return builder;
        } catch (EOFException e2) {
            com.tencent.cloud.ai.network.okhttp3.internal.connection.e eVar = this.FlutterError;
            String strToggleMessage = eVar != null ? eVar.FlutterError.FlutterError.ColorUtilsCompanion.ToggleMessage() : Global.UNKNOWN;
            StringBuilder sb2 = new StringBuilder("unexpected end of stream on ");
            sb2.append(strToggleMessage);
            throw new IOException(sb2.toString(), e2);
        }
    }

    public final w ColorUtilsCompanion(long j) {
        if (this.ColorUtils == 4) {
            this.ColorUtils = 5;
            return new e(j);
        }
        StringBuilder sb = new StringBuilder("state: ");
        sb.append(this.ColorUtils);
        throw new IllegalStateException(sb.toString());
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.http.a
    public final v IsEnabledMessageCompanion(Request request, long j) {
        if (request.FlutterError != null) {
            RequestBody requestBody = request.FlutterError;
        }
        if ("chunked".equalsIgnoreCase(request.IsEnabledMessage.ColorUtils(HttpHeaders.TRANSFER_ENCODING))) {
            if (this.ColorUtils == 1) {
                this.ColorUtils = 2;
                return new c();
            }
            StringBuilder sb = new StringBuilder("state: ");
            sb.append(this.ColorUtils);
            throw new IllegalStateException(sb.toString());
        }
        if (j == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.ColorUtils == 1) {
            this.ColorUtils = 2;
            return new f();
        }
        StringBuilder sb2 = new StringBuilder("state: ");
        sb2.append(this.ColorUtils);
        throw new IllegalStateException(sb2.toString());
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.http.a
    public final com.tencent.cloud.ai.network.okhttp3.internal.connection.e FlutterError() {
        return this.FlutterError;
    }
}
