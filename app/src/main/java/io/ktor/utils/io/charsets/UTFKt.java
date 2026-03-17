package io.ktor.utils.io.charsets;

import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
import com.google.common.base.Ascii;
import io.flutter.embedding.android.KeyboardMap;
import io.ktor.http.LinkHeader;
import io.ktor.utils.io.core.ExperimentalIoApi;
import io.ktor.utils.io.core.internal.DangerousInternalIoApi;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\t\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u0019\u001a\u0017\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001c\u0010\u0010\u001a\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010#\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$\u001a+\u0010(\u001a\u00020\u0003*\u00020%2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000H\u0007¢\u0006\u0004\b(\u0010)\u001a/\u0010*\u001a\u00020\u0003*\u00020%2\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u0000H\u0007¢\u0006\u0004\b*\u0010)\u001a+\u0010+\u001a\u00020\u0003*\u00020%2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000H\u0002¢\u0006\u0004\b+\u0010)\u001a+\u0010,\u001a\u00020\u0003*\u00020%2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000H\u0002¢\u0006\u0004\b,\u0010)\u001a+\u0010-\u001a\u00020\u0003*\u00020%2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000H\u0002¢\u0006\u0004\b-\u0010)\u001a@\u0010-\u001a\u00020\u0003*\u00020%2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00002\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00170.H\u0082\b¢\u0006\u0004\b-\u00101\u001a+\u00102\u001a\u00020\u0003*\u00020%2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000H\u0002¢\u0006\u0004\b2\u0010)\u001a@\u00102\u001a\u00020\u0003*\u00020%2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00002\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00170.H\u0082\b¢\u0006\u0004\b2\u00101\"\u0014\u00103\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u00104\"\u0014\u00105\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u00104\"\u0014\u00106\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u00104\"\u0014\u00107\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u00104\"\u0014\u00108\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u00104"}, d2 = {"", "numberOfChars", "requireBytes", "", "decodeUtf8Result", "(II)J", "predecoded", "result", "decodeUtf8ResultAcc", "(IJ)J", "prev", LinkHeader.Rel.Next, "decodeUtf8ResultCombine", "(JJ)J", "cp", "highSurrogate", "(I)I", "offset", "length", "arrayLength", "", "indexOutOfBounds", "(III)Ljava/lang/Throwable;", "", "isBmpCodePoint", "(I)Z", "codePoint", "isValidCodePoint", "lowSurrogate", "value", "", "malformedCodePoint", "(I)Ljava/lang/Void;", "", "b", "unsupportedByteCount", "(B)Ljava/lang/Void;", "Ljava/nio/ByteBuffer;", "", "out", "decodeUTF", "(Ljava/nio/ByteBuffer;[CII)J", "decodeUTF8Line", "decodeUTF8Line_array", "decodeUTF8Line_buffer", "decodeUTF8_array", "Lkotlin/Function1;", "", "predicate", "(Ljava/nio/ByteBuffer;[CIILkotlin/jvm/functions/Function1;)J", "decodeUTF8_buffer", "HighSurrogateMagic", "I", "MaxCodePoint", "MinHighSurrogate", "MinLowSurrogate", "MinSupplementary"}, k = 2, mv = {1, 4, 1})
public final class UTFKt {
    private static final int HighSurrogateMagic = 55232;
    private static final int MaxCodePoint = 1114111;
    private static final int MinHighSurrogate = 55296;
    private static final int MinLowSurrogate = 56320;
    private static final int MinSupplementary = 65536;

    @DangerousInternalIoApi
    public static final long decodeUtf8Result(int i, int i2) {
        return (((long) i2) & KeyboardMap.kValueMask) | (((long) i) << 32);
    }

