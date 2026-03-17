package com.tencent.cloud.ai.network.okhttp3.internal.http2;

import com.tencent.cloud.ai.network.okhttp3.internal.http2.d;
import java.io.Closeable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes10.dex */
public final class r implements Closeable {
    public static final Logger ColorUtilsCompanion = Logger.getLogger(e.class.getName());
    public final com.tencent.cloud.ai.network.okio.f ColorUtils;
    public final boolean FlutterError;
    public int IsEnabledMessage;
    public final com.tencent.cloud.ai.network.okio.e IsEnabledMessageCompanion;
    public final d.b ToggleMessageCompanion;
    public boolean WakelockPlusApi;

    public r(com.tencent.cloud.ai.network.okio.f fVar, boolean z) {
        this.ColorUtils = fVar;
        this.FlutterError = z;
        com.tencent.cloud.ai.network.okio.e eVar = new com.tencent.cloud.ai.network.okio.e();
        this.IsEnabledMessageCompanion = eVar;
        this.ToggleMessageCompanion = new d.b(eVar);
        this.IsEnabledMessage = 16384;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            this.WakelockPlusApi = true;
            this.ColorUtils.close();
        }
    }

    public final void IsEnabledMessageCompanion(int i, b bVar) {
        synchronized (this) {
            if (!this.WakelockPlusApi) {
                if (bVar.WakelockPlusApiCodec != -1) {
                    IsEnabledMessage(i, 4, (byte) 3, (byte) 0);
                    this.ColorUtils.FlutterError(bVar.WakelockPlusApiCodec);
                    this.ColorUtils.flush();
                } else {
                    throw new IllegalArgumentException();
                }
            } else {
                throw new IOException("closed");
            }
        }
    }

    public final void ColorUtilsCompanion(boolean z, int i, com.tencent.cloud.ai.network.okio.e eVar, int i2) {
        synchronized (this) {
            if (!this.WakelockPlusApi) {
                IsEnabledMessage(i, i2, (byte) 0, z ? (byte) 1 : (byte) 0);
                if (i2 > 0) {
                    this.ColorUtils.FlutterError(eVar, i2);
                }
            } else {
                throw new IOException("closed");
            }
        }
    }

    public final void IsEnabledMessage(boolean z, int i, int i2) {
        synchronized (this) {
            if (!this.WakelockPlusApi) {
                IsEnabledMessage(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
                this.ColorUtils.FlutterError(i);
                this.ColorUtils.FlutterError(i2);
                this.ColorUtils.flush();
            } else {
                throw new IOException("closed");
            }
        }
    }

    public final void FlutterError(int i, long j) {
        synchronized (this) {
            if (this.WakelockPlusApi) {
                throw new IOException("closed");
            }
            if (j != 0 && j <= 2147483647L) {
                IsEnabledMessage(i, 4, (byte) 8, (byte) 0);
                this.ColorUtils.FlutterError((int) j);
                this.ColorUtils.flush();
            } else {
                e.IsEnabledMessageCompanion("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
                throw null;
            }
        }
    }

    public final void IsEnabledMessage(int i, int i2, byte b, byte b2) {
        Logger logger = ColorUtilsCompanion;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(e.ColorUtilsCompanion(false, i, i2, b, b2));
        }
        int i3 = this.IsEnabledMessage;
        if (i2 > i3) {
            e.IsEnabledMessageCompanion("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
            throw null;
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            e.IsEnabledMessageCompanion("reserved bit set: %s", Integer.valueOf(i));
            throw null;
        }
        com.tencent.cloud.ai.network.okio.f fVar = this.ColorUtils;
        fVar.IsEnabledMessage((i2 >>> 16) & 255);
        fVar.IsEnabledMessage((i2 >>> 8) & 255);
        fVar.IsEnabledMessage(i2 & 255);
        this.ColorUtils.IsEnabledMessage(b & 255);
        this.ColorUtils.IsEnabledMessage(b2 & 255);
        this.ColorUtils.FlutterError(i & Integer.MAX_VALUE);
    }
}
