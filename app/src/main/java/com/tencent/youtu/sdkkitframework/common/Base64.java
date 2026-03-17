package com.tencent.youtu.sdkkitframework.common;

import com.fasterxml.jackson.core.JsonPointer;
import com.google.common.base.Ascii;
import io.ktor.util.date.GMTDateParser;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Objects;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes10.dex */
public class Base64 {

    public static class EncOutputStream extends FilterOutputStream {
        public int a;
        public int b;
        public int c;
        public int d;
        public boolean e;
        public final char[] f;
        public final byte[] g;
        public final int h;
        public final boolean i;
        public int j;

        public EncOutputStream(OutputStream outputStream, char[] cArr, byte[] bArr, int i, boolean z) {
            super(outputStream);
            this.a = 0;
            this.e = false;
            this.j = 0;
            this.f = cArr;
            this.g = bArr;
            this.h = i;
            this.i = z;
        }

        public final void a() throws IOException {
            if (this.j == this.h) {
                ((FilterOutputStream) this).out.write(this.g);
                this.j = 0;
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i) throws IOException {
            write(new byte[]{(byte) (i & 255)}, 0, 1);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.e) {
                return;
            }
            this.e = true;
            int i = this.a;
            if (i == 1) {
                a();
                ((FilterOutputStream) this).out.write(this.f[this.b >> 2]);
                ((FilterOutputStream) this).out.write(this.f[(this.b << 4) & 63]);
                if (this.i) {
                    ((FilterOutputStream) this).out.write(61);
                    ((FilterOutputStream) this).out.write(61);
                }
            } else if (i == 2) {
                a();
                ((FilterOutputStream) this).out.write(this.f[this.b >> 2]);
                ((FilterOutputStream) this).out.write(this.f[((this.b << 4) & 63) | (this.c >> 4)]);
                ((FilterOutputStream) this).out.write(this.f[(this.c << 2) & 63]);
                if (this.i) {
                    ((FilterOutputStream) this).out.write(61);
                }
            }
            this.a = 0;
            ((FilterOutputStream) this).out.close();
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            if (!this.e) {
                if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                if (i2 == 0) {
                    return;
                }
                int i3 = this.a;
                if (i3 != 0) {
                    if (i3 == 1) {
                        this.c = bArr[i] & 255;
                        i2--;
                        if (i2 == 0) {
                            this.a = i3 + 1;
                            return;
                        }
                        i++;
                    }
                    this.d = bArr[i] & 255;
                    i2--;
                    a();
                    ((FilterOutputStream) this).out.write(this.f[this.b >> 2]);
                    ((FilterOutputStream) this).out.write(this.f[((this.b << 4) & 63) | (this.c >> 4)]);
                    ((FilterOutputStream) this).out.write(this.f[((this.c << 2) & 63) | (this.d >> 6)]);
                    ((FilterOutputStream) this).out.write(this.f[this.d & 63]);
                    this.j += 4;
                    i++;
                }
                int i4 = i2 / 3;
                this.a = i2 - (i4 * 3);
                while (i4 > 0) {
                    a();
                    int i5 = i + 3;
                    int i6 = (bArr[i + 2] & 255) | ((bArr[i] & 255) << 16) | ((bArr[i + 1] & 255) << 8);
                    ((FilterOutputStream) this).out.write(this.f[(i6 >>> 18) & 63]);
                    ((FilterOutputStream) this).out.write(this.f[(i6 >>> 12) & 63]);
                    ((FilterOutputStream) this).out.write(this.f[(i6 >>> 6) & 63]);
                    ((FilterOutputStream) this).out.write(this.f[i6 & 63]);
                    this.j += 4;
                    i4--;
                    i = i5;
                }
                int i7 = this.a;
                if (i7 == 1) {
                    this.b = bArr[i] & 255;
                    return;
                } else {
                    if (i7 == 2) {
                        this.b = bArr[i] & 255;
                        this.c = bArr[i + 1] & 255;
                        return;
                    }
                    return;
                }
            }
            throw new IOException("Stream is closed");
        }
    }

