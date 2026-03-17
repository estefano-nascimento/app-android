package com.tencent.cloud.ai.network.okio;

import android.support.v4.media.session.PlaybackStateCompat;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import io.flutter.embedding.android.KeyboardMap;
import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes10.dex */
public final class e implements g, f, Cloneable, ByteChannel {
    public static final byte[] IsEnabledMessageCompanion = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    @Nullable
    public s ColorUtils;
    public long IsEnabledMessage;

    public class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(e.this.IsEnabledMessage, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            e eVar = e.this;
            if (eVar.IsEnabledMessage > 0) {
                return eVar.WakelockPlusApiCompanioncodec2() & 255;
            }
            return -1;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(e.this);
            sb.append(".inputStream()");
            return sb.toString();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            return e.this.IsEnabledMessage(bArr, i, i2);
        }
    }

    @Override // com.tencent.cloud.ai.network.okio.g, com.tencent.cloud.ai.network.okio.f
    public final e ColorUtils() {
        return this;
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final void ColorUtils(long j) throws EOFException {
        if (this.IsEnabledMessage < j) {
            throw new EOFException();
        }
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final void ColorUtils(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iIsEnabledMessage = IsEnabledMessage(bArr, i, bArr.length - i);
            if (iIsEnabledMessage == -1) {
                throw new EOFException();
            }
            i += iIsEnabledMessage;
        }
    }

    @Override // com.tencent.cloud.ai.network.okio.w
    public final x IsEnabledMessage() {
        return x.ToggleMessage;
    }

    @Override // com.tencent.cloud.ai.network.okio.f
    public final f ToggleMessageCompanion() {
        return this;
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final InputStream WakelockPlusApi() {
        return new a();
    }

    public final String WakelockPlusApi(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (WakelockPlusApiCompanion(j2) == 13) {
                String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(j2, y.IsEnabledMessageCompanion);
                IsEnabledMessage(2L);
                return strIsEnabledMessageCompanion;
            }
        }
        String strIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(j, y.IsEnabledMessageCompanion);
        IsEnabledMessage(1L);
        return strIsEnabledMessageCompanion2;
    }

    public final String WakelockPlusApiCodec() {
        try {
            return IsEnabledMessageCompanion(this.IsEnabledMessage, y.IsEnabledMessageCompanion);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public final byte WakelockPlusApiCompanion(long j) {
        y.IsEnabledMessage(this.IsEnabledMessage, j, 1L);
        long j2 = this.IsEnabledMessage;
        if (j2 - j > j) {
            s sVar = this.ColorUtils;
            while (true) {
                int i = sVar.ColorUtils;
                int i2 = sVar.FlutterError;
                long j3 = i - i2;
                if (j < j3) {
                    return sVar.IsEnabledMessageCompanion[i2 + ((int) j)];
                }
                j -= j3;
                sVar = sVar.Messages_gKt;
            }
        } else {
            long j4 = j - j2;
            s sVar2 = this.ColorUtils.WakelockPlusApiCompanion;
            while (true) {
                int i3 = sVar2.ColorUtils;
                int i4 = sVar2.FlutterError;
                j4 += (long) (i3 - i4);
                if (j4 >= 0) {
                    return sVar2.IsEnabledMessageCompanion[i4 + ((int) j4)];
                }
                sVar2 = sVar2.WakelockPlusApiCompanion;
            }
        }
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final short WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return y.ColorUtilsCompanion(ICustomTabsCallback());
    }

    @Override // com.tencent.cloud.ai.network.okio.f
    public final f WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this;
    }

    public final Object clone() {
        e eVar = new e();
        if (this.IsEnabledMessage != 0) {
            s sVar = this.ColorUtils;
            sVar.IsEnabledMessage = true;
            s sVar2 = new s(sVar.IsEnabledMessageCompanion, sVar.FlutterError, sVar.ColorUtils, true, false);
            eVar.ColorUtils = sVar2;
            sVar2.WakelockPlusApiCompanion = sVar2;
            sVar2.Messages_gKt = sVar2;
            for (s sVar3 = this.ColorUtils.Messages_gKt; sVar3 != this.ColorUtils; sVar3 = sVar3.Messages_gKt) {
                s sVar4 = eVar.ColorUtils.WakelockPlusApiCompanion;
                sVar3.IsEnabledMessage = true;
                s sVar5 = new s(sVar3.IsEnabledMessageCompanion, sVar3.FlutterError, sVar3.ColorUtils, true, false);
                sVar5.WakelockPlusApiCompanion = sVar4;
                sVar5.Messages_gKt = sVar4.Messages_gKt;
                sVar4.Messages_gKt.WakelockPlusApiCompanion = sVar5;
                sVar4.Messages_gKt = sVar5;
            }
            eVar.IsEnabledMessage = this.IsEnabledMessage;
        }
        return eVar;
    }

    @Override // com.tencent.cloud.ai.network.okio.w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        long j = this.IsEnabledMessage;
        if (j != eVar.IsEnabledMessage) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        s sVar = this.ColorUtils;
        s sVar2 = eVar.ColorUtils;
        int i = sVar.FlutterError;
        int i2 = sVar2.FlutterError;
        while (j2 < this.IsEnabledMessage) {
            long jMin = Math.min(sVar.ColorUtils - i, sVar2.ColorUtils - i2);
            int i3 = 0;
            while (i3 < jMin) {
                if (sVar.IsEnabledMessageCompanion[i] != sVar2.IsEnabledMessageCompanion[i2]) {
                    return false;
                }
                i3++;
                i++;
                i2++;
            }
            if (i == sVar.ColorUtils) {
                sVar = sVar.Messages_gKt;
                i = sVar.FlutterError;
            }
            if (i2 == sVar2.ColorUtils) {
                sVar2 = sVar2.Messages_gKt;
                i2 = sVar2.FlutterError;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // com.tencent.cloud.ai.network.okio.f, com.tencent.cloud.ai.network.okio.v, java.io.Flushable
    public final void flush() {
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            s sVarColorUtils = ColorUtils(1);
            int iMin = Math.min(i, 8192 - sVarColorUtils.ColorUtils);
            byteBuffer.get(sVarColorUtils.IsEnabledMessageCompanion, sVarColorUtils.ColorUtils, iMin);
            i -= iMin;
            sVarColorUtils.ColorUtils += iMin;
        }
        this.IsEnabledMessage += (long) iRemaining;
        return iRemaining;
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final String Messages_gKt() {
        return ColorUtilsCompanion(Long.MAX_VALUE);
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final byte[] Messages_gKt(long j) throws EOFException {
        y.IsEnabledMessage(this.IsEnabledMessage, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            ColorUtils(bArr);
            return bArr;
        }
        StringBuilder sb = new StringBuilder("byteCount > Integer.MAX_VALUE: ");
        sb.append(j);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // com.tencent.cloud.ai.network.okio.f
    /* JADX INFO: renamed from: ToggleMessage, reason: merged with bridge method [inline-methods] */
    public final e FlutterError(long j) {
        if (j == 0) {
            return IsEnabledMessage(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        s sVarColorUtils = ColorUtils(iNumberOfTrailingZeros);
        byte[] bArr = sVarColorUtils.IsEnabledMessageCompanion;
        int i = sVarColorUtils.ColorUtils;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = IsEnabledMessageCompanion[(int) (15 & j)];
            j >>>= 4;
        }
        sVarColorUtils.ColorUtils += iNumberOfTrailingZeros;
        this.IsEnabledMessage += (long) iNumberOfTrailingZeros;
        return this;
    }

    @Override // com.tencent.cloud.ai.network.okio.f
    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: merged with bridge method [inline-methods] */
    public final e FlutterError(int i) {
        s sVarColorUtils = ColorUtils(4);
        byte[] bArr = sVarColorUtils.IsEnabledMessageCompanion;
        int i2 = sVarColorUtils.ColorUtils;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        sVarColorUtils.ColorUtils = i2 + 4;
        this.IsEnabledMessage += 4;
        return this;
    }

    public final String toString() {
        long j = this.IsEnabledMessage;
        if (j <= 2147483647L) {
            int i = (int) j;
            return (i == 0 ? ByteString.FlutterError : new u(this, i)).toString();
        }
        StringBuilder sb = new StringBuilder("size > Integer.MAX_VALUE: ");
        sb.append(this.IsEnabledMessage);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final int IsEnabledMessageCompanion() {
        return y.ColorUtils(CoroutineDebuggingKt());
    }

    @Override // com.tencent.cloud.ai.network.okio.f
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
    public final e IsEnabledMessage(int i) {
        s sVarColorUtils = ColorUtils(1);
        byte[] bArr = sVarColorUtils.IsEnabledMessageCompanion;
        int i2 = sVarColorUtils.ColorUtils;
        sVarColorUtils.ColorUtils = i2 + 1;
        bArr[i2] = (byte) i;
        this.IsEnabledMessage++;
        return this;
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final int CoroutineDebuggingKt() {
        int iWakelockPlusApiCompanioncodec2;
        int iWakelockPlusApiCompanioncodec22;
        long j = this.IsEnabledMessage;
        if (j >= 4) {
            s sVar = this.ColorUtils;
            int i = sVar.FlutterError;
            int i2 = sVar.ColorUtils;
            if (i2 - i < 4) {
                iWakelockPlusApiCompanioncodec2 = ((WakelockPlusApiCompanioncodec2() & 255) << 24) | ((WakelockPlusApiCompanioncodec2() & 255) << 16) | ((WakelockPlusApiCompanioncodec2() & 255) << 8);
                iWakelockPlusApiCompanioncodec22 = WakelockPlusApiCompanioncodec2() & 255;
            } else {
                byte[] bArr = sVar.IsEnabledMessageCompanion;
                byte b2 = bArr[i];
                byte b3 = bArr[i + 1];
                byte b4 = bArr[i + 2];
                int i3 = i + 4;
                byte b5 = bArr[i + 3];
                this.IsEnabledMessage = j - 4;
                if (i3 == i2) {
                    this.ColorUtils = sVar.IsEnabledMessage();
                    t.ColorUtils(sVar);
                } else {
                    sVar.FlutterError = i3;
                }
                iWakelockPlusApiCompanioncodec2 = b5 & 255;
                iWakelockPlusApiCompanioncodec22 = ((b3 & 255) << 16) | ((b2 & 255) << 24) | ((b4 & 255) << 8);
            }
            return iWakelockPlusApiCompanioncodec2 | iWakelockPlusApiCompanioncodec22;
        }
        StringBuilder sb = new StringBuilder("size < 4: ");
        sb.append(this.IsEnabledMessage);
        throw new IllegalStateException(sb.toString());
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final short ICustomTabsCallback() {
        int iWakelockPlusApiCompanioncodec2;
        int iWakelockPlusApiCompanioncodec22;
        long j = this.IsEnabledMessage;
        if (j >= 2) {
            s sVar = this.ColorUtils;
            int i = sVar.FlutterError;
            int i2 = sVar.ColorUtils;
            if (i2 - i < 2) {
                iWakelockPlusApiCompanioncodec2 = (WakelockPlusApiCompanioncodec2() & 255) << 8;
                iWakelockPlusApiCompanioncodec22 = WakelockPlusApiCompanioncodec2() & 255;
            } else {
                byte[] bArr = sVar.IsEnabledMessageCompanion;
                byte b2 = bArr[i];
                int i3 = i + 2;
                byte b3 = bArr[i + 1];
                this.IsEnabledMessage = j - 2;
                if (i3 == i2) {
                    this.ColorUtils = sVar.IsEnabledMessage();
                    t.ColorUtils(sVar);
                } else {
                    sVar.FlutterError = i3;
                }
                iWakelockPlusApiCompanioncodec2 = b3 & 255;
                iWakelockPlusApiCompanioncodec22 = (b2 & 255) << 8;
            }
            return (short) (iWakelockPlusApiCompanioncodec2 | iWakelockPlusApiCompanioncodec22);
        }
        StringBuilder sb = new StringBuilder("size < 2: ");
        sb.append(this.IsEnabledMessage);
        throw new IllegalStateException(sb.toString());
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final void IsEnabledMessage(long j) throws EOFException {
        while (j > 0) {
            if (this.ColorUtils != null) {
                int iMin = (int) Math.min(j, r0.ColorUtils - r0.FlutterError);
                long j2 = iMin;
                this.IsEnabledMessage -= j2;
                j -= j2;
                s sVar = this.ColorUtils;
                int i = sVar.FlutterError + iMin;
                sVar.FlutterError = i;
                if (i == sVar.ColorUtils) {
                    this.ColorUtils = sVar.IsEnabledMessage();
                    t.ColorUtils(sVar);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public final e IsEnabledMessageCompanion(e eVar, long j, long j2) {
        if (eVar != null) {
            y.IsEnabledMessage(this.IsEnabledMessage, j, j2);
            if (j2 == 0) {
                return this;
            }
            eVar.IsEnabledMessage += j2;
            s sVar = this.ColorUtils;
            while (true) {
                long j3 = sVar.ColorUtils - sVar.FlutterError;
                if (j < j3) {
                    break;
                }
                j -= j3;
                sVar = sVar.Messages_gKt;
            }
            while (j2 > 0) {
                sVar.IsEnabledMessage = true;
                s sVar2 = new s(sVar.IsEnabledMessageCompanion, sVar.FlutterError, sVar.ColorUtils, true, false);
                int i = (int) (((long) sVar2.FlutterError) + j);
                sVar2.FlutterError = i;
                sVar2.ColorUtils = Math.min(i + ((int) j2), sVar2.ColorUtils);
                s sVar3 = eVar.ColorUtils;
                if (sVar3 == null) {
                    sVar2.WakelockPlusApiCompanion = sVar2;
                    sVar2.Messages_gKt = sVar2;
                    eVar.ColorUtils = sVar2;
                } else {
                    s sVar4 = sVar3.WakelockPlusApiCompanion;
                    sVar2.WakelockPlusApiCompanion = sVar4;
                    sVar2.Messages_gKt = sVar4.Messages_gKt;
                    sVar4.Messages_gKt.WakelockPlusApiCompanion = sVar2;
                    sVar4.Messages_gKt = sVar2;
                }
                j2 -= (long) (sVar2.ColorUtils - sVar2.FlutterError);
                sVar = sVar.Messages_gKt;
                j = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final byte WakelockPlusApiCompanioncodec2() {
        long j = this.IsEnabledMessage;
        if (j != 0) {
            s sVar = this.ColorUtils;
            int i = sVar.FlutterError;
            int i2 = sVar.ColorUtils;
            int i3 = i + 1;
            byte b2 = sVar.IsEnabledMessageCompanion[i];
            this.IsEnabledMessage = j - 1;
            if (i3 == i2) {
                this.ColorUtils = sVar.IsEnabledMessage();
                t.ColorUtils(sVar);
            } else {
                sVar.FlutterError = i3;
            }
            return b2;
        }
        throw new IllegalStateException("size == 0");
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final long _CREATION() {
        long j = this.IsEnabledMessage;
        if (j >= 8) {
            s sVar = this.ColorUtils;
            int i = sVar.FlutterError;
            int i2 = sVar.ColorUtils;
            if (i2 - i < 8) {
                return ((((long) CoroutineDebuggingKt()) & KeyboardMap.kValueMask) << 32) | (KeyboardMap.kValueMask & ((long) CoroutineDebuggingKt()));
            }
            byte[] bArr = sVar.IsEnabledMessageCompanion;
            long j2 = bArr[i];
            long j3 = bArr[i + 1];
            long j4 = bArr[i + 2];
            long j5 = bArr[i + 3];
            long j6 = bArr[i + 4];
            long j7 = bArr[i + 5];
            long j8 = bArr[i + 6];
            int i3 = i + 8;
            long j9 = bArr[i + 7];
            this.IsEnabledMessage = j - 8;
            if (i3 == i2) {
                this.ColorUtils = sVar.IsEnabledMessage();
                t.ColorUtils(sVar);
            } else {
                sVar.FlutterError = i3;
            }
            return (255 & j9) | ((j3 & 255) << 48) | ((j2 & 255) << 56) | ((j4 & 255) << 40) | ((j5 & 255) << 32) | ((j6 & 255) << 24) | ((j7 & 255) << 16) | ((j8 & 255) << 8);
        }
        StringBuilder sb = new StringBuilder("size < 8: ");
        sb.append(this.IsEnabledMessage);
        throw new IllegalStateException(sb.toString());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        s sVar = this.ColorUtils;
        if (sVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), sVar.ColorUtils - sVar.FlutterError);
        byteBuffer.put(sVar.IsEnabledMessageCompanion, sVar.FlutterError, iMin);
        int i = sVar.FlutterError + iMin;
        sVar.FlutterError = i;
        this.IsEnabledMessage -= (long) iMin;
        if (i == sVar.ColorUtils) {
            this.ColorUtils = sVar.IsEnabledMessage();
            t.ColorUtils(sVar);
        }
        return iMin;
    }

    public final long ArtificialStackFrames() {
        long j = this.IsEnabledMessage;
        if (j == 0) {
            return 0L;
        }
        s sVar = this.ColorUtils.WakelockPlusApiCompanion;
        int i = sVar.ColorUtils;
        return (i >= 8192 || !sVar.ColorUtilsCompanion) ? j : j - ((long) (i - sVar.FlutterError));
    }

    public final int hashCode() {
        s sVar = this.ColorUtils;
        if (sVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = sVar.ColorUtils;
            for (int i3 = sVar.FlutterError; i3 < i2; i3++) {
                i = (i * 31) + sVar.IsEnabledMessageCompanion[i3];
            }
            sVar = sVar.Messages_gKt;
        } while (sVar != this.ColorUtils);
        return i;
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final void ColorUtils(e eVar, long j) throws EOFException {
        long j2 = this.IsEnabledMessage;
        if (j2 >= j) {
            eVar.FlutterError(this, j);
        } else {
            eVar.FlutterError(this, j2);
            throw new EOFException();
        }
    }

    public static final class b implements Closeable {
        public s ColorUtils;
        public boolean ColorUtilsCompanion;
        public e FlutterError;
        public byte[] IsEnabledMessageCompanion;
        public long IsEnabledMessage = -1;
        public int ToggleMessage = -1;
        public int WakelockPlusApiCompanion = -1;

        public final int ColorUtils(long j) {
            if (j >= -1) {
                e eVar = this.FlutterError;
                long j2 = eVar.IsEnabledMessage;
                if (j <= j2) {
                    if (j == -1 || j == j2) {
                        this.ColorUtils = null;
                        this.IsEnabledMessage = j;
                        this.IsEnabledMessageCompanion = null;
                        this.ToggleMessage = -1;
                        this.WakelockPlusApiCompanion = -1;
                        return -1;
                    }
                    s sVar = eVar.ColorUtils;
                    s sVar2 = this.ColorUtils;
                    long j3 = 0;
                    if (sVar2 != null) {
                        long j4 = this.IsEnabledMessage - ((long) (this.ToggleMessage - sVar2.FlutterError));
                        if (j4 > j) {
                            j2 = j4;
                        } else {
                            j3 = j4;
                            sVar2 = sVar;
                            sVar = sVar2;
                        }
                    } else {
                        sVar2 = sVar;
                    }
                    if (j2 - j > j - j3) {
                        while (true) {
                            long j5 = ((long) (sVar.ColorUtils - sVar.FlutterError)) + j3;
                            if (j < j5) {
                                break;
                            }
                            sVar = sVar.Messages_gKt;
                            j3 = j5;
                        }
                    } else {
                        while (j2 > j) {
                            sVar2 = sVar2.WakelockPlusApiCompanion;
                            j2 -= (long) (sVar2.ColorUtils - sVar2.FlutterError);
                        }
                        sVar = sVar2;
                        j3 = j2;
                    }
                    if (this.ColorUtilsCompanion && sVar.IsEnabledMessage) {
                        s sVar3 = new s((byte[]) sVar.IsEnabledMessageCompanion.clone(), sVar.FlutterError, sVar.ColorUtils, false, true);
                        e eVar2 = this.FlutterError;
                        if (eVar2.ColorUtils == sVar) {
                            eVar2.ColorUtils = sVar3;
                        }
                        sVar3.WakelockPlusApiCompanion = sVar;
                        sVar3.Messages_gKt = sVar.Messages_gKt;
                        sVar.Messages_gKt.WakelockPlusApiCompanion = sVar3;
                        sVar.Messages_gKt = sVar3;
                        sVar3.WakelockPlusApiCompanion.IsEnabledMessage();
                        sVar = sVar3;
                    }
                    this.ColorUtils = sVar;
                    this.IsEnabledMessage = j;
                    this.IsEnabledMessageCompanion = sVar.IsEnabledMessageCompanion;
                    int i = sVar.FlutterError + ((int) (j - j3));
                    this.ToggleMessage = i;
                    int i2 = sVar.ColorUtils;
                    this.WakelockPlusApiCompanion = i2;
                    return i2 - i;
                }
            }
            throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", Long.valueOf(j), Long.valueOf(this.FlutterError.IsEnabledMessage)));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.FlutterError == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.FlutterError = null;
            this.ColorUtils = null;
            this.IsEnabledMessage = -1L;
            this.IsEnabledMessageCompanion = null;
            this.ToggleMessage = -1;
            this.WakelockPlusApiCompanion = -1;
        }
    }

    @Override // com.tencent.cloud.ai.network.okio.f
    /* JADX INFO: renamed from: ToggleMessage, reason: merged with bridge method [inline-methods] */
    public final e ColorUtilsCompanion(int i) {
        s sVarColorUtils = ColorUtils(2);
        byte[] bArr = sVarColorUtils.IsEnabledMessageCompanion;
        int i2 = sVarColorUtils.ColorUtils;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        sVarColorUtils.ColorUtils = i2 + 2;
        this.IsEnabledMessage += 2;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009c A[EDGE_INSN: B:43:0x009c->B:37:0x009c BREAK  A[LOOP:0: B:5:0x000b->B:45:?], SYNTHETIC] */
    @Override // com.tencent.cloud.ai.network.okio.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long ColorUtilsCompanion() {
        /*
            r14 = this;
            long r0 = r14.IsEnabledMessage
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto La3
            r0 = 0
            r1 = r0
            r4 = r2
        Lb:
            com.tencent.cloud.ai.network.okio.s r6 = r14.ColorUtils
            byte[] r7 = r6.IsEnabledMessageCompanion
            int r8 = r6.FlutterError
            int r9 = r6.ColorUtils
        L13:
            if (r8 >= r9) goto L88
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L22
            r11 = 57
            if (r10 > r11) goto L22
            int r11 = r10 + (-48)
            goto L37
        L22:
            r11 = 97
            if (r10 < r11) goto L2d
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L2d
            int r11 = r10 + (-87)
            goto L37
        L2d:
            r11 = 65
            if (r10 < r11) goto L6c
            r11 = 70
            if (r10 > r11) goto L6c
            int r11 = r10 + (-55)
        L37:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L47
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L13
        L47:
            com.tencent.cloud.ai.network.okio.e r0 = new com.tencent.cloud.ai.network.okio.e
            r0.<init>()
            com.tencent.cloud.ai.network.okio.e r0 = r0.FlutterError(r4)
            com.tencent.cloud.ai.network.okio.e r0 = r0.IsEnabledMessage(r10)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Number too large: "
            r1.<init>(r2)
            java.lang.String r0 = r0.WakelockPlusApiCodec()
            r1.append(r0)
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L6c:
            if (r0 == 0) goto L70
            r1 = 1
            goto L88
        L70:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            r0.<init>(r1)
            java.lang.String r1 = java.lang.Integer.toHexString(r10)
            r0.append(r1)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L88:
            if (r8 != r9) goto L94
            com.tencent.cloud.ai.network.okio.s r7 = r6.IsEnabledMessage()
            r14.ColorUtils = r7
            com.tencent.cloud.ai.network.okio.t.ColorUtils(r6)
            goto L96
        L94:
            r6.FlutterError = r8
        L96:
            if (r1 != 0) goto L9c
            com.tencent.cloud.ai.network.okio.s r6 = r14.ColorUtils
            if (r6 != 0) goto Lb
        L9c:
            long r1 = r14.IsEnabledMessage
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.IsEnabledMessage = r1
            return r4
        La3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okio.e.ColorUtilsCompanion():long");
    }

    public final s ColorUtils(int i) {
        if (i <= 0 || i > 8192) {
            throw new IllegalArgumentException();
        }
        s sVar = this.ColorUtils;
        if (sVar == null) {
            s sVarFlutterError = t.FlutterError();
            this.ColorUtils = sVarFlutterError;
            sVarFlutterError.WakelockPlusApiCompanion = sVarFlutterError;
            sVarFlutterError.Messages_gKt = sVarFlutterError;
            return sVarFlutterError;
        }
        s sVar2 = sVar.WakelockPlusApiCompanion;
        if (sVar2.ColorUtils + i <= 8192 && sVar2.ColorUtilsCompanion) {
            return sVar2;
        }
        s sVarFlutterError2 = t.FlutterError();
        sVarFlutterError2.WakelockPlusApiCompanion = sVar2;
        sVarFlutterError2.Messages_gKt = sVar2.Messages_gKt;
        sVar2.Messages_gKt.WakelockPlusApiCompanion = sVarFlutterError2;
        sVar2.Messages_gKt = sVarFlutterError2;
        return sVarFlutterError2;
    }

    @Override // com.tencent.cloud.ai.network.okio.v
    public final void FlutterError(e eVar, long j) {
        s sVarFlutterError;
        if (eVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (eVar != this) {
            y.IsEnabledMessage(eVar.IsEnabledMessage, 0L, j);
            while (j > 0) {
                s sVar = eVar.ColorUtils;
                if (j < sVar.ColorUtils - sVar.FlutterError) {
                    s sVar2 = this.ColorUtils;
                    s sVar3 = sVar2 != null ? sVar2.WakelockPlusApiCompanion : null;
                    if (sVar3 != null && sVar3.ColorUtilsCompanion) {
                        if ((((long) sVar3.ColorUtils) + j) - ((long) (sVar3.IsEnabledMessage ? 0 : sVar3.FlutterError)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                            eVar.ColorUtils.ColorUtilsCompanion(sVar3, (int) j);
                            eVar.IsEnabledMessage -= j;
                            this.IsEnabledMessage += j;
                            return;
                        }
                    }
                    s sVar4 = eVar.ColorUtils;
                    int i = (int) j;
                    if (i > 0 && i <= sVar4.ColorUtils - sVar4.FlutterError) {
                        if (i >= 1024) {
                            sVar4.IsEnabledMessage = true;
                            sVarFlutterError = new s(sVar4.IsEnabledMessageCompanion, sVar4.FlutterError, sVar4.ColorUtils, true, false);
                        } else {
                            sVarFlutterError = t.FlutterError();
                            System.arraycopy(sVar4.IsEnabledMessageCompanion, sVar4.FlutterError, sVarFlutterError.IsEnabledMessageCompanion, 0, i);
                        }
                        sVarFlutterError.ColorUtils = sVarFlutterError.FlutterError + i;
                        sVar4.FlutterError += i;
                        s sVar5 = sVar4.WakelockPlusApiCompanion;
                        sVarFlutterError.WakelockPlusApiCompanion = sVar5;
                        sVarFlutterError.Messages_gKt = sVar5.Messages_gKt;
                        sVar5.Messages_gKt.WakelockPlusApiCompanion = sVarFlutterError;
                        sVar5.Messages_gKt = sVarFlutterError;
                        eVar.ColorUtils = sVarFlutterError;
                    } else {
                        throw new IllegalArgumentException();
                    }
                }
                s sVar6 = eVar.ColorUtils;
                long j2 = sVar6.ColorUtils - sVar6.FlutterError;
                eVar.ColorUtils = sVar6.IsEnabledMessage();
                s sVar7 = this.ColorUtils;
                if (sVar7 == null) {
                    this.ColorUtils = sVar6;
                    sVar6.WakelockPlusApiCompanion = sVar6;
                    sVar6.Messages_gKt = sVar6;
                } else {
                    s sVar8 = sVar7.WakelockPlusApiCompanion;
                    sVar6.WakelockPlusApiCompanion = sVar8;
                    sVar6.Messages_gKt = sVar8.Messages_gKt;
                    sVar8.Messages_gKt.WakelockPlusApiCompanion = sVar6;
                    sVar8.Messages_gKt = sVar6;
                    s sVar9 = sVar6.WakelockPlusApiCompanion;
                    if (sVar9 != sVar6) {
                        if (sVar9.ColorUtilsCompanion) {
                            int i2 = sVar6.ColorUtils - sVar6.FlutterError;
                            if (i2 <= (8192 - sVar9.ColorUtils) + (sVar9.IsEnabledMessage ? 0 : sVar9.FlutterError)) {
                                sVar6.ColorUtilsCompanion(sVar6.WakelockPlusApiCompanion, i2);
                                sVar6.IsEnabledMessage();
                                t.ColorUtils(sVar6);
                            }
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                }
                eVar.IsEnabledMessage -= j2;
                this.IsEnabledMessage += j2;
                j -= j2;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    public final e ColorUtils(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            y.IsEnabledMessage(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                s sVarColorUtils = ColorUtils(1);
                int iMin = Math.min(i3 - i, 8192 - sVarColorUtils.ColorUtils);
                System.arraycopy(bArr, i, sVarColorUtils.IsEnabledMessageCompanion, sVarColorUtils.ColorUtils, iMin);
                i += iMin;
                sVarColorUtils.ColorUtils += iMin;
            }
            this.IsEnabledMessage += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final byte[] ToggleMessage() {
        try {
            return Messages_gKt(this.IsEnabledMessage);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public final e WakelockPlusApiCompanion(int i) {
        if (i < 128) {
            IsEnabledMessage(i);
        } else if (i < 2048) {
            IsEnabledMessage((i >> 6) | 192);
            IsEnabledMessage((i & 63) | 128);
        } else if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                IsEnabledMessage(63);
            } else {
                IsEnabledMessage((i >> 12) | 224);
                IsEnabledMessage(((i >> 6) & 63) | 128);
                IsEnabledMessage((i & 63) | 128);
            }
        } else if (i <= 1114111) {
            IsEnabledMessage((i >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            IsEnabledMessage(((i >> 12) & 63) | 128);
            IsEnabledMessage(((i >> 6) & 63) | 128);
            IsEnabledMessage((i & 63) | 128);
        } else {
            StringBuilder sb = new StringBuilder("Unexpected code point: ");
            sb.append(Integer.toHexString(i));
            throw new IllegalArgumentException(sb.toString());
        }
        return this;
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final ByteString IsEnabledMessageCompanion(long j) {
        return new ByteString(Messages_gKt(j));
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final int ColorUtilsCompanion(p pVar) {
        s sVar = this.ColorUtils;
        if (sVar == null) {
            return pVar.indexOf(ByteString.FlutterError);
        }
        ByteString[] byteStringArr = pVar.ColorUtilsCompanion;
        int length = byteStringArr.length;
        for (int i = 0; i < length; i++) {
            ByteString byteString = byteStringArr[i];
            if (this.IsEnabledMessage >= byteString.FlutterError() && IsEnabledMessageCompanion(sVar, sVar.FlutterError, byteString, 0, byteString.FlutterError())) {
                try {
                    IsEnabledMessage(byteString.FlutterError());
                    return i;
                } catch (EOFException e) {
                    throw new AssertionError(e);
                }
            }
        }
        return -1;
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final String IsEnabledMessage(Charset charset) {
        try {
            return IsEnabledMessageCompanion(this.IsEnabledMessage, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public final String IsEnabledMessageCompanion(long j, Charset charset) {
        y.IsEnabledMessage(this.IsEnabledMessage, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            StringBuilder sb = new StringBuilder("byteCount > Integer.MAX_VALUE: ");
            sb.append(j);
            throw new IllegalArgumentException(sb.toString());
        }
        if (j == 0) {
            return "";
        }
        s sVar = this.ColorUtils;
        if (((long) sVar.FlutterError) + j > sVar.ColorUtils) {
            return new String(Messages_gKt(j), charset);
        }
        String str = new String(sVar.IsEnabledMessageCompanion, sVar.FlutterError, (int) j, charset);
        int i = (int) (((long) sVar.FlutterError) + j);
        sVar.FlutterError = i;
        this.IsEnabledMessage -= j;
        if (i == sVar.ColorUtils) {
            this.ColorUtils = sVar.IsEnabledMessage();
            t.ColorUtils(sVar);
        }
        return str;
    }

    public final int IsEnabledMessage(byte[] bArr, int i, int i2) {
        y.IsEnabledMessage(bArr.length, i, i2);
        s sVar = this.ColorUtils;
        if (sVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, sVar.ColorUtils - sVar.FlutterError);
        System.arraycopy(sVar.IsEnabledMessageCompanion, sVar.FlutterError, bArr, i, iMin);
        int i3 = sVar.FlutterError + iMin;
        sVar.FlutterError = i3;
        this.IsEnabledMessage -= (long) iMin;
        if (i3 == sVar.ColorUtils) {
            this.ColorUtils = sVar.IsEnabledMessage();
            t.ColorUtils(sVar);
        }
        return iMin;
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final String ColorUtilsCompanion(long j) throws EOFException {
        if (j >= 0) {
            long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
            long jFlutterError = FlutterError((byte) 10, 0L, j2);
            if (jFlutterError != -1) {
                return WakelockPlusApi(jFlutterError);
            }
            if (j2 < this.IsEnabledMessage && WakelockPlusApiCompanion(j2 - 1) == 13 && WakelockPlusApiCompanion(j2) == 10) {
                return WakelockPlusApi(j2);
            }
            e eVar = new e();
            IsEnabledMessageCompanion(eVar, 0L, Math.min(32L, this.IsEnabledMessage));
            StringBuilder sb = new StringBuilder("\\n not found: limit=");
            sb.append(Math.min(this.IsEnabledMessage, j));
            sb.append(" content=");
            sb.append(new ByteString(eVar.ToggleMessage()).ColorUtilsCompanion());
            sb.append(Typography.ellipsis);
            throw new EOFException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder("limit < 0: ");
        sb2.append(j);
        throw new IllegalArgumentException(sb2.toString());
    }

    public final e ColorUtils(String str, int i, int i2) {
        char cCharAt;
        if (i < 0) {
            StringBuilder sb = new StringBuilder("beginIndex < 0: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i2 >= i) {
            if (i2 > str.length()) {
                StringBuilder sb2 = new StringBuilder("endIndex > string.length: ");
                sb2.append(i2);
                sb2.append(" > ");
                sb2.append(str.length());
                throw new IllegalArgumentException(sb2.toString());
            }
            while (i < i2) {
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 < 128) {
                    s sVarColorUtils = ColorUtils(1);
                    byte[] bArr = sVarColorUtils.IsEnabledMessageCompanion;
                    int i3 = sVarColorUtils.ColorUtils - i;
                    int iMin = Math.min(i2, 8192 - i3);
                    int i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt2;
                    while (true) {
                        i = i4;
                        if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                            break;
                        }
                        i4 = i + 1;
                        bArr[i + i3] = (byte) cCharAt;
                    }
                    int i5 = sVarColorUtils.ColorUtils;
                    int i6 = (i3 + i) - i5;
                    sVarColorUtils.ColorUtils = i5 + i6;
                    this.IsEnabledMessage += (long) i6;
                } else {
                    if (cCharAt2 < 2048) {
                        IsEnabledMessage((cCharAt2 >> 6) | 192);
                        IsEnabledMessage((cCharAt2 & '?') | 128);
                    } else if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                        int i7 = i + 1;
                        char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                        if (cCharAt2 <= 56319 && cCharAt3 >= 56320 && cCharAt3 <= 57343) {
                            int i8 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            IsEnabledMessage((i8 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                            IsEnabledMessage(((i8 >> 12) & 63) | 128);
                            IsEnabledMessage(((i8 >> 6) & 63) | 128);
                            IsEnabledMessage((i8 & 63) | 128);
                            i += 2;
                        } else {
                            IsEnabledMessage(63);
                            i = i7;
                        }
                    } else {
                        IsEnabledMessage((cCharAt2 >> '\f') | 224);
                        IsEnabledMessage(((cCharAt2 >> 6) & 63) | 128);
                        IsEnabledMessage((cCharAt2 & '?') | 128);
                    }
                    i++;
                }
            }
            return this;
        }
        StringBuilder sb3 = new StringBuilder("endIndex < beginIndex: ");
        sb3.append(i2);
        sb3.append(" < ");
        sb3.append(i);
        throw new IllegalArgumentException(sb3.toString());
    }

    public final long IsEnabledMessage(w wVar) {
        if (wVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jColorUtilsCompanion = wVar.ColorUtilsCompanion(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (jColorUtilsCompanion == -1) {
                return j;
            }
            j += jColorUtilsCompanion;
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
        long j2 = this.IsEnabledMessage;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        eVar.FlutterError(this, j);
        return j;
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final long FlutterError() {
        return FlutterError((byte) 0, 0L, Long.MAX_VALUE);
    }

    public final long FlutterError(byte b2, long j, long j2) {
        s sVar;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.IsEnabledMessage), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j4 = this.IsEnabledMessage;
        long j5 = j2 > j4 ? j4 : j2;
        if (j == j5 || (sVar = this.ColorUtils) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                sVar = sVar.WakelockPlusApiCompanion;
                j4 -= (long) (sVar.ColorUtils - sVar.FlutterError);
            }
        } else {
            while (true) {
                long j6 = ((long) (sVar.ColorUtils - sVar.FlutterError)) + j3;
                if (j6 >= j) {
                    break;
                }
                sVar = sVar.Messages_gKt;
                j3 = j6;
            }
            j4 = j3;
        }
        long j7 = j;
        while (j4 < j5) {
            byte[] bArr = sVar.IsEnabledMessageCompanion;
            int iMin = (int) Math.min(sVar.ColorUtils, (((long) sVar.FlutterError) + j5) - j4);
            for (int i = (int) ((((long) sVar.FlutterError) + j7) - j4); i < iMin; i++) {
                if (bArr[i] == b2) {
                    return ((long) (i - sVar.FlutterError)) + j4;
                }
            }
            j4 += (long) (sVar.ColorUtils - sVar.FlutterError);
            sVar = sVar.Messages_gKt;
            j7 = j4;
        }
        return -1L;
    }

    public static boolean IsEnabledMessageCompanion(s sVar, int i, ByteString byteString, int i2, int i3) {
        int i4 = sVar.ColorUtils;
        byte[] bArr = sVar.IsEnabledMessageCompanion;
        while (i2 < i3) {
            if (i == i4) {
                sVar = sVar.Messages_gKt;
                byte[] bArr2 = sVar.IsEnabledMessageCompanion;
                bArr = bArr2;
                i = sVar.FlutterError;
                i4 = sVar.ColorUtils;
            }
            if (bArr[i] != byteString.ColorUtilsCompanion(i2)) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    @Override // com.tencent.cloud.ai.network.okio.f
    public final /* synthetic */ f IsEnabledMessageCompanion(String str) {
        return ColorUtils(str, 0, str.length());
    }

    @Override // com.tencent.cloud.ai.network.okio.f
    public final /* synthetic */ f FlutterError(byte[] bArr) {
        if (bArr != null) {
            return ColorUtils(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // com.tencent.cloud.ai.network.okio.g
    public final boolean WakelockPlusApiCompanion() {
        return this.IsEnabledMessage == 0;
    }
}
