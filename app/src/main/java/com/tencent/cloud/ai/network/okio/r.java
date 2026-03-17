package com.tencent.cloud.ai.network.okio;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes10.dex */
public final class r implements g {
    public final w ColorUtils;
    public boolean ColorUtilsCompanion;
    public final e IsEnabledMessageCompanion = new e();

    public r(w wVar) {
        if (wVar == null) {
            throw new NullPointerException("source == null");
        }
        this.ColorUtils = wVar;
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final void ColorUtils(long j) throws EOFException {
        if (!FlutterError(j)) {
            throw new EOFException();
        }
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final void ColorUtils(e eVar, long j) throws EOFException {
        try {
            if (!FlutterError(j)) {
                throw new EOFException();
            }
            e eVar2 = this.IsEnabledMessageCompanion;
            long j2 = eVar2.IsEnabledMessage;
            if (j2 >= j) {
                eVar.FlutterError(eVar2, j);
            } else {
                eVar.FlutterError(eVar2, j2);
                throw new EOFException();
            }
        } catch (EOFException e) {
            eVar.IsEnabledMessage(this.IsEnabledMessageCompanion);
            throw e;
        }
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final void ColorUtils(byte[] bArr) throws EOFException {
        try {
            if (!FlutterError(bArr.length)) {
                throw new EOFException();
            }
            this.IsEnabledMessageCompanion.ColorUtils(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                e eVar = this.IsEnabledMessageCompanion;
                long j = eVar.IsEnabledMessage;
                if (j <= 0) {
                    throw e;
                }
                int iIsEnabledMessage = eVar.IsEnabledMessage(bArr, i, (int) j);
                if (iIsEnabledMessage == -1) {
                    throw new AssertionError();
                }
                i += iIsEnabledMessage;
            }
        }
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final String ColorUtilsCompanion(long j) throws EOFException {
        if (j < 0) {
            StringBuilder sb = new StringBuilder("limit < 0: ");
            sb.append(j);
            throw new IllegalArgumentException(sb.toString());
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jIsEnabledMessage = IsEnabledMessage((byte) 10, 0L, j2);
        if (jIsEnabledMessage != -1) {
            return this.IsEnabledMessageCompanion.WakelockPlusApi(jIsEnabledMessage);
        }
        if (j2 < Long.MAX_VALUE && FlutterError(j2) && this.IsEnabledMessageCompanion.WakelockPlusApiCompanion(j2 - 1) == 13 && FlutterError(1 + j2) && this.IsEnabledMessageCompanion.WakelockPlusApiCompanion(j2) == 10) {
            return this.IsEnabledMessageCompanion.WakelockPlusApi(j2);
        }
        e eVar = new e();
        e eVar2 = this.IsEnabledMessageCompanion;
        eVar2.IsEnabledMessageCompanion(eVar, 0L, Math.min(32L, eVar2.IsEnabledMessage));
        StringBuilder sb2 = new StringBuilder("\\n not found: limit=");
        sb2.append(Math.min(this.IsEnabledMessageCompanion.IsEnabledMessage, j));
        sb2.append(" content=");
        sb2.append(new ByteString(eVar.ToggleMessage()).ColorUtilsCompanion());
        sb2.append(Typography.ellipsis);
        throw new EOFException(sb2.toString());
    }

    @Override // com.tencent.cloud.ai.network.okio.w
    public final x IsEnabledMessage() {
        return this.ColorUtils.IsEnabledMessage();
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final String Messages_gKt() {
        return ColorUtilsCompanion(Long.MAX_VALUE);
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final byte[] ToggleMessage() {
        this.IsEnabledMessageCompanion.IsEnabledMessage(this.ColorUtils);
        return this.IsEnabledMessageCompanion.ToggleMessage();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        e eVar = this.IsEnabledMessageCompanion;
        if (eVar.IsEnabledMessage == 0 && this.ColorUtils.ColorUtilsCompanion(eVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return this.IsEnabledMessageCompanion.read(byteBuffer);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("buffer(");
        sb.append(this.ColorUtils);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final void IsEnabledMessage(long j) throws EOFException {
        if (this.ColorUtilsCompanion) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            e eVar = this.IsEnabledMessageCompanion;
            if (eVar.IsEnabledMessage == 0 && this.ColorUtils.ColorUtilsCompanion(eVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.IsEnabledMessageCompanion.IsEnabledMessage);
            this.IsEnabledMessageCompanion.IsEnabledMessage(jMin);
            j -= jMin;
        }
    }

    @Override // com.tencent.cloud.ai.network.okio.w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.ColorUtilsCompanion) {
            return;
        }
        this.ColorUtilsCompanion = true;
        this.ColorUtils.close();
        e eVar = this.IsEnabledMessageCompanion;
        try {
            eVar.IsEnabledMessage(eVar.IsEnabledMessage);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.tencent.cloud.ai.network.okio.w
    public final long ColorUtilsCompanion(e eVar, long j) {
        if (eVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            StringBuilder sb = new StringBuilder("byteCount < 0: ");
            sb.append(j);
            throw new IllegalArgumentException(sb.toString());
        }
        if (this.ColorUtilsCompanion) {
            throw new IllegalStateException("closed");
        }
        e eVar2 = this.IsEnabledMessageCompanion;
        if (eVar2.IsEnabledMessage == 0 && this.ColorUtils.ColorUtilsCompanion(eVar2, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1L;
        }
        return this.IsEnabledMessageCompanion.ColorUtilsCompanion(eVar, Math.min(j, this.IsEnabledMessageCompanion.IsEnabledMessage));
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final byte[] Messages_gKt(long j) throws EOFException {
        if (FlutterError(j)) {
            return this.IsEnabledMessageCompanion.Messages_gKt(j);
        }
        throw new EOFException();
    }

    public class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            r rVar = r.this;
            if (rVar.ColorUtilsCompanion) {
                throw new IOException("closed");
            }
            return (int) Math.min(rVar.IsEnabledMessageCompanion.IsEnabledMessage, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            r.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            r rVar = r.this;
            if (rVar.ColorUtilsCompanion) {
                throw new IOException("closed");
            }
            e eVar = rVar.IsEnabledMessageCompanion;
            if (eVar.IsEnabledMessage == 0 && rVar.ColorUtils.ColorUtilsCompanion(eVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1;
            }
            return r.this.IsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2() & 255;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(r.this);
            sb.append(".inputStream()");
            return sb.toString();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            if (!r.this.ColorUtilsCompanion) {
                y.IsEnabledMessage(bArr.length, i, i2);
                r rVar = r.this;
                e eVar = rVar.IsEnabledMessageCompanion;
                if (eVar.IsEnabledMessage == 0 && rVar.ColorUtils.ColorUtilsCompanion(eVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1;
                }
                return r.this.IsEnabledMessageCompanion.IsEnabledMessage(bArr, i, i2);
            }
            throw new IOException("closed");
        }
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final InputStream WakelockPlusApi() {
        return new a();
    }

    public final boolean FlutterError(long j) {
        e eVar;
        if (j < 0) {
            StringBuilder sb = new StringBuilder("byteCount < 0: ");
            sb.append(j);
            throw new IllegalArgumentException(sb.toString());
        }
        if (this.ColorUtilsCompanion) {
            throw new IllegalStateException("closed");
        }
        do {
            eVar = this.IsEnabledMessageCompanion;
            if (eVar.IsEnabledMessage >= j) {
                return true;
            }
        } while (this.ColorUtils.ColorUtilsCompanion(eVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return false;
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final ByteString IsEnabledMessageCompanion(long j) throws EOFException {
        if (!FlutterError(j)) {
            throw new EOFException();
        }
        return new ByteString(this.IsEnabledMessageCompanion.Messages_gKt(j));
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final int ColorUtilsCompanion(p pVar) throws EOFException {
        e eVar;
        if (this.ColorUtilsCompanion) {
            throw new IllegalStateException("closed");
        }
        do {
            e eVar2 = this.IsEnabledMessageCompanion;
            s sVar = eVar2.ColorUtils;
            ByteString[] byteStringArr = pVar.ColorUtilsCompanion;
            int length = byteStringArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                }
                ByteString byteString = byteStringArr[i];
                int iMin = (int) Math.min(eVar2.IsEnabledMessage, byteString.FlutterError());
                if (iMin == 0 || e.IsEnabledMessageCompanion(sVar, sVar.FlutterError, byteString, 0, iMin)) {
                    break;
                }
                i++;
            }
            if (i == -1) {
                return -1;
            }
            long jFlutterError = pVar.ColorUtilsCompanion[i].FlutterError();
            eVar = this.IsEnabledMessageCompanion;
            if (jFlutterError <= eVar.IsEnabledMessage) {
                eVar.IsEnabledMessage(jFlutterError);
                return i;
            }
        } while (this.ColorUtils.ColorUtilsCompanion(eVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return -1;
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final String IsEnabledMessage(Charset charset) {
        if (charset != null) {
            this.IsEnabledMessageCompanion.IsEnabledMessage(this.ColorUtils);
            e eVar = this.IsEnabledMessageCompanion;
            try {
                return eVar.IsEnabledMessageCompanion(eVar.IsEnabledMessage, charset);
            } catch (EOFException e) {
                throw new AssertionError(e);
            }
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final long FlutterError() {
        return IsEnabledMessage((byte) 0, 0L, Long.MAX_VALUE);
    }

    private long IsEnabledMessage(byte b, long j, long j2) {
        if (this.ColorUtilsCompanion) {
            throw new IllegalStateException("closed");
        }
        if (j2 < 0) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", 0L, Long.valueOf(j2)));
        }
        while (j < j2) {
            long jFlutterError = this.IsEnabledMessageCompanion.FlutterError(b, j, j2);
            if (jFlutterError != -1) {
                return jFlutterError;
            }
            e eVar = this.IsEnabledMessageCompanion;
            long j3 = eVar.IsEnabledMessage;
            if (j3 >= j2 || this.ColorUtils.ColorUtilsCompanion(eVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                break;
            }
            j = Math.max(j, j3);
        }
        return -1L;
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final int IsEnabledMessageCompanion() throws EOFException {
        if (FlutterError(4L)) {
            return y.ColorUtils(this.IsEnabledMessageCompanion.CoroutineDebuggingKt());
        }
        throw new EOFException();
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final long ColorUtilsCompanion() throws EOFException {
        byte bWakelockPlusApiCompanion;
        if (FlutterError(1L)) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (!FlutterError(i2)) {
                    break;
                }
                bWakelockPlusApiCompanion = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion(i);
                if ((bWakelockPlusApiCompanion < 48 || bWakelockPlusApiCompanion > 57) && ((bWakelockPlusApiCompanion < 97 || bWakelockPlusApiCompanion > 102) && (bWakelockPlusApiCompanion < 65 || bWakelockPlusApiCompanion > 70))) {
                    break;
                }
                i = i2;
            }
            if (i == 0) {
                throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bWakelockPlusApiCompanion)));
            }
            return this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        }
        throw new EOFException();
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final boolean WakelockPlusApiCompanion() {
        if (this.ColorUtilsCompanion) {
            throw new IllegalStateException("closed");
        }
        return this.IsEnabledMessageCompanion.IsEnabledMessage == 0 && this.ColorUtils.ColorUtilsCompanion(this.IsEnabledMessageCompanion, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final short WakelockPlusApiCompanionExternalSyntheticLambda0() throws EOFException {
        if (FlutterError(2L)) {
            return y.ColorUtilsCompanion(this.IsEnabledMessageCompanion.ICustomTabsCallback());
        }
        throw new EOFException();
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final byte WakelockPlusApiCompanioncodec2() throws EOFException {
        if (FlutterError(1L)) {
            return this.IsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2();
        }
        throw new EOFException();
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final int CoroutineDebuggingKt() throws EOFException {
        if (FlutterError(4L)) {
            return this.IsEnabledMessageCompanion.CoroutineDebuggingKt();
        }
        throw new EOFException();
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final long _CREATION() throws EOFException {
        if (FlutterError(8L)) {
            return this.IsEnabledMessageCompanion._CREATION();
        }
        throw new EOFException();
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final short ICustomTabsCallback() throws EOFException {
        if (FlutterError(2L)) {
            return this.IsEnabledMessageCompanion.ICustomTabsCallback();
        }
        throw new EOFException();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.ColorUtilsCompanion;
    }

    @Override // com.tencent.cloud.ai.network.okio.g, com.tencent.cloud.ai.network.okio.f
    public final e ColorUtils() {
        return this.IsEnabledMessageCompanion;
    }
}