    public static class Encoder {
        public static final char[] e = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', Matrix.MATRIX_TYPE_RANDOM_LT, GMTDateParser.MONTH, 'N', 'O', 'P', 'Q', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'S', 'T', Matrix.MATRIX_TYPE_RANDOM_UT, 'V', 'W', 'X', GMTDateParser.YEAR, Matrix.MATRIX_TYPE_ZERO, 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f', 'g', GMTDateParser.HOURS, 'i', 'j', 'k', 'l', GMTDateParser.MINUTES, 'n', 'o', 'p', 'q', 'r', GMTDateParser.SECONDS, 't', 'u', 'v', 'w', 'x', 'y', GMTDateParser.ZONE, '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', JsonPointer.SEPARATOR};
        public static final char[] f = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', Matrix.MATRIX_TYPE_RANDOM_LT, GMTDateParser.MONTH, 'N', 'O', 'P', 'Q', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'S', 'T', Matrix.MATRIX_TYPE_RANDOM_UT, 'V', 'W', 'X', GMTDateParser.YEAR, Matrix.MATRIX_TYPE_ZERO, 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f', 'g', GMTDateParser.HOURS, 'i', 'j', 'k', 'l', GMTDateParser.MINUTES, 'n', 'o', 'p', 'q', 'r', GMTDateParser.SECONDS, 't', 'u', 'v', 'w', 'x', 'y', GMTDateParser.ZONE, '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '-', '_'};
        public static final byte[] g;
        public static final Encoder h;
        public static final Encoder i;
        public static final Encoder j;
        public final byte[] a;
        public final int b;
        public final boolean c;
        public final boolean d;

        public Encoder(boolean z, byte[] bArr, int i2, boolean z2) {
            this.c = z;
            this.a = bArr;
            this.b = i2;
            this.d = z2;
        }

        public byte[] encode(byte[] bArr) {
            int iA = a(bArr.length);
            byte[] bArr2 = new byte[iA];
            int iA2 = a(bArr, 0, bArr.length, bArr2);
            return iA2 != iA ? Arrays.copyOf(bArr2, iA2) : bArr2;
        }

        public String encodeToString(byte[] bArr) {
            byte[] bArrEncode = encode(bArr);
            return new String(bArrEncode, 0, 0, bArrEncode.length);
        }

        public OutputStream wrap(OutputStream outputStream) {
            Objects.requireNonNull(outputStream);
            return new EncOutputStream(outputStream, this.c ? f : e, this.a, this.b, this.d);
        }

        public final int a(int i2) {
            int i3;
            if (this.d) {
                i3 = ((i2 + 2) / 3) * 4;
            } else {
                int i4 = i2 % 3;
                i3 = ((i2 / 3) * 4) + (i4 == 0 ? 0 : i4 + 1);
            }
            int i5 = this.b;
            return i5 > 0 ? i3 + (((i3 - 1) / i5) * this.a.length) : i3;
        }

        public Encoder withoutPadding() {
            return !this.d ? this : new Encoder(this.c, this.a, this.b, false);
        }

        public int encode(byte[] bArr, byte[] bArr2) {
            if (bArr2.length >= a(bArr.length)) {
                return a(bArr, 0, bArr.length, bArr2);
            }
            throw new IllegalArgumentException("Output byte array is too small for encoding all input bytes");
        }

