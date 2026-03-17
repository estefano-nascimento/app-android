package com.tencent.cloud.ai.network.okhttp3.internal.http2;

import com.google.common.primitives.SignedBytes;
import com.tencent.cloud.ai.network.okhttp3.internal.http2.d;
import com.tencent.cloud.ai.network.okio.w;
import com.tencent.cloud.ai.network.okio.x;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes10.dex */
public final class p implements Closeable {
    public static final Logger ColorUtils = Logger.getLogger(e.class.getName());
    public final com.tencent.cloud.ai.network.okio.g ColorUtilsCompanion;
    public final a FlutterError;
    public final boolean IsEnabledMessage;
    public final d.a IsEnabledMessageCompanion;

    public static final class a implements w {
        public int ColorUtils;
        public int ColorUtilsCompanion;
        public int FlutterError;
        public byte IsEnabledMessage;
        public final com.tencent.cloud.ai.network.okio.g IsEnabledMessageCompanion;
        public short ToggleMessageCompanion;

        public a(com.tencent.cloud.ai.network.okio.g gVar) {
            this.IsEnabledMessageCompanion = gVar;
        }

        @Override // com.tencent.cloud.ai.network.okio.w
        public final x IsEnabledMessage() {
            return this.IsEnabledMessageCompanion.IsEnabledMessage();
        }

        @Override // com.tencent.cloud.ai.network.okio.w, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // com.tencent.cloud.ai.network.okio.w
        public final long ColorUtilsCompanion(com.tencent.cloud.ai.network.okio.e eVar, long j) throws IOException {
            int i;
            int iCoroutineDebuggingKt;
            do {
                int i2 = this.ColorUtilsCompanion;
                if (i2 != 0) {
                    long jColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(eVar, Math.min(j, i2));
                    if (jColorUtilsCompanion == -1) {
                        return -1L;
                    }
                    this.ColorUtilsCompanion = (int) (((long) this.ColorUtilsCompanion) - jColorUtilsCompanion);
                    return jColorUtilsCompanion;
                }
                this.IsEnabledMessageCompanion.IsEnabledMessage(this.ToggleMessageCompanion);
                this.ToggleMessageCompanion = (short) 0;
                if ((this.IsEnabledMessage & 4) != 0) {
                    return -1L;
                }
                i = this.ColorUtils;
                int iColorUtils = p.ColorUtils(this.IsEnabledMessageCompanion);
                this.ColorUtilsCompanion = iColorUtils;
                this.FlutterError = iColorUtils;
                byte bWakelockPlusApiCompanioncodec2 = (byte) (this.IsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2() & 255);
                this.IsEnabledMessage = (byte) (this.IsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2() & 255);
                if (p.ColorUtils.isLoggable(Level.FINE)) {
                    p.ColorUtils.fine(e.ColorUtilsCompanion(true, this.ColorUtils, this.FlutterError, bWakelockPlusApiCompanioncodec2, this.IsEnabledMessage));
                }
                iCoroutineDebuggingKt = this.IsEnabledMessageCompanion.CoroutineDebuggingKt() & Integer.MAX_VALUE;
                this.ColorUtils = iCoroutineDebuggingKt;
                if (bWakelockPlusApiCompanioncodec2 != 9) {
                    e.ColorUtilsCompanion("%s != TYPE_CONTINUATION", Byte.valueOf(bWakelockPlusApiCompanioncodec2));
                    throw null;
                }
            } while (iCoroutineDebuggingKt == i);
            e.ColorUtilsCompanion("TYPE_CONTINUATION streamId changed", new Object[0]);
            throw null;
        }
    }

    public interface b {
    }

