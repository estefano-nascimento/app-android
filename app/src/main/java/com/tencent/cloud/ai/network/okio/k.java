package com.tencent.cloud.ai.network.okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes10.dex */
public final class k implements w {
    public final g ColorUtilsCompanion;
    public final Inflater FlutterError;
    public final l IsEnabledMessage;
    public int ColorUtils = 0;
    public final CRC32 IsEnabledMessageCompanion = new CRC32();

    public k(w wVar) {
        if (wVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        Inflater inflater = new Inflater(true);
        this.FlutterError = inflater;
        g gVarIsEnabledMessage = n.IsEnabledMessage(wVar);
        this.ColorUtilsCompanion = gVarIsEnabledMessage;
        this.IsEnabledMessage = new l(gVarIsEnabledMessage, inflater);
    }

    @Override // com.tencent.cloud.ai.network.okio.w
    public final x IsEnabledMessage() {
        return this.ColorUtilsCompanion.IsEnabledMessage();
    }

    @Override // com.tencent.cloud.ai.network.okio.w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.IsEnabledMessage.close();
    }

    @Override // com.tencent.cloud.ai.network.okio.w
    public final long ColorUtilsCompanion(e eVar, long j) throws IOException {
        long j2;
        if (j < 0) {
            StringBuilder sb = new StringBuilder("byteCount < 0: ");
            sb.append(j);
            throw new IllegalArgumentException(sb.toString());
        }
        if (j == 0) {
            return 0L;
        }
        if (this.ColorUtils == 0) {
            this.ColorUtilsCompanion.ColorUtils(10L);
            byte bWakelockPlusApiCompanion = this.ColorUtilsCompanion.ColorUtils().WakelockPlusApiCompanion(3L);
            boolean z = ((bWakelockPlusApiCompanion >> 1) & 1) == 1;
            if (z) {
                ColorUtils(this.ColorUtilsCompanion.ColorUtils(), 0L, 10L);
            }
            FlutterError("ID1ID2", 8075, this.ColorUtilsCompanion.ICustomTabsCallback());
            this.ColorUtilsCompanion.IsEnabledMessage(8L);
            if (((bWakelockPlusApiCompanion >> 2) & 1) == 1) {
                this.ColorUtilsCompanion.ColorUtils(2L);
                if (z) {
                    ColorUtils(this.ColorUtilsCompanion.ColorUtils(), 0L, 2L);
                }
                long jColorUtilsCompanion = y.ColorUtilsCompanion(this.ColorUtilsCompanion.ColorUtils().ICustomTabsCallback());
                this.ColorUtilsCompanion.ColorUtils(jColorUtilsCompanion);
                if (z) {
                    j2 = jColorUtilsCompanion;
                    ColorUtils(this.ColorUtilsCompanion.ColorUtils(), 0L, jColorUtilsCompanion);
                } else {
                    j2 = jColorUtilsCompanion;
                }
                this.ColorUtilsCompanion.IsEnabledMessage(j2);
            }
            if (((bWakelockPlusApiCompanion >> 3) & 1) == 1) {
                long jFlutterError = this.ColorUtilsCompanion.FlutterError();
                if (jFlutterError == -1) {
                    throw new EOFException();
                }
                if (z) {
                    ColorUtils(this.ColorUtilsCompanion.ColorUtils(), 0L, jFlutterError + 1);
                }
                this.ColorUtilsCompanion.IsEnabledMessage(jFlutterError + 1);
            }
            if (((bWakelockPlusApiCompanion >> 4) & 1) == 1) {
                long jFlutterError2 = this.ColorUtilsCompanion.FlutterError();
                if (jFlutterError2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    ColorUtils(this.ColorUtilsCompanion.ColorUtils(), 0L, jFlutterError2 + 1);
                }
                this.ColorUtilsCompanion.IsEnabledMessage(jFlutterError2 + 1);
            }
            if (z) {
                FlutterError("FHCRC", this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0(), (short) this.IsEnabledMessageCompanion.getValue());
                this.IsEnabledMessageCompanion.reset();
            }
            this.ColorUtils = 1;
        }
        if (this.ColorUtils == 1) {
            long j3 = eVar.IsEnabledMessage;
            long jColorUtilsCompanion2 = this.IsEnabledMessage.ColorUtilsCompanion(eVar, j);
            if (jColorUtilsCompanion2 != -1) {
                ColorUtils(eVar, j3, jColorUtilsCompanion2);
                return jColorUtilsCompanion2;
            }
            this.ColorUtils = 2;
        }
        if (this.ColorUtils == 2) {
            FlutterError("CRC", this.ColorUtilsCompanion.IsEnabledMessageCompanion(), (int) this.IsEnabledMessageCompanion.getValue());
            FlutterError("ISIZE", this.ColorUtilsCompanion.IsEnabledMessageCompanion(), (int) this.FlutterError.getBytesWritten());
            this.ColorUtils = 3;
            if (!this.ColorUtilsCompanion.WakelockPlusApiCompanion()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    private void ColorUtils(e eVar, long j, long j2) {
        s sVar = eVar.ColorUtils;
        while (true) {
            long j3 = sVar.ColorUtils - sVar.FlutterError;
            if (j < j3) {
                break;
            }
            j -= j3;
            sVar = sVar.Messages_gKt;
        }
        while (j2 > 0) {
            int i = (int) (((long) sVar.FlutterError) + j);
            int iMin = (int) Math.min(sVar.ColorUtils - i, j2);
            this.IsEnabledMessageCompanion.update(sVar.IsEnabledMessageCompanion, i, iMin);
            j2 -= (long) iMin;
            sVar = sVar.Messages_gKt;
            j = 0;
        }
    }

    private static void FlutterError(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }
}