        public final int a(byte[] bArr, int i2, int i3, byte[] bArr2) {
            int i4;
            char[] cArr = this.c ? f : e;
            int i5 = ((i3 - i2) / 3) * 3;
            int i6 = i2 + i5;
            int i7 = this.b;
            if (i7 > 0 && i5 > (i4 = (i7 / 4) * 3)) {
                i5 = i4;
            }
            int i8 = 0;
            while (i2 < i6) {
                int iMin = Math.min(i2 + i5, i6);
                int i9 = i2;
                int i10 = i8;
                while (i9 < iMin) {
                    int i11 = i9 + 3;
                    int i12 = (bArr[i9 + 2] & 255) | ((bArr[i9] & 255) << 16) | ((bArr[i9 + 1] & 255) << 8);
                    bArr2[i10] = (byte) cArr[(i12 >>> 18) & 63];
                    bArr2[i10 + 1] = (byte) cArr[(i12 >>> 12) & 63];
                    bArr2[i10 + 2] = (byte) cArr[(i12 >>> 6) & 63];
                    bArr2[i10 + 3] = (byte) cArr[i12 & 63];
                    i10 += 4;
                    i9 = i11;
                }
                int i13 = ((iMin - i2) / 3) * 4;
                i8 += i13;
                if (i13 == this.b && iMin < i3) {
                    byte[] bArr3 = this.a;
                    int length = bArr3.length;
                    int i14 = 0;
                    while (i14 < length) {
                        bArr2[i8] = bArr3[i14];
                        i14++;
                        i8++;
                    }
                }
                i2 = iMin;
            }
            if (i2 >= i3) {
                return i8;
            }
            int i15 = i2 + 1;
            int i16 = bArr[i2] & 255;
            int i17 = i8 + 1;
            bArr2[i8] = (byte) cArr[i16 >> 2];
            if (i15 == i3) {
                int i18 = i8 + 2;
                bArr2[i17] = (byte) cArr[(i16 << 4) & 63];
                if (this.d) {
                    bArr2[i18] = kotlin.io.encoding.Base64.padSymbol;
                    i18 = i8 + 4;
                    bArr2[i8 + 3] = kotlin.io.encoding.Base64.padSymbol;
                }
                return i18;
            }
            int i19 = bArr[i15] & 255;
            bArr2[i17] = (byte) cArr[((i16 << 4) & 63) | (i19 >> 4)];
            int i20 = i8 + 3;
            bArr2[i8 + 2] = (byte) cArr[(i19 << 2) & 63];
            if (!this.d) {
                return i20;
            }
            int i21 = i8 + 4;
            bArr2[i20] = kotlin.io.encoding.Base64.padSymbol;
            return i21;
        }

