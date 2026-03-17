package com.tencent.cloud.ai.network.okhttp3.internal.ws;

import com.tencent.cloud.ai.network.okio.ByteString;
import com.tencent.cloud.ai.network.okio.e;
import com.tencent.cloud.ai.network.okio.f;
import com.tencent.cloud.ai.network.okio.s;
import com.tencent.cloud.ai.network.okio.v;
import com.tencent.cloud.ai.network.okio.x;
import java.io.IOException;
import java.util.Random;

/* JADX INFO: loaded from: classes10.dex */
public final class WebSocketWriter {
    public final Random ColorUtils;
    public final e ColorUtilsCompanion;
    public final f FlutterError;
    public boolean IsEnabledMessage;
    public final boolean IsEnabledMessageCompanion;
    public final e Messages_gKt = new e();
    public final FrameSink ToggleMessage = new FrameSink();
    public boolean ToggleMessageCompanion;
    public final e.b WakelockPlusApi;
    public final byte[] WakelockPlusApiCompanion;

    public WebSocketWriter(boolean z, f fVar, Random random) {
        if (fVar == null) {
            throw new NullPointerException("sink == null");
        }
        if (random == null) {
            throw new NullPointerException("random == null");
        }
        this.IsEnabledMessageCompanion = z;
        this.FlutterError = fVar;
        this.ColorUtilsCompanion = fVar.ColorUtils();
        this.ColorUtils = random;
        this.WakelockPlusApiCompanion = z ? new byte[4] : null;
        this.WakelockPlusApi = z ? new e.b() : null;
    }

    public final class FrameSink implements v {
        public int ColorUtils;
        public boolean FlutterError;
        public long IsEnabledMessage;
        public boolean IsEnabledMessageCompanion;

        public FrameSink() {
        }