    @DangerousInternalIoApi
    public static final long decodeUtf8ResultCombine(long j, long j2) {
        return ((j & (-4294967296L)) + ((-4294967296L) & j2)) | (j2 & KeyboardMap.kValueMask);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int highSurrogate(int i) {
        return (i >>> 10) + HighSurrogateMagic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isBmpCodePoint(int i) {
        return (i >>> 16) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isValidCodePoint(int i) {
        return i <= MaxCodePoint;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int lowSurrogate(int i) {
        return (i & AnalyticsListener.EVENT_DRM_KEYS_LOADED) + 56320;
    }

    public static final long decodeUtf8ResultAcc(int i, long j) {
        return decodeUtf8Result(i + ((int) (j >> 32)), (int) (j & KeyboardMap.kValueMask));
    }

    @ExperimentalIoApi
    public static final long decodeUTF(ByteBuffer byteBuffer, char[] cArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(cArr, "");
        int iDecodeASCII = StringsKt.decodeASCII(byteBuffer, cArr, i, i2);
        if (!byteBuffer.hasRemaining() || iDecodeASCII == i2) {
            return decodeUtf8Result(iDecodeASCII, 0);
        }
        return byteBuffer.hasArray() ? decodeUtf8ResultAcc(iDecodeASCII, decodeUTF8_array(byteBuffer, cArr, i + iDecodeASCII, i2 - iDecodeASCII)) : decodeUtf8ResultAcc(iDecodeASCII, decodeUTF8_buffer(byteBuffer, cArr, i + iDecodeASCII, i2 - iDecodeASCII));
    }

    public static /* synthetic */ long decodeUTF8Line$default(ByteBuffer byteBuffer, char[] cArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = cArr.length;
        }
        return decodeUTF8Line(byteBuffer, cArr, i, i2);
    }

    @ExperimentalIoApi
    public static final long decodeUTF8Line(ByteBuffer byteBuffer, char[] cArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(cArr, "");
        return byteBuffer.hasArray() ? decodeUTF8Line_array(byteBuffer, cArr, i, i2) : decodeUTF8Line_buffer(byteBuffer, cArr, i, i2);
    }

    private static final long decodeUTF8_array(ByteBuffer byteBuffer, char[] cArr, int i, int i2) throws Throwable {
        int i3;
        byte[] bArrArray = byteBuffer.array();
        Intrinsics.checkNotNull(bArrArray);
        int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
        int iRemaining = byteBuffer.remaining() + iArrayOffset;
        if (iArrayOffset > iRemaining) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (iRemaining > bArrArray.length) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i4 = i + i2;
        if (i4 > cArr.length) {
            throw indexOutOfBounds(i, i2, cArr.length);
        }
        int i5 = i;
        while (iArrayOffset < iRemaining && i5 < i4) {
            int i6 = iArrayOffset + 1;
            byte b = bArrArray[iArrayOffset];
            if (b >= 0) {
                i3 = i5 + 1;
                cArr[i5] = (char) b;
            } else if ((b & 224) == 192) {
                if (i6 >= iRemaining) {
                    byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
                    return decodeUtf8Result(i5 - i, 2);
                }
                iArrayOffset += 2;
                cArr[i5] = (char) ((bArrArray[i6] & 63) | ((b & Ascii.US) << 6));
                i5++;
            } else if ((b & 240) == 224) {
                if (iRemaining - i6 < 2) {
                    byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
                    return decodeUtf8Result(i5 - i, 3);
                }
                byte b2 = bArrArray[i6];
                i6 = iArrayOffset + 3;
                byte b3 = bArrArray[iArrayOffset + 2];
                int i7 = b & Ascii.SI;
                int i8 = (b3 & 63) | ((b2 & 63) << 6) | (i7 << 12);
                if (i7 == 0 || isBmpCodePoint(i8)) {
                    i3 = i5 + 1;
                    cArr[i5] = (char) i8;
                } else {
                    malformedCodePoint(i8);
                    throw new KotlinNothingValueException();
                }
            } else {
                if ((b & 248) != 240) {
                    unsupportedByteCount(b);
                    throw new KotlinNothingValueException();
                }
                if (iRemaining - i6 < 3) {
                    byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
                    return decodeUtf8Result(i5 - i, 4);
                }
                int i9 = ((bArrArray[i6] & 63) << 12) | ((b & 7) << 18) | ((bArrArray[iArrayOffset + 2] & 63) << 6) | (bArrArray[iArrayOffset + 3] & 63);
                if (!isValidCodePoint(i9)) {
                    malformedCodePoint(i9);
                    throw new KotlinNothingValueException();
                }
                if (i4 - i5 >= 2) {
                    int iHighSurrogate = highSurrogate(i9);
                    int iLowSurrogate = lowSurrogate(i9);
                    cArr[i5] = (char) iHighSurrogate;
                    int i10 = i5 + 2;
                    cArr[i5 + 1] = (char) iLowSurrogate;
                    iArrayOffset += 4;
                    i5 = i10;
                } else {
                    byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
                    return decodeUtf8Result(i5 - i, 0);
                }
            }
            i5 = i3;
            iArrayOffset = i6;
        }
        byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
        return decodeUtf8Result(i5 - i, 0);
    }

    private static final long decodeUTF8_buffer(ByteBuffer byteBuffer, char[] cArr, int i, int i2) throws Throwable {
        int i3 = i + i2;
        if (i3 > cArr.length) {
            throw indexOutOfBounds(i, i2, cArr.length);
        }
        int i4 = i;
        while (byteBuffer.hasRemaining() && i4 < i3) {
            byte b = byteBuffer.get();
            if (b >= 0) {
                cArr[i4] = (char) b;
            } else if ((b & 224) == 192) {
                if (byteBuffer.hasRemaining()) {
                    byteBuffer.position(byteBuffer.position() - 1);
                    return decodeUtf8Result(i4 - i, 2);
                }
                cArr[i4] = (char) (((b & Ascii.US) << 6) | (byteBuffer.get() & 63));
            } else if ((b & 240) == 224) {
                if (byteBuffer.remaining() < 2) {
                    byteBuffer.position(byteBuffer.position() - 1);
                    return decodeUtf8Result(i4 - i, 3);
                }
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                int i5 = b & Ascii.SI;
                int i6 = ((b2 & 63) << 6) | (i5 << 12) | (b3 & 63);
                if (i5 == 0 || isBmpCodePoint(i6)) {
                    cArr[i4] = (char) i6;
                } else {
                    malformedCodePoint(i6);
                    throw new KotlinNothingValueException();
                }
            } else if ((b & 248) == 240) {
                if (byteBuffer.remaining() < 3) {
                    byteBuffer.position(byteBuffer.position() - 1);
                    return decodeUtf8Result(i4 - i, 4);
                }
                int i7 = ((b & 7) << 18) | ((byteBuffer.get() & 63) << 12) | ((byteBuffer.get() & 63) << 6) | (byteBuffer.get() & 63);
                if (!isValidCodePoint(i7)) {
                    malformedCodePoint(i7);
                    throw new KotlinNothingValueException();
                }
                if (i3 - i4 >= 2) {
                    int iHighSurrogate = highSurrogate(i7);
                    int iLowSurrogate = lowSurrogate(i7);
                    cArr[i4] = (char) iHighSurrogate;
                    cArr[i4 + 1] = (char) iLowSurrogate;
                    i4 += 2;
                } else {
                    byteBuffer.position(byteBuffer.position() - 4);
                    return decodeUtf8Result(i4 - i, 0);
                }
            } else {
                unsupportedByteCount(b);
                throw new KotlinNothingValueException();
            }
            i4++;
        }
        return decodeUtf8Result(i4 - i, 0);
    }

    private static final long decodeUTF8_array(ByteBuffer byteBuffer, char[] cArr, int i, int i2, Function1<? super Character, Boolean> function1) throws Throwable {
        byte[] bArrArray = byteBuffer.array();
        Intrinsics.checkNotNull(bArrArray);
        int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
        int iRemaining = byteBuffer.remaining() + iArrayOffset;
        if (iArrayOffset > iRemaining) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (iRemaining > bArrArray.length) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i3 = i + i2;
        if (i3 > cArr.length) {
            throw indexOutOfBounds(i, i2, cArr.length);
        }
        int i4 = i;
        while (iArrayOffset < iRemaining && i4 < i3) {
            int i5 = iArrayOffset + 1;
            byte b = bArrArray[iArrayOffset];
            if (b >= 0) {
                char c = (char) b;
                if (!function1.invoke(Character.valueOf(c)).booleanValue()) {
                    byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
                    return decodeUtf8Result(i4 - i, -1);
                }
                cArr[i4] = c;
                i4++;
            } else if ((b & 224) == 192) {
                if (i5 >= iRemaining) {
                    byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
                    return decodeUtf8Result(i4 - i, 2);
                }
                int i6 = iArrayOffset + 2;
                char c2 = (char) ((bArrArray[i5] & 63) | ((b & Ascii.US) << 6));
                if (!function1.invoke(Character.valueOf(c2)).booleanValue()) {
                    byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
                    return decodeUtf8Result(i4 - i, -1);
                }
                cArr[i4] = c2;
                i4++;
                iArrayOffset = i6;
            } else if ((b & 240) == 224) {
                if (iRemaining - i5 < 2) {
                    byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
                    return decodeUtf8Result(i4 - i, 3);
                }
                byte b2 = bArrArray[i5];
                i5 = iArrayOffset + 3;
                byte b3 = bArrArray[iArrayOffset + 2];
                int i7 = b & Ascii.SI;
                int i8 = ((b2 & 63) << 6) | (i7 << 12) | (b3 & 63);
                if (i7 != 0 && !isBmpCodePoint(i8)) {
                    malformedCodePoint(i8);
                    throw new KotlinNothingValueException();
                }
                char c3 = (char) i8;
                if (!function1.invoke(Character.valueOf(c3)).booleanValue()) {
                    byteBuffer.position((iArrayOffset - 1) - byteBuffer.arrayOffset());
                    return decodeUtf8Result(i4 - i, -1);
                }
                cArr[i4] = c3;
                i4++;
            } else {
                if ((b & 248) != 240) {
                    unsupportedByteCount(b);
                    throw new KotlinNothingValueException();
                }
                if (iRemaining - i5 < 3) {
                    byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
                    return decodeUtf8Result(i4 - i, 4);
                }
                int i9 = ((bArrArray[i5] & 63) << 12) | ((b & 7) << 18) | ((bArrArray[iArrayOffset + 2] & 63) << 6) | (bArrArray[iArrayOffset + 3] & 63);
                if (!isValidCodePoint(i9)) {
                    malformedCodePoint(i9);
                    throw new KotlinNothingValueException();
                }
                if (i3 - i4 >= 2) {
                    char cHighSurrogate = (char) highSurrogate(i9);
                    char cLowSurrogate = (char) lowSurrogate(i9);
                    if (!function1.invoke(Character.valueOf(cHighSurrogate)).booleanValue() || !function1.invoke(Character.valueOf(cLowSurrogate)).booleanValue()) {
                        byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
                        return decodeUtf8Result(i4 - i, -1);
                    }
                    cArr[i4] = cHighSurrogate;
                    cArr[i4 + 1] = cLowSurrogate;
                    iArrayOffset += 4;
                    i4 += 2;
                } else {
                    byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
                    return decodeUtf8Result(i4 - i, 0);
                }
            }
            iArrayOffset = i5;
        }
        byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
        return decodeUtf8Result(i4 - i, 0);
    }

    private static final long decodeUTF8_buffer(ByteBuffer byteBuffer, char[] cArr, int i, int i2, Function1<? super Character, Boolean> function1) throws Throwable {
        int i3;
        int i4 = i + i2;
        if (i4 > cArr.length) {
            throw indexOutOfBounds(i, i2, cArr.length);
        }
        int i5 = i;
        while (byteBuffer.hasRemaining() && i5 < i4) {
            byte b = byteBuffer.get();
            if (b >= 0) {
                char c = (char) b;
                if (!function1.invoke(Character.valueOf(c)).booleanValue()) {
                    byteBuffer.position(byteBuffer.position() - 1);
                    return decodeUtf8Result(i5 - i, -1);
                }
                i3 = i5 + 1;
                cArr[i5] = c;
            } else if ((b & 224) == 192) {
                if (!byteBuffer.hasRemaining()) {
                    byteBuffer.position(byteBuffer.position() - 1);
                    return decodeUtf8Result(i5 - i, 2);
                }
                char c2 = (char) (((b & Ascii.US) << 6) | (byteBuffer.get() & 63));
                if (!function1.invoke(Character.valueOf(c2)).booleanValue()) {
                    byteBuffer.position(byteBuffer.position() - 2);
                    return decodeUtf8Result(i5 - i, -1);
                }
                i3 = i5 + 1;
                cArr[i5] = c2;
            } else if ((b & 240) == 224) {
                if (byteBuffer.remaining() < 2) {
                    byteBuffer.position(byteBuffer.position() - 1);
                    return decodeUtf8Result(i5 - i, 3);
                }
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                int i6 = b & Ascii.SI;
                int i7 = ((b2 & 63) << 6) | (i6 << 12) | (b3 & 63);
                if (i6 != 0 && !isBmpCodePoint(i7)) {
                    malformedCodePoint(i7);
                    throw new KotlinNothingValueException();
                }
                char c3 = (char) i7;
                if (!function1.invoke(Character.valueOf(c3)).booleanValue()) {
                    byteBuffer.position(byteBuffer.position() - 3);
                    return decodeUtf8Result(i5 - i, -1);
                }
                i3 = i5 + 1;
                cArr[i5] = c3;
            } else {
                if ((b & 248) != 240) {
                    unsupportedByteCount(b);
                    throw new KotlinNothingValueException();
                }
                if (byteBuffer.remaining() < 3) {
                    byteBuffer.position(byteBuffer.position() - 1);
                    return decodeUtf8Result(i5 - i, 4);
                }
                int i8 = ((b & 7) << 18) | ((byteBuffer.get() & 63) << 12) | ((byteBuffer.get() & 63) << 6) | (byteBuffer.get() & 63);
                if (!isValidCodePoint(i8)) {
                    malformedCodePoint(i8);
                    throw new KotlinNothingValueException();
                }
                if (i4 - i5 >= 2) {
                    char cHighSurrogate = (char) highSurrogate(i8);
                    char cLowSurrogate = (char) lowSurrogate(i8);
                    if (!function1.invoke(Character.valueOf(cHighSurrogate)).booleanValue() || !function1.invoke(Character.valueOf(cLowSurrogate)).booleanValue()) {
                        byteBuffer.position(byteBuffer.position() - 4);
                        return decodeUtf8Result(i5 - i, -1);
                    }
                    cArr[i5] = cHighSurrogate;
                    i3 = i5 + 2;
                    cArr[i5 + 1] = cLowSurrogate;
                } else {
                    byteBuffer.position(byteBuffer.position() - 4);
                    return decodeUtf8Result(i5 - i, 0);
                }
            }
            i5 = i3;
        }
        return decodeUtf8Result(i5 - i, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable indexOutOfBounds(int i, int i2, int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(" (offset) + ");
        sb.append(i2);
        sb.append(" (length) > ");
        sb.append(i3);
        sb.append(" (array.length)");
        return new IndexOutOfBoundsException(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void malformedCodePoint(int i) {
        StringBuilder sb = new StringBuilder("Malformed code-point ");
        sb.append(Integer.toHexString(i));
        sb.append(" found");
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void unsupportedByteCount(byte b) {
        StringBuilder sb = new StringBuilder("Unsupported byte code, first byte is 0x");
        String string = Integer.toString(b & 255, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "");
        sb.append(kotlin.text.StringsKt.padStart(string, 2, '0'));
        throw new IllegalStateException(sb.toString().toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x019c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final long decodeUTF8Line_array(java.nio.ByteBuffer r16, char[] r17, int r18, int r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.charsets.UTFKt.decodeUTF8Line_array(java.nio.ByteBuffer, char[], int, int):long");
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x01a6, code lost:
    
        r2 = decodeUtf8Result(r5 - r19, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
    
        r6 = r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0037 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x017d A[EDGE_INSN: B:137:0x017d->B:99:0x017d BREAK  A[LOOP:0: B:5:0x0010->B:24:0x004b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final long decodeUTF8Line_buffer(java.nio.ByteBuffer r17, char[] r18, int r19, int r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 497
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.charsets.UTFKt.decodeUTF8Line_buffer(java.nio.ByteBuffer, char[], int, int):long");
    }
}
