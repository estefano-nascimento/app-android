package com.tencent.cloud.ai.network.okio;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public final class q implements f {
    public final v ColorUtils;
    public final e ColorUtilsCompanion = new e();
    public boolean FlutterError;

    public q(v vVar) {
        if (vVar == null) {
            throw new NullPointerException("sink == null");
        }
        this.ColorUtils = vVar;
    }

    @Override // com.tencent.cloud.ai.network.okio.v
    public final x IsEnabledMessage() {
        return this.ColorUtils.IsEnabledMessage();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("buffer(");
        sb.append(this.ColorUtils);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.tencent.cloud.ai.network.okio.f
    public final f FlutterError(int i) {
        if (this.FlutterError) {
            throw new IllegalStateException("closed");
        }
        this.ColorUtilsCompanion.FlutterError(i);
        return ToggleMessageCompanion();
    }

    @Override // com.tencent.cloud.ai.network.okio.f
    public final f FlutterError(long j) {
        if (this.FlutterError) {
            throw new IllegalStateException("closed");
        }
        this.ColorUtilsCompanion.FlutterError(j);
        return ToggleMessageCompanion();
    }

    @Override // com.tencent.cloud.ai.network.okio.v
    public final void FlutterError(e eVar, long j) {
        if (this.FlutterError) {
            throw new IllegalStateException("closed");
        }
        this.ColorUtilsCompanion.FlutterError(eVar, j);
        ToggleMessageCompanion();
    }

    @Override // com.tencent.cloud.ai.network.okio.f
    public final f IsEnabledMessage(int i) {
        if (this.FlutterError) {
            throw new IllegalStateException("closed");
        }
        this.ColorUtilsCompanion.IsEnabledMessage(i);
        return ToggleMessageCompanion();
    }

    @Override // com.tencent.cloud.ai.network.okio.f
    public final f ToggleMessageCompanion() {
        if (this.FlutterError) {
            throw new IllegalStateException("closed");
        }
        long jArtificialStackFrames = this.ColorUtilsCompanion.ArtificialStackFrames();
        if (jArtificialStackFrames > 0) {
            this.ColorUtils.FlutterError(this.ColorUtilsCompanion, jArtificialStackFrames);
        }
        return this;
    }

    @Override // com.tencent.cloud.ai.network.okio.f, com.tencent.cloud.ai.network.okio.v, java.io.Flushable
    public final void flush() {
        if (this.FlutterError) {
            throw new IllegalStateException("closed");
        }
        e eVar = this.ColorUtilsCompanion;
        long j = eVar.IsEnabledMessage;
        if (j > 0) {
            this.ColorUtils.FlutterError(eVar, j);
        }
        this.ColorUtils.flush();
    }

    @Override // com.tencent.cloud.ai.network.okio.f
    public final f WakelockPlusApiCompanionExternalSyntheticLambda1() {
        if (!this.FlutterError) {
            e eVar = this.ColorUtilsCompanion;
            long j = eVar.IsEnabledMessage;
            if (j > 0) {
                this.ColorUtils.FlutterError(eVar, j);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (!this.FlutterError) {
            int iWrite = this.ColorUtilsCompanion.write(byteBuffer);
            ToggleMessageCompanion();
            return iWrite;
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.tencent.cloud.ai.network.okio.v, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        if (this.FlutterError) {
            return;
        }
        try {
            if (this.ColorUtilsCompanion.IsEnabledMessage > 0) {
                v vVar = this.ColorUtils;
                e eVar = this.ColorUtilsCompanion;
                vVar.FlutterError(eVar, eVar.IsEnabledMessage);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.ColorUtils.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.FlutterError = true;
        if (th == null) {
            return;
        }
        y.IsEnabledMessageCompanion(th);
        throw null;
    }

    @Override // com.tencent.cloud.ai.network.okio.f
    public final f ColorUtilsCompanion(int i) {
        if (!this.FlutterError) {
            this.ColorUtilsCompanion.ColorUtilsCompanion(i);
            return ToggleMessageCompanion();
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.tencent.cloud.ai.network.okio.f
    public final f IsEnabledMessageCompanion(String str) {
        if (this.FlutterError) {
            throw new IllegalStateException("closed");
        }
        this.ColorUtilsCompanion.ColorUtils(str, 0, str.length());
        return ToggleMessageCompanion();
    }

    @Override // com.tencent.cloud.ai.network.okio.f
    public final f FlutterError(byte[] bArr) {
        if (this.FlutterError) {
            throw new IllegalStateException("closed");
        }
        e eVar = this.ColorUtilsCompanion;
        if (bArr != null) {
            eVar.ColorUtils(bArr, 0, bArr.length);
            return ToggleMessageCompanion();
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.FlutterError;
    }

    @Override // com.tencent.cloud.ai.network.okio.f
    public final e ColorUtils() {
        return this.ColorUtilsCompanion;
    }
}