        @Override // com.tencent.cloud.ai.network.okio.v
        public final x IsEnabledMessage() {
            return WebSocketWriter.this.FlutterError.IsEnabledMessage();
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
        @Override // com.tencent.cloud.ai.network.okio.v
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void FlutterError(com.tencent.cloud.ai.network.okio.e r7, long r8) throws java.io.IOException {
            /*
                r6 = this;
                boolean r0 = r6.IsEnabledMessageCompanion
                if (r0 != 0) goto L45
                com.tencent.cloud.ai.network.okhttp3.internal.ws.WebSocketWriter r0 = com.tencent.cloud.ai.network.okhttp3.internal.ws.WebSocketWriter.this
                com.tencent.cloud.ai.network.okio.e r0 = r0.Messages_gKt
                r0.FlutterError(r7, r8)
                boolean r7 = r6.FlutterError
                r8 = 0
                if (r7 == 0) goto L27
                long r0 = r6.IsEnabledMessage
                r2 = -1
                int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r7 == 0) goto L27
                com.tencent.cloud.ai.network.okhttp3.internal.ws.WebSocketWriter r7 = com.tencent.cloud.ai.network.okhttp3.internal.ws.WebSocketWriter.this
                com.tencent.cloud.ai.network.okio.e r7 = r7.Messages_gKt
                long r2 = r7.IsEnabledMessage
                r4 = 8192(0x2000, double:4.0474E-320)
                long r0 = r0 - r4
                int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r7 <= 0) goto L27
                r7 = 1
                goto L28
            L27:
                r7 = r8
            L28:
                com.tencent.cloud.ai.network.okhttp3.internal.ws.WebSocketWriter r9 = com.tencent.cloud.ai.network.okhttp3.internal.ws.WebSocketWriter.this
                com.tencent.cloud.ai.network.okio.e r9 = r9.Messages_gKt
                long r2 = r9.ArtificialStackFrames()
                r0 = 0
                int r9 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r9 <= 0) goto L44
                if (r7 != 0) goto L44
                com.tencent.cloud.ai.network.okhttp3.internal.ws.WebSocketWriter r0 = com.tencent.cloud.ai.network.okhttp3.internal.ws.WebSocketWriter.this
                int r1 = r6.ColorUtils
                boolean r4 = r6.FlutterError
                r5 = 0
                r0.IsEnabledMessage(r1, r2, r4, r5)
                r6.FlutterError = r8
            L44:
                return
            L45:
                java.io.IOException r7 = new java.io.IOException
                java.lang.String r8 = "closed"
                r7.<init>(r8)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.internal.ws.WebSocketWriter.FrameSink.FlutterError(com.tencent.cloud.ai.network.okio.e, long):void");
        }

        @Override // com.tencent.cloud.ai.network.okio.v, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (!this.IsEnabledMessageCompanion) {
                WebSocketWriter webSocketWriter = WebSocketWriter.this;
                webSocketWriter.IsEnabledMessage(this.ColorUtils, webSocketWriter.Messages_gKt.IsEnabledMessage, this.FlutterError, true);
                this.IsEnabledMessageCompanion = true;
                WebSocketWriter.this.ToggleMessageCompanion = false;
                return;
            }
            throw new IOException("closed");
        }

        @Override // com.tencent.cloud.ai.network.okio.v, java.io.Flushable
        public final void flush() throws IOException {
            if (!this.IsEnabledMessageCompanion) {
                WebSocketWriter webSocketWriter = WebSocketWriter.this;
                webSocketWriter.IsEnabledMessage(this.ColorUtils, webSocketWriter.Messages_gKt.IsEnabledMessage, this.FlutterError, false);
                this.FlutterError = false;
                return;
            }
            throw new IOException("closed");
        }
    }

    public final void IsEnabledMessage(int i, ByteString byteString) throws IOException {
        if (!this.IsEnabledMessage) {
            int iFlutterError = byteString.FlutterError();
            if (iFlutterError <= 125) {
                this.ColorUtilsCompanion.IsEnabledMessage(i | 128);
                if (this.IsEnabledMessageCompanion) {
                    this.ColorUtilsCompanion.IsEnabledMessage(iFlutterError | 128);
                    this.ColorUtils.nextBytes(this.WakelockPlusApiCompanion);
                    e eVar = this.ColorUtilsCompanion;
                    byte[] bArr = this.WakelockPlusApiCompanion;
                    if (bArr != null) {
                        eVar.ColorUtils(bArr, 0, bArr.length);
                        if (iFlutterError > 0) {
                            e eVar2 = this.ColorUtilsCompanion;
                            long j = eVar2.IsEnabledMessage;
                            if (byteString != null) {
                                byteString.ColorUtils(eVar2);
                                e eVar3 = this.ColorUtilsCompanion;
                                e.b bVar = this.WakelockPlusApi;
                                if (bVar.FlutterError == null) {
                                    bVar.FlutterError = eVar3;
                                    bVar.ColorUtilsCompanion = true;
                                    this.WakelockPlusApi.ColorUtils(j);
                                    WebSocketProtocol.ColorUtils(this.WakelockPlusApi, this.WakelockPlusApiCompanion);
                                    this.WakelockPlusApi.close();
                                } else {
                                    throw new IllegalStateException("already attached to a buffer");
                                }
                            } else {
                                throw new IllegalArgumentException("byteString == null");
                            }
                        }
                    } else {
                        throw new IllegalArgumentException("source == null");
                    }
                } else {
                    this.ColorUtilsCompanion.IsEnabledMessage(iFlutterError);
                    e eVar4 = this.ColorUtilsCompanion;
                    if (byteString != null) {
                        byteString.ColorUtils(eVar4);
                    } else {
                        throw new IllegalArgumentException("byteString == null");
                    }
                }
                this.FlutterError.flush();
                return;
            }
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        throw new IOException("closed");
    }

    public final void IsEnabledMessage(int i, long j, boolean z, boolean z2) throws IOException {
        if (!this.IsEnabledMessage) {
            if (!z) {
                i = 0;
            }
            if (z2) {
                i |= 128;
            }
            this.ColorUtilsCompanion.IsEnabledMessage(i);
            int i2 = this.IsEnabledMessageCompanion ? 128 : 0;
            if (j <= 125) {
                this.ColorUtilsCompanion.IsEnabledMessage(i2 | ((int) j));
            } else if (j <= 65535) {
                this.ColorUtilsCompanion.IsEnabledMessage(i2 | 126);
                this.ColorUtilsCompanion.ColorUtilsCompanion((int) j);
            } else {
                this.ColorUtilsCompanion.IsEnabledMessage(i2 | 127);
                e eVar = this.ColorUtilsCompanion;
                s sVarColorUtils = eVar.ColorUtils(8);
                byte[] bArr = sVarColorUtils.IsEnabledMessageCompanion;
                int i3 = sVarColorUtils.ColorUtils;
                bArr[i3] = (byte) ((j >>> 56) & 255);
                bArr[i3 + 1] = (byte) ((j >>> 48) & 255);
                bArr[i3 + 2] = (byte) ((j >>> 40) & 255);
                bArr[i3 + 3] = (byte) ((j >>> 32) & 255);
                bArr[i3 + 4] = (byte) ((j >>> 24) & 255);
                bArr[i3 + 5] = (byte) ((j >>> 16) & 255);
                bArr[i3 + 6] = (byte) ((j >>> 8) & 255);
                bArr[i3 + 7] = (byte) (j & 255);
                sVarColorUtils.ColorUtils = i3 + 8;
                eVar.IsEnabledMessage += 8;
            }
            if (this.IsEnabledMessageCompanion) {
                this.ColorUtils.nextBytes(this.WakelockPlusApiCompanion);
                e eVar2 = this.ColorUtilsCompanion;
                byte[] bArr2 = this.WakelockPlusApiCompanion;
                if (bArr2 != null) {
                    eVar2.ColorUtils(bArr2, 0, bArr2.length);
                    if (j > 0) {
                        e eVar3 = this.ColorUtilsCompanion;
                        long j2 = eVar3.IsEnabledMessage;
                        eVar3.FlutterError(this.Messages_gKt, j);
                        e eVar4 = this.ColorUtilsCompanion;
                        e.b bVar = this.WakelockPlusApi;
                        if (bVar.FlutterError == null) {
                            bVar.FlutterError = eVar4;
                            bVar.ColorUtilsCompanion = true;
                            this.WakelockPlusApi.ColorUtils(j2);
                            WebSocketProtocol.ColorUtils(this.WakelockPlusApi, this.WakelockPlusApiCompanion);
                            this.WakelockPlusApi.close();
                        } else {
                            throw new IllegalStateException("already attached to a buffer");
                        }
                    }
                } else {
                    throw new IllegalArgumentException("source == null");
                }
            } else {
                this.ColorUtilsCompanion.FlutterError(this.Messages_gKt, j);
            }
            this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
            return;
        }
        throw new IOException("closed");
    }
}
