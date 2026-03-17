package io.ktor.utils.io.core.internal;

import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.messaging.Constants;
import io.ktor.http.ContentDisposition;
import io.ktor.utils.io.core.Buffer;
import io.ktor.utils.io.core.IoBuffer;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.UShort;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0018\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0082\b¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u001f\u0010\t\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001aM\u0010\u0015\u001a\u00020\u00142\n\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u000e\u001a\u00020\u00002$\u0010\u0013\u001a \b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000fH\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0018\u0010\u0003\u001a\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001b\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001c\u0010\u0003\u001a\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010\"\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\"\u0010 \u001a\u0017\u0010$\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0000H\u0002¢\u0006\u0004\b$\u0010 \u001a+\u0010(\u001a\u00020\u0014*\u00020%2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00140&H\u0080\bø\u0001\u0001¢\u0006\u0004\b(\u0010)\u001a+\u0010*\u001a\u00020\u0000*\u00020%2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00140&H\u0087\bø\u0001\u0001¢\u0006\u0004\b*\u0010+\u001a+\u0010*\u001a\u00020\u0000*\u00020,2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00140&H\u0087\bø\u0001\u0001¢\u0006\u0004\b*\u0010-\u001a>\u00108\u001a\u000205*\u00020.2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u00002\u0006\u00104\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b6\u00107\u001aN\u0010?\u001a\u000205*\u00020.2\u0006\u00100\u001a\u00020/2\u0006\u00109\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u00002\u0006\u00101\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b=\u0010>\u001aN\u0010A\u001a\u000205*\u00020.2\u0006\u00100\u001a\u00020/2\u0006\u00109\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u00002\u0006\u00101\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b@\u0010>\u001a'\u0010E\u001a\u00020\u0000*\u00020.2\u0006\u0010B\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0080\bø\u0001\u0000¢\u0006\u0004\bC\u0010D\"\u0014\u0010F\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\bF\u0010G\"\u0014\u0010H\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\bH\u0010G\"\u0014\u0010I\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\bI\u0010G\"\u0014\u0010J\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\bJ\u0010G\"\u0014\u0010K\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\bK\u0010G\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b\u009920\u0001"}, d2 = {"", "firstByte", "byteCountUtf8", "(I)I", "v", "charactersSize", "", "high", "low", "codePoint", "(CC)I", "Ljava/lang/Appendable;", "Lkotlin/text/ColorUtilsCompanion;", "out", "limit", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Lio/ktor/utils/io/core/AbstractInput;", "", "nextChunk", "", "decodeUTF8LineLoopSuspend", "(Ljava/lang/Appendable;ILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cp", "highSurrogate", "isBmpCodePoint", "(I)Z", "isValidCodePoint", "lowSurrogate", "byteCount", "", "malformedByteCount", "(I)Ljava/lang/Void;", "value", "malformedCodePoint", ContentDisposition.Parameters.Size, "prematureEndOfStreamUtf", "Lio/ktor/utils/io/core/Buffer;", "Lkotlin/Function1;", "consumer", "decodeASCII", "(Lio/ktor/utils/io/core/Buffer;Lkotlin/jvm/functions/Function1;)Z", "decodeUTF8", "(Lio/ktor/utils/io/core/Buffer;Lkotlin/jvm/functions/Function1;)I", "Lio/ktor/utils/io/core/IoBuffer;", "(Lio/ktor/utils/io/core/IoBuffer;Lkotlin/jvm/functions/Function1;)I", "Lio/ktor/utils/io/bits/Memory;", "", "text", Constants.MessagePayloadKeys.FROM, "to", "dstOffset", "dstLimit", "Lio/ktor/utils/io/core/internal/EncodeResult;", "encodeUTF8-3CNuoPE", "(Ljava/nio/ByteBuffer;Ljava/lang/CharSequence;IIII)I", "encodeUTF8", "index1", "lastCharIndex", "resultPosition1", "resultLimit", "encodeUTF8Stage1-eX5EW5U", "(Ljava/nio/ByteBuffer;Ljava/lang/CharSequence;IIIIII)I", "encodeUTF8Stage1", "encodeUTF8Stage2-eX5EW5U", "encodeUTF8Stage2", "offset", "putUtf8Char-5Mw_xsg", "(Ljava/nio/ByteBuffer;II)I", "putUtf8Char", "HighSurrogateMagic", "I", "MaxCodePoint", "MinHighSurrogate", "MinLowSurrogate", "MinSupplementary"}, k = 2, mv = {1, 4, 1})
public final class UTF8Kt {
    private static final int HighSurrogateMagic = 55232;
    private static final int MaxCodePoint = 1114111;
    private static final int MinHighSurrogate = 55296;
    private static final int MinLowSurrogate = 56320;
    private static final int MinSupplementary = 65536;

    @DangerousInternalIoApi
    public static final int byteCountUtf8(int i) {
        int i2 = 0;
        int i3 = 128;
        for (int i4 = 1; i4 <= 6 && (i & i3) != 0; i4++) {
            i &= ~i3;
            i3 >>= 1;
            i2++;
        }
        return i2;
    }

    public static final int codePoint(char c, char c2) {
        return ((c - HighSurrogateMagic) << 10) | (c2 - CharCompanionObject.MIN_LOW_SURROGATE);
    }

    public static final int highSurrogate(int i) {
        return (i >>> 10) + HighSurrogateMagic;
    }

    public static final boolean isBmpCodePoint(int i) {
        return (i >>> 16) == 0;
    }

    public static final boolean isValidCodePoint(int i) {
        return i <= MaxCodePoint;
    }

    public static final int lowSurrogate(int i) {
        return (i & AnalyticsListener.EVENT_DRM_KEYS_LOADED) + 56320;
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0229, code lost:
    
        r0.discardExact(((r5 - r15) - r20) + r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0308, code lost:
    
        r0.discardExact(((r5 - r15) - r20) + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0310, code lost:
    
        r6 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0178, code lost:
    
        r0.discardExact(r5 - r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01a7, code lost:
    
        r0.discardExact(r5 - r15);
     */
    /* JADX WARN: Path cross not found for [B:140:0x02e7, B:132:0x02b4], limit reached: 252 */
    /* JADX WARN: Path cross not found for [B:183:0x03b0, B:187:0x03c3], limit reached: 252 */
    /* JADX WARN: Path cross not found for [B:219:0x0157, B:42:0x0124], limit reached: 252 */
    /* JADX WARN: Path cross not found for [B:226:0x027e, B:109:0x024b], limit reached: 252 */
    /* JADX WARN: Path cross not found for [B:92:0x0206, B:84:0x01d1], limit reached: 252 */
    /* JADX WARN: Removed duplicated region for block: B:160:0x034d A[Catch: all -> 0x037a, TryCatch #3 {all -> 0x037a, blocks: (B:38:0x0116, B:42:0x0124, B:44:0x0128, B:59:0x016e, B:61:0x0178, B:158:0x0349, B:160:0x034d, B:161:0x0350, B:165:0x035d, B:164:0x0356, B:156:0x031e, B:45:0x012d, B:47:0x0132, B:48:0x013d, B:49:0x0156, B:53:0x015c, B:55:0x0160, B:58:0x0168, B:62:0x017e, B:63:0x0186, B:68:0x0193, B:70:0x0197, B:71:0x01a1, B:73:0x01a7, B:76:0x01b3, B:78:0x01bc, B:80:0x01c2, B:84:0x01d1, B:86:0x01d5, B:100:0x021f, B:102:0x0229, B:87:0x01da, B:89:0x01df, B:90:0x01ec, B:91:0x0205, B:95:0x020b, B:97:0x0210, B:98:0x0216, B:103:0x0232, B:105:0x0238, B:109:0x024b, B:111:0x024f, B:126:0x0295, B:128:0x029f, B:132:0x02b4, B:134:0x02b8, B:147:0x02fa, B:135:0x02bd, B:137:0x02c2, B:138:0x02cd, B:139:0x02e6, B:143:0x02ec, B:145:0x02f0, B:146:0x02f4, B:151:0x0308, B:112:0x0254, B:114:0x0259, B:115:0x0264, B:116:0x027d, B:120:0x0283, B:122:0x0287, B:125:0x028f, B:153:0x0313, B:154:0x031b, B:157:0x032e), top: B:225:0x0116 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0356 A[Catch: all -> 0x037a, TryCatch #3 {all -> 0x037a, blocks: (B:38:0x0116, B:42:0x0124, B:44:0x0128, B:59:0x016e, B:61:0x0178, B:158:0x0349, B:160:0x034d, B:161:0x0350, B:165:0x035d, B:164:0x0356, B:156:0x031e, B:45:0x012d, B:47:0x0132, B:48:0x013d, B:49:0x0156, B:53:0x015c, B:55:0x0160, B:58:0x0168, B:62:0x017e, B:63:0x0186, B:68:0x0193, B:70:0x0197, B:71:0x01a1, B:73:0x01a7, B:76:0x01b3, B:78:0x01bc, B:80:0x01c2, B:84:0x01d1, B:86:0x01d5, B:100:0x021f, B:102:0x0229, B:87:0x01da, B:89:0x01df, B:90:0x01ec, B:91:0x0205, B:95:0x020b, B:97:0x0210, B:98:0x0216, B:103:0x0232, B:105:0x0238, B:109:0x024b, B:111:0x024f, B:126:0x0295, B:128:0x029f, B:132:0x02b4, B:134:0x02b8, B:147:0x02fa, B:135:0x02bd, B:137:0x02c2, B:138:0x02cd, B:139:0x02e6, B:143:0x02ec, B:145:0x02f0, B:146:0x02f4, B:151:0x0308, B:112:0x0254, B:114:0x0259, B:115:0x0264, B:116:0x027d, B:120:0x0283, B:122:0x0287, B:125:0x028f, B:153:0x0313, B:154:0x031b, B:157:0x032e), top: B:225:0x0116 }] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0229 A[EDGE_INSN: B:243:0x0229->B:102:0x0229 BREAK  A[LOOP:1: B:32:0x00f5->B:156:0x031e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00a7 -> B:23:0x00ac). Please report as a decompilation issue!!! */
    @io.ktor.utils.io.core.internal.DangerousInternalIoApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object decodeUTF8LineLoopSuspend(java.lang.Appendable r25, int r26, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super kotlin.coroutines.Continuation<? super io.ktor.utils.io.core.AbstractInput>, ? extends java.lang.Object> r27, kotlin.coroutines.Continuation<? super java.lang.Boolean> r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1064
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.core.internal.UTF8Kt.decodeUTF8LineLoopSuspend(java.lang.Appendable, int, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final Void prematureEndOfStreamUtf(int i) throws EOFException {
        StringBuilder sb = new StringBuilder("Premature end of stream: expected ");
        sb.append(i);
        sb.append(" bytes to decode UTF-8 char");
        throw new EOFException(sb.toString());
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ int decodeUTF8(IoBuffer ioBuffer, Function1<? super Character, Boolean> function1) throws MalformedUTF8InputException {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        Intrinsics.checkNotNullParameter(function1, "");
        IoBuffer ioBuffer2 = ioBuffer;
        ByteBuffer memory = ioBuffer2.getMemory();
        int readPosition = ioBuffer2.getReadPosition();
        int writePosition = ioBuffer2.getWritePosition();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = readPosition; i4 < writePosition; i4++) {
            byte b = memory.get(i4);
            int i5 = b & 255;
            if ((b & 128) != 0) {
                if (i == 0) {
                    int i6 = 128;
                    i2 = i5;
                    for (int i7 = 1; i7 <= 6 && (i2 & i6) != 0; i7++) {
                        i2 &= ~i6;
                        i6 >>= 1;
                        i++;
                    }
                    if (i > writePosition - i4) {
                        ioBuffer2.discardExact(i4 - readPosition);
                        return i;
                    }
                    i3 = i;
                    i--;
                } else {
                    i2 = (i2 << 6) | (b & 127);
                    i--;
                    if (i != 0) {
                        continue;
                    } else if (isBmpCodePoint(i2)) {
                        if (!function1.invoke(Character.valueOf((char) i2)).booleanValue()) {
                            ioBuffer2.discardExact(((i4 - readPosition) - i3) + 1);
                            return -1;
                        }
                        i2 = 0;
                    } else {
                        if (!isValidCodePoint(i2)) {
                            malformedCodePoint(i2);
                            throw new KotlinNothingValueException();
                        }
                        if (!function1.invoke(Character.valueOf((char) highSurrogate(i2))).booleanValue() || !function1.invoke(Character.valueOf((char) lowSurrogate(i2))).booleanValue()) {
                            ioBuffer2.discardExact(((i4 - readPosition) - i3) + 1);
                            return -1;
                        }
                        i2 = 0;
                    }
                }
            } else {
                if (i != 0) {
                    malformedByteCount(i);
                    throw new KotlinNothingValueException();
                }
                if (!function1.invoke(Character.valueOf((char) i5)).booleanValue()) {
                    ioBuffer2.discardExact(i4 - readPosition);
                    return -1;
                }
            }
        }
        ioBuffer2.discardExact(writePosition - readPosition);
        return 0;
    }

    /* JADX INFO: renamed from: encodeUTF8-3CNuoPE, reason: not valid java name */
    public static final int m1859encodeUTF83CNuoPE(ByteBuffer byteBuffer, CharSequence charSequence, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(charSequence, "");
        int iMin = Math.min(i2, i + 65535);
        int iCoerceAtMost = RangesKt.coerceAtMost(i4, 65535);
        int i5 = i;
        int i6 = i3;
        while (i6 < iCoerceAtMost && i5 < iMin) {
            char cCharAt = charSequence.charAt(i5);
            if ((65408 & cCharAt) != 0) {
                return m1860encodeUTF8Stage1eX5EW5U(byteBuffer, charSequence, i5, iMin, i, i6, iCoerceAtMost, i3);
            }
            byteBuffer.put(i6, (byte) (cCharAt & CharCompanionObject.MAX_VALUE));
            i5++;
            i6++;
        }
        return EncodeResult.m1851constructorimpl(UShort.m2157constructorimpl((short) (i5 - i)), UShort.m2157constructorimpl((short) (i6 - i3)));
    }

    /* JADX INFO: renamed from: encodeUTF8Stage1-eX5EW5U, reason: not valid java name */
    private static final int m1860encodeUTF8Stage1eX5EW5U(ByteBuffer byteBuffer, CharSequence charSequence, int i, int i2, int i3, int i4, int i5, int i6) {
        int iCodePoint;
        int i7;
        int i8 = i5 - 3;
        int i9 = i;
        int i10 = i4;
        while (i8 - i10 > 0 && i9 < i2) {
            int i11 = i9 + 1;
            char cCharAt = charSequence.charAt(i9);
            if (!Character.isHighSurrogate(cCharAt)) {
                i9 = i11;
                iCodePoint = cCharAt;
            } else if (i11 == i2 || !Character.isLowSurrogate(charSequence.charAt(i11))) {
                i9 = i11;
                iCodePoint = 63;
            } else {
                i9 += 2;
                iCodePoint = codePoint(cCharAt, charSequence.charAt(i11));
            }
            if (iCodePoint >= 0 && 127 >= iCodePoint) {
                byteBuffer.put(i10, (byte) iCodePoint);
                i7 = 1;
            } else if (128 <= iCodePoint && 2047 >= iCodePoint) {
                byteBuffer.put(i10, (byte) (((iCodePoint >> 6) & 31) | 192));
                byteBuffer.put(i10 + 1, (byte) (128 | (iCodePoint & 63)));
                i7 = 2;
            } else if (2048 <= iCodePoint && 65535 >= iCodePoint) {
                byteBuffer.put(i10, (byte) (((iCodePoint >> 12) & 15) | 224));
                byteBuffer.put(i10 + 1, (byte) ((63 & (iCodePoint >> 6)) | 128));
                byteBuffer.put(i10 + 2, (byte) (128 | (iCodePoint & 63)));
                i7 = 3;
            } else {
                if (65536 > iCodePoint || MaxCodePoint < iCodePoint) {
                    malformedCodePoint(iCodePoint);
                    throw new KotlinNothingValueException();
                }
                byteBuffer.put(i10, (byte) (((iCodePoint >> 18) & 7) | PsExtractor.VIDEO_STREAM_MASK));
                byteBuffer.put(i10 + 1, (byte) (((iCodePoint >> 12) & 63) | 128));
                byteBuffer.put(i10 + 2, (byte) ((63 & (iCodePoint >> 6)) | 128));
                byteBuffer.put(i10 + 3, (byte) (128 | (iCodePoint & 63)));
                i7 = 4;
            }
            i10 += i7;
        }
        if (i10 == i8) {
            return m1861encodeUTF8Stage2eX5EW5U(byteBuffer, charSequence, i9, i2, i3, i10, i5, i6);
        }
        return EncodeResult.m1851constructorimpl(UShort.m2157constructorimpl((short) (i9 - i3)), UShort.m2157constructorimpl((short) (i10 - i6)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ef, code lost:
    
        malformedCodePoint(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f7, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x010a, code lost:
    
        return io.ktor.utils.io.core.internal.EncodeResult.m1851constructorimpl(kotlin.UShort.m2157constructorimpl((short) (r3 - r22)), kotlin.UShort.m2157constructorimpl((short) (r4 - r25)));
     */
    /* JADX INFO: renamed from: encodeUTF8Stage2-eX5EW5U, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final int m1861encodeUTF8Stage2eX5EW5U(java.nio.ByteBuffer r18, java.lang.CharSequence r19, int r20, int r21, int r22, int r23, int r24, int r25) {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.core.internal.UTF8Kt.m1861encodeUTF8Stage2eX5EW5U(java.nio.ByteBuffer, java.lang.CharSequence, int, int, int, int, int, int):int");
    }

    private static final int charactersSize(int i) {
        if (i > 0 && 127 >= i) {
            return 1;
        }
        if (128 <= i && 2047 >= i) {
            return 2;
        }
        if (2048 <= i && 65535 >= i) {
            return 3;
        }
        if (65536 <= i && MaxCodePoint >= i) {
            return 4;
        }
        malformedCodePoint(i);
        throw new KotlinNothingValueException();
    }

    public static final Void malformedByteCount(int i) throws MalformedUTF8InputException {
        StringBuilder sb = new StringBuilder("Expected ");
        sb.append(i);
        sb.append(" more character bytes");
        throw new MalformedUTF8InputException(sb.toString());
    }

    public static final Void malformedCodePoint(int i) {
        StringBuilder sb = new StringBuilder("Malformed code-point ");
        sb.append(i);
        sb.append(" found");
        throw new IllegalArgumentException(sb.toString());
    }

    public static final boolean decodeASCII(Buffer buffer, Function1<? super Character, Boolean> function1) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        int writePosition = buffer.getWritePosition();
        for (int i = readPosition; i < writePosition; i++) {
            byte b = memory.get(i);
            if ((b & 128) == 128 || !function1.invoke(Character.valueOf((char) (b & 255))).booleanValue()) {
                buffer.discardExact(i - readPosition);
                return false;
            }
        }
        buffer.discardExact(writePosition - readPosition);
        return true;
    }

    @DangerousInternalIoApi
    public static final int decodeUTF8(Buffer buffer, Function1<? super Character, Boolean> function1) throws MalformedUTF8InputException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        int writePosition = buffer.getWritePosition();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = readPosition; i4 < writePosition; i4++) {
            byte b = memory.get(i4);
            int i5 = b & 255;
            if ((b & 128) != 0) {
                if (i == 0) {
                    int i6 = 128;
                    i2 = i5;
                    for (int i7 = 1; i7 <= 6 && (i2 & i6) != 0; i7++) {
                        i2 &= ~i6;
                        i6 >>= 1;
                        i++;
                    }
                    if (i > writePosition - i4) {
                        buffer.discardExact(i4 - readPosition);
                        return i;
                    }
                    i3 = i;
                    i--;
                } else {
                    i2 = (i2 << 6) | (b & 127);
                    i--;
                    if (i != 0) {
                        continue;
                    } else {
                        if (isBmpCodePoint(i2)) {
                            if (!function1.invoke(Character.valueOf((char) i2)).booleanValue()) {
                                buffer.discardExact(((i4 - readPosition) - i3) + 1);
                                return -1;
                            }
                        } else {
                            if (!isValidCodePoint(i2)) {
                                malformedCodePoint(i2);
                                throw new KotlinNothingValueException();
                            }
                            if (!function1.invoke(Character.valueOf((char) highSurrogate(i2))).booleanValue() || !function1.invoke(Character.valueOf((char) lowSurrogate(i2))).booleanValue()) {
                                buffer.discardExact(((i4 - readPosition) - i3) + 1);
                                return -1;
                            }
                        }
                        i2 = 0;
                    }
                }
            } else {
                if (i != 0) {
                    malformedByteCount(i);
                    throw new KotlinNothingValueException();
                }
                if (!function1.invoke(Character.valueOf((char) i5)).booleanValue()) {
                    buffer.discardExact(i4 - readPosition);
                    return -1;
                }
            }
        }
        buffer.discardExact(writePosition - readPosition);
        return 0;
    }

    /* JADX INFO: renamed from: putUtf8Char-5Mw_xsg, reason: not valid java name */
    public static final int m1862putUtf8Char5Mw_xsg(ByteBuffer byteBuffer, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (i2 >= 0 && 127 >= i2) {
            byteBuffer.put(i, (byte) i2);
            return 1;
        }
        if (128 <= i2 && 2047 >= i2) {
            byteBuffer.put(i, (byte) (((i2 >> 6) & 31) | 192));
            byteBuffer.put(i + 1, (byte) ((i2 & 63) | 128));
            return 2;
        }
        if (2048 <= i2 && 65535 >= i2) {
            byteBuffer.put(i, (byte) (((i2 >> 12) & 15) | 224));
            byteBuffer.put(i + 1, (byte) (((i2 >> 6) & 63) | 128));
            byteBuffer.put(i + 2, (byte) ((i2 & 63) | 128));
            return 3;
        }
        if (65536 > i2 || MaxCodePoint < i2) {
            malformedCodePoint(i2);
            throw new KotlinNothingValueException();
        }
        byteBuffer.put(i, (byte) (((i2 >> 18) & 7) | PsExtractor.VIDEO_STREAM_MASK));
        byteBuffer.put(i + 1, (byte) (((i2 >> 12) & 63) | 128));
        byteBuffer.put(i + 2, (byte) (((i2 >> 6) & 63) | 128));
        byteBuffer.put(i + 3, (byte) ((i2 & 63) | 128));
        return 4;
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.core.internal.UTF8Kt$decodeUTF8LineLoopSuspend$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\f\u001a\u0004\u0018\u00010\b2\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0004\u001a\u00020\u00032$\u0010\t\u001a \b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006H\u0087@¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Ljava/lang/Appendable;", "Lkotlin/text/ColorUtilsCompanion;", "out", "", "limit", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Lio/ktor/utils/io/core/AbstractInput;", "", "nextChunk", "", "continuation", "decodeUTF8LineLoopSuspend", "(Ljava/lang/Appendable;ILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "decodeUTF8LineLoopSuspend", ColorUtilsCompanion = "UTF8.kt", FlutterError = "io.ktor.utils.io.core.internal.UTF8Kt", IsEnabledMessage = {0, 0, 0, 0, 0, 0, 0}, IsEnabledMessageCompanion = {35}, ToggleMessage = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0"}, ToggleMessageCompanion = {"out", "nextChunk", "decoded", ContentDisposition.Parameters.Size, "cr", TtmlNode.END, "limit"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTF8Kt.decodeUTF8LineLoopSuspend(null, 0, null, this);
        }

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }
    }
}
