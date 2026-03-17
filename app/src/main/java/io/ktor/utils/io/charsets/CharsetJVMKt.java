package io.ktor.utils.io.charsets;

import io.ktor.http.auth.HttpAuthHeader;
import io.ktor.utils.io.bits.Memory;
import io.ktor.utils.io.core.AbstractInput;
import io.ktor.utils.io.core.Buffer;
import io.ktor.utils.io.core.Input;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.UnsafeKt;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u001a1\u0010\t\u001a\u00020\u0007*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a=\u0010\u000f\u001a\u00020\u0007*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u000b2\n\u0010\f\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0013\u001a\u00020\u0012*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0016\u001a\u00020\u0012*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u0018\u001a\u00020\u0012*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0014\u001a\u001f\u0010\u001b\u001a\u00020\r*\u00060\u0019j\u0002`\u001a2\u0006\u0010\u0006\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a7\u0010 \u001a\u00020\u0007*\u00060\u0019j\u0002`\u001a2\u0006\u0010\u0003\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000bH\u0000¢\u0006\u0004\b \u0010!\u001a1\u0010#\u001a\u00020\"*\u00060\u0019j\u0002`\u001a2\u0006\u0010\u0003\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$\u001a/\u0010%\u001a\u00020\"*\u00060\u0019j\u0002`\u001a2\u0006\u0010\u0003\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010$\u001a%\u0010)\u001a\u00020(*\u00060\u0019j\u0002`\u001a2\u0006\u0010\u0003\u001a\u00020&2\u0006\u0010\u0006\u001a\u00020'¢\u0006\u0004\b)\u0010*\u001a\u0013\u0010,\u001a\u00020(*\u00020+H\u0002¢\u0006\u0004\b,\u0010-\"\u0014\u0010.\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010/\"\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102\"\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105\"\u001d\u0010:\u001a\u000606j\u0002`7*\u00060\u0000j\u0002`\u00018G¢\u0006\u0006\u001a\u0004\b8\u00109\"\u001d\u0010:\u001a\u000606j\u0002`7*\u00060\u0019j\u0002`\u001a8G¢\u0006\u0006\u001a\u0004\b8\u0010;\"\u0019\u0010>\u001a\u00020\u0012*\u000606j\u0002`78G¢\u0006\u0006\u001a\u0004\b<\u0010=*\n\u0010?\"\u0002062\u000206*\n\u0010@\"\u00020\u00002\u00020\u0000*\n\u0010A\"\u00020\u00192\u00020\u0019*\n\u0010C\"\u00020B2\u00020B"}, d2 = {"Ljava/nio/charset/CharsetDecoder;", "Lio/ktor/utils/io/charsets/ColorUtilsCompanion;", "Lio/ktor/utils/io/core/Input;", "input", "Ljava/lang/Appendable;", "Lkotlin/text/ColorUtilsCompanion;", "dst", "", "max", "decode", "(Ljava/nio/charset/CharsetDecoder;Lio/ktor/utils/io/core/Input;Ljava/lang/Appendable;I)I", "Lio/ktor/utils/io/core/Buffer;", "out", "", "lastBuffer", "decodeBuffer", "(Ljava/nio/charset/CharsetDecoder;Lio/ktor/utils/io/core/Buffer;Ljava/lang/Appendable;ZI)I", "inputLength", "", "decodeExactBytes", "(Ljava/nio/charset/CharsetDecoder;Lio/ktor/utils/io/core/Input;I)Ljava/lang/String;", "Lio/ktor/utils/io/core/AbstractInput;", "decodeImplByteBuffer", "(Ljava/nio/charset/CharsetDecoder;Lio/ktor/utils/io/core/AbstractInput;I)Ljava/lang/String;", "decodeImplSlow", "Ljava/nio/charset/CharsetEncoder;", "Lio/ktor/utils/io/charsets/ColorUtils;", "encodeComplete", "(Ljava/nio/charset/CharsetEncoder;Lio/ktor/utils/io/core/Buffer;)Z", "", "fromIndex", "toIndex", "encodeImpl", "(Ljava/nio/charset/CharsetEncoder;Ljava/lang/CharSequence;IILio/ktor/utils/io/core/Buffer;)I", "", "encodeToByteArray", "(Ljava/nio/charset/CharsetEncoder;Ljava/lang/CharSequence;II)[B", "encodeToByteArraySlow", "Lio/ktor/utils/io/core/ByteReadPacket;", "Lio/ktor/utils/io/core/Output;", "", "encodeUTF8", "(Ljava/nio/charset/CharsetEncoder;Lio/ktor/utils/io/core/ByteReadPacket;Lio/ktor/utils/io/core/Output;)V", "Ljava/nio/charset/CoderResult;", "throwExceptionWrapped", "(Ljava/nio/charset/CoderResult;)V", "DECODE_CHAR_BUFFER_SIZE", "I", "Ljava/nio/ByteBuffer;", "EmptyByteBuffer", "Ljava/nio/ByteBuffer;", "Ljava/nio/CharBuffer;", "EmptyCharBuffer", "Ljava/nio/CharBuffer;", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/FlutterError;", "getCharset", "(Ljava/nio/charset/CharsetDecoder;)Ljava/nio/charset/Charset;", HttpAuthHeader.Parameters.Charset, "(Ljava/nio/charset/CharsetEncoder;)Ljava/nio/charset/Charset;", "getName", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "name", "FlutterError", "ColorUtilsCompanion", "ColorUtils", "Lkotlin/text/Charsets;", "Charsets"}, k = 2, mv = {1, 4, 1})
public final class CharsetJVMKt {
    private static final int DECODE_CHAR_BUFFER_SIZE = 8192;
    private static final ByteBuffer EmptyByteBuffer;
    private static final CharBuffer EmptyCharBuffer;

