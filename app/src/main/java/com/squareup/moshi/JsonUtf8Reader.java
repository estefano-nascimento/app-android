package com.squareup.moshi;

import com.google.maps.android.BuildConfig;
import com.squareup.moshi.JsonReader;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigDecimal;
import javax.annotation.Nullable;
import kotlin.text.Charsets;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
final class JsonUtf8Reader extends JsonReader {
    private static final long MIN_INCOMPLETE_INTEGER = -922337203685477580L;
    private static final int NUMBER_CHAR_DECIMAL = 3;
    private static final int NUMBER_CHAR_DIGIT = 2;
    private static final int NUMBER_CHAR_EXP_DIGIT = 7;
    private static final int NUMBER_CHAR_EXP_E = 5;
    private static final int NUMBER_CHAR_EXP_SIGN = 6;
    private static final int NUMBER_CHAR_FRACTION_DIGIT = 4;
    private static final int NUMBER_CHAR_NONE = 0;
    private static final int NUMBER_CHAR_SIGN = 1;
    private static final int PEEKED_BEGIN_ARRAY = 3;
    private static final int PEEKED_BEGIN_OBJECT = 1;
    private static final int PEEKED_BUFFERED = 11;
    private static final int PEEKED_BUFFERED_NAME = 15;
    private static final int PEEKED_DOUBLE_QUOTED = 9;
    private static final int PEEKED_DOUBLE_QUOTED_NAME = 13;
    private static final int PEEKED_END_ARRAY = 4;
    private static final int PEEKED_END_OBJECT = 2;
    private static final int PEEKED_EOF = 18;
    private static final int PEEKED_FALSE = 6;
    private static final int PEEKED_LONG = 16;
    private static final int PEEKED_NONE = 0;
    private static final int PEEKED_NULL = 7;
    private static final int PEEKED_NUMBER = 17;
    private static final int PEEKED_SINGLE_QUOTED = 8;
    private static final int PEEKED_SINGLE_QUOTED_NAME = 12;
    private static final int PEEKED_TRUE = 5;
    private static final int PEEKED_UNQUOTED = 10;
    private static final int PEEKED_UNQUOTED_NAME = 14;
    private final Buffer buffer;
    private int peeked;
    private long peekedLong;
    private int peekedNumberLength;

    @Nullable
    private String peekedString;
    private final BufferedSource source;

    @Nullable
    private JsonValueSource valueSource;
    private static final ByteString SINGLE_QUOTE_OR_SLASH = ByteString.ColorUtilsCompanion("'\\");
    private static final ByteString DOUBLE_QUOTE_OR_SLASH = ByteString.ColorUtilsCompanion("\"\\");
    private static final ByteString UNQUOTED_STRING_TERMINALS = ByteString.ColorUtilsCompanion("{}[]:, \n\t\r\f/\\;#=");
    private static final ByteString LINEFEED_OR_CARRIAGE_RETURN = ByteString.ColorUtilsCompanion("\n\r");
    private static final ByteString CLOSING_BLOCK_COMMENT = ByteString.ColorUtilsCompanion("*/");

    JsonUtf8Reader(BufferedSource bufferedSource) {
        this.peeked = 0;
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.source = bufferedSource;
        this.buffer = bufferedSource.getIsEnabledMessage();
        pushScope(6);
    }

    JsonUtf8Reader(JsonUtf8Reader jsonUtf8Reader) {
        super(jsonUtf8Reader);
        this.peeked = 0;
        BufferedSource bufferedSourceToggleMessageCompanion = jsonUtf8Reader.source.ToggleMessageCompanion();
        this.source = bufferedSourceToggleMessageCompanion;
        this.buffer = bufferedSourceToggleMessageCompanion.getIsEnabledMessage();
        this.peeked = jsonUtf8Reader.peeked;
        this.peekedLong = jsonUtf8Reader.peekedLong;
        this.peekedNumberLength = jsonUtf8Reader.peekedNumberLength;
        this.peekedString = jsonUtf8Reader.peekedString;
        try {
            bufferedSourceToggleMessageCompanion.Messages_gKt(jsonUtf8Reader.buffer.size);
        } catch (IOException unused) {
            throw new AssertionError();
        }
    }

