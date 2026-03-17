package androidx.content.preferences.protobuf;

import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.fasterxml.jackson.core.base.GeneratorBase;
import com.google.common.base.Ascii;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
final class Utf8 {
    private static final Processor IsEnabledMessageCompanion;

    static /* synthetic */ int ColorUtils(int i, int i2) {
        if (i > -12 || i2 > -65) {
            return -1;
        }
        return i ^ (i2 << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int FlutterError(int i, int i2, int i3) {
        if (i > -12 || i2 > -65 || i3 > -65) {
            return -1;
        }
        return (i ^ (i2 << 8)) ^ (i3 << 16);
    }

    static /* synthetic */ int IsEnabledMessage(int i) {
        if (i > -12) {
            return -1;
        }
        return i;
    }

    static {
        IsEnabledMessageCompanion = (!UnsafeProcessor.ColorUtilsCompanion() || Android.ColorUtilsCompanion()) ? new SafeProcessor() : new UnsafeProcessor();
    }

    public static boolean IsEnabledMessage(byte[] bArr) {
        return IsEnabledMessageCompanion.IsEnabledMessage(0, bArr, 0, bArr.length) == 0;
    }

    public static int IsEnabledMessageCompanion(int i, byte[] bArr, int i2, int i3) {
        return IsEnabledMessageCompanion.IsEnabledMessage(i, bArr, i2, i3);
    }

    static class UnpairedSurrogateException extends IllegalArgumentException {
        UnpairedSurrogateException(int i, int i2) {
            StringBuilder sb = new StringBuilder("Unpaired surrogate at index ");
            sb.append(i);
            sb.append(" of ");
            sb.append(i2);
            super(sb.toString());
        }
    }

    static int IsEnabledMessageCompanion(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && charSequence.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (true) {
            if (i2 >= length) {
                break;
            }
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt < 2048) {
                i3 += (127 - cCharAt) >>> 31;
                i2++;
            } else {
                int length2 = charSequence.length();
                while (i2 < length2) {
                    char cCharAt2 = charSequence.charAt(i2);
                    if (cCharAt2 < 2048) {
                        i += (127 - cCharAt2) >>> 31;
                    } else {
                        i += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i2) < 65536) {
                                throw new UnpairedSurrogateException(i2, length2);
                            }
                            i2++;
                        }
                    }
                    i2++;
                }
                i3 += i;
            }
        }
        if (i3 >= length) {
            return i3;
        }
        StringBuilder sb = new StringBuilder("UTF-8 length does not fit in int: ");
        sb.append(((long) i3) + 4294967296L);
        throw new IllegalArgumentException(sb.toString());
    }

    static int ColorUtilsCompanion(CharSequence charSequence, byte[] bArr, int i, int i2) {
        return IsEnabledMessageCompanion.FlutterError(charSequence, bArr, i, i2);
    }

    static boolean ColorUtilsCompanion(ByteBuffer byteBuffer) {
        return IsEnabledMessageCompanion.ColorUtils(0, byteBuffer, byteBuffer.position(), byteBuffer.remaining()) == 0;
    }

    static int IsEnabledMessageCompanion(int i, ByteBuffer byteBuffer, int i2, int i3) {
        return IsEnabledMessageCompanion.ColorUtils(i, byteBuffer, i2, i3);
    }

    static String FlutterError(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
        return IsEnabledMessageCompanion.ColorUtilsCompanion(bArr, i, i2);
    }

    static abstract class Processor {
        abstract String ColorUtilsCompanion(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException;

        abstract void ColorUtilsCompanion(CharSequence charSequence, ByteBuffer byteBuffer);

        abstract int FlutterError(CharSequence charSequence, byte[] bArr, int i, int i2);

        abstract int IsEnabledMessage(int i, byte[] bArr, int i2, int i3);

        abstract int IsEnabledMessageCompanion(int i, ByteBuffer byteBuffer, int i2, int i3);

        abstract String IsEnabledMessageCompanion(ByteBuffer byteBuffer, int i, int i2) throws InvalidProtocolBufferException;

        Processor() {
        }

        final int ColorUtils(int i, ByteBuffer byteBuffer, int i2, int i3) {
            if (byteBuffer.hasArray()) {
                int iArrayOffset = byteBuffer.arrayOffset();
                return IsEnabledMessage(i, byteBuffer.array(), i2 + iArrayOffset, iArrayOffset + i3);
            }
            if (byteBuffer.isDirect()) {
                return IsEnabledMessageCompanion(i, byteBuffer, i2, i3);
            }
            return FlutterError(i, byteBuffer, i2, i3);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        
            if (r7.get(r8) <= (-65)) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x004a, code lost:
        
            if (r7.get(r8) > (-65)) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x008d, code lost:
        
            if (r7.get(r8) > (-65)) goto L54;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        static int FlutterError(int r6, java.nio.ByteBuffer r7, int r8, int r9) {
            /*
                if (r6 == 0) goto L93
                if (r8 < r9) goto L5
                return r6
            L5:
                byte r0 = (byte) r6
                r1 = -32
                r2 = -1
                r3 = -65
                if (r0 >= r1) goto L1c
                r6 = -62
                if (r0 < r6) goto L1b
                int r6 = r8 + 1
                byte r8 = r7.get(r8)
                if (r8 > r3) goto L1b
                goto L90
            L1b:
                return r2
            L1c:
                r4 = -16
                if (r0 >= r4) goto L4d
                int r6 = r6 >> 8
                int r6 = ~r6
                byte r6 = (byte) r6
                if (r6 != 0) goto L36
                int r6 = r8 + 1
                byte r8 = r7.get(r8)
                if (r6 < r9) goto L33
                int r6 = androidx.content.preferences.protobuf.Utf8.ColorUtils(r0, r8)
                return r6
            L33:
                r5 = r8
                r8 = r6
                r6 = r5
            L36:
                if (r6 > r3) goto L4c
                r4 = -96
                if (r0 != r1) goto L3e
                if (r6 < r4) goto L4c
            L3e:
                r1 = -19
                if (r0 != r1) goto L44
                if (r6 >= r4) goto L4c
            L44:
                int r6 = r8 + 1
                byte r8 = r7.get(r8)
                if (r8 <= r3) goto L90
            L4c:
                return r2
            L4d:
                int r1 = r6 >> 8
                int r1 = ~r1
                byte r1 = (byte) r1
                if (r1 != 0) goto L65
                int r6 = r8 + 1
                byte r1 = r7.get(r8)
                if (r6 < r9) goto L60
                int r6 = androidx.content.preferences.protobuf.Utf8.ColorUtils(r0, r1)
                return r6
            L60:
                r8 = 0
                r5 = r8
                r8 = r6
                r6 = r5
                goto L68
            L65:
                int r6 = r6 >> 16
                byte r6 = (byte) r6
            L68:
                if (r6 != 0) goto L7a
                int r6 = r8 + 1
                byte r8 = r7.get(r8)
                if (r6 < r9) goto L77
                int r6 = androidx.content.preferences.protobuf.Utf8.IsEnabledMessage(r0, r1, r8)
                return r6
            L77:
                r5 = r8
                r8 = r6
                r6 = r5
            L7a:
                if (r1 > r3) goto L92
                int r0 = r0 << 28
                int r1 = r1 + 112
                int r0 = r0 + r1
                int r0 = r0 >> 30
                if (r0 != 0) goto L92
                if (r6 > r3) goto L92
                int r6 = r8 + 1
                byte r8 = r7.get(r8)
                if (r8 <= r3) goto L90
                goto L92
            L90:
                r8 = r6
                goto L93
            L92:
                return r2
            L93:
                int r6 = FlutterError(r7, r8, r9)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Utf8.Processor.FlutterError(int, java.nio.ByteBuffer, int, int):int");
        }

        private static int FlutterError(ByteBuffer byteBuffer, int i, int i2) {
            int iIsEnabledMessageCompanion = i + Utf8.IsEnabledMessageCompanion(byteBuffer, i, i2);
            while (iIsEnabledMessageCompanion < i2) {
                int i3 = iIsEnabledMessageCompanion + 1;
                byte b = byteBuffer.get(iIsEnabledMessageCompanion);
                if (b < 0) {
                    if (b < -32) {
                        if (i3 >= i2) {
                            return b;
                        }
                        if (b < -62 || byteBuffer.get(i3) > -65) {
                            return -1;
                        }
                        iIsEnabledMessageCompanion += 2;
                    } else {
                        if (b >= -16) {
                            if (i3 >= i2 - 2) {
                                return Utf8.FlutterError(byteBuffer, b, i3, i2 - i3);
                            }
                            byte b2 = byteBuffer.get(i3);
                            if (b2 <= -65 && (((b << Ascii.FS) + (b2 + 112)) >> 30) == 0 && byteBuffer.get(iIsEnabledMessageCompanion + 2) <= -65) {
                                i3 = iIsEnabledMessageCompanion + 4;
                                if (byteBuffer.get(iIsEnabledMessageCompanion + 3) > -65) {
                                }
                            }
                            return -1;
                        }
                        if (i3 >= i2 - 1) {
                            return Utf8.FlutterError(byteBuffer, b, i3, i2 - i3);
                        }
                        byte b3 = byteBuffer.get(i3);
                        if (b3 > -65 || ((b == -32 && b3 < -96) || ((b == -19 && b3 >= -96) || byteBuffer.get(iIsEnabledMessageCompanion + 2) > -65))) {
                            return -1;
                        }
                        iIsEnabledMessageCompanion += 3;
                    }
                }
                iIsEnabledMessageCompanion = i3;
            }
            return 0;
        }

        static String IsEnabledMessage(ByteBuffer byteBuffer, int i, int i2) throws InvalidProtocolBufferException {
            if ((i | i2 | ((byteBuffer.limit() - i) - i2)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (i < i3) {
                byte b = byteBuffer.get(i);
                if (!DecodeUtil.IsEnabledMessage(b)) {
                    break;
                }
                i++;
                DecodeUtil.ColorUtils(b, cArr, i4);
                i4++;
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte b2 = byteBuffer.get(i);
                if (DecodeUtil.IsEnabledMessage(b2)) {
                    DecodeUtil.ColorUtils(b2, cArr, i5);
                    i5++;
                    i = i6;
                    while (i < i3) {
                        byte b3 = byteBuffer.get(i);
                        if (DecodeUtil.IsEnabledMessage(b3)) {
                            i++;
                            DecodeUtil.ColorUtils(b3, cArr, i5);
                            i5++;
                        }
                    }
                } else if (DecodeUtil.ColorUtils(b2)) {
                    if (i6 >= i3) {
                        throw InvalidProtocolBufferException.IsEnabledMessageCompanion();
                    }
                    i += 2;
                    DecodeUtil.ColorUtils(b2, byteBuffer.get(i6), cArr, i5);
                    i5++;
                } else if (DecodeUtil.IsEnabledMessageCompanion(b2)) {
                    if (i6 >= i3 - 1) {
                        throw InvalidProtocolBufferException.IsEnabledMessageCompanion();
                    }
                    DecodeUtil.ColorUtils(b2, byteBuffer.get(i6), byteBuffer.get(i + 2), cArr, i5);
                    i5++;
                    i += 3;
                } else {
                    if (i6 >= i3 - 2) {
                        throw InvalidProtocolBufferException.IsEnabledMessageCompanion();
                    }
                    DecodeUtil.IsEnabledMessageCompanion(b2, byteBuffer.get(i6), byteBuffer.get(i + 2), byteBuffer.get(i + 3), cArr, i5);
                    i5 += 2;
                    i += 4;
                }
            }
            return new String(cArr, 0, i5);
        }

        static void IsEnabledMessageCompanion(CharSequence charSequence, ByteBuffer byteBuffer) {
            int i;
            int i2;
            int length = charSequence.length();
            int iPosition = byteBuffer.position();
            int i3 = 0;
            while (i3 < length) {
                try {
                    char cCharAt = charSequence.charAt(i3);
                    if (cCharAt >= 128) {
                        break;
                    }
                    byteBuffer.put(iPosition + i3, (byte) cCharAt);
                    i3++;
                } catch (IndexOutOfBoundsException unused) {
                    i = iPosition;
                    int iPosition2 = byteBuffer.position();
                    int iMax = Math.max(i3, (i - byteBuffer.position()) + 1);
                    StringBuilder sb = new StringBuilder("Failed writing ");
                    sb.append(charSequence.charAt(i3));
                    sb.append(" at index ");
                    sb.append(iPosition2 + iMax);
                    throw new ArrayIndexOutOfBoundsException(sb.toString());
                }
            }
            if (i3 == length) {
                byteBuffer.position(iPosition + i3);
                return;
            }
            int i4 = iPosition + i3;
            while (i3 < length) {
                char cCharAt2 = charSequence.charAt(i3);
                if (cCharAt2 < 128) {
                    byteBuffer.put(i4, (byte) cCharAt2);
                } else if (cCharAt2 < 2048) {
                    int i5 = i4 + 1;
                    try {
                        byteBuffer.put(i4, (byte) ((cCharAt2 >>> 6) | 192));
                        byteBuffer.put(i5, (byte) ((cCharAt2 & '?') | 128));
                        i4 = i5;
                    } catch (IndexOutOfBoundsException unused2) {
                        i = i5;
                        int iPosition22 = byteBuffer.position();
                        int iMax2 = Math.max(i3, (i - byteBuffer.position()) + 1);
                        StringBuilder sb2 = new StringBuilder("Failed writing ");
                        sb2.append(charSequence.charAt(i3));
                        sb2.append(" at index ");
                        sb2.append(iPosition22 + iMax2);
                        throw new ArrayIndexOutOfBoundsException(sb2.toString());
                    }
                } else if (cCharAt2 < 55296 || 57343 < cCharAt2) {
                    int i6 = i4 + 1;
                    byteBuffer.put(i4, (byte) ((cCharAt2 >>> '\f') | 224));
                    i4 += 2;
                    byteBuffer.put(i6, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    byteBuffer.put(i4, (byte) ((cCharAt2 & '?') | 128));
                } else {
                    int i7 = i3 + 1;
                    if (i7 != length) {
                        try {
                            char cCharAt3 = charSequence.charAt(i7);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                i2 = i4 + 1;
                                try {
                                    byteBuffer.put(i4, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    i = i4 + 2;
                                    try {
                                        byteBuffer.put(i2, (byte) (((codePoint >>> 12) & 63) | 128));
                                        i4 += 3;
                                        byteBuffer.put(i, (byte) (((codePoint >>> 6) & 63) | 128));
                                        byteBuffer.put(i4, (byte) ((codePoint & 63) | 128));
                                        i3 = i7;
                                    } catch (IndexOutOfBoundsException unused3) {
                                        i3 = i7;
                                        int iPosition222 = byteBuffer.position();
                                        int iMax22 = Math.max(i3, (i - byteBuffer.position()) + 1);
                                        StringBuilder sb22 = new StringBuilder("Failed writing ");
                                        sb22.append(charSequence.charAt(i3));
                                        sb22.append(" at index ");
                                        sb22.append(iPosition222 + iMax22);
                                        throw new ArrayIndexOutOfBoundsException(sb22.toString());
                                    }
                                } catch (IndexOutOfBoundsException unused4) {
                                    i = i2;
                                    i3 = i7;
                                    int iPosition2222 = byteBuffer.position();
                                    int iMax222 = Math.max(i3, (i - byteBuffer.position()) + 1);
                                    StringBuilder sb222 = new StringBuilder("Failed writing ");
                                    sb222.append(charSequence.charAt(i3));
                                    sb222.append(" at index ");
                                    sb222.append(iPosition2222 + iMax222);
                                    throw new ArrayIndexOutOfBoundsException(sb222.toString());
                                }
                            } else {
                                i3 = i7;
                            }
                        } catch (IndexOutOfBoundsException unused5) {
                            i2 = i4;
                        }
                    }
                    throw new UnpairedSurrogateException(i3, length);
                }
                i3++;
                i4++;
            }
            byteBuffer.position(i4);
        }
    }

    static final class SafeProcessor extends Processor {
        SafeProcessor() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
        
            if (r13[r14] <= (-65)) goto L11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0046, code lost:
        
            if (r13[r14] > (-65)) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x0081, code lost:
        
            if (r13[r14] > (-65)) goto L49;
         */
        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final int IsEnabledMessage(int r12, byte[] r13, int r14, int r15) {
            /*
                Method dump skipped, instruction units count: 238
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Utf8.SafeProcessor.IsEnabledMessage(int, byte[], int, int):int");
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        final int IsEnabledMessageCompanion(int i, ByteBuffer byteBuffer, int i2, int i3) {
            return FlutterError(i, byteBuffer, i2, i3);
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        final String ColorUtilsCompanion(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
            if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (i < i3) {
                byte b = bArr[i];
                if (!DecodeUtil.IsEnabledMessage(b)) {
                    break;
                }
                i++;
                DecodeUtil.ColorUtils(b, cArr, i4);
                i4++;
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte b2 = bArr[i];
                if (DecodeUtil.IsEnabledMessage(b2)) {
                    DecodeUtil.ColorUtils(b2, cArr, i5);
                    i5++;
                    i = i6;
                    while (i < i3) {
                        byte b3 = bArr[i];
                        if (DecodeUtil.IsEnabledMessage(b3)) {
                            i++;
                            DecodeUtil.ColorUtils(b3, cArr, i5);
                            i5++;
                        }
                    }
                } else if (DecodeUtil.ColorUtils(b2)) {
                    if (i6 >= i3) {
                        throw InvalidProtocolBufferException.IsEnabledMessageCompanion();
                    }
                    i += 2;
                    DecodeUtil.ColorUtils(b2, bArr[i6], cArr, i5);
                    i5++;
                } else if (DecodeUtil.IsEnabledMessageCompanion(b2)) {
                    if (i6 >= i3 - 1) {
                        throw InvalidProtocolBufferException.IsEnabledMessageCompanion();
                    }
                    DecodeUtil.ColorUtils(b2, bArr[i6], bArr[i + 2], cArr, i5);
                    i5++;
                    i += 3;
                } else {
                    if (i6 >= i3 - 2) {
                        throw InvalidProtocolBufferException.IsEnabledMessageCompanion();
                    }
                    DecodeUtil.IsEnabledMessageCompanion(b2, bArr[i6], bArr[i + 2], bArr[i + 3], cArr, i5);
                    i5 += 2;
                    i += 4;
                }
            }
            return new String(cArr, 0, i5);
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        final String IsEnabledMessageCompanion(ByteBuffer byteBuffer, int i, int i2) throws InvalidProtocolBufferException {
            return IsEnabledMessage(byteBuffer, i, i2);
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        final int FlutterError(CharSequence charSequence, byte[] bArr, int i, int i2) {
            int i3;
            int i4;
            int i5;
            char cCharAt;
            int length = charSequence.length();
            int i6 = i2 + i;
            int i7 = 0;
            while (i7 < length && (i5 = i7 + i) < i6 && (cCharAt = charSequence.charAt(i7)) < 128) {
                bArr[i5] = (byte) cCharAt;
                i7++;
            }
            if (i7 == length) {
                return i + length;
            }
            int i8 = i + i7;
            while (i7 < length) {
                char cCharAt2 = charSequence.charAt(i7);
                if (cCharAt2 >= 128 || i8 >= i6) {
                    if (cCharAt2 < 2048 && i8 <= i6 - 2) {
                        bArr[i8] = (byte) ((cCharAt2 >>> 6) | 960);
                        i3 = i8 + 2;
                        bArr[i8 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    } else {
                        if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i8 > i6 - 3) {
                            if (i8 <= i6 - 4) {
                                int i9 = i7 + 1;
                                if (i9 != charSequence.length()) {
                                    char cCharAt3 = charSequence.charAt(i9);
                                    if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                        int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                        bArr[i8] = (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                                        bArr[i8 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                        bArr[i8 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                        bArr[i8 + 3] = (byte) ((codePoint & 63) | 128);
                                        i8 += 4;
                                        i7 = i9;
                                    } else {
                                        i7 = i9;
                                    }
                                }
                                throw new UnpairedSurrogateException(i7 - 1, length);
                            }
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i4 = i7 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i4)))) {
                                throw new UnpairedSurrogateException(i7, length);
                            }
                            StringBuilder sb = new StringBuilder("Failed writing ");
                            sb.append(cCharAt2);
                            sb.append(" at index ");
                            sb.append(i8);
                            throw new ArrayIndexOutOfBoundsException(sb.toString());
                        }
                        bArr[i8] = (byte) ((cCharAt2 >>> '\f') | 480);
                        bArr[i8 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                        i3 = i8 + 3;
                        bArr[i8 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    }
                    i8 = i3;
                } else {
                    bArr[i8] = (byte) cCharAt2;
                    i8++;
                }
                i7++;
            }
            return i8;
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        final void ColorUtilsCompanion(CharSequence charSequence, ByteBuffer byteBuffer) {
            IsEnabledMessageCompanion(charSequence, byteBuffer);
        }
    }

    static final class UnsafeProcessor extends Processor {
        UnsafeProcessor() {
        }

        static boolean ColorUtilsCompanion() {
            return UnsafeUtil.ColorUtilsCompanion() && UnsafeUtil.FlutterError();
        }

        /* JADX WARN: Code restructure failed: missing block: B:102:0x011e, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x00f2, code lost:
        
            return -1;
         */
        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final int IsEnabledMessage(int r22, byte[] r23, int r24, int r25) {
            /*
                Method dump skipped, instruction units count: 375
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Utf8.UnsafeProcessor.IsEnabledMessage(int, byte[], int, int):int");
        }

        /* JADX WARN: Code restructure failed: missing block: B:103:0x0146, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
        
            if (androidx.content.preferences.protobuf.UnsafeUtil.ColorUtils(r6) <= (-65)) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00b3, code lost:
        
            if (androidx.content.preferences.protobuf.UnsafeUtil.ColorUtils(r6) > (-65)) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:87:0x011d, code lost:
        
            return -1;
         */
        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final int IsEnabledMessageCompanion(int r24, java.nio.ByteBuffer r25, int r26, int r27) {
            /*
                Method dump skipped, instruction units count: 417
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Utf8.UnsafeProcessor.IsEnabledMessageCompanion(int, java.nio.ByteBuffer, int, int):int");
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        final String ColorUtilsCompanion(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
            if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (i < i3) {
                byte bFlutterError = UnsafeUtil.FlutterError(bArr, i);
                if (!DecodeUtil.IsEnabledMessage(bFlutterError)) {
                    break;
                }
                i++;
                DecodeUtil.ColorUtils(bFlutterError, cArr, i4);
                i4++;
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte bFlutterError2 = UnsafeUtil.FlutterError(bArr, i);
                if (DecodeUtil.IsEnabledMessage(bFlutterError2)) {
                    DecodeUtil.ColorUtils(bFlutterError2, cArr, i5);
                    i5++;
                    i = i6;
                    while (i < i3) {
                        byte bFlutterError3 = UnsafeUtil.FlutterError(bArr, i);
                        if (DecodeUtil.IsEnabledMessage(bFlutterError3)) {
                            i++;
                            DecodeUtil.ColorUtils(bFlutterError3, cArr, i5);
                            i5++;
                        }
                    }
                } else if (DecodeUtil.ColorUtils(bFlutterError2)) {
                    if (i6 >= i3) {
                        throw InvalidProtocolBufferException.IsEnabledMessageCompanion();
                    }
                    i += 2;
                    DecodeUtil.ColorUtils(bFlutterError2, UnsafeUtil.FlutterError(bArr, i6), cArr, i5);
                    i5++;
                } else if (DecodeUtil.IsEnabledMessageCompanion(bFlutterError2)) {
                    if (i6 >= i3 - 1) {
                        throw InvalidProtocolBufferException.IsEnabledMessageCompanion();
                    }
                    DecodeUtil.ColorUtils(bFlutterError2, UnsafeUtil.FlutterError(bArr, i6), UnsafeUtil.FlutterError(bArr, i + 2), cArr, i5);
                    i5++;
                    i += 3;
                } else {
                    if (i6 >= i3 - 2) {
                        throw InvalidProtocolBufferException.IsEnabledMessageCompanion();
                    }
                    DecodeUtil.IsEnabledMessageCompanion(bFlutterError2, UnsafeUtil.FlutterError(bArr, i6), UnsafeUtil.FlutterError(bArr, i + 2), UnsafeUtil.FlutterError(bArr, i + 3), cArr, i5);
                    i5 += 2;
                    i += 4;
                }
            }
            return new String(cArr, 0, i5);
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        final String IsEnabledMessageCompanion(ByteBuffer byteBuffer, int i, int i2) throws InvalidProtocolBufferException {
            if ((i | i2 | ((byteBuffer.limit() - i) - i2)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            long jFlutterError = UnsafeUtil.FlutterError(byteBuffer) + ((long) i);
            long j = ((long) i2) + jFlutterError;
            char[] cArr = new char[i2];
            int i3 = 0;
            while (jFlutterError < j) {
                byte bColorUtils = UnsafeUtil.ColorUtils(jFlutterError);
                if (!DecodeUtil.IsEnabledMessage(bColorUtils)) {
                    break;
                }
                jFlutterError++;
                DecodeUtil.ColorUtils(bColorUtils, cArr, i3);
                i3++;
            }
            while (jFlutterError < j) {
                long j2 = jFlutterError + 1;
                byte bColorUtils2 = UnsafeUtil.ColorUtils(jFlutterError);
                if (DecodeUtil.IsEnabledMessage(bColorUtils2)) {
                    DecodeUtil.ColorUtils(bColorUtils2, cArr, i3);
                    i3++;
                    jFlutterError = j2;
                    while (jFlutterError < j) {
                        byte bColorUtils3 = UnsafeUtil.ColorUtils(jFlutterError);
                        if (DecodeUtil.IsEnabledMessage(bColorUtils3)) {
                            jFlutterError++;
                            DecodeUtil.ColorUtils(bColorUtils3, cArr, i3);
                            i3++;
                        }
                    }
                } else if (DecodeUtil.ColorUtils(bColorUtils2)) {
                    if (j2 >= j) {
                        throw InvalidProtocolBufferException.IsEnabledMessageCompanion();
                    }
                    jFlutterError += 2;
                    DecodeUtil.ColorUtils(bColorUtils2, UnsafeUtil.ColorUtils(j2), cArr, i3);
                    i3++;
                } else if (DecodeUtil.IsEnabledMessageCompanion(bColorUtils2)) {
                    if (j2 >= j - 1) {
                        throw InvalidProtocolBufferException.IsEnabledMessageCompanion();
                    }
                    DecodeUtil.ColorUtils(bColorUtils2, UnsafeUtil.ColorUtils(j2), UnsafeUtil.ColorUtils(jFlutterError + 2), cArr, i3);
                    i3++;
                    jFlutterError += 3;
                } else {
                    if (j2 >= j - 2) {
                        throw InvalidProtocolBufferException.IsEnabledMessageCompanion();
                    }
                    DecodeUtil.IsEnabledMessageCompanion(bColorUtils2, UnsafeUtil.ColorUtils(j2), UnsafeUtil.ColorUtils(2 + jFlutterError), UnsafeUtil.ColorUtils(jFlutterError + 3), cArr, i3);
                    i3 += 2;
                    jFlutterError += 4;
                }
            }
            return new String(cArr, 0, i3);
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        final int FlutterError(CharSequence charSequence, byte[] bArr, int i, int i2) {
            long j;
            String str;
            String str2;
            int i3;
            char cCharAt;
            long j2 = i;
            long j3 = ((long) i2) + j2;
            int length = charSequence.length();
            String str3 = " at index ";
            String str4 = "Failed writing ";
            if (length > i2 || bArr.length - i2 < i) {
                StringBuilder sb = new StringBuilder("Failed writing ");
                sb.append(charSequence.charAt(length - 1));
                sb.append(" at index ");
                sb.append(i + i2);
                throw new ArrayIndexOutOfBoundsException(sb.toString());
            }
            int i4 = 0;
            while (true) {
                j = 1;
                if (i4 >= length || (cCharAt = charSequence.charAt(i4)) >= 128) {
                    break;
                }
                UnsafeUtil.IsEnabledMessageCompanion(bArr, j2, (byte) cCharAt);
                i4++;
                j2++;
            }
            if (i4 == length) {
                return (int) j2;
            }
            while (i4 < length) {
                char cCharAt2 = charSequence.charAt(i4);
                if (cCharAt2 < 128 && j2 < j3) {
                    UnsafeUtil.IsEnabledMessageCompanion(bArr, j2, (byte) cCharAt2);
                    j2 += j;
                    str = str3;
                    str2 = str4;
                } else if (cCharAt2 < 2048 && j2 <= j3 - 2) {
                    UnsafeUtil.IsEnabledMessageCompanion(bArr, j2, (byte) ((cCharAt2 >>> 6) | 960));
                    UnsafeUtil.IsEnabledMessageCompanion(bArr, j2 + j, (byte) ((cCharAt2 & '?') | 128));
                    str = str3;
                    str2 = str4;
                    j2 = 2 + j2;
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j2 > j3 - 3) {
                        str = str3;
                        str2 = str4;
                        if (j2 <= j3 - 4) {
                            int i5 = i4 + 1;
                            if (i5 != length) {
                                char cCharAt3 = charSequence.charAt(i5);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    UnsafeUtil.IsEnabledMessageCompanion(bArr, j2, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    UnsafeUtil.IsEnabledMessageCompanion(bArr, j2 + j, (byte) (((codePoint >>> 12) & 63) | 128));
                                    UnsafeUtil.IsEnabledMessageCompanion(bArr, j2 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                    UnsafeUtil.IsEnabledMessageCompanion(bArr, j2 + 3, (byte) ((codePoint & 63) | 128));
                                    j2 = 4 + j2;
                                    i4 = i5;
                                } else {
                                    i4 = i5;
                                }
                            }
                            throw new UnpairedSurrogateException(i4 - 1, length);
                        }
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i3 = i4 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i3)))) {
                            throw new UnpairedSurrogateException(i4, length);
                        }
                        StringBuilder sb2 = new StringBuilder(str2);
                        sb2.append(cCharAt2);
                        sb2.append(str);
                        sb2.append(j2);
                        throw new ArrayIndexOutOfBoundsException(sb2.toString());
                    }
                    UnsafeUtil.IsEnabledMessageCompanion(bArr, j2, (byte) ((cCharAt2 >>> '\f') | 480));
                    str = str3;
                    str2 = str4;
                    UnsafeUtil.IsEnabledMessageCompanion(bArr, j2 + j, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    UnsafeUtil.IsEnabledMessageCompanion(bArr, j2 + 2, (byte) ((cCharAt2 & '?') | 128));
                    j2 += 3;
                }
                i4++;
                str3 = str;
                str4 = str2;
                j = 1;
            }
            return (int) j2;
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        final void ColorUtilsCompanion(CharSequence charSequence, ByteBuffer byteBuffer) {
            long j;
            char c;
            long j2;
            int i;
            long j3;
            char c2;
            char cCharAt;
            long jFlutterError = UnsafeUtil.FlutterError(byteBuffer);
            long jPosition = ((long) byteBuffer.position()) + jFlutterError;
            long jLimit = ((long) byteBuffer.limit()) + jFlutterError;
            int length = charSequence.length();
            if (length > jLimit - jPosition) {
                StringBuilder sb = new StringBuilder("Failed writing ");
                sb.append(charSequence.charAt(length - 1));
                sb.append(" at index ");
                sb.append(byteBuffer.limit());
                throw new ArrayIndexOutOfBoundsException(sb.toString());
            }
            int i2 = 0;
            while (true) {
                j = 1;
                c = 128;
                if (i2 >= length || (cCharAt = charSequence.charAt(i2)) >= 128) {
                    break;
                }
                UnsafeUtil.ColorUtilsCompanion(jPosition, (byte) cCharAt);
                i2++;
                jPosition++;
            }
            if (i2 == length) {
                byteBuffer.position((int) (jPosition - jFlutterError));
                return;
            }
            while (i2 < length) {
                char cCharAt2 = charSequence.charAt(i2);
                if (cCharAt2 >= c || jPosition >= jLimit) {
                    if (cCharAt2 < 2048 && jPosition <= jLimit - 2) {
                        UnsafeUtil.ColorUtilsCompanion(jPosition, (byte) ((cCharAt2 >>> 6) | 960));
                        j2 = jPosition + 2;
                        UnsafeUtil.ColorUtilsCompanion(jPosition + 1, (byte) ((cCharAt2 & '?') | c));
                    } else {
                        if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || jPosition > jLimit - 3) {
                            if (jPosition <= jLimit - 4) {
                                int i3 = i2 + 1;
                                if (i3 != length) {
                                    char cCharAt3 = charSequence.charAt(i3);
                                    if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                        int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                        UnsafeUtil.ColorUtilsCompanion(jPosition, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                        j3 = jLimit;
                                        UnsafeUtil.ColorUtilsCompanion(jPosition + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                        UnsafeUtil.ColorUtilsCompanion(jPosition + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                        c2 = 128;
                                        UnsafeUtil.ColorUtilsCompanion(jPosition + 3, (byte) ((codePoint & 63) | 128));
                                        i2 = i3;
                                        jPosition += 4;
                                    } else {
                                        i2 = i3;
                                    }
                                }
                                throw new UnpairedSurrogateException(i2 - 1, length);
                            }
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i = i2 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i)))) {
                                throw new UnpairedSurrogateException(i2, length);
                            }
                            StringBuilder sb2 = new StringBuilder("Failed writing ");
                            sb2.append(cCharAt2);
                            sb2.append(" at index ");
                            sb2.append(jPosition);
                            throw new ArrayIndexOutOfBoundsException(sb2.toString());
                        }
                        UnsafeUtil.ColorUtilsCompanion(jPosition, (byte) ((cCharAt2 >>> '\f') | 480));
                        UnsafeUtil.ColorUtilsCompanion(jPosition + 1, (byte) (((cCharAt2 >>> 6) & 63) | c));
                        UnsafeUtil.ColorUtilsCompanion(jPosition + 2, (byte) ((cCharAt2 & '?') | 128));
                        j2 = jPosition + 3;
                    }
                    j3 = jLimit;
                    jPosition = j2;
                    c2 = 128;
                } else {
                    UnsafeUtil.ColorUtilsCompanion(jPosition, (byte) cCharAt2);
                    jPosition += j;
                    j3 = jLimit;
                    c2 = c;
                }
                i2++;
                c = c2;
                jLimit = j3;
                j = 1;
            }
            byteBuffer.position((int) (jPosition - jFlutterError));
        }

        private static int IsEnabledMessage(byte[] bArr, int i, long j, int i2) {
            if (i2 == 0) {
                return Utf8.IsEnabledMessage(i);
            }
            if (i2 == 1) {
                return Utf8.ColorUtils(i, UnsafeUtil.FlutterError(bArr, j));
            }
            if (i2 == 2) {
                return Utf8.FlutterError(i, UnsafeUtil.FlutterError(bArr, j), UnsafeUtil.FlutterError(bArr, j + 1));
            }
            throw new AssertionError();
        }

        private static int IsEnabledMessageCompanion(long j, int i, int i2) {
            if (i2 == 0) {
                return Utf8.IsEnabledMessage(i);
            }
            if (i2 == 1) {
                return Utf8.ColorUtils(i, UnsafeUtil.ColorUtils(j));
            }
            if (i2 == 2) {
                return Utf8.FlutterError(i, UnsafeUtil.ColorUtils(j), UnsafeUtil.ColorUtils(j + 1));
            }
            throw new AssertionError();
        }
    }

    static class DecodeUtil {
        static /* synthetic */ boolean ColorUtils(byte b) {
            return b < -32;
        }

        static /* synthetic */ boolean IsEnabledMessage(byte b) {
            return b >= 0;
        }

        static /* synthetic */ boolean IsEnabledMessageCompanion(byte b) {
            return b < -16;
        }

        private DecodeUtil() {
        }

        static /* synthetic */ void IsEnabledMessageCompanion(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) throws InvalidProtocolBufferException {
            if (b2 > -65 || (((b << Ascii.FS) + (b2 + 112)) >> 30) != 0 || b3 > -65 || b4 > -65) {
                throw InvalidProtocolBufferException.IsEnabledMessageCompanion();
            }
            int i2 = ((b & 7) << 18) | ((b2 & 63) << 12) | ((b3 & 63) << 6) | (b4 & 63);
            cArr[i] = (char) ((i2 >>> 10) + 55232);
            cArr[i + 1] = (char) ((i2 & AnalyticsListener.EVENT_DRM_KEYS_LOADED) + GeneratorBase.SURR2_FIRST);
        }

        static /* synthetic */ void ColorUtils(byte b, char[] cArr, int i) {
            cArr[i] = (char) b;
        }

        static /* synthetic */ void ColorUtils(byte b, byte b2, char[] cArr, int i) throws InvalidProtocolBufferException {
            if (b < -62 || b2 > -65) {
                throw InvalidProtocolBufferException.IsEnabledMessageCompanion();
            }
            cArr[i] = (char) (((b & Ascii.US) << 6) | (b2 & 63));
        }

        static /* synthetic */ void ColorUtils(byte b, byte b2, byte b3, char[] cArr, int i) throws InvalidProtocolBufferException {
            if (b2 > -65 || ((b == -32 && b2 < -96) || ((b == -19 && b2 >= -96) || b3 > -65))) {
                throw InvalidProtocolBufferException.IsEnabledMessageCompanion();
            }
            cArr[i] = (char) (((b & Ascii.SI) << 12) | ((b2 & 63) << 6) | (b3 & 63));
        }
    }

    private Utf8() {
    }

    static /* synthetic */ int ColorUtilsCompanion(byte[] bArr, int i, int i2) {
        byte b = bArr[i - 1];
        int i3 = i2 - i;
        if (i3 == 0) {
            if (b > -12) {
                return -1;
            }
            return b;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                return FlutterError(b, bArr[i], bArr[i + 1]);
            }
            throw new AssertionError();
        }
        byte b2 = bArr[i];
        if (b > -12 || b2 > -65) {
            return -1;
        }
        return b ^ (b2 << 8);
    }

    static /* synthetic */ int IsEnabledMessageCompanion(ByteBuffer byteBuffer, int i, int i2) {
        int i3 = i;
        while (i3 < i2 - 7 && (byteBuffer.getLong(i3) & (-9187201950435737472L)) == 0) {
            i3 += 8;
        }
        return i3 - i;
    }

    static /* synthetic */ int FlutterError(ByteBuffer byteBuffer, int i, int i2, int i3) {
        if (i3 == 0) {
            if (i > -12) {
                return -1;
            }
            return i;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                return FlutterError(i, byteBuffer.get(i2), byteBuffer.get(i2 + 1));
            }
            throw new AssertionError();
        }
        byte b = byteBuffer.get(i2);
        if (i > -12 || b > -65) {
            return -1;
        }
        return i ^ (b << 8);
    }

    static String ColorUtils(ByteBuffer byteBuffer, int i, int i2) throws InvalidProtocolBufferException {
        Processor processor = IsEnabledMessageCompanion;
        if (byteBuffer.hasArray()) {
            return processor.ColorUtilsCompanion(byteBuffer.array(), byteBuffer.arrayOffset() + i, i2);
        }
        if (byteBuffer.isDirect()) {
            return processor.IsEnabledMessageCompanion(byteBuffer, i, i2);
        }
        return Processor.IsEnabledMessage(byteBuffer, i, i2);
    }

    static void ColorUtils(CharSequence charSequence, ByteBuffer byteBuffer) {
        Processor processor = IsEnabledMessageCompanion;
        if (byteBuffer.hasArray()) {
            int iArrayOffset = byteBuffer.arrayOffset();
            byteBuffer.position(processor.FlutterError(charSequence, byteBuffer.array(), byteBuffer.position() + iArrayOffset, byteBuffer.remaining()) - iArrayOffset);
        } else if (byteBuffer.isDirect()) {
            processor.ColorUtilsCompanion(charSequence, byteBuffer);
        } else {
            Processor.IsEnabledMessageCompanion(charSequence, byteBuffer);
        }
    }

    public static boolean IsEnabledMessageCompanion(byte[] bArr, int i, int i2) {
        return IsEnabledMessageCompanion.IsEnabledMessage(0, bArr, i, i2) == 0;
    }
}
