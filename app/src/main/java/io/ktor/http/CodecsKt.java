package io.ktor.http;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.core.JsonPointer;
import com.google.common.base.Ascii;
import io.ktor.http.auth.HttpAuthHeader;
import io.ktor.util.date.GMTDateParser;
import io.ktor.utils.io.charsets.EncodingKt;
import io.ktor.utils.io.core.ByteReadPacket;
import io.ktor.utils.io.core.Input;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.UnsafeKt;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.CharRange;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.Typography;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0010\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a?\u0010\u0012\u001a\u00020\u0011*\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a7\u0010\u0014\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a3\u0010\u0016\u001a\u00020\u0011*\u00020\u00112\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\f\b\u0002\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f¢\u0006\u0004\b\u0016\u0010\u0017\u001a=\u0010\u0018\u001a\u00020\u0011*\u00020\u00112\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\f2\f\b\u0002\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f¢\u0006\u0004\b\u0018\u0010\u0015\u001a\u0011\u0010\u0019\u001a\u00020\u0011*\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001c\u001a\u00020\u0011*\u00020\u00112\b\b\u0002\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001e\u001a\u00020\u0011*\u00020\u0011H\u0000¢\u0006\u0004\b\u001e\u0010\u001a\u001a\u0011\u0010\u001f\u001a\u00020\u0011*\u00020\u0011¢\u0006\u0004\b\u001f\u0010\u001a\u001a3\u0010!\u001a\u00020\u0011*\u00020\u00112\b\b\u0002\u0010 \u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\f2\f\b\u0002\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f¢\u0006\u0004\b!\u0010\"\u001a'\u0010(\u001a\u00020&*\u00020#2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$H\u0002¢\u0006\u0004\b(\u0010)\u001a\u0013\u0010*\u001a\u00020\u0011*\u00020%H\u0002¢\u0006\u0004\b*\u0010+\" \u0010-\u001a\b\u0012\u0004\u0012\u00020\u00000,8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b-\u0010.\u0012\u0004\b/\u00100\" \u00102\u001a\b\u0012\u0004\u0012\u00020\u0000018\u0001X\u0080\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105\" \u00106\u001a\b\u0012\u0004\u0012\u00020%0,8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b6\u0010.\u0012\u0004\b7\u00100\" \u00108\u001a\b\u0012\u0004\u0012\u00020\u0000018\u0001X\u0080\u0004¢\u0006\f\n\u0004\b8\u00103\u001a\u0004\b9\u00105\" \u0010:\u001a\b\u0012\u0004\u0012\u00020%0,8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b:\u0010.\u0012\u0004\b;\u00100\" \u0010<\u001a\b\u0012\u0004\u0012\u00020\u00000,8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b<\u0010.\u0012\u0004\b=\u00100\" \u0010>\u001a\b\u0012\u0004\u0012\u00020%0,8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b>\u0010.\u0012\u0004\b?\u00100\" \u0010@\u001a\b\u0012\u0004\u0012\u00020\u00000,8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b@\u0010.\u0012\u0004\bA\u00100"}, d2 = {"", "c2", "", "charToHexDigit", "(C)I", "digit", "hexDigitToChar", "(I)C", "", "start", TtmlNode.END, "prefixEnd", "", "plusIsSpace", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/FlutterError;", HttpAuthHeader.Parameters.Charset, "", "decodeImpl", "(Ljava/lang/CharSequence;IIIZLjava/nio/charset/Charset;)Ljava/lang/String;", "decodeScan", "(Ljava/lang/String;IIZLjava/nio/charset/Charset;)Ljava/lang/String;", "decodeURLPart", "(Ljava/lang/String;IILjava/nio/charset/Charset;)Ljava/lang/String;", "decodeURLQueryComponent", "encodeOAuth", "(Ljava/lang/String;)Ljava/lang/String;", "spaceToPlus", "encodeURLParameter", "(Ljava/lang/String;Z)Ljava/lang/String;", "encodeURLParameterValue", "encodeURLPath", "encodeFull", "encodeURLQueryComponent", "(Ljava/lang/String;ZZLjava/nio/charset/Charset;)Ljava/lang/String;", "Lio/ktor/utils/io/core/ByteReadPacket;", "Lkotlin/Function1;", "", "", "block", "forEach", "(Lio/ktor/utils/io/core/ByteReadPacket;Lkotlin/jvm/functions/Function1;)V", "percentEncode", "(B)Ljava/lang/String;", "", "HEX_ALPHABET", "Ljava/util/List;", "getHEX_ALPHABET$annotations", "()V", "", "LETTERS_AND_NUMBERS", "Ljava/util/Set;", "getLETTERS_AND_NUMBERS", "()Ljava/util/Set;", "OAUTH_SYMBOLS", "getOAUTH_SYMBOLS$annotations", "TOKENS", "getTOKENS", "URL_ALPHABET", "getURL_ALPHABET$annotations", "URL_ALPHABET_CHARS", "getURL_ALPHABET_CHARS$annotations", "URL_PROTOCOL_PART", "getURL_PROTOCOL_PART$annotations", "VALID_PATH_PART", "getVALID_PATH_PART$annotations"}, k = 2, mv = {1, 4, 1})
public final class CodecsKt {
    private static final List<Character> HEX_ALPHABET;
    private static final Set<Character> LETTERS_AND_NUMBERS;
    private static final List<Byte> OAUTH_SYMBOLS;
    private static final Set<Character> TOKENS;
    private static final List<Byte> URL_ALPHABET;
    private static final List<Character> URL_ALPHABET_CHARS;
    private static final List<Byte> URL_PROTOCOL_PART;
    private static final List<Character> VALID_PATH_PART;

    private static final int charToHexDigit(char c) {
        if ('0' <= c && '9' >= c) {
            return c - '0';
        }
        if ('A' <= c && 'F' >= c) {
            return c - '7';
        }
        if ('a' > c || 'f' < c) {
            return -1;
        }
        return c - 'W';
    }

    private static /* synthetic */ void getHEX_ALPHABET$annotations() {
    }

    private static /* synthetic */ void getOAUTH_SYMBOLS$annotations() {
    }

    private static /* synthetic */ void getURL_ALPHABET$annotations() {
    }

    private static /* synthetic */ void getURL_ALPHABET_CHARS$annotations() {
    }

    private static /* synthetic */ void getURL_PROTOCOL_PART$annotations() {
    }

    private static /* synthetic */ void getVALID_PATH_PART$annotations() {
    }

    private static final char hexDigitToChar(int i) {
        return (char) ((i < 0 || 9 < i) ? ((char) (i + 65)) - '\n' : i + 48);
    }

    static {
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Iterable) new CharRange('a', GMTDateParser.ZONE), (Iterable) new CharRange('A', Matrix.MATRIX_TYPE_ZERO)), (Iterable) new CharRange('0', '9'));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
        Iterator it = listPlus.iterator();
        while (it.hasNext()) {
            arrayList.add(Byte.valueOf((byte) ((Character) it.next()).charValue()));
        }
        URL_ALPHABET = arrayList;
        URL_ALPHABET_CHARS = CollectionsKt.plus((Collection) CollectionsKt.plus((Iterable) new CharRange('a', GMTDateParser.ZONE), (Iterable) new CharRange('A', Matrix.MATRIX_TYPE_ZERO)), (Iterable) new CharRange('0', '9'));
        HEX_ALPHABET = CollectionsKt.plus((Collection) CollectionsKt.plus((Iterable) new CharRange('a', 'f'), (Iterable) new CharRange('A', 'F')), (Iterable) new CharRange('0', '9'));
        List listListOf = CollectionsKt.listOf((Object[]) new Character[]{':', Character.valueOf(JsonPointer.SEPARATOR), '?', '#', '[', ']', '@', '!', Character.valueOf(Typography.dollar), Character.valueOf(Typography.amp), '\'', '(', ')', Character.valueOf(GMTDateParser.ANY), ',', ';', '=', '-', '.', '_', '~', '+'});
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it2 = listListOf.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Byte.valueOf((byte) ((Character) it2.next()).charValue()));
        }
        URL_PROTOCOL_PART = arrayList2;
        VALID_PATH_PART = CollectionsKt.listOf((Object[]) new Character[]{':', '@', '!', Character.valueOf(Typography.dollar), Character.valueOf(Typography.amp), '\'', '(', ')', Character.valueOf(GMTDateParser.ANY), '+', ',', ';', '=', '-', '.', '_', '~'});
        List listListOf2 = CollectionsKt.listOf((Object[]) new Character[]{'-', '.', '_', '~'});
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf2, 10));
        Iterator it3 = listListOf2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Byte.valueOf((byte) ((Character) it3.next()).charValue()));
        }
        OAUTH_SYMBOLS = arrayList3;
        Set<Character> setPlus = SetsKt.plus(SetsKt.plus(CollectionsKt.toSet(new CharRange('a', GMTDateParser.ZONE)), (Iterable) CollectionsKt.toSet(new CharRange('A', Matrix.MATRIX_TYPE_ZERO))), (Iterable) CollectionsKt.toSet(new CharRange('0', '9')));
        LETTERS_AND_NUMBERS = setPlus;
        TOKENS = SetsKt.plus(SetsKt.setOf((Object[]) new Character[]{'!', '#', '%', Character.valueOf(Typography.amp), '\'', Character.valueOf(GMTDateParser.ANY), '+', '-', '.', '^', '_', '`', '|', '~'}), (Iterable) setPlus);
    }

    public static /* synthetic */ String encodeURLQueryComponent$default(String str, boolean z, boolean z2, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            charset = Charsets.UTF_8;
        }
        return encodeURLQueryComponent(str, z, z2, charset);
    }

    public static final String encodeURLQueryComponent(final String str, final boolean z, final boolean z2, final Charset charset) throws Throwable {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(charset, "");
        final StringBuilder sb = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder, "");
        forEach(EncodingKt.encode$default(charsetEncoderNewEncoder, str, 0, 0, 6, null), new Function1<Byte, Unit>() { // from class: io.ktor.http.CodecsKt$encodeURLQueryComponent$$inlined$buildString$lambda$1
            public final void invoke(byte b) {
                if (b == 32) {
                    if (z2) {
                        sb.append('+');
                        return;
                    } else {
                        sb.append("%20");
                        return;
                    }
                }
                if (!CodecsKt.URL_ALPHABET.contains(Byte.valueOf(b)) && (z || !CodecsKt.URL_PROTOCOL_PART.contains(Byte.valueOf(b)))) {
                    sb.append(CodecsKt.percentEncode(b));
                } else {
                    sb.append((char) b);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Byte b) {
                invoke(b.byteValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public static final String encodeURLPath(String str) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(str, "");
        final StringBuilder sb = new StringBuilder();
        Charset charset = Charsets.UTF_8;
        int i2 = 0;
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '/' || URL_ALPHABET_CHARS.contains(Character.valueOf(cCharAt)) || VALID_PATH_PART.contains(Character.valueOf(cCharAt))) {
                sb.append(cCharAt);
                i2++;
            } else {
                if (cCharAt == '%' && (i = i2 + 2) < str.length()) {
                    List<Character> list = HEX_ALPHABET;
                    int i3 = i2 + 1;
                    if (list.contains(Character.valueOf(str.charAt(i3))) && list.contains(Character.valueOf(str.charAt(i)))) {
                        sb.append(cCharAt);
                        sb.append(str.charAt(i3));
                        sb.append(str.charAt(i));
                        i2 += 3;
                    }
                }
                int i4 = CharsKt.isSurrogate(cCharAt) ? 2 : 1;
                CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
                Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder, "");
                int i5 = i4 + i2;
                forEach(EncodingKt.encode(charsetEncoderNewEncoder, str, i2, i5), new Function1<Byte, Unit>() { // from class: io.ktor.http.CodecsKt$encodeURLPath$1$1
                    public final void invoke(byte b) {
                        sb.append(CodecsKt.percentEncode(b));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Byte b) {
                        invoke(b.byteValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                });
                i2 = i5;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public static final String encodeOAuth(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return encodeURLParameter$default(str, false, 1, null);
    }

    public static /* synthetic */ String encodeURLParameter$default(String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return encodeURLParameter(str, z);
    }

    public static final String encodeURLParameter(final String str, final boolean z) throws Throwable {
        Intrinsics.checkNotNullParameter(str, "");
        final StringBuilder sb = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = Charsets.UTF_8.newEncoder();
        Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder, "");
        forEach(EncodingKt.encode$default(charsetEncoderNewEncoder, str, 0, 0, 6, null), new Function1<Byte, Unit>() { // from class: io.ktor.http.CodecsKt$encodeURLParameter$$inlined$buildString$lambda$1
            public final void invoke(byte b) {
                if (CodecsKt.URL_ALPHABET.contains(Byte.valueOf(b)) || CodecsKt.OAUTH_SYMBOLS.contains(Byte.valueOf(b))) {
                    sb.append((char) b);
                } else if (!z || b != 32) {
                    sb.append(CodecsKt.percentEncode(b));
                } else {
                    sb.append('+');
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Byte b) {
                invoke(b.byteValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public static final String encodeURLParameterValue(String str) throws Throwable {
        Intrinsics.checkNotNullParameter(str, "");
        final StringBuilder sb = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = Charsets.UTF_8.newEncoder();
        Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder, "");
        forEach(EncodingKt.encode$default(charsetEncoderNewEncoder, str, 0, 0, 6, null), new Function1<Byte, Unit>() { // from class: io.ktor.http.CodecsKt$encodeURLParameterValue$1$1
            public final void invoke(byte b) {
                if (CodecsKt.URL_ALPHABET.contains(Byte.valueOf(b)) || CodecsKt.OAUTH_SYMBOLS.contains(Byte.valueOf(b)) || b == 61) {
                    sb.append((char) b);
                } else if (b != 32) {
                    sb.append(CodecsKt.percentEncode(b));
                } else {
                    sb.append('+');
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Byte b) {
                invoke(b.byteValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public static /* synthetic */ String decodeURLQueryComponent$default(String str, int i, int i2, boolean z, Charset charset, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            charset = Charsets.UTF_8;
        }
        return decodeURLQueryComponent(str, i, i2, z, charset);
    }

    public static final String decodeURLQueryComponent(String str, int i, int i2, boolean z, Charset charset) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(charset, "");
        return decodeScan(str, i, i2, z, charset);
    }

    public static /* synthetic */ String decodeURLPart$default(String str, int i, int i2, Charset charset, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            charset = Charsets.UTF_8;
        }
        return decodeURLPart(str, i, i2, charset);
    }

    public static final String decodeURLPart(String str, int i, int i2, Charset charset) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(charset, "");
        return decodeScan(str, i, i2, false, charset);
    }

    private static final String decodeScan(String str, int i, int i2, boolean z, Charset charset) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (z && cCharAt == '+')) {
                return decodeImpl(str, i, i2, i3, z, charset);
            }
        }
        if (i == 0 && i2 == str.length()) {
            return str.toString();
        }
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(i, i2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "");
        return strSubstring;
    }

    private static final String decodeImpl(CharSequence charSequence, int i, int i2, int i3, boolean z, Charset charset) throws URLDecodeException {
        int i4 = i2 - i;
        if (i4 > 255) {
            i4 /= 3;
        }
        StringBuilder sb = new StringBuilder(i4);
        if (i3 > i) {
            sb.append(charSequence, i, i3);
        }
        byte[] bArr = null;
        while (i3 < i2) {
            char cCharAt = charSequence.charAt(i3);
            if (z && cCharAt == '+') {
                sb.append(' ');
            } else if (cCharAt == '%') {
                if (bArr == null) {
                    bArr = new byte[(i2 - i3) / 3];
                }
                int i5 = 0;
                while (i3 < i2 && charSequence.charAt(i3) == '%') {
                    int i6 = i3 + 2;
                    if (i6 >= i2) {
                        StringBuilder sb2 = new StringBuilder("Incomplete trailing HEX escape: ");
                        sb2.append(charSequence.subSequence(i3, charSequence.length()).toString());
                        sb2.append(", in ");
                        sb2.append(charSequence);
                        sb2.append(" at ");
                        sb2.append(i3);
                        throw new URLDecodeException(sb2.toString());
                    }
                    int i7 = i3 + 1;
                    int iCharToHexDigit = charToHexDigit(charSequence.charAt(i7));
                    int iCharToHexDigit2 = charToHexDigit(charSequence.charAt(i6));
                    if (iCharToHexDigit == -1 || iCharToHexDigit2 == -1) {
                        StringBuilder sb3 = new StringBuilder("Wrong HEX escape: %");
                        sb3.append(charSequence.charAt(i7));
                        sb3.append(charSequence.charAt(i6));
                        sb3.append(", in ");
                        sb3.append(charSequence);
                        sb3.append(", at ");
                        sb3.append(i3);
                        throw new URLDecodeException(sb3.toString());
                    }
                    bArr[i5] = (byte) ((iCharToHexDigit * 16) + iCharToHexDigit2);
                    i3 += 3;
                    i5++;
                }
                sb.append(new String(bArr, 0, i5, charset));
            } else {
                sb.append(cCharAt);
            }
            i3++;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public static final String percentEncode(byte b) {
        StringBuilder sb = new StringBuilder(3);
        sb.append('%');
        sb.append(hexDigitToChar((b & 255) >> 4));
        sb.append(hexDigitToChar(b & Ascii.SI));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    private static final void forEach(ByteReadPacket byteReadPacket, Function1<? super Byte, Unit> function1) throws Throwable {
        ByteReadPacket byteReadPacket2 = byteReadPacket;
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead((Input) byteReadPacket2, 1);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            do {
                try {
                    ChunkBuffer chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                    while (chunkBuffer.getWritePosition() > chunkBuffer.getReadPosition()) {
                        function1.invoke(Byte.valueOf(chunkBuffer.readByte()));
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    chunkBufferM1863prepareReadFirstHead = UnsafeKt.prepareReadNextHead(byteReadPacket2, chunkBufferM1863prepareReadFirstHead);
                } catch (Throwable th2) {
                    th = th2;
                    z = false;
                    if (z) {
                        UnsafeKt.completeReadHead(byteReadPacket2, chunkBufferM1863prepareReadFirstHead);
                    }
                    throw th;
                }
            } while (chunkBufferM1863prepareReadFirstHead != null);
        }
    }

    public static final Set<Character> getTOKENS() {
        return TOKENS;
    }

    public static final Set<Character> getLETTERS_AND_NUMBERS() {
        return LETTERS_AND_NUMBERS;
    }
}
