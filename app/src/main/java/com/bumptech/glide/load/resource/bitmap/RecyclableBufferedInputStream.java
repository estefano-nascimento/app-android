package com.bumptech.glide.load.resource.bitmap;

import com.appsamurai.storyly.exoplayer2.common.C;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class RecyclableBufferedInputStream extends FilterInputStream {
    private final ArrayPool ColorUtils;
    public int ColorUtilsCompanion;
    private int FlutterError;
    public volatile byte[] IsEnabledMessage;
    private int IsEnabledMessageCompanion;
    private int WakelockPlusApi;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    public RecyclableBufferedInputStream(InputStream inputStream, ArrayPool arrayPool) {
        this(inputStream, arrayPool, (byte) 0);
    }

    private RecyclableBufferedInputStream(InputStream inputStream, ArrayPool arrayPool, byte b) {
        super(inputStream);
        this.FlutterError = -1;
        this.ColorUtils = arrayPool;
        this.IsEnabledMessage = (byte[]) arrayPool.IsEnabledMessageCompanion(C.DEFAULT_BUFFER_SEGMENT_SIZE, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        int i;
        int i2;
        int iAvailable;
        synchronized (this) {
            InputStream inputStream = this.in;
            if (this.IsEnabledMessage != null && inputStream != null) {
                i = this.IsEnabledMessageCompanion;
                i2 = this.WakelockPlusApi;
                iAvailable = inputStream.available();
            } else {
                throw new IOException("BufferedInputStream is closed");
            }
        }
        return (i - i2) + iAvailable;
    }

    public final void IsEnabledMessage() {
        synchronized (this) {
            if (this.IsEnabledMessage != null) {
                this.ColorUtils.FlutterError(this.IsEnabledMessage);
                this.IsEnabledMessage = null;
            }
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.IsEnabledMessage != null) {
            this.ColorUtils.FlutterError(this.IsEnabledMessage);
            this.IsEnabledMessage = null;
        }
        InputStream inputStream = this.in;
        this.in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    private int ColorUtils(InputStream inputStream, byte[] bArr) throws IOException {
        int i = this.FlutterError;
        if (i != -1) {
            int i2 = this.WakelockPlusApi;
            int i3 = this.ColorUtilsCompanion;
            if (i2 - i < i3) {
                if (i == 0 && i3 > bArr.length && this.IsEnabledMessageCompanion == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i3) {
                        i3 = length;
                    }
                    byte[] bArr2 = (byte[]) this.ColorUtils.IsEnabledMessageCompanion(i3, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.IsEnabledMessage = bArr2;
                    this.ColorUtils.FlutterError(bArr);
                    bArr = bArr2;
                } else if (i > 0) {
                    System.arraycopy(bArr, i, bArr, 0, bArr.length - i);
                }
                int i4 = this.WakelockPlusApi - this.FlutterError;
                this.WakelockPlusApi = i4;
                this.FlutterError = 0;
                this.IsEnabledMessageCompanion = 0;
                int i5 = inputStream.read(bArr, i4, bArr.length - i4);
                int i6 = this.WakelockPlusApi;
                if (i5 > 0) {
                    i6 += i5;
                }
                this.IsEnabledMessageCompanion = i6;
                return i5;
            }
        }
        int i7 = inputStream.read(bArr);
        if (i7 > 0) {
            this.FlutterError = -1;
            this.WakelockPlusApi = 0;
            this.IsEnabledMessageCompanion = i7;
        }
        return i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        synchronized (this) {
            this.ColorUtilsCompanion = Math.max(this.ColorUtilsCompanion, i);
            this.FlutterError = this.WakelockPlusApi;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        synchronized (this) {
            byte[] bArr = this.IsEnabledMessage;
            InputStream inputStream = this.in;
            if (bArr != null && inputStream != null) {
                if (this.WakelockPlusApi >= this.IsEnabledMessageCompanion && ColorUtils(inputStream, bArr) == -1) {
                    return -1;
                }
                if (bArr != this.IsEnabledMessage && (bArr = this.IsEnabledMessage) == null) {
                    throw new IOException("BufferedInputStream is closed");
                }
                int i = this.IsEnabledMessageCompanion;
                int i2 = this.WakelockPlusApi;
                if (i - i2 <= 0) {
                    return -1;
                }
                this.WakelockPlusApi = i2 + 1;
                return bArr[i2] & 255;
            }
            throw new IOException("BufferedInputStream is closed");
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4;
        synchronized (this) {
            byte[] bArr2 = this.IsEnabledMessage;
            if (bArr2 == null) {
                throw new IOException("BufferedInputStream is closed");
            }
            if (i2 == 0) {
                return 0;
            }
            InputStream inputStream = this.in;
            if (inputStream == null) {
                throw new IOException("BufferedInputStream is closed");
            }
            int i5 = this.WakelockPlusApi;
            int i6 = this.IsEnabledMessageCompanion;
            if (i5 < i6) {
                int i7 = i6 - i5;
                if (i7 >= i2) {
                    i7 = i2;
                }
                System.arraycopy(bArr2, i5, bArr, i, i7);
                this.WakelockPlusApi += i7;
                if (i7 == i2 || inputStream.available() == 0) {
                    return i7;
                }
                i += i7;
                i3 = i2 - i7;
            } else {
                i3 = i2;
            }
            while (true) {
                if (this.FlutterError == -1 && i3 >= bArr2.length) {
                    i4 = inputStream.read(bArr, i, i3);
                    if (i4 == -1) {
                        return i3 != i2 ? i2 - i3 : -1;
                    }
                } else {
                    if (ColorUtils(inputStream, bArr2) == -1) {
                        return i3 != i2 ? i2 - i3 : -1;
                    }
                    if (bArr2 != this.IsEnabledMessage && (bArr2 = this.IsEnabledMessage) == null) {
                        throw new IOException("BufferedInputStream is closed");
                    }
                    int i8 = this.IsEnabledMessageCompanion;
                    int i9 = this.WakelockPlusApi;
                    i4 = i8 - i9;
                    if (i4 >= i3) {
                        i4 = i3;
                    }
                    System.arraycopy(bArr2, i9, bArr, i, i4);
                    this.WakelockPlusApi += i4;
                }
                i3 -= i4;
                if (i3 == 0) {
                    return i2;
                }
                if (inputStream.available() == 0) {
                    return i2 - i3;
                }
                i += i4;
            }
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        synchronized (this) {
            if (this.IsEnabledMessage == null) {
                throw new IOException("Stream is closed");
            }
            int i = this.FlutterError;
            if (-1 == i) {
                StringBuilder sb = new StringBuilder("Mark has been invalidated, pos: ");
                sb.append(this.WakelockPlusApi);
                sb.append(" markLimit: ");
                sb.append(this.ColorUtilsCompanion);
                throw new InvalidMarkException(sb.toString());
            }
            this.WakelockPlusApi = i;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        synchronized (this) {
            if (j < 1) {
                return 0L;
            }
            byte[] bArr = this.IsEnabledMessage;
            if (bArr != null) {
                InputStream inputStream = this.in;
                if (inputStream == null) {
                    throw new IOException("BufferedInputStream is closed");
                }
                int i = this.IsEnabledMessageCompanion;
                int i2 = this.WakelockPlusApi;
                if (i - i2 >= j) {
                    this.WakelockPlusApi = (int) (((long) i2) + j);
                    return j;
                }
                long j2 = ((long) i) - ((long) i2);
                this.WakelockPlusApi = i;
                if (this.FlutterError != -1 && j <= this.ColorUtilsCompanion) {
                    if (ColorUtils(inputStream, bArr) == -1) {
                        return j2;
                    }
                    int i3 = this.IsEnabledMessageCompanion;
                    int i4 = this.WakelockPlusApi;
                    if (i3 - i4 >= j - j2) {
                        this.WakelockPlusApi = (int) ((((long) i4) + j) - j2);
                        return j;
                    }
                    long j3 = i3;
                    long j4 = i4;
                    this.WakelockPlusApi = i3;
                    return (j2 + j3) - j4;
                }
                return j2 + inputStream.skip(j - j2);
            }
            throw new IOException("BufferedInputStream is closed");
        }
    }

    static class InvalidMarkException extends IOException {
        public InvalidMarkException(String str) {
            super(str);
        }
    }
}