    public static /* synthetic */ void Charset$annotations() {
    }

    public static final String getName(Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "");
        String strName = charset.name();
        Intrinsics.checkNotNullExpressionValue(strName, "");
        return strName;
    }

    public static final Charset getCharset(CharsetEncoder charsetEncoder) {
        Intrinsics.checkNotNullParameter(charsetEncoder, "");
        Charset charset = charsetEncoder.charset();
        Intrinsics.checkNotNullExpressionValue(charset, "");
        return charset;
    }

    public static final byte[] encodeToByteArray(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2) {
        Intrinsics.checkNotNullParameter(charsetEncoder, "");
        Intrinsics.checkNotNullParameter(charSequence, "");
        if (charSequence instanceof String) {
            if (i == 0 && i2 == charSequence.length()) {
                byte[] bytes = ((String) charSequence).getBytes(charsetEncoder.charset());
                Intrinsics.checkNotNullExpressionValue(bytes, "");
                return bytes;
            }
            String strSubstring = ((String) charSequence).substring(i, i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "");
            if (strSubstring == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes2 = strSubstring.getBytes(charsetEncoder.charset());
            Intrinsics.checkNotNullExpressionValue(bytes2, "");
            return bytes2;
        }
        return encodeToByteArraySlow(charsetEncoder, charSequence, i, i2);
    }

    private static final byte[] encodeToByteArraySlow(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2) throws CharacterCodingException {
        byte[] bArrArray;
        ByteBuffer byteBufferEncode = charsetEncoder.encode(CharBuffer.wrap(charSequence, i, i2));
        byte[] bArr = null;
        if (byteBufferEncode.hasArray() && byteBufferEncode.arrayOffset() == 0 && (bArrArray = byteBufferEncode.array()) != null && bArrArray.length == byteBufferEncode.remaining()) {
            bArr = bArrArray;
        }
        if (bArr != null) {
            return bArr;
        }
        byte[] bArr2 = new byte[byteBufferEncode.remaining()];
        byteBufferEncode.get(bArr2);
        return bArr2;
    }

    public static final int encodeImpl(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2, Buffer buffer) throws CharacterCodingException {
        Intrinsics.checkNotNullParameter(charsetEncoder, "");
        Intrinsics.checkNotNullParameter(charSequence, "");
        Intrinsics.checkNotNullParameter(buffer, "");
        CharBuffer charBufferWrap = CharBuffer.wrap(charSequence, i, i2);
        int iRemaining = charBufferWrap.remaining();
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        ByteBuffer byteBufferM1603sliceSK3TCg8 = Memory.m1603sliceSK3TCg8(memory, writePosition, limit);
        CoderResult coderResultEncode = charsetEncoder.encode(charBufferWrap, byteBufferM1603sliceSK3TCg8, false);
        Intrinsics.checkNotNullExpressionValue(coderResultEncode, "");
        if (coderResultEncode.isMalformed() || coderResultEncode.isUnmappable()) {
            throwExceptionWrapped(coderResultEncode);
        }
        if (byteBufferM1603sliceSK3TCg8.limit() != limit) {
            throw new IllegalStateException("Buffer's limit change is not allowed".toString());
        }
        buffer.commitWritten(byteBufferM1603sliceSK3TCg8.position());
        return iRemaining - charBufferWrap.remaining();
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x01d9, code lost:
    
        r21 = r4;
        r23 = r5;
        r12 = 0;
        r9 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [io.ktor.utils.io.core.internal.ChunkBuffer] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [io.ktor.utils.io.core.Buffer, io.ktor.utils.io.core.internal.ChunkBuffer] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v3, types: [int] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void encodeUTF8(java.nio.charset.CharsetEncoder r24, io.ktor.utils.io.core.ByteReadPacket r25, io.ktor.utils.io.core.Output r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 658
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.charsets.CharsetJVMKt.encodeUTF8(java.nio.charset.CharsetEncoder, io.ktor.utils.io.core.ByteReadPacket, io.ktor.utils.io.core.Output):void");
    }

    public static final Charset getCharset(CharsetDecoder charsetDecoder) {
        Intrinsics.checkNotNullParameter(charsetDecoder, "");
        Charset charset = charsetDecoder.charset();
        Intrinsics.checkNotNull(charset);
        return charset;
    }

    public static final int decode(CharsetDecoder charsetDecoder, Input input, Appendable appendable, int i) {
        CoderResult coderResultDecode;
        ChunkBuffer chunkBuffer;
        ChunkBuffer chunkBufferPrepareReadNextHead;
        Intrinsics.checkNotNullParameter(charsetDecoder, "");
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(appendable, "");
        CharBuffer charBufferAllocate = CharBuffer.allocate(8192);
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        int iRemaining = 0;
        if (chunkBufferM1863prepareReadFirstHead != null) {
            int i2 = 1;
            int i3 = 1;
            int iRemaining2 = 0;
            while (true) {
                try {
                    int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
                    if (writePosition >= i2) {
                        try {
                            ChunkBuffer chunkBuffer2 = chunkBufferM1863prepareReadFirstHead;
                            int i4 = i - iRemaining2;
                            if (i4 == 0) {
                                i2 = 0;
                            } else {
                                ByteBuffer memory = chunkBuffer2.getMemory();
                                int readPosition = chunkBuffer2.getReadPosition();
                                int writePosition2 = chunkBuffer2.getWritePosition() - readPosition;
                                ByteBuffer byteBufferM1603sliceSK3TCg8 = Memory.m1603sliceSK3TCg8(memory, readPosition, writePosition2);
                                charBufferAllocate.clear();
                                if (i4 < 8192) {
                                    charBufferAllocate.limit(i4);
                                }
                                CoderResult coderResultDecode2 = charsetDecoder.decode(byteBufferM1603sliceSK3TCg8, charBufferAllocate, false);
                                charBufferAllocate.flip();
                                iRemaining2 += charBufferAllocate.remaining();
                                appendable.append(charBufferAllocate);
                                Intrinsics.checkNotNullExpressionValue(coderResultDecode2, "");
                                if (coderResultDecode2.isMalformed() || coderResultDecode2.isUnmappable()) {
                                    throwExceptionWrapped(coderResultDecode2);
                                }
                                i3 = (coderResultDecode2.isUnderflow() && byteBufferM1603sliceSK3TCg8.hasRemaining()) ? i3 + 1 : 1;
                                if (byteBufferM1603sliceSK3TCg8.limit() != writePosition2) {
                                    throw new IllegalStateException("Buffer's limit change is not allowed".toString());
                                }
                                chunkBuffer2.discardExact(byteBufferM1603sliceSK3TCg8.position());
                                i2 = i3;
                            }
                            writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
                        } finally {
                            chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                            chunkBuffer.getWritePosition();
                            chunkBuffer.getReadPosition();
                        }
                    }
                    if (writePosition == 0) {
                        try {
                            chunkBufferPrepareReadNextHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else if (writePosition >= i2) {
                        ChunkBuffer chunkBuffer3 = chunkBufferM1863prepareReadFirstHead;
                        if (chunkBuffer3.getCapacity() - chunkBuffer3.getLimit() < 8) {
                            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i2);
                        } else {
                            chunkBufferPrepareReadNextHead = chunkBufferM1863prepareReadFirstHead;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i2);
                    }
                    if (chunkBufferPrepareReadNextHead == null) {
                        break;
                    }
                    if (i2 <= 0) {
                        iRemaining = 1;
                        chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                        break;
                    }
                    chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (iRemaining != 0) {
                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            }
            iRemaining = iRemaining2;
        }
        do {
            charBufferAllocate.clear();
            int i5 = i - iRemaining;
            if (i5 == 0) {
                break;
            }
            if (i5 < 8192) {
                charBufferAllocate.limit(i5);
            }
            coderResultDecode = charsetDecoder.decode(EmptyByteBuffer, charBufferAllocate, true);
            charBufferAllocate.flip();
            iRemaining += charBufferAllocate.remaining();
            appendable.append(charBufferAllocate);
            Intrinsics.checkNotNullExpressionValue(coderResultDecode, "");
            if (coderResultDecode.isUnmappable() || coderResultDecode.isMalformed()) {
                throwExceptionWrapped(coderResultDecode);
            }
        } while (coderResultDecode.isOverflow());
        return iRemaining;
    }

    public static final String decodeExactBytes(CharsetDecoder charsetDecoder, Input input, int i) throws EOFException {
        Intrinsics.checkNotNullParameter(charsetDecoder, "");
        Intrinsics.checkNotNullParameter(input, "");
        if (i == 0) {
            return "";
        }
        if (input instanceof AbstractInput) {
            AbstractInput abstractInput = (AbstractInput) input;
            if (abstractInput.getHeadEndExclusive() - abstractInput.getHeadPosition() >= i) {
                if (abstractInput.m1739getHeadMemorySK3TCg8().hasArray()) {
                    ByteBuffer byteBufferM1739getHeadMemorySK3TCg8 = abstractInput.m1739getHeadMemorySK3TCg8();
                    byte[] bArrArray = byteBufferM1739getHeadMemorySK3TCg8.array();
                    Intrinsics.checkNotNullExpressionValue(bArrArray, "");
                    int iArrayOffset = byteBufferM1739getHeadMemorySK3TCg8.arrayOffset();
                    int iPosition = byteBufferM1739getHeadMemorySK3TCg8.position();
                    int readPosition = abstractInput.getHead().getReadPosition();
                    Charset charset = charsetDecoder.charset();
                    Intrinsics.checkNotNullExpressionValue(charset, "");
                    String str = new String(bArrArray, iArrayOffset + iPosition + readPosition, i, charset);
                    abstractInput.discardExact(i);
                    return str;
                }
                return decodeImplByteBuffer(charsetDecoder, abstractInput, i);
            }
        }
        return decodeImplSlow(charsetDecoder, input, i);
    }

    private static final String decodeImplByteBuffer(CharsetDecoder charsetDecoder, AbstractInput abstractInput, int i) throws CharacterCodingException, EOFException {
        CharBuffer charBufferAllocate = CharBuffer.allocate(i);
        ByteBuffer byteBufferM1603sliceSK3TCg8 = Memory.m1603sliceSK3TCg8(abstractInput.m1739getHeadMemorySK3TCg8(), abstractInput.getHead().getReadPosition(), i);
        CoderResult coderResultDecode = charsetDecoder.decode(byteBufferM1603sliceSK3TCg8, charBufferAllocate, true);
        Intrinsics.checkNotNullExpressionValue(coderResultDecode, "");
        if (coderResultDecode.isMalformed() || coderResultDecode.isUnmappable()) {
            throwExceptionWrapped(coderResultDecode);
        }
        charBufferAllocate.flip();
        abstractInput.discardExact(byteBufferM1603sliceSK3TCg8.position());
        String string = charBufferAllocate.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    private static final String decodeImplSlow(CharsetDecoder charsetDecoder, Input input, int i) throws Throwable {
        int iPosition;
        boolean z;
        ChunkBuffer chunkBuffer;
        int writePosition;
        ChunkBuffer chunkBufferPrepareReadNextHead;
        boolean z2;
        CharBuffer charBufferAllocate = CharBuffer.allocate(i);
        boolean z3 = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            iPosition = i;
            int i2 = 1;
            int i3 = 1;
            boolean z4 = false;
            while (true) {
                try {
                    writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
                } catch (Throwable th) {
                    th = th;
                }
                if (writePosition >= i2) {
                    try {
                        ChunkBuffer chunkBuffer2 = chunkBufferM1863prepareReadFirstHead;
                        if (charBufferAllocate.hasRemaining() && iPosition != 0) {
                            ByteBuffer memory = chunkBuffer2.getMemory();
                            int readPosition = chunkBuffer2.getReadPosition();
                            int writePosition2 = chunkBuffer2.getWritePosition() - readPosition;
                            ByteBuffer byteBufferM1603sliceSK3TCg8 = Memory.m1603sliceSK3TCg8(memory, readPosition, writePosition2);
                            int iLimit = byteBufferM1603sliceSK3TCg8.limit();
                            int iPosition2 = byteBufferM1603sliceSK3TCg8.position();
                            boolean z5 = iLimit - iPosition2 >= iPosition;
                            if (z5) {
                                byteBufferM1603sliceSK3TCg8.limit(iPosition2 + iPosition);
                            }
                            CoderResult coderResultDecode = charsetDecoder.decode(byteBufferM1603sliceSK3TCg8, charBufferAllocate, z5);
                            Intrinsics.checkNotNullExpressionValue(coderResultDecode, "");
                            if (coderResultDecode.isMalformed() || coderResultDecode.isUnmappable()) {
                                throwExceptionWrapped(coderResultDecode);
                            }
                            i3 = (coderResultDecode.isUnderflow() && byteBufferM1603sliceSK3TCg8.hasRemaining()) ? i3 + 1 : 1;
                            byteBufferM1603sliceSK3TCg8.limit(iLimit);
                            iPosition -= byteBufferM1603sliceSK3TCg8.position() - iPosition2;
                            if (byteBufferM1603sliceSK3TCg8.limit() != writePosition2) {
                                throw new IllegalStateException("Buffer's limit change is not allowed".toString());
                            }
                            chunkBuffer2.discardExact(byteBufferM1603sliceSK3TCg8.position());
                            i2 = i3;
                            z4 = z5;
                            th = th;
                            if (z3) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                        i2 = 0;
                        ChunkBuffer chunkBuffer3 = chunkBufferM1863prepareReadFirstHead;
                        writePosition = chunkBuffer3.getWritePosition() - chunkBuffer3.getReadPosition();
                    } finally {
                    }
                }
                if (writePosition == 0) {
                    try {
                        chunkBufferPrepareReadNextHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                    } catch (Throwable th2) {
                        th = th2;
                        z3 = false;
                    }
                } else if (writePosition >= i2) {
                    ChunkBuffer chunkBuffer4 = chunkBufferM1863prepareReadFirstHead;
                    if (chunkBuffer4.getCapacity() - chunkBuffer4.getLimit() < 8) {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i2);
                    } else {
                        chunkBufferPrepareReadNextHead = chunkBufferM1863prepareReadFirstHead;
                    }
                } else {
                    UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                    chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i2);
                }
                if (chunkBufferPrepareReadNextHead == null) {
                    z2 = false;
                    break;
                }
                chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                if (i2 <= 0) {
                    z2 = true;
                    break;
                }
            }
            if (z2) {
                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            }
            z = z4;
        } else {
            iPosition = i;
            z = false;
        }
        if (charBufferAllocate.hasRemaining() && !z) {
            CoderResult coderResultDecode2 = charsetDecoder.decode(EmptyByteBuffer, charBufferAllocate, true);
            Intrinsics.checkNotNullExpressionValue(coderResultDecode2, "");
            if (coderResultDecode2.isMalformed() || coderResultDecode2.isUnmappable()) {
                throwExceptionWrapped(coderResultDecode2);
            }
        }
        if (iPosition > 0) {
            StringBuilder sb = new StringBuilder("Not enough bytes available: had only ");
            sb.append(i - iPosition);
            sb.append(" instead of ");
            sb.append(i);
            throw new EOFException(sb.toString());
        }
        if (iPosition < 0) {
            throw new AssertionError("remainingInputBytes < 0");
        }
        charBufferAllocate.flip();
        String string = charBufferAllocate.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    private static final void throwExceptionWrapped(CoderResult coderResult) throws CharacterCodingException {
        try {
            coderResult.throwException();
        } catch (java.nio.charset.MalformedInputException e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Failed to decode bytes";
            }
            Intrinsics.checkNotNullExpressionValue(message, "");
            throw new MalformedInputException(message);
        }
    }

    static {
        CharBuffer charBufferAllocate = CharBuffer.allocate(0);
        Intrinsics.checkNotNull(charBufferAllocate);
        EmptyCharBuffer = charBufferAllocate;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(0);
        Intrinsics.checkNotNull(byteBufferAllocate);
        EmptyByteBuffer = byteBufferAllocate;
    }

    public static final boolean encodeComplete(CharsetEncoder charsetEncoder, Buffer buffer) throws CharacterCodingException {
        Intrinsics.checkNotNullParameter(charsetEncoder, "");
        Intrinsics.checkNotNullParameter(buffer, "");
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        ByteBuffer byteBufferM1603sliceSK3TCg8 = Memory.m1603sliceSK3TCg8(memory, writePosition, limit);
        CoderResult coderResultEncode = charsetEncoder.encode(EmptyCharBuffer, byteBufferM1603sliceSK3TCg8, true);
        Intrinsics.checkNotNullExpressionValue(coderResultEncode, "");
        if (coderResultEncode.isMalformed() || coderResultEncode.isUnmappable()) {
            throwExceptionWrapped(coderResultEncode);
        }
        boolean zIsUnderflow = coderResultEncode.isUnderflow();
        if (byteBufferM1603sliceSK3TCg8.limit() != limit) {
            throw new IllegalStateException("Buffer's limit change is not allowed".toString());
        }
        buffer.commitWritten(byteBufferM1603sliceSK3TCg8.position());
        return zIsUnderflow;
    }

    public static final int decodeBuffer(CharsetDecoder charsetDecoder, Buffer buffer, Appendable appendable, boolean z, int i) {
        Intrinsics.checkNotNullParameter(charsetDecoder, "");
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(appendable, "");
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        int writePosition = buffer.getWritePosition() - readPosition;
        ByteBuffer byteBufferM1603sliceSK3TCg8 = Memory.m1603sliceSK3TCg8(memory, readPosition, writePosition);
        ChunkBuffer chunkBufferBorrow = ChunkBuffer.INSTANCE.getPool().borrow();
        CharBuffer charBufferAsCharBuffer = chunkBufferBorrow.getMemory().asCharBuffer();
        Intrinsics.checkNotNull(charBufferAsCharBuffer);
        int i2 = 0;
        while (byteBufferM1603sliceSK3TCg8.hasRemaining() && i2 < i) {
            try {
                int iMin = Math.min(charBufferAsCharBuffer.capacity(), i - i2);
                charBufferAsCharBuffer.clear();
                charBufferAsCharBuffer.limit(iMin);
                CoderResult coderResultDecode = charsetDecoder.decode(byteBufferM1603sliceSK3TCg8, charBufferAsCharBuffer, z);
                Intrinsics.checkNotNullExpressionValue(coderResultDecode, "");
                if (coderResultDecode.isMalformed() || coderResultDecode.isUnmappable()) {
                    throwExceptionWrapped(coderResultDecode);
                }
                i2 += iMin;
            } catch (Throwable th) {
                chunkBufferBorrow.release(ChunkBuffer.INSTANCE.getPool());
                throw th;
            }
        }
        chunkBufferBorrow.release(ChunkBuffer.INSTANCE.getPool());
        if (byteBufferM1603sliceSK3TCg8.limit() != writePosition) {
            throw new IllegalStateException("Buffer's limit change is not allowed".toString());
        }
        buffer.discardExact(byteBufferM1603sliceSK3TCg8.position());
        return i2;
    }

    public static /* synthetic */ byte[] encodeToByteArray$default(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = charSequence.length();
        }
        return encodeToByteArray(charsetEncoder, charSequence, i, i2);
    }

    public static /* synthetic */ int decodeBuffer$default(CharsetDecoder charsetDecoder, Buffer buffer, Appendable appendable, boolean z, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = Integer.MAX_VALUE;
        }
        return decodeBuffer(charsetDecoder, buffer, appendable, z, i);
    }
}
