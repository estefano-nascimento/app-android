package com.tencent.cloud.ai.network.okhttp3.internal.connection;

import com.tencent.cloud.ai.network.okhttp3.Call;
import com.tencent.cloud.ai.network.okhttp3.Response;
import com.tencent.cloud.ai.network.okhttp3.internal.ws.RealWebSocket;
import com.tencent.cloud.ai.network.okhttp3.m;
import com.tencent.cloud.ai.network.okio.v;
import com.tencent.cloud.ai.network.okio.w;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b {
    public final c ColorUtils;
    public final j ColorUtilsCompanion;
    public final m FlutterError;
    public final Call IsEnabledMessage;
    public final com.tencent.cloud.ai.network.okhttp3.internal.http.a IsEnabledMessageCompanion;
    public boolean WakelockPlusApi;

    public final class a extends com.tencent.cloud.ai.network.okio.h {
        public boolean ColorUtilsCompanion;
        public boolean FlutterError;
        public long IsEnabledMessage;
        public long IsEnabledMessageCompanion;

        @Override // com.tencent.cloud.ai.network.okio.v, java.io.Flushable
        public final void flush() throws IOException {
            try {
                this.ToggleMessageCompanion.flush();
            } catch (IOException e) {
                if (this.ColorUtilsCompanion) {
                    throw e;
                }
                this.ColorUtilsCompanion = true;
                throw b.this.IsEnabledMessageCompanion(false, true, e);
            }
        }

        public a(v vVar, long j) {
            super(vVar);
            this.IsEnabledMessage = j;
        }

        @Override // com.tencent.cloud.ai.network.okio.v
        public final void FlutterError(com.tencent.cloud.ai.network.okio.e eVar, long j) throws IOException {
            if (this.FlutterError) {
                throw new IllegalStateException("closed");
            }
            long j2 = this.IsEnabledMessage;
            if (j2 != -1 && this.IsEnabledMessageCompanion + j > j2) {
                StringBuilder sb = new StringBuilder("expected ");
                sb.append(this.IsEnabledMessage);
                sb.append(" bytes but received ");
                sb.append(this.IsEnabledMessageCompanion + j);
                throw new ProtocolException(sb.toString());
            }
            try {
                this.ToggleMessageCompanion.FlutterError(eVar, j);
                this.IsEnabledMessageCompanion += j;
            } catch (IOException e) {
                if (this.ColorUtilsCompanion) {
                    throw e;
                }
                this.ColorUtilsCompanion = true;
                throw b.this.IsEnabledMessageCompanion(false, true, e);
            }
        }

        @Override // com.tencent.cloud.ai.network.okio.v, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            long j = this.IsEnabledMessage;
            if (j != -1 && this.IsEnabledMessageCompanion != j) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                this.ToggleMessageCompanion.close();
                if (this.ColorUtilsCompanion) {
                    return;
                }
                this.ColorUtilsCompanion = true;
                b.this.IsEnabledMessageCompanion(false, true, null);
            } catch (IOException e) {
                if (this.ColorUtilsCompanion) {
                    throw e;
                }
                this.ColorUtilsCompanion = true;
                throw b.this.IsEnabledMessageCompanion(false, true, e);
            }
        }
    }

    /* JADX INFO: renamed from: com.tencent.cloud.ai.network.okhttp3.internal.connection.b$b */
    public final class C0252b extends com.tencent.cloud.ai.network.okio.i {
        public final long ColorUtils;
        public boolean ColorUtilsCompanion;
        public long FlutterError;
        public boolean IsEnabledMessage;

        public C0252b(w wVar, long j) {
            super(wVar);
            this.ColorUtils = j;
            if (j != 0 || this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            b.this.IsEnabledMessageCompanion(true, false, null);
        }

        @Override // com.tencent.cloud.ai.network.okio.w
        public final long ColorUtilsCompanion(com.tencent.cloud.ai.network.okio.e eVar, long j) throws IOException {
            if (this.IsEnabledMessage) {
                throw new IllegalStateException("closed");
            }
            try {
                long jColorUtilsCompanion = this.ToggleMessage.ColorUtilsCompanion(eVar, j);
                if (jColorUtilsCompanion == -1) {
                    if (!this.ColorUtilsCompanion) {
                        this.ColorUtilsCompanion = true;
                        b.this.IsEnabledMessageCompanion(true, false, null);
                    }
                    return -1L;
                }
                long j2 = this.FlutterError + jColorUtilsCompanion;
                long j3 = this.ColorUtils;
                if (j3 != -1 && j2 > j3) {
                    StringBuilder sb = new StringBuilder("expected ");
                    sb.append(this.ColorUtils);
                    sb.append(" bytes but received ");
                    sb.append(j2);
                    throw new ProtocolException(sb.toString());
                }
                this.FlutterError = j2;
                if (j2 == j3 && !this.ColorUtilsCompanion) {
                    this.ColorUtilsCompanion = true;
                    b.this.IsEnabledMessageCompanion(true, false, null);
                }
                return jColorUtilsCompanion;
            } catch (IOException e) {
                if (this.ColorUtilsCompanion) {
                    throw e;
                }
                this.ColorUtilsCompanion = true;
                throw b.this.IsEnabledMessageCompanion(true, false, e);
            }
        }

        @Override // com.tencent.cloud.ai.network.okio.w, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            try {
                this.ToggleMessage.close();
                if (this.ColorUtilsCompanion) {
                    return;
                }
                this.ColorUtilsCompanion = true;
                b.this.IsEnabledMessageCompanion(true, false, null);
            } catch (IOException e) {
                if (this.ColorUtilsCompanion) {
                    throw e;
                }
                this.ColorUtilsCompanion = true;
                throw b.this.IsEnabledMessageCompanion(true, false, e);
            }
        }
    }

    public b(j jVar, Call call, m mVar, c cVar, com.tencent.cloud.ai.network.okhttp3.internal.http.a aVar) {
        this.ColorUtilsCompanion = jVar;
        this.IsEnabledMessage = call;
        this.FlutterError = mVar;
        this.ColorUtils = cVar;
        this.IsEnabledMessageCompanion = aVar;
    }

    @Nullable
    public final Response.Builder IsEnabledMessage(boolean z) throws IOException {
        try {
            Response.Builder builderColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(z);
            if (builderColorUtilsCompanion != null) {
                builderColorUtilsCompanion.IsEnabledMessageCompanion = this;
            }
            return builderColorUtilsCompanion;
        } catch (IOException e) {
            IsEnabledMessageCompanion(e);
            throw e;
        }
    }

    public final RealWebSocket.Streams FlutterError() throws SocketException {
        j jVar = this.ColorUtilsCompanion;
        if (!jVar.WakelockPlusApiCodec) {
            jVar.WakelockPlusApiCodec = true;
            jVar.WakelockPlusApi.IsEnabledMessageCompanion();
            e eVarFlutterError = this.IsEnabledMessageCompanion.FlutterError();
            eVarFlutterError.ColorUtilsCompanion.setSoTimeout(0);
            eVarFlutterError.ColorUtils();
            return new d(eVarFlutterError.Messages_gKt, eVarFlutterError.ToggleMessageCompanion, this);
        }
        throw new IllegalStateException();
    }

    public final void IsEnabledMessageCompanion(IOException iOException) {
        this.ColorUtils.IsEnabledMessage();
        e eVarFlutterError = this.IsEnabledMessageCompanion.FlutterError();
        if (!e.IsEnabledMessage && Thread.holdsLock(eVarFlutterError.IsEnabledMessageCompanion)) {
            throw new AssertionError();
        }
        synchronized (eVarFlutterError.IsEnabledMessageCompanion) {
            if (iOException instanceof com.tencent.cloud.ai.network.okhttp3.internal.http2.v) {
                com.tencent.cloud.ai.network.okhttp3.internal.http2.b bVar = ((com.tencent.cloud.ai.network.okhttp3.internal.http2.v) iOException).IsEnabledMessage;
                if (bVar == com.tencent.cloud.ai.network.okhttp3.internal.http2.b.REFUSED_STREAM) {
                    int i = eVarFlutterError.ArtificialStackFrames + 1;
                    eVarFlutterError.ArtificialStackFrames = i;
                    if (i > 1) {
                        eVarFlutterError.WakelockPlusApiCodec = true;
                        eVarFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0++;
                    }
                } else if (bVar != com.tencent.cloud.ai.network.okhttp3.internal.http2.b.CANCEL) {
                    eVarFlutterError.WakelockPlusApiCodec = true;
                    eVarFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0++;
                }
            } else if (eVarFlutterError.WakelockPlusApiCompanion == null || (iOException instanceof com.tencent.cloud.ai.network.okhttp3.internal.http2.a)) {
                eVarFlutterError.WakelockPlusApiCodec = true;
                if (eVarFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1 == 0) {
                    eVarFlutterError.IsEnabledMessageCompanion.ColorUtils(eVarFlutterError.FlutterError, iOException);
                    eVarFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0++;
                }
            }
        }
    }

    @Nullable
    public final IOException IsEnabledMessageCompanion(boolean z, boolean z2, @Nullable IOException iOException) {
        if (iOException != null) {
            IsEnabledMessageCompanion(iOException);
        }
        return this.ColorUtilsCompanion.FlutterError(this, z2, z, iOException);
    }
}