    @Override // com.squareup.moshi.JsonReader
    public final void beginArray() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 3) {
            pushScope(1);
            this.pathIndices[this.stackSize - 1] = 0;
            this.peeked = 0;
        } else {
            StringBuilder sb = new StringBuilder("Expected BEGIN_ARRAY but was ");
            sb.append(peek());
            sb.append(" at path ");
            sb.append(getPath());
            throw new JsonDataException(sb.toString());
        }
    }

    @Override // com.squareup.moshi.JsonReader
    public final void endArray() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 4) {
            this.stackSize--;
            int[] iArr = this.pathIndices;
            int i = this.stackSize - 1;
            iArr[i] = iArr[i] + 1;
            this.peeked = 0;
            return;
        }
        StringBuilder sb = new StringBuilder("Expected END_ARRAY but was ");
        sb.append(peek());
        sb.append(" at path ");
        sb.append(getPath());
        throw new JsonDataException(sb.toString());
    }

    @Override // com.squareup.moshi.JsonReader
    public final void beginObject() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 1) {
            pushScope(3);
            this.peeked = 0;
        } else {
            StringBuilder sb = new StringBuilder("Expected BEGIN_OBJECT but was ");
            sb.append(peek());
            sb.append(" at path ");
            sb.append(getPath());
            throw new JsonDataException(sb.toString());
        }
    }

    @Override // com.squareup.moshi.JsonReader
    public final void endObject() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 2) {
            this.stackSize--;
            this.pathNames[this.stackSize] = null;
            int[] iArr = this.pathIndices;
            int i = this.stackSize - 1;
            iArr[i] = iArr[i] + 1;
            this.peeked = 0;
            return;
        }
        StringBuilder sb = new StringBuilder("Expected END_OBJECT but was ");
        sb.append(peek());
        sb.append(" at path ");
        sb.append(getPath());
        throw new JsonDataException(sb.toString());
    }

    @Override // com.squareup.moshi.JsonReader
    public final boolean hasNext() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        return (iDoPeek == 2 || iDoPeek == 4 || iDoPeek == 18) ? false : true;
    }

    @Override // com.squareup.moshi.JsonReader
    public final JsonReader.Token peek() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        switch (iDoPeek) {
            case 1:
                return JsonReader.Token.BEGIN_OBJECT;
            case 2:
                return JsonReader.Token.END_OBJECT;
            case 3:
                return JsonReader.Token.BEGIN_ARRAY;
            case 4:
                return JsonReader.Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader.Token.BOOLEAN;
            case 7:
                return JsonReader.Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader.Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader.Token.NAME;
            case 16:
            case 17:
                return JsonReader.Token.NUMBER;
            case 18:
                return JsonReader.Token.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0178, code lost:
    
        if (r3 == 39) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x017c, code lost:
    
        if (r3 == 125) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x017e, code lost:
    
        checkLenient();
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0186, code lost:
    
        if (isLiteral((char) r3) == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0188, code lost:
    
        r16.peeked = 14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x018c, code lost:
    
        return 14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0191, code lost:
    
        throw syntaxError("Expected name");
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0192, code lost:
    
        if (r1 == 5) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0194, code lost:
    
        r16.buffer.Messages_gKt();
        r16.peeked = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x019c, code lost:
    
        return 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01a1, code lost:
    
        throw syntaxError("Expected name");
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01a2, code lost:
    
        r16.buffer.Messages_gKt();
        checkLenient();
        r16.peeked = 12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01ae, code lost:
    
        return 12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01af, code lost:
    
        r16.buffer.Messages_gKt();
        r16.peeked = 13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01b8, code lost:
    
        return 13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b9, code lost:
    
        r6 = nextNonWhitespace(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00bf, code lost:
    
        if (r6 == 34) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c3, code lost:
    
        if (r6 == 39) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c5, code lost:
    
        if (r6 == 44) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c7, code lost:
    
        if (r6 == 59) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00cb, code lost:
    
        if (r6 == 91) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00cd, code lost:
    
        if (r6 == 93) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d1, code lost:
    
        if (r6 == 123) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d3, code lost:
    
        r1 = peekKeyword();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d7, code lost:
    
        if (r1 == 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d9, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00da, code lost:
    
        r1 = peekNumber();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00de, code lost:
    
        if (r1 == 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00eb, code lost:
    
        if (isLiteral(r16.buffer.IsEnabledMessageCompanion(0L)) == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ed, code lost:
    
        checkLenient();
        r16.peeked = 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f4, code lost:
    
        return 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00fb, code lost:
    
        throw syntaxError("Expected value");
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00fc, code lost:
    
        r16.buffer.Messages_gKt();
        r16.peeked = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0103, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0104, code lost:
    
        if (r1 != 1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0106, code lost:
    
        r16.buffer.Messages_gKt();
        r16.peeked = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x010e, code lost:
    
        return 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x010f, code lost:
    
        r16.buffer.Messages_gKt();
        r16.peeked = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0116, code lost:
    
        return 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0117, code lost:
    
        if (r1 == 1) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x011a, code lost:
    
        if (r1 != 2) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0123, code lost:
    
        throw syntaxError("Unexpected value");
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0124, code lost:
    
        checkLenient();
        r16.peeked = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0129, code lost:
    
        return 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x012a, code lost:
    
        checkLenient();
        r16.buffer.Messages_gKt();
        r16.peeked = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0134, code lost:
    
        return 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0135, code lost:
    
        r16.buffer.Messages_gKt();
        r16.peeked = 9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x013c, code lost:
    
        return 9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0145, code lost:
    
        r16.scopes[r16.stackSize - 1] = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x014f, code lost:
    
        if (r1 != 5) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0151, code lost:
    
        r4 = nextNonWhitespace(true);
        r16.buffer.Messages_gKt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x015a, code lost:
    
        if (r4 == 44) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x015c, code lost:
    
        if (r4 == 59) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x015e, code lost:
    
        if (r4 != 125) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0160, code lost:
    
        r16.peeked = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0163, code lost:
    
        return 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x016a, code lost:
    
        throw syntaxError("Unterminated object");
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x016b, code lost:
    
        checkLenient();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x016e, code lost:
    
        r3 = nextNonWhitespace(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0174, code lost:
    
        if (r3 == 34) goto L117;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int doPeek() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 441
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.moshi.JsonUtf8Reader.doPeek():int");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private int peekKeyword() throws IOException {
        String str;
        String str2;
        int i;
        byte bIsEnabledMessageCompanion = this.buffer.IsEnabledMessageCompanion(0L);
        if (bIsEnabledMessageCompanion == 116 || bIsEnabledMessageCompanion == 84) {
            str = "true";
            str2 = "TRUE";
            i = 5;
        } else if (bIsEnabledMessageCompanion == 102 || bIsEnabledMessageCompanion == 70) {
            str = "false";
            str2 = "FALSE";
            i = 6;
        } else {
            if (bIsEnabledMessageCompanion != 110 && bIsEnabledMessageCompanion != 78) {
                return 0;
            }
            str = BuildConfig.TRAVIS;
            str2 = "NULL";
            i = 7;
        }
        int length = str.length();
        int i2 = 1;
        while (i2 < length) {
            int i3 = i2 + 1;
            if (!this.source.ToggleMessage(i3)) {
                return 0;
            }
            byte bIsEnabledMessageCompanion2 = this.buffer.IsEnabledMessageCompanion(i2);
            if (bIsEnabledMessageCompanion2 != str.charAt(i2) && bIsEnabledMessageCompanion2 != str2.charAt(i2)) {
                return 0;
            }
            i2 = i3;
        }
        if (this.source.ToggleMessage(length + 1) && isLiteral(this.buffer.IsEnabledMessageCompanion(length))) {
            return 0;
        }
        this.buffer.WakelockPlusApiCompanion(length);
        this.peeked = i;
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0078, code lost:
    
        if (isLiteral(r11) != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007b, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x009e, code lost:
    
        if (r6 != 2) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00a0, code lost:
    
        if (r7 == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00a6, code lost:
    
        if (r9 != Long.MIN_VALUE) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00a8, code lost:
    
        if (r8 == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00ac, code lost:
    
        if (r9 != 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00ae, code lost:
    
        if (r8 != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00b0, code lost:
    
        if (r8 != false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00b2, code lost:
    
        r9 = -r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00b3, code lost:
    
        r16.peekedLong = r9;
        r16.buffer.WakelockPlusApiCompanion(r5);
        r1 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00bd, code lost:
    
        r16.peeked = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00bf, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00c0, code lost:
    
        if (r6 == 2) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00c3, code lost:
    
        if (r6 == 4) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00c6, code lost:
    
        if (r6 == 7) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00c8, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00c9, code lost:
    
        r16.peekedNumberLength = r5;
        r1 = 17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int peekNumber() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.moshi.JsonUtf8Reader.peekNumber():int");
    }

    private boolean isLiteral(int i) throws IOException {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (i != 47 && i != 61) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        checkLenient();
        return false;
    }

    @Override // com.squareup.moshi.JsonReader
    public final String nextName() throws IOException {
        String strNextQuotedValue;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 14) {
            strNextQuotedValue = nextUnquotedValue();
        } else if (iDoPeek == 13) {
            strNextQuotedValue = nextQuotedValue(DOUBLE_QUOTE_OR_SLASH);
        } else if (iDoPeek == 12) {
            strNextQuotedValue = nextQuotedValue(SINGLE_QUOTE_OR_SLASH);
        } else {
            if (iDoPeek != 15) {
                StringBuilder sb = new StringBuilder("Expected a name but was ");
                sb.append(peek());
                sb.append(" at path ");
                sb.append(getPath());
                throw new JsonDataException(sb.toString());
            }
            strNextQuotedValue = this.peekedString;
            this.peekedString = null;
        }
        this.peeked = 0;
        this.pathNames[this.stackSize - 1] = strNextQuotedValue;
        return strNextQuotedValue;
    }

    @Override // com.squareup.moshi.JsonReader
    public final int selectName(JsonReader.Options options) throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek < 12 || iDoPeek > 15) {
            return -1;
        }
        if (iDoPeek == 15) {
            return findName(this.peekedString, options);
        }
        int iIsEnabledMessage = this.source.IsEnabledMessage(options.doubleQuoteSuffix);
        if (iIsEnabledMessage != -1) {
            this.peeked = 0;
            this.pathNames[this.stackSize - 1] = options.strings[iIsEnabledMessage];
            return iIsEnabledMessage;
        }
        String str = this.pathNames[this.stackSize - 1];
        String strNextName = nextName();
        int iFindName = findName(strNextName, options);
        if (iFindName == -1) {
            this.peeked = 15;
            this.peekedString = strNextName;
            this.pathNames[this.stackSize - 1] = str;
        }
        return iFindName;
    }

    @Override // com.squareup.moshi.JsonReader
    public final void skipName() throws IOException {
        if (this.failOnUnknown) {
            JsonReader.Token tokenPeek = peek();
            nextName();
            StringBuilder sb = new StringBuilder("Cannot skip unexpected ");
            sb.append(tokenPeek);
            sb.append(" at ");
            sb.append(getPath());
            throw new JsonDataException(sb.toString());
        }
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 14) {
            skipUnquotedValue();
        } else if (iDoPeek == 13) {
            skipQuotedValue(DOUBLE_QUOTE_OR_SLASH);
        } else if (iDoPeek == 12) {
            skipQuotedValue(SINGLE_QUOTE_OR_SLASH);
        } else if (iDoPeek != 15) {
            StringBuilder sb2 = new StringBuilder("Expected a name but was ");
            sb2.append(peek());
            sb2.append(" at path ");
            sb2.append(getPath());
            throw new JsonDataException(sb2.toString());
        }
        this.peeked = 0;
        this.pathNames[this.stackSize - 1] = BuildConfig.TRAVIS;
    }

    private int findName(String str, JsonReader.Options options) {
        int length = options.strings.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(options.strings[i])) {
                this.peeked = 0;
                this.pathNames[this.stackSize - 1] = str;
                return i;
            }
        }
        return -1;
    }

    @Override // com.squareup.moshi.JsonReader
    public final String nextString() throws IOException {
        String strIsEnabledMessageCompanion;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 10) {
            strIsEnabledMessageCompanion = nextUnquotedValue();
        } else if (iDoPeek == 9) {
            strIsEnabledMessageCompanion = nextQuotedValue(DOUBLE_QUOTE_OR_SLASH);
        } else if (iDoPeek == 8) {
            strIsEnabledMessageCompanion = nextQuotedValue(SINGLE_QUOTE_OR_SLASH);
        } else if (iDoPeek == 11) {
            strIsEnabledMessageCompanion = this.peekedString;
            this.peekedString = null;
        } else if (iDoPeek == 16) {
            strIsEnabledMessageCompanion = Long.toString(this.peekedLong);
        } else {
            if (iDoPeek != 17) {
                StringBuilder sb = new StringBuilder("Expected a string but was ");
                sb.append(peek());
                sb.append(" at path ");
                sb.append(getPath());
                throw new JsonDataException(sb.toString());
            }
            strIsEnabledMessageCompanion = this.buffer.IsEnabledMessageCompanion(this.peekedNumberLength, Charsets.UTF_8);
        }
        this.peeked = 0;
        int[] iArr = this.pathIndices;
        int i = this.stackSize - 1;
        iArr[i] = iArr[i] + 1;
        return strIsEnabledMessageCompanion;
    }

    @Override // com.squareup.moshi.JsonReader
    public final int selectString(JsonReader.Options options) throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek < 8 || iDoPeek > 11) {
            return -1;
        }
        if (iDoPeek == 11) {
            return findString(this.peekedString, options);
        }
        int iIsEnabledMessage = this.source.IsEnabledMessage(options.doubleQuoteSuffix);
        if (iIsEnabledMessage != -1) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i = this.stackSize - 1;
            iArr[i] = iArr[i] + 1;
            return iIsEnabledMessage;
        }
        String strNextString = nextString();
        int iFindString = findString(strNextString, options);
        if (iFindString == -1) {
            this.peeked = 11;
            this.peekedString = strNextString;
            this.pathIndices[this.stackSize - 1] = r0[r1] - 1;
        }
        return iFindString;
    }

    private int findString(String str, JsonReader.Options options) {
        int length = options.strings.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(options.strings[i])) {
                this.peeked = 0;
                int[] iArr = this.pathIndices;
                int i2 = this.stackSize - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
        }
        return -1;
    }

    @Override // com.squareup.moshi.JsonReader
    public final boolean nextBoolean() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 5) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i = this.stackSize - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iDoPeek == 6) {
            this.peeked = 0;
            int[] iArr2 = this.pathIndices;
            int i2 = this.stackSize - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        StringBuilder sb = new StringBuilder("Expected a boolean but was ");
        sb.append(peek());
        sb.append(" at path ");
        sb.append(getPath());
        throw new JsonDataException(sb.toString());
    }

    @Override // com.squareup.moshi.JsonReader
    @Nullable
    public final <T> T nextNull() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 7) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i = this.stackSize - 1;
            iArr[i] = iArr[i] + 1;
            return null;
        }
        StringBuilder sb = new StringBuilder("Expected null but was ");
        sb.append(peek());
        sb.append(" at path ");
        sb.append(getPath());
        throw new JsonDataException(sb.toString());
    }

    @Override // com.squareup.moshi.JsonReader
    public final double nextDouble() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 16) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i = this.stackSize - 1;
            iArr[i] = iArr[i] + 1;
            return this.peekedLong;
        }
        if (iDoPeek == 17) {
            this.peekedString = this.buffer.IsEnabledMessageCompanion(this.peekedNumberLength, Charsets.UTF_8);
        } else if (iDoPeek == 9) {
            this.peekedString = nextQuotedValue(DOUBLE_QUOTE_OR_SLASH);
        } else if (iDoPeek == 8) {
            this.peekedString = nextQuotedValue(SINGLE_QUOTE_OR_SLASH);
        } else if (iDoPeek == 10) {
            this.peekedString = nextUnquotedValue();
        } else if (iDoPeek != 11) {
            StringBuilder sb = new StringBuilder("Expected a double but was ");
            sb.append(peek());
            sb.append(" at path ");
            sb.append(getPath());
            throw new JsonDataException(sb.toString());
        }
        this.peeked = 11;
        try {
            double d = Double.parseDouble(this.peekedString);
            if (!this.lenient && (Double.isNaN(d) || Double.isInfinite(d))) {
                StringBuilder sb2 = new StringBuilder("JSON forbids NaN and infinities: ");
                sb2.append(d);
                sb2.append(" at path ");
                sb2.append(getPath());
                throw new JsonEncodingException(sb2.toString());
            }
            this.peekedString = null;
            this.peeked = 0;
            int[] iArr2 = this.pathIndices;
            int i2 = this.stackSize - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return d;
        } catch (NumberFormatException unused) {
            StringBuilder sb3 = new StringBuilder("Expected a double but was ");
            sb3.append(this.peekedString);
            sb3.append(" at path ");
            sb3.append(getPath());
            throw new JsonDataException(sb3.toString());
        }
    }

    @Override // com.squareup.moshi.JsonReader
    public final long nextLong() throws IOException {
        String strNextQuotedValue;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 16) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i = this.stackSize - 1;
            iArr[i] = iArr[i] + 1;
            return this.peekedLong;
        }
        if (iDoPeek == 17) {
            this.peekedString = this.buffer.IsEnabledMessageCompanion(this.peekedNumberLength, Charsets.UTF_8);
        } else if (iDoPeek == 9 || iDoPeek == 8) {
            if (iDoPeek == 9) {
                strNextQuotedValue = nextQuotedValue(DOUBLE_QUOTE_OR_SLASH);
            } else {
                strNextQuotedValue = nextQuotedValue(SINGLE_QUOTE_OR_SLASH);
            }
            this.peekedString = strNextQuotedValue;
            try {
                long j = Long.parseLong(strNextQuotedValue);
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i2 = this.stackSize - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        } else if (iDoPeek != 11) {
            StringBuilder sb = new StringBuilder("Expected a long but was ");
            sb.append(peek());
            sb.append(" at path ");
            sb.append(getPath());
            throw new JsonDataException(sb.toString());
        }
        this.peeked = 11;
        try {
            long jLongValueExact = new BigDecimal(this.peekedString).longValueExact();
            this.peekedString = null;
            this.peeked = 0;
            int[] iArr3 = this.pathIndices;
            int i3 = this.stackSize - 1;
            iArr3[i3] = iArr3[i3] + 1;
            return jLongValueExact;
        } catch (ArithmeticException | NumberFormatException unused2) {
            StringBuilder sb2 = new StringBuilder("Expected a long but was ");
            sb2.append(this.peekedString);
            sb2.append(" at path ");
            sb2.append(getPath());
            throw new JsonDataException(sb2.toString());
        }
    }

    private String nextQuotedValue(ByteString byteString) throws IOException {
        StringBuilder sb = null;
        while (true) {
            long jIsEnabledMessage = this.source.IsEnabledMessage(byteString);
            if (jIsEnabledMessage == -1) {
                throw syntaxError("Unterminated string");
            }
            if (this.buffer.IsEnabledMessageCompanion(jIsEnabledMessage) != 92) {
                if (sb != null) {
                    sb.append(this.buffer.IsEnabledMessageCompanion(jIsEnabledMessage, Charsets.UTF_8));
                    this.buffer.Messages_gKt();
                    return sb.toString();
                }
                String strIsEnabledMessageCompanion = this.buffer.IsEnabledMessageCompanion(jIsEnabledMessage, Charsets.UTF_8);
                this.buffer.Messages_gKt();
                return strIsEnabledMessageCompanion;
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.buffer.IsEnabledMessageCompanion(jIsEnabledMessage, Charsets.UTF_8));
            this.buffer.Messages_gKt();
            sb.append(readEscapeCharacter());
        }
    }

    private String nextUnquotedValue() throws IOException {
        long jIsEnabledMessage = this.source.IsEnabledMessage(UNQUOTED_STRING_TERMINALS);
        if (jIsEnabledMessage == -1) {
            Buffer buffer = this.buffer;
            return buffer.IsEnabledMessageCompanion(buffer.size, Charsets.UTF_8);
        }
        return this.buffer.IsEnabledMessageCompanion(jIsEnabledMessage, Charsets.UTF_8);
    }

    private void skipQuotedValue(ByteString byteString) throws IOException {
        while (true) {
            long jIsEnabledMessage = this.source.IsEnabledMessage(byteString);
            if (jIsEnabledMessage == -1) {
                throw syntaxError("Unterminated string");
            }
            if (this.buffer.IsEnabledMessageCompanion(jIsEnabledMessage) == 92) {
                this.buffer.WakelockPlusApiCompanion(jIsEnabledMessage + 1);
                readEscapeCharacter();
            } else {
                this.buffer.WakelockPlusApiCompanion(jIsEnabledMessage + 1);
                return;
            }
        }
    }

    private void skipUnquotedValue() throws IOException {
        long jIsEnabledMessage = this.source.IsEnabledMessage(UNQUOTED_STRING_TERMINALS);
        Buffer buffer = this.buffer;
        if (jIsEnabledMessage == -1) {
            jIsEnabledMessage = buffer.size;
        }
        buffer.WakelockPlusApiCompanion(jIsEnabledMessage);
    }

    @Override // com.squareup.moshi.JsonReader
    public final int nextInt() throws IOException {
        String strNextQuotedValue;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 16) {
            long j = this.peekedLong;
            int i = (int) j;
            if (j != i) {
                StringBuilder sb = new StringBuilder("Expected an int but was ");
                sb.append(this.peekedLong);
                sb.append(" at path ");
                sb.append(getPath());
                throw new JsonDataException(sb.toString());
            }
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i2 = this.stackSize - 1;
            iArr[i2] = iArr[i2] + 1;
            return i;
        }
        if (iDoPeek == 17) {
            this.peekedString = this.buffer.IsEnabledMessageCompanion(this.peekedNumberLength, Charsets.UTF_8);
        } else if (iDoPeek == 9 || iDoPeek == 8) {
            if (iDoPeek == 9) {
                strNextQuotedValue = nextQuotedValue(DOUBLE_QUOTE_OR_SLASH);
            } else {
                strNextQuotedValue = nextQuotedValue(SINGLE_QUOTE_OR_SLASH);
            }
            this.peekedString = strNextQuotedValue;
            try {
                int i3 = Integer.parseInt(strNextQuotedValue);
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i4 = this.stackSize - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iDoPeek != 11) {
            StringBuilder sb2 = new StringBuilder("Expected an int but was ");
            sb2.append(peek());
            sb2.append(" at path ");
            sb2.append(getPath());
            throw new JsonDataException(sb2.toString());
        }
        this.peeked = 11;
        try {
            double d = Double.parseDouble(this.peekedString);
            int i5 = (int) d;
            if (i5 != d) {
                StringBuilder sb3 = new StringBuilder("Expected an int but was ");
                sb3.append(this.peekedString);
                sb3.append(" at path ");
                sb3.append(getPath());
                throw new JsonDataException(sb3.toString());
            }
            this.peekedString = null;
            this.peeked = 0;
            int[] iArr3 = this.pathIndices;
            int i6 = this.stackSize - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return i5;
        } catch (NumberFormatException unused2) {
            StringBuilder sb4 = new StringBuilder("Expected an int but was ");
            sb4.append(this.peekedString);
            sb4.append(" at path ");
            sb4.append(getPath());
            throw new JsonDataException(sb4.toString());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.peeked = 0;
        this.scopes[0] = 8;
        this.stackSize = 1;
        Buffer buffer = this.buffer;
        buffer.WakelockPlusApiCompanion(buffer.size);
        this.source.close();
    }

    @Override // com.squareup.moshi.JsonReader
    public final void skipValue() throws IOException {
        if (this.failOnUnknown) {
            StringBuilder sb = new StringBuilder("Cannot skip unexpected ");
            sb.append(peek());
            sb.append(" at ");
            sb.append(getPath());
            throw new JsonDataException(sb.toString());
        }
        int i = 0;
        do {
            int iDoPeek = this.peeked;
            if (iDoPeek == 0) {
                iDoPeek = doPeek();
            }
            if (iDoPeek == 3) {
                pushScope(1);
            } else if (iDoPeek == 1) {
                pushScope(3);
            } else {
                if (iDoPeek == 4) {
                    i--;
                    if (i < 0) {
                        StringBuilder sb2 = new StringBuilder("Expected a value but was ");
                        sb2.append(peek());
                        sb2.append(" at path ");
                        sb2.append(getPath());
                        throw new JsonDataException(sb2.toString());
                    }
                    this.stackSize--;
                } else if (iDoPeek == 2) {
                    i--;
                    if (i < 0) {
                        StringBuilder sb3 = new StringBuilder("Expected a value but was ");
                        sb3.append(peek());
                        sb3.append(" at path ");
                        sb3.append(getPath());
                        throw new JsonDataException(sb3.toString());
                    }
                    this.stackSize--;
                } else if (iDoPeek == 14 || iDoPeek == 10) {
                    skipUnquotedValue();
                } else if (iDoPeek == 9 || iDoPeek == 13) {
                    skipQuotedValue(DOUBLE_QUOTE_OR_SLASH);
                } else if (iDoPeek == 8 || iDoPeek == 12) {
                    skipQuotedValue(SINGLE_QUOTE_OR_SLASH);
                } else if (iDoPeek == 17) {
                    this.buffer.WakelockPlusApiCompanion(this.peekedNumberLength);
                } else if (iDoPeek == 18) {
                    StringBuilder sb4 = new StringBuilder("Expected a value but was ");
                    sb4.append(peek());
                    sb4.append(" at path ");
                    sb4.append(getPath());
                    throw new JsonDataException(sb4.toString());
                }
                this.peeked = 0;
            }
            i++;
            this.peeked = 0;
        } while (i != 0);
        int[] iArr = this.pathIndices;
        int i2 = this.stackSize - 1;
        iArr[i2] = iArr[i2] + 1;
        this.pathNames[this.stackSize - 1] = BuildConfig.TRAVIS;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00da  */
    @Override // com.squareup.moshi.JsonReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final okio.BufferedSource nextSource() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.moshi.JsonUtf8Reader.nextSource():okio.BufferedSource");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0023, code lost:
    
        r5.buffer.WakelockPlusApiCompanion(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        if (r0 != 47) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r5.source.ToggleMessage(2) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        checkLenient();
        r2 = r5.buffer.IsEnabledMessageCompanion(1L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r2 == 42) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        if (r2 == 47) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        r5.buffer.Messages_gKt();
        r5.buffer.Messages_gKt();
        skipToEndOfLine();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        r5.buffer.Messages_gKt();
        r5.buffer.Messages_gKt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0065, code lost:
    
        if (skipToEndOfBlockComment() == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006e, code lost:
    
        throw syntaxError("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0071, code lost:
    
        if (r0 != 35) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0073, code lost:
    
        checkLenient();
        skipToEndOfLine();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int nextNonWhitespace(boolean r6) throws java.io.IOException {
        /*
            r5 = this;
        L0:
            r0 = 0
        L1:
            okio.BufferedSource r1 = r5.source
            int r2 = r0 + 1
            long r3 = (long) r2
            boolean r1 = r1.ToggleMessage(r3)
            if (r1 == 0) goto L7d
            okio.Buffer r1 = r5.buffer
            long r3 = (long) r0
            byte r0 = r1.IsEnabledMessageCompanion(r3)
            r1 = 10
            if (r0 == r1) goto L7b
            r1 = 32
            if (r0 == r1) goto L7b
            r1 = 13
            if (r0 == r1) goto L7b
            r1 = 9
            if (r0 == r1) goto L7b
            okio.Buffer r1 = r5.buffer
            r1.WakelockPlusApiCompanion(r3)
            r1 = 47
            if (r0 != r1) goto L6f
            okio.BufferedSource r2 = r5.source
            r3 = 2
            boolean r2 = r2.ToggleMessage(r3)
            if (r2 != 0) goto L37
            return r0
        L37:
            r5.checkLenient()
            okio.Buffer r2 = r5.buffer
            r3 = 1
            byte r2 = r2.IsEnabledMessageCompanion(r3)
            r3 = 42
            if (r2 == r3) goto L57
            if (r2 == r1) goto L49
            return r0
        L49:
            okio.Buffer r0 = r5.buffer
            r0.Messages_gKt()
            okio.Buffer r0 = r5.buffer
            r0.Messages_gKt()
            r5.skipToEndOfLine()
            goto L0
        L57:
            okio.Buffer r0 = r5.buffer
            r0.Messages_gKt()
            okio.Buffer r0 = r5.buffer
            r0.Messages_gKt()
            boolean r0 = r5.skipToEndOfBlockComment()
            if (r0 == 0) goto L68
            goto L0
        L68:
            java.lang.String r6 = "Unterminated comment"
            com.squareup.moshi.JsonEncodingException r6 = r5.syntaxError(r6)
            throw r6
        L6f:
            r1 = 35
            if (r0 != r1) goto L7a
            r5.checkLenient()
            r5.skipToEndOfLine()
            goto L0
        L7a:
            return r0
        L7b:
            r0 = r2
            goto L1
        L7d:
            if (r6 != 0) goto L81
            r6 = -1
            return r6
        L81:
            java.io.EOFException r6 = new java.io.EOFException
            java.lang.String r0 = "End of input"
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.moshi.JsonUtf8Reader.nextNonWhitespace(boolean):int");
    }

    private void checkLenient() throws IOException {
        if (!this.lenient) {
            throw syntaxError("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void skipToEndOfLine() throws IOException {
        long jIsEnabledMessage = this.source.IsEnabledMessage(LINEFEED_OR_CARRIAGE_RETURN);
        Buffer buffer = this.buffer;
        buffer.WakelockPlusApiCompanion(jIsEnabledMessage != -1 ? jIsEnabledMessage + 1 : buffer.size);
    }

    private boolean skipToEndOfBlockComment() throws IOException {
        long jColorUtilsCompanion;
        BufferedSource bufferedSource = this.source;
        ByteString byteString = CLOSING_BLOCK_COMMENT;
        long jFlutterError = bufferedSource.FlutterError(byteString);
        boolean z = jFlutterError != -1;
        Buffer buffer = this.buffer;
        if (z) {
            jColorUtilsCompanion = jFlutterError + ((long) byteString.ColorUtilsCompanion());
        } else {
            jColorUtilsCompanion = buffer.size;
        }
        buffer.WakelockPlusApiCompanion(jColorUtilsCompanion);
        return z;
    }

    @Override // com.squareup.moshi.JsonReader
    public final JsonReader peekJson() {
        return new JsonUtf8Reader(this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JsonReader(");
        sb.append(this.source);
        sb.append(")");
        return sb.toString();
    }

    private char readEscapeCharacter() throws IOException {
        int i;
        if (!this.source.ToggleMessage(1L)) {
            throw syntaxError("Unterminated escape sequence");
        }
        byte bMessages_gKt = this.buffer.Messages_gKt();
        if (bMessages_gKt == 10 || bMessages_gKt == 34 || bMessages_gKt == 39 || bMessages_gKt == 47 || bMessages_gKt == 92) {
            return (char) bMessages_gKt;
        }
        if (bMessages_gKt == 98) {
            return '\b';
        }
        if (bMessages_gKt == 102) {
            return '\f';
        }
        if (bMessages_gKt == 110) {
            return '\n';
        }
        if (bMessages_gKt == 114) {
            return '\r';
        }
        if (bMessages_gKt == 116) {
            return '\t';
        }
        if (bMessages_gKt == 117) {
            if (!this.source.ToggleMessage(4L)) {
                StringBuilder sb = new StringBuilder("Unterminated escape sequence at path ");
                sb.append(getPath());
                throw new EOFException(sb.toString());
            }
            char c = 0;
            for (int i2 = 0; i2 < 4; i2++) {
                byte bIsEnabledMessageCompanion = this.buffer.IsEnabledMessageCompanion(i2);
                char c2 = (char) (c << 4);
                if (bIsEnabledMessageCompanion >= 48 && bIsEnabledMessageCompanion <= 57) {
                    i = bIsEnabledMessageCompanion - 48;
                } else if (bIsEnabledMessageCompanion >= 97 && bIsEnabledMessageCompanion <= 102) {
                    i = bIsEnabledMessageCompanion - 87;
                } else {
                    if (bIsEnabledMessageCompanion < 65 || bIsEnabledMessageCompanion > 70) {
                        StringBuilder sb2 = new StringBuilder("\\u");
                        sb2.append(this.buffer.IsEnabledMessageCompanion(4L, Charsets.UTF_8));
                        throw syntaxError(sb2.toString());
                    }
                    i = bIsEnabledMessageCompanion - 55;
                }
                c = (char) (c2 + i);
            }
            this.buffer.WakelockPlusApiCompanion(4L);
            return c;
        }
        if (this.lenient) {
            return (char) bMessages_gKt;
        }
        StringBuilder sb3 = new StringBuilder("Invalid escape sequence: \\");
        sb3.append((char) bMessages_gKt);
        throw syntaxError(sb3.toString());
    }

    @Override // com.squareup.moshi.JsonReader
    public final void promoteNameToValue() throws IOException {
        if (hasNext()) {
            this.peekedString = nextName();
            this.peeked = 11;
        }
    }
}