        public ByteBuffer encode(ByteBuffer byteBuffer) {
            int iA;
            int iA2 = a(byteBuffer.remaining());
            byte[] bArrCopyOf = new byte[iA2];
            if (byteBuffer.hasArray()) {
                iA = a(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.arrayOffset() + byteBuffer.limit(), bArrCopyOf);
                byteBuffer.position(byteBuffer.limit());
            } else {
                int iRemaining = byteBuffer.remaining();
                byte[] bArr = new byte[iRemaining];
                byteBuffer.get(bArr);
                iA = a(bArr, 0, iRemaining, bArrCopyOf);
            }
            if (iA != iA2) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, iA);
            }
            return ByteBuffer.wrap(bArrCopyOf);
        }

        static {
            byte[] bArr = {Ascii.CR, 10};
            g = bArr;
            h = new Encoder(false, null, -1, true);
            i = new Encoder(true, null, -1, true);
            j = new Encoder(false, bArr, 76, true);
        }
    }

    public static Decoder getDecoder() {
        return Decoder.e;
    }

    public static Encoder getEncoder() {
        return Encoder.h;
    }

    public static Decoder getMimeDecoder() {
        return Decoder.g;
    }

    public static Encoder getMimeEncoder() {
        return Encoder.j;
    }

    public static Decoder getUrlDecoder() {
        return Decoder.f;
    }

    public static Encoder getUrlEncoder() {
        return Encoder.i;
    }

    public static class DecInputStream extends InputStream {
        public final InputStream a;
        public final boolean b;
        public final int[] c;
        public int d = 0;
        public int e = 18;
        public int f = -8;
        public boolean g = false;
        public boolean h = false;
        public byte[] i = new byte[1];

        public DecInputStream(InputStream inputStream, int[] iArr, boolean z) {
            this.a = inputStream;
            this.c = iArr;
            this.b = z;
        }

        @Override // java.io.InputStream
        public int read() {
            if (read(this.i, 0, 1) != -1) {
                return this.i[0] & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            if (!this.h) {
                return this.a.available();
            }
            throw new IOException("Stream is closed");
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.h) {
                return;
            }
            this.h = true;
            this.a.close();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3;
            if (this.h) {
                throw new IOException("Stream is closed");
            }
            if (this.g && this.f < 0) {
                return -1;
            }
            if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
                throw new IndexOutOfBoundsException();
            }
            if (this.f >= 0) {
                int i4 = i;
                while (i2 != 0) {
                    i3 = i4 + 1;
                    int i5 = this.d;
                    int i6 = this.f;
                    bArr[i4] = (byte) (i5 >> i6);
                    i2--;
                    int i7 = i6 - 8;
                    this.f = i7;
                    if (i7 < 0) {
                        this.d = 0;
                    } else {
                        i4 = i3;
                    }
                }
                return i4 - i;
            }
            i3 = i;
            while (true) {
                if (i2 <= 0) {
                    break;
                }
                int i8 = this.a.read();
                if (i8 == -1) {
                    this.g = true;
                    int i9 = this.e;
                    if (i9 != 18) {
                        if (i9 != 12) {
                            int i10 = i3 + 1;
                            int i11 = this.d;
                            bArr[i3] = (byte) (i11 >> 16);
                            if (i9 != 0) {
                                i3 = i10;
                            } else if (i2 - 1 == 0) {
                                this.d = i11 >> 8;
                                this.f = 0;
                                i3 = i10;
                            } else {
                                i3 += 2;
                                bArr[i10] = (byte) (i11 >> 8);
                            }
                        } else {
                            throw new IOException("Base64 stream has one un-decoded dangling byte.");
                        }
                    }
                    if (i3 == i) {
                        return -1;
                    }
                    return i3 - i;
                }
                if (i8 == 61) {
                    int i12 = this.e;
                    if (i12 != 18 && i12 != 12 && (i12 != 6 || this.a.read() == 61)) {
                        int i13 = i3 + 1;
                        int i14 = this.d;
                        bArr[i3] = (byte) (i14 >> 16);
                        if (this.e != 0) {
                            i3 = i13;
                            this.g = true;
                        } else if (i2 - 1 == 0) {
                            this.d = i14 >> 8;
                            this.f = 0;
                            i3 = i13;
                            this.g = true;
                        } else {
                            i3 += 2;
                            bArr[i13] = (byte) (i14 >> 8);
                            this.g = true;
                        }
                    } else {
                        StringBuilder sb = new StringBuilder("Illegal base64 ending sequence:");
                        sb.append(this.e);
                        throw new IOException(sb.toString());
                    }
                } else {
                    int i15 = this.c[i8];
                    if (i15 != -1) {
                        int i16 = this.d;
                        int i17 = this.e;
                        this.d = (i15 << i17) | i16;
                        if (i17 == 0) {
                            this.e = 18;
                            this.f = 16;
                            while (true) {
                                int i18 = this.f;
                                if (i18 < 0) {
                                    this.d = 0;
                                    break;
                                }
                                int i19 = i3 + 1;
                                bArr[i3] = (byte) (this.d >> i18);
                                i2--;
                                int i20 = i18 - 8;
                                this.f = i20;
                                if (i2 == 0 && i20 >= 0) {
                                    return i19 - i;
                                }
                                i3 = i19;
                            }
                        } else {
                            this.e = i17 - 6;
                        }
                    } else if (!this.b) {
                        StringBuilder sb2 = new StringBuilder("Illegal base64 character ");
                        sb2.append(Integer.toString(i15, 16));
                        throw new IOException(sb2.toString());
                    }
                }
            }
            return i3 - i;
        }
    }

    public static class Decoder {
        public static final int[] c;
        public static final int[] d;
        public static final Decoder e;
        public static final Decoder f;
        public static final Decoder g;
        public final boolean a;
        public final boolean b;

        public Decoder(boolean z, boolean z2) {
            this.a = z;
            this.b = z2;
        }

        public byte[] decode(byte[] bArr) {
            int iA = a(bArr, 0, bArr.length);
            byte[] bArr2 = new byte[iA];
            int iA2 = a(bArr, 0, bArr.length, bArr2);
            return iA2 != iA ? Arrays.copyOf(bArr2, iA2) : bArr2;
        }

        public InputStream wrap(InputStream inputStream) {
            Objects.requireNonNull(inputStream);
            return new DecInputStream(inputStream, this.a ? d : c, this.b);
        }

        static {
            int[] iArr = new int[256];
            c = iArr;
            Arrays.fill(iArr, -1);
            int i = 0;
            while (true) {
                char[] cArr = Encoder.e;
                if (i >= cArr.length) {
                    break;
                }
                c[cArr[i]] = i;
                i++;
            }
            c[61] = -2;
            int[] iArr2 = new int[256];
            d = iArr2;
            Arrays.fill(iArr2, -1);
            int i2 = 0;
            while (true) {
                char[] cArr2 = Encoder.f;
                if (i2 < cArr2.length) {
                    d[cArr2[i2]] = i2;
                    i2++;
                } else {
                    d[61] = -2;
                    e = new Decoder(false, false);
                    f = new Decoder(true, false);
                    g = new Decoder(false, true);
                    return;
                }
            }
        }

        public byte[] decode(String str) {
            return decode(str.getBytes(StandardCharsets.ISO_8859_1));
        }

        public int decode(byte[] bArr, byte[] bArr2) {
            if (bArr2.length >= a(bArr, 0, bArr.length)) {
                return a(bArr, 0, bArr.length, bArr2);
            }
            throw new IllegalArgumentException("Output byte array is too small for decoding all input bytes");
        }

        public final int a(byte[] bArr, int i, int i2) {
            int i3;
            int[] iArr = this.a ? d : c;
            int i4 = i2 - i;
            int i5 = 0;
            if (i4 == 0) {
                return 0;
            }
            if (i4 < 2) {
                if (this.b && iArr[0] == -1) {
                    return 0;
                }
                throw new IllegalArgumentException("Input byte[] should at least have 2 bytes for base64 bytes");
            }
            if (this.b) {
                int i6 = 0;
                while (true) {
                    if (i >= i2) {
                        break;
                    }
                    int i7 = i + 1;
                    int i8 = bArr[i] & 255;
                    if (i8 == 61) {
                        i4 -= (i2 - i7) + 1;
                        break;
                    }
                    if (iArr[i8] == -1) {
                        i6++;
                    }
                    i = i7;
                }
                i4 -= i6;
            } else if (bArr[i2 - 1] == 61) {
                i5 = bArr[i2 - 2] == 61 ? 2 : 1;
            }
            if (i5 == 0 && (i3 = i4 & 3) != 0) {
                i5 = 4 - i3;
            }
            return (((i4 + 3) / 4) * 3) - i5;
        }

        public ByteBuffer decode(ByteBuffer byteBuffer) {
            int iRemaining;
            byte[] bArrArray;
            int iArrayOffset;
            int iPosition = byteBuffer.position();
            try {
                if (byteBuffer.hasArray()) {
                    bArrArray = byteBuffer.array();
                    iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
                    iRemaining = byteBuffer.arrayOffset() + byteBuffer.limit();
                    byteBuffer.position(byteBuffer.limit());
                } else {
                    iRemaining = byteBuffer.remaining();
                    bArrArray = new byte[iRemaining];
                    byteBuffer.get(bArrArray);
                    iArrayOffset = 0;
                }
                byte[] bArr = new byte[a(bArrArray, iArrayOffset, iRemaining)];
                return ByteBuffer.wrap(bArr, 0, a(bArrArray, iArrayOffset, iRemaining, bArr));
            } catch (IllegalArgumentException e2) {
                byteBuffer.position(iPosition);
                throw e2;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
        
            if (r4 != 18) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0078, code lost:
        
            if (r4 != 6) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x007a, code lost:
        
            r15[r5] = (byte) (r3 >> 16);
            r5 = r5 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0082, code lost:
        
            if (r4 != 0) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0084, code lost:
        
            r15[r5] = (byte) (r3 >> 16);
            r15[r5 + 1] = (byte) (r3 >> 8);
            r5 = r5 + 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0096, code lost:
        
            if (r4 == 12) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0098, code lost:
        
            if (r13 >= r14) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x009c, code lost:
        
            if (r11.b == false) goto L57;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x009e, code lost:
        
            r15 = r13 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00a4, code lost:
        
            if (r0[r12[r13]] >= 0) goto L58;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00a6, code lost:
        
            r13 = r15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00a8, code lost:
        
            r13 = r15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00a9, code lost:
        
            r12 = new java.lang.StringBuilder("Input byte array has incorrect ending byte at ");
            r12.append(r13);
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00bc, code lost:
        
            throw new java.lang.IllegalArgumentException(r12.toString());
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00bd, code lost:
        
            return r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00c5, code lost:
        
            throw new java.lang.IllegalArgumentException("Last unit does not have enough valid bits");
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final int a(byte[] r12, int r13, int r14, byte[] r15) {
            /*
                r11 = this;
                boolean r0 = r11.a
                if (r0 == 0) goto L7
                int[] r0 = com.tencent.youtu.sdkkitframework.common.Base64.Decoder.d
                goto L9
            L7:
                int[] r0 = com.tencent.youtu.sdkkitframework.common.Base64.Decoder.c
            L9:
                r1 = 0
                r2 = 18
                r3 = r1
                r5 = r3
                r4 = r2
            Lf:
                r6 = 6
                r7 = 16
                if (r13 >= r14) goto L78
                int r8 = r13 + 1
                r9 = r12[r13]
                r9 = r9 & 255(0xff, float:3.57E-43)
                r9 = r0[r9]
                if (r9 >= 0) goto L59
                r10 = -2
                if (r9 != r10) goto L3a
                if (r4 != r6) goto L2e
                if (r8 == r14) goto L32
                int r13 = r13 + 2
                r1 = r12[r8]
                r8 = 61
                if (r1 != r8) goto L32
                goto L2f
            L2e:
                r13 = r8
            L2f:
                if (r4 == r2) goto L32
                goto L78
            L32:
                java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
                java.lang.String r13 = "Input byte array has wrong 4-byte ending unit"
                r12.<init>(r13)
                throw r12
            L3a:
                boolean r6 = r11.b
                if (r6 == 0) goto L3f
                goto L76
            L3f:
                java.lang.StringBuilder r14 = new java.lang.StringBuilder
                java.lang.String r15 = "Illegal base64 character "
                r14.<init>(r15)
                r12 = r12[r13]
                java.lang.String r12 = java.lang.Integer.toString(r12, r7)
                r14.append(r12)
                java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
                java.lang.String r13 = r14.toString()
                r12.<init>(r13)
                throw r12
            L59:
                int r13 = r9 << r4
                r3 = r3 | r13
                int r4 = r4 + (-6)
                if (r4 >= 0) goto L76
                int r13 = r3 >> 16
                byte r13 = (byte) r13
                r15[r5] = r13
                int r13 = r3 >> 8
                byte r13 = (byte) r13
                int r4 = r5 + 1
                r15[r4] = r13
                int r13 = r5 + 3
                byte r3 = (byte) r3
                int r5 = r5 + 2
                r15[r5] = r3
                r5 = r13
                r3 = r1
                r4 = r2
            L76:
                r13 = r8
                goto Lf
            L78:
                if (r4 != r6) goto L82
                int r1 = r3 >> 16
                byte r1 = (byte) r1
                r15[r5] = r1
                int r5 = r5 + 1
                goto L98
            L82:
                if (r4 != 0) goto L94
                int r1 = r3 >> 16
                byte r1 = (byte) r1
                r15[r5] = r1
                int r1 = r5 + 2
                int r2 = r3 >> 8
                byte r2 = (byte) r2
                int r5 = r5 + 1
                r15[r5] = r2
                r5 = r1
                goto L98
            L94:
                r15 = 12
                if (r4 == r15) goto Lbe
            L98:
                if (r13 >= r14) goto Lbd
                boolean r15 = r11.b
                if (r15 == 0) goto La9
                int r15 = r13 + 1
                r13 = r12[r13]
                r13 = r0[r13]
                if (r13 >= 0) goto La8
                r13 = r15
                goto L98
            La8:
                r13 = r15
            La9:
                java.lang.StringBuilder r12 = new java.lang.StringBuilder
                java.lang.String r14 = "Input byte array has incorrect ending byte at "
                r12.<init>(r14)
                r12.append(r13)
                java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
                java.lang.String r12 = r12.toString()
                r13.<init>(r12)
                throw r13
            Lbd:
                return r5
            Lbe:
                java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
                java.lang.String r13 = "Last unit does not have enough valid bits"
                r12.<init>(r13)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.youtu.sdkkitframework.common.Base64.Decoder.a(byte[], int, int, byte[]):int");
        }
    }

    public static Encoder getMimeEncoder(int i, byte[] bArr) {
        Objects.requireNonNull(bArr);
        int[] iArr = Decoder.c;
        for (byte b : bArr) {
            if (iArr[b & 255] != -1) {
                StringBuilder sb = new StringBuilder("Illegal base64 line separator character 0x");
                sb.append(Integer.toString(b, 16));
                throw new IllegalArgumentException(sb.toString());
            }
        }
        return i <= 0 ? Encoder.h : new Encoder(false, bArr, (i >> 2) << 2, true);
    }
}
