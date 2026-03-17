package com.tencent.cloud.ai.network.okhttp3.internal.ws;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.tencent.cloud.ai.network.okio.ByteString;
import com.tencent.cloud.ai.network.okio.e;
import com.tencent.cloud.ai.network.okio.g;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public final class WebSocketReader {
    public boolean ColorUtils;
    public final boolean ColorUtilsCompanion;
    public final FrameCallback FlutterError;
    public final g IsEnabledMessage;
    public int IsEnabledMessageCompanion;
    public boolean ToggleMessage;
    public long ToggleMessageCompanion;
    public boolean WakelockPlusApi;
    public final e.b WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final byte[] WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final e WakelockPlusApiCompanion = new e();
    public final e Messages_gKt = new e();

    public interface FrameCallback {
        void ColorUtilsCompanion();

        void FlutterError(ByteString byteString);

        void IsEnabledMessage(ByteString byteString);

        void IsEnabledMessage(String str);

        void IsEnabledMessageCompanion(int i, String str);
    }

    public WebSocketReader(boolean z, g gVar, FrameCallback frameCallback) {
        if (gVar == null) {
            throw new NullPointerException("source == null");
        }
        this.ColorUtilsCompanion = z;
        this.IsEnabledMessage = gVar;
        this.FlutterError = frameCallback;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = z ? null : new byte[4];
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = z ? null : new e.b();
    }

    public final void ColorUtils() throws ProtocolException {
        short sICustomTabsCallback;
        String strWakelockPlusApiCodec;
        long j = this.ToggleMessageCompanion;
        if (j > 0) {
            this.IsEnabledMessage.ColorUtils(this.WakelockPlusApiCompanion, j);
            if (!this.ColorUtilsCompanion) {
                e eVar = this.WakelockPlusApiCompanion;
                e.b bVar = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                if (bVar.FlutterError != null) {
                    throw new IllegalStateException("already attached to a buffer");
                }
                bVar.FlutterError = eVar;
                bVar.ColorUtilsCompanion = true;
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils(0L);
                WebSocketProtocol.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.close();
            }
        }
        switch (this.IsEnabledMessageCompanion) {
            case 8:
                e eVar2 = this.WakelockPlusApiCompanion;
                long j2 = eVar2.IsEnabledMessage;
                if (j2 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (j2 != 0) {
                    sICustomTabsCallback = eVar2.ICustomTabsCallback();
                    strWakelockPlusApiCodec = this.WakelockPlusApiCompanion.WakelockPlusApiCodec();
                    String strIsEnabledMessageCompanion = WebSocketProtocol.IsEnabledMessageCompanion(sICustomTabsCallback);
                    if (strIsEnabledMessageCompanion != null) {
                        throw new ProtocolException(strIsEnabledMessageCompanion);
                    }
                } else {
                    sICustomTabsCallback = 1005;
                    strWakelockPlusApiCodec = "";
                }
                this.FlutterError.IsEnabledMessageCompanion(sICustomTabsCallback, strWakelockPlusApiCodec);
                this.ColorUtils = true;
                return;
            case 9:
                this.FlutterError.IsEnabledMessage(new ByteString(this.WakelockPlusApiCompanion.ToggleMessage()));
                return;
            case 10:
                FrameCallback frameCallback = this.FlutterError;
                new ByteString(this.WakelockPlusApiCompanion.ToggleMessage());
                frameCallback.ColorUtilsCompanion();
                return;
            default:
                StringBuilder sb = new StringBuilder("Unknown control opcode: ");
                sb.append(Integer.toHexString(this.IsEnabledMessageCompanion));
                throw new ProtocolException(sb.toString());
        }
    }

    public final void IsEnabledMessageCompanion() throws IOException {
        if (!this.ColorUtils) {
            long jToggleMessage = this.IsEnabledMessage.IsEnabledMessage().ToggleMessage();
            this.IsEnabledMessage.IsEnabledMessage().M_();
            try {
                byte bWakelockPlusApiCompanioncodec2 = this.IsEnabledMessage.WakelockPlusApiCompanioncodec2();
                this.IsEnabledMessage.IsEnabledMessage().IsEnabledMessage(jToggleMessage, TimeUnit.NANOSECONDS);
                this.IsEnabledMessageCompanion = bWakelockPlusApiCompanioncodec2 & Ascii.SI;
                boolean z = (bWakelockPlusApiCompanioncodec2 & 128) != 0;
                this.WakelockPlusApi = z;
                boolean z2 = (bWakelockPlusApiCompanioncodec2 & 8) != 0;
                this.ToggleMessage = z2;
                if (z2 && !z) {
                    throw new ProtocolException("Control frames must be final.");
                }
                boolean z3 = (bWakelockPlusApiCompanioncodec2 & SignedBytes.MAX_POWER_OF_TWO) != 0;
                boolean z4 = (bWakelockPlusApiCompanioncodec2 & 32) != 0;
                boolean z5 = (bWakelockPlusApiCompanioncodec2 & 16) != 0;
                if (!z3 && !z4 && !z5) {
                    byte bWakelockPlusApiCompanioncodec22 = this.IsEnabledMessage.WakelockPlusApiCompanioncodec2();
                    boolean z6 = (bWakelockPlusApiCompanioncodec22 & 128) != 0;
                    boolean z7 = this.ColorUtilsCompanion;
                    if (z6 == z7) {
                        throw new ProtocolException(z7 ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
                    }
                    long j = bWakelockPlusApiCompanioncodec22 & 127;
                    this.ToggleMessageCompanion = j;
                    if (j == 126) {
                        this.ToggleMessageCompanion = ((long) this.IsEnabledMessage.ICustomTabsCallback()) & 65535;
                    } else if (j == 127) {
                        long j_CREATION = this.IsEnabledMessage._CREATION();
                        this.ToggleMessageCompanion = j_CREATION;
                        if (j_CREATION < 0) {
                            StringBuilder sb = new StringBuilder("Frame length 0x");
                            sb.append(Long.toHexString(this.ToggleMessageCompanion));
                            sb.append(" > 0x7FFFFFFFFFFFFFFF");
                            throw new ProtocolException(sb.toString());
                        }
                    }
                    if (this.ToggleMessage && this.ToggleMessageCompanion > 125) {
                        throw new ProtocolException("Control frame must be less than 125B.");
                    }
                    if (z6) {
                        this.IsEnabledMessage.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                        return;
                    }
                    return;
                }
                throw new ProtocolException("Reserved flags are unsupported.");
            } catch (Throwable th) {
                this.IsEnabledMessage.IsEnabledMessage().IsEnabledMessage(jToggleMessage, TimeUnit.NANOSECONDS);
                throw th;
            }
        }
        throw new IOException("closed");
    }
}