    public p(com.tencent.cloud.ai.network.okio.g gVar, boolean z) {
        this.ColorUtilsCompanion = gVar;
        this.IsEnabledMessage = z;
        a aVar = new a(gVar);
        this.FlutterError = aVar;
        this.IsEnabledMessageCompanion = new d.a(aVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.ColorUtilsCompanion.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:392:0x061f, code lost:
    
        if (r18 == false) goto L394;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x0621, code lost:
    
        r10.FlutterError(com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessage, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x0626, code lost:
    
        r1 = r19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ColorUtils(boolean r20, com.tencent.cloud.ai.network.okhttp3.internal.http2.p.b r21) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1642
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.internal.http2.p.ColorUtils(boolean, com.tencent.cloud.ai.network.okhttp3.internal.http2.p$b):boolean");
    }

    private List<c> IsEnabledMessageCompanion(int i, short s, byte b2, int i2) throws IOException {
        a aVar = this.FlutterError;
        aVar.ColorUtilsCompanion = i;
        aVar.FlutterError = i;
        aVar.ToggleMessageCompanion = s;
        aVar.IsEnabledMessage = b2;
        aVar.ColorUtils = i2;
        d.a aVar2 = this.IsEnabledMessageCompanion;
        while (!aVar2.IsEnabledMessageCompanion.WakelockPlusApiCompanion()) {
            byte bWakelockPlusApiCompanioncodec2 = aVar2.IsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2();
            int i3 = bWakelockPlusApiCompanioncodec2 & 255;
            if (i3 == 128) {
                throw new IOException("index == 0");
            }
            if ((bWakelockPlusApiCompanioncodec2 & 128) == 128) {
                int iIsEnabledMessageCompanion = aVar2.IsEnabledMessageCompanion(i3, 127);
                int i4 = iIsEnabledMessageCompanion - 1;
                if (i4 >= 0 && i4 <= d.IsEnabledMessageCompanion.length - 1) {
                    aVar2.IsEnabledMessage.add(d.IsEnabledMessageCompanion[i4]);
                } else {
                    int length = aVar2.ToggleMessage + 1 + (i4 - d.IsEnabledMessageCompanion.length);
                    if (length >= 0) {
                        c[] cVarArr = aVar2.FlutterError;
                        if (length < cVarArr.length) {
                            aVar2.IsEnabledMessage.add(cVarArr[length]);
                        }
                    }
                    StringBuilder sb = new StringBuilder("Header index too large ");
                    sb.append(iIsEnabledMessageCompanion);
                    throw new IOException(sb.toString());
                }
            } else if (i3 == 64) {
                aVar2.FlutterError(new c(d.IsEnabledMessageCompanion(aVar2.IsEnabledMessageCompanion()), aVar2.IsEnabledMessageCompanion()));
            } else if ((bWakelockPlusApiCompanioncodec2 & SignedBytes.MAX_POWER_OF_TWO) == 64) {
                aVar2.FlutterError(new c(aVar2.IsEnabledMessage(aVar2.IsEnabledMessageCompanion(i3, 63) - 1), aVar2.IsEnabledMessageCompanion()));
            } else if ((bWakelockPlusApiCompanioncodec2 & 32) == 32) {
                int iIsEnabledMessageCompanion2 = aVar2.IsEnabledMessageCompanion(i3, 31);
                aVar2.ColorUtils = iIsEnabledMessageCompanion2;
                if (iIsEnabledMessageCompanion2 >= 0 && iIsEnabledMessageCompanion2 <= aVar2.ColorUtilsCompanion) {
                    int i5 = aVar2.ToggleMessageCompanion;
                    if (iIsEnabledMessageCompanion2 < i5) {
                        if (iIsEnabledMessageCompanion2 == 0) {
                            aVar2.ColorUtils();
                        } else {
                            aVar2.ColorUtils(i5 - iIsEnabledMessageCompanion2);
                        }
                    }
                } else {
                    StringBuilder sb2 = new StringBuilder("Invalid dynamic table size update ");
                    sb2.append(aVar2.ColorUtils);
                    throw new IOException(sb2.toString());
                }
            } else if (i3 != 16 && i3 != 0) {
                aVar2.IsEnabledMessage.add(new c(aVar2.IsEnabledMessage(aVar2.IsEnabledMessageCompanion(i3, 15) - 1), aVar2.IsEnabledMessageCompanion()));
            } else {
                aVar2.IsEnabledMessage.add(new c(d.IsEnabledMessageCompanion(aVar2.IsEnabledMessageCompanion()), aVar2.IsEnabledMessageCompanion()));
            }
        }
        d.a aVar3 = this.IsEnabledMessageCompanion;
        ArrayList arrayList = new ArrayList(aVar3.IsEnabledMessage);
        aVar3.IsEnabledMessage.clear();
        return arrayList;
    }

    public static int ColorUtils(com.tencent.cloud.ai.network.okio.g gVar) {
        return (gVar.WakelockPlusApiCompanioncodec2() & 255) | ((gVar.WakelockPlusApiCompanioncodec2() & 255) << 16) | ((gVar.WakelockPlusApiCompanioncodec2() & 255) << 8);
    }

    private static int IsEnabledMessage(int i, byte b2, short s) throws IOException {
        if ((b2 & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        e.ColorUtilsCompanion("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
        throw null;
    }
}
