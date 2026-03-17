package com.airbnb.lottie.parser.moshi;

import com.airbnb.lottie.parser.moshi.JsonReader;
import com.google.maps.android.BuildConfig;
import java.io.EOFException;
import java.io.IOException;
import kotlin.text.Charsets;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
final class JsonUtf8Reader extends JsonReader {
    private int ArtificialStackFrames = 0;
    private String ICustomTabsCallback;
    private final BufferedSource ICustomTabsCallbackDefault;
    private long WakelockPlusApiCodec;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Buffer WakelockPlusApiCompanioncodec2;
    private static final ByteString Messages_gKt = ByteString.ColorUtilsCompanion("'\\");
    private static final ByteString WakelockPlusApi = ByteString.ColorUtilsCompanion("\"\\");
    private static final ByteString WakelockPlusApiCompanionExternalSyntheticLambda1 = ByteString.ColorUtilsCompanion("{}[]:, \n\t\r\f/\\;#=");
    private static final ByteString ToggleMessage = ByteString.ColorUtilsCompanion("\n\r");
    private static final ByteString WakelockPlusApiCompanion = ByteString.ColorUtilsCompanion("*/");

    JsonUtf8Reader(BufferedSource bufferedSource) {
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.ICustomTabsCallbackDefault = bufferedSource;
        this.WakelockPlusApiCompanioncodec2 = bufferedSource.getIsEnabledMessage();
        FlutterError(6);
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void FlutterError() throws IOException {
        int iArtificialStackFrames = this.ArtificialStackFrames;
        if (iArtificialStackFrames == 0) {
            iArtificialStackFrames = ArtificialStackFrames();
        }
        if (iArtificialStackFrames == 3) {
            FlutterError(1);
            this.ColorUtils[this.ToggleMessageCompanion - 1] = 0;
            this.ArtificialStackFrames = 0;
        } else {
            StringBuilder sb = new StringBuilder("Expected BEGIN_ARRAY but was ");
            sb.append(WakelockPlusApiCompanionExternalSyntheticLambda1());
            sb.append(" at path ");
            sb.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
            throw new JsonDataException(sb.toString());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void ColorUtils() throws IOException {
        int iArtificialStackFrames = this.ArtificialStackFrames;
        if (iArtificialStackFrames == 0) {
            iArtificialStackFrames = ArtificialStackFrames();
        }
        if (iArtificialStackFrames == 4) {
            this.ToggleMessageCompanion--;
            int[] iArr = this.ColorUtils;
            int i = this.ToggleMessageCompanion - 1;
            iArr[i] = iArr[i] + 1;
            this.ArtificialStackFrames = 0;
            return;
        }
        StringBuilder sb = new StringBuilder("Expected END_ARRAY but was ");
        sb.append(WakelockPlusApiCompanionExternalSyntheticLambda1());
        sb.append(" at path ");
        sb.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
        throw new JsonDataException(sb.toString());
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void ColorUtilsCompanion() throws IOException {
        int iArtificialStackFrames = this.ArtificialStackFrames;
        if (iArtificialStackFrames == 0) {
            iArtificialStackFrames = ArtificialStackFrames();
        }
        if (iArtificialStackFrames == 1) {
            FlutterError(3);
            this.ArtificialStackFrames = 0;
        } else {
            StringBuilder sb = new StringBuilder("Expected BEGIN_OBJECT but was ");
            sb.append(WakelockPlusApiCompanionExternalSyntheticLambda1());
            sb.append(" at path ");
            sb.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
            throw new JsonDataException(sb.toString());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void IsEnabledMessage() throws IOException {
        int iArtificialStackFrames = this.ArtificialStackFrames;
        if (iArtificialStackFrames == 0) {
            iArtificialStackFrames = ArtificialStackFrames();
        }
        if (iArtificialStackFrames == 2) {
            this.ToggleMessageCompanion--;
            this.IsEnabledMessage[this.ToggleMessageCompanion] = null;
            int[] iArr = this.ColorUtils;
            int i = this.ToggleMessageCompanion - 1;
            iArr[i] = iArr[i] + 1;
            this.ArtificialStackFrames = 0;
            return;
        }
        StringBuilder sb = new StringBuilder("Expected END_OBJECT but was ");
        sb.append(WakelockPlusApiCompanionExternalSyntheticLambda1());
        sb.append(" at path ");
        sb.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
        throw new JsonDataException(sb.toString());
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final boolean IsEnabledMessageCompanion() throws IOException {
        int iArtificialStackFrames = this.ArtificialStackFrames;
        if (iArtificialStackFrames == 0) {
            iArtificialStackFrames = ArtificialStackFrames();
        }
        return (iArtificialStackFrames == 2 || iArtificialStackFrames == 4 || iArtificialStackFrames == 18) ? false : true;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final JsonReader.Token WakelockPlusApiCompanionExternalSyntheticLambda1() throws IOException {
        int iArtificialStackFrames = this.ArtificialStackFrames;
        if (iArtificialStackFrames == 0) {
            iArtificialStackFrames = ArtificialStackFrames();
        }
        switch (iArtificialStackFrames) {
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

    /* JADX WARN: Code restructure failed: missing block: B:429:0x01d1, code lost:
    
        if (ColorUtils(r8) != false) goto L467;
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x01f6, code lost:
    
        r3 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x01f7, code lost:
    
        if (r1 != 2) goto L461;
     */
    /* JADX WARN: Code restructure failed: missing block: B:450:0x01f9, code lost:
    
        if (r4 == false) goto L460;
     */
    /* JADX WARN: Code restructure failed: missing block: B:452:0x01ff, code lost:
    
        if (r6 != Long.MIN_VALUE) goto L454;
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x0201, code lost:
    
        if (r5 == false) goto L460;
     */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x0207, code lost:
    
        if (r6 != 0) goto L457;
     */
    /* JADX WARN: Code restructure failed: missing block: B:456:0x0209, code lost:
    
        if (r5 != false) goto L460;
     */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x020b, code lost:
    
        if (r5 != false) goto L459;
     */
    /* JADX WARN: Code restructure failed: missing block: B:458:0x020d, code lost:
    
        r6 = -r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:459:0x020e, code lost:
    
        r16.WakelockPlusApiCodec = r6;
        r16.WakelockPlusApiCompanioncodec2.WakelockPlusApiCompanion(r2);
        r16.ArtificialStackFrames = 16;
        r5 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:460:0x021d, code lost:
    
        r3 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:461:0x021e, code lost:
    
        if (r1 == r3) goto L468;
     */
    /* JADX WARN: Code restructure failed: missing block: B:463:0x0221, code lost:
    
        if (r1 == 4) goto L468;
     */
    /* JADX WARN: Code restructure failed: missing block: B:465:0x0224, code lost:
    
        if (r1 != 7) goto L467;
     */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x0229, code lost:
    
        r16.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2;
        r16.ArtificialStackFrames = 17;
        r5 = 17;
     */
    /* JADX WARN: Removed duplicated region for block: B:343:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x015c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:388:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0233 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x02a0  */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int ArtificialStackFrames() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 827
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.JsonUtf8Reader.ArtificialStackFrames():int");
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final String Messages_gKt() throws IOException {
        String strIsEnabledMessage;
        int iArtificialStackFrames = this.ArtificialStackFrames;
        if (iArtificialStackFrames == 0) {
            iArtificialStackFrames = ArtificialStackFrames();
        }
        if (iArtificialStackFrames == 14) {
            strIsEnabledMessage = WakelockPlusApiCompanionExternalSyntheticLambda0();
        } else if (iArtificialStackFrames == 13) {
            strIsEnabledMessage = IsEnabledMessage(WakelockPlusApi);
        } else if (iArtificialStackFrames == 12) {
            strIsEnabledMessage = IsEnabledMessage(Messages_gKt);
        } else {
            if (iArtificialStackFrames != 15) {
                StringBuilder sb = new StringBuilder("Expected a name but was ");
                sb.append(WakelockPlusApiCompanionExternalSyntheticLambda1());
                sb.append(" at path ");
                sb.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
                throw new JsonDataException(sb.toString());
            }
            strIsEnabledMessage = this.ICustomTabsCallback;
        }
        this.ArtificialStackFrames = 0;
        this.IsEnabledMessage[this.ToggleMessageCompanion - 1] = strIsEnabledMessage;
        return strIsEnabledMessage;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final int IsEnabledMessage(JsonReader.Options options) throws IOException {
        int iArtificialStackFrames = this.ArtificialStackFrames;
        if (iArtificialStackFrames == 0) {
            iArtificialStackFrames = ArtificialStackFrames();
        }
        if (iArtificialStackFrames < 12 || iArtificialStackFrames > 15) {
            return -1;
        }
        if (iArtificialStackFrames == 15) {
            return FlutterError(this.ICustomTabsCallback, options);
        }
        int iIsEnabledMessage = this.ICustomTabsCallbackDefault.IsEnabledMessage(options.FlutterError);
        if (iIsEnabledMessage != -1) {
            this.ArtificialStackFrames = 0;
            this.IsEnabledMessage[this.ToggleMessageCompanion - 1] = options.ColorUtils[iIsEnabledMessage];
            return iIsEnabledMessage;
        }
        String str = this.IsEnabledMessage[this.ToggleMessageCompanion - 1];
        String strMessages_gKt = Messages_gKt();
        int iFlutterError = FlutterError(strMessages_gKt, options);
        if (iFlutterError == -1) {
            this.ArtificialStackFrames = 15;
            this.ICustomTabsCallback = strMessages_gKt;
            this.IsEnabledMessage[this.ToggleMessageCompanion - 1] = str;
        }
        return iFlutterError;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void WakelockPlusApiCompanioncodec2() throws IOException {
        if (this.FlutterError) {
            StringBuilder sb = new StringBuilder("Cannot skip unexpected ");
            sb.append(WakelockPlusApiCompanionExternalSyntheticLambda1());
            sb.append(" at ");
            sb.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
            throw new JsonDataException(sb.toString());
        }
        int iArtificialStackFrames = this.ArtificialStackFrames;
        if (iArtificialStackFrames == 0) {
            iArtificialStackFrames = ArtificialStackFrames();
        }
        if (iArtificialStackFrames == 14) {
            CoroutineDebuggingKt();
        } else if (iArtificialStackFrames == 13) {
            IsEnabledMessageCompanion(WakelockPlusApi);
        } else if (iArtificialStackFrames == 12) {
            IsEnabledMessageCompanion(Messages_gKt);
        } else if (iArtificialStackFrames != 15) {
            StringBuilder sb2 = new StringBuilder("Expected a name but was ");
            sb2.append(WakelockPlusApiCompanionExternalSyntheticLambda1());
            sb2.append(" at path ");
            sb2.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
            throw new JsonDataException(sb2.toString());
        }
        this.ArtificialStackFrames = 0;
        this.IsEnabledMessage[this.ToggleMessageCompanion - 1] = BuildConfig.TRAVIS;
    }

    private int FlutterError(String str, JsonReader.Options options) {
        int length = options.ColorUtils.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(options.ColorUtils[i])) {
                this.ArtificialStackFrames = 0;
                this.IsEnabledMessage[this.ToggleMessageCompanion - 1] = str;
                return i;
            }
        }
        return -1;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final String WakelockPlusApiCompanion() throws IOException {
        String strIsEnabledMessageCompanion;
        int iArtificialStackFrames = this.ArtificialStackFrames;
        if (iArtificialStackFrames == 0) {
            iArtificialStackFrames = ArtificialStackFrames();
        }
        if (iArtificialStackFrames == 10) {
            strIsEnabledMessageCompanion = WakelockPlusApiCompanionExternalSyntheticLambda0();
        } else if (iArtificialStackFrames == 9) {
            strIsEnabledMessageCompanion = IsEnabledMessage(WakelockPlusApi);
        } else if (iArtificialStackFrames == 8) {
            strIsEnabledMessageCompanion = IsEnabledMessage(Messages_gKt);
        } else if (iArtificialStackFrames == 11) {
            strIsEnabledMessageCompanion = this.ICustomTabsCallback;
            this.ICustomTabsCallback = null;
        } else if (iArtificialStackFrames == 16) {
            strIsEnabledMessageCompanion = Long.toString(this.WakelockPlusApiCodec);
        } else {
            if (iArtificialStackFrames != 17) {
                StringBuilder sb = new StringBuilder("Expected a string but was ");
                sb.append(WakelockPlusApiCompanionExternalSyntheticLambda1());
                sb.append(" at path ");
                sb.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
                throw new JsonDataException(sb.toString());
            }
            strIsEnabledMessageCompanion = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0, Charsets.UTF_8);
        }
        this.ArtificialStackFrames = 0;
        int[] iArr = this.ColorUtils;
        int i = this.ToggleMessageCompanion - 1;
        iArr[i] = iArr[i] + 1;
        return strIsEnabledMessageCompanion;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final boolean ToggleMessage() throws IOException {
        int iArtificialStackFrames = this.ArtificialStackFrames;
        if (iArtificialStackFrames == 0) {
            iArtificialStackFrames = ArtificialStackFrames();
        }
        if (iArtificialStackFrames == 5) {
            this.ArtificialStackFrames = 0;
            int[] iArr = this.ColorUtils;
            int i = this.ToggleMessageCompanion - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iArtificialStackFrames == 6) {
            this.ArtificialStackFrames = 0;
            int[] iArr2 = this.ColorUtils;
            int i2 = this.ToggleMessageCompanion - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        StringBuilder sb = new StringBuilder("Expected a boolean but was ");
        sb.append(WakelockPlusApiCompanionExternalSyntheticLambda1());
        sb.append(" at path ");
        sb.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
        throw new JsonDataException(sb.toString());
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final double WakelockPlusApi() throws IOException {
        int iArtificialStackFrames = this.ArtificialStackFrames;
        if (iArtificialStackFrames == 0) {
            iArtificialStackFrames = ArtificialStackFrames();
        }
        if (iArtificialStackFrames == 16) {
            this.ArtificialStackFrames = 0;
            int[] iArr = this.ColorUtils;
            int i = this.ToggleMessageCompanion - 1;
            iArr[i] = iArr[i] + 1;
            return this.WakelockPlusApiCodec;
        }
        if (iArtificialStackFrames == 17) {
            this.ICustomTabsCallback = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0, Charsets.UTF_8);
        } else if (iArtificialStackFrames == 9) {
            this.ICustomTabsCallback = IsEnabledMessage(WakelockPlusApi);
        } else if (iArtificialStackFrames == 8) {
            this.ICustomTabsCallback = IsEnabledMessage(Messages_gKt);
        } else if (iArtificialStackFrames == 10) {
            this.ICustomTabsCallback = WakelockPlusApiCompanionExternalSyntheticLambda0();
        } else if (iArtificialStackFrames != 11) {
            StringBuilder sb = new StringBuilder("Expected a double but was ");
            sb.append(WakelockPlusApiCompanionExternalSyntheticLambda1());
            sb.append(" at path ");
            sb.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
            throw new JsonDataException(sb.toString());
        }
        this.ArtificialStackFrames = 11;
        try {
            double d = Double.parseDouble(this.ICustomTabsCallback);
            if (!this.IsEnabledMessageCompanion && (Double.isNaN(d) || Double.isInfinite(d))) {
                StringBuilder sb2 = new StringBuilder("JSON forbids NaN and infinities: ");
                sb2.append(d);
                sb2.append(" at path ");
                sb2.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
                throw new JsonEncodingException(sb2.toString());
            }
            this.ICustomTabsCallback = null;
            this.ArtificialStackFrames = 0;
            int[] iArr2 = this.ColorUtils;
            int i2 = this.ToggleMessageCompanion - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return d;
        } catch (NumberFormatException unused) {
            StringBuilder sb3 = new StringBuilder("Expected a double but was ");
            sb3.append(this.ICustomTabsCallback);
            sb3.append(" at path ");
            sb3.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
            throw new JsonDataException(sb3.toString());
        }
    }

    private String IsEnabledMessage(ByteString byteString) throws IOException {
        StringBuilder sb = null;
        while (true) {
            long jIsEnabledMessage = this.ICustomTabsCallbackDefault.IsEnabledMessage(byteString);
            if (jIsEnabledMessage == -1) {
                throw ColorUtils("Unterminated string");
            }
            if (this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(jIsEnabledMessage) != 92) {
                if (sb != null) {
                    sb.append(this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(jIsEnabledMessage, Charsets.UTF_8));
                    this.WakelockPlusApiCompanioncodec2.Messages_gKt();
                    return sb.toString();
                }
                String strIsEnabledMessageCompanion = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(jIsEnabledMessage, Charsets.UTF_8);
                this.WakelockPlusApiCompanioncodec2.Messages_gKt();
                return strIsEnabledMessageCompanion;
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(jIsEnabledMessage, Charsets.UTF_8));
            this.WakelockPlusApiCompanioncodec2.Messages_gKt();
            sb.append(ICustomTabsCallbackDefault());
        }
    }

    private String WakelockPlusApiCompanionExternalSyntheticLambda0() throws IOException {
        long jIsEnabledMessage = this.ICustomTabsCallbackDefault.IsEnabledMessage(WakelockPlusApiCompanionExternalSyntheticLambda1);
        if (jIsEnabledMessage == -1) {
            Buffer buffer = this.WakelockPlusApiCompanioncodec2;
            return buffer.IsEnabledMessageCompanion(buffer.size, Charsets.UTF_8);
        }
        return this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(jIsEnabledMessage, Charsets.UTF_8);
    }

    private void IsEnabledMessageCompanion(ByteString byteString) throws IOException {
        while (true) {
            long jIsEnabledMessage = this.ICustomTabsCallbackDefault.IsEnabledMessage(byteString);
            if (jIsEnabledMessage == -1) {
                throw ColorUtils("Unterminated string");
            }
            if (this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(jIsEnabledMessage) == 92) {
                this.WakelockPlusApiCompanioncodec2.WakelockPlusApiCompanion(jIsEnabledMessage + 1);
                ICustomTabsCallbackDefault();
            } else {
                this.WakelockPlusApiCompanioncodec2.WakelockPlusApiCompanion(jIsEnabledMessage + 1);
                return;
            }
        }
    }

    private void CoroutineDebuggingKt() throws IOException {
        long jIsEnabledMessage = this.ICustomTabsCallbackDefault.IsEnabledMessage(WakelockPlusApiCompanionExternalSyntheticLambda1);
        Buffer buffer = this.WakelockPlusApiCompanioncodec2;
        if (jIsEnabledMessage == -1) {
            jIsEnabledMessage = buffer.size;
        }
        buffer.WakelockPlusApiCompanion(jIsEnabledMessage);
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final int ToggleMessageCompanion() throws IOException {
        String strIsEnabledMessage;
        int iArtificialStackFrames = this.ArtificialStackFrames;
        if (iArtificialStackFrames == 0) {
            iArtificialStackFrames = ArtificialStackFrames();
        }
        if (iArtificialStackFrames == 16) {
            long j = this.WakelockPlusApiCodec;
            int i = (int) j;
            if (j != i) {
                StringBuilder sb = new StringBuilder("Expected an int but was ");
                sb.append(this.WakelockPlusApiCodec);
                sb.append(" at path ");
                sb.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
                throw new JsonDataException(sb.toString());
            }
            this.ArtificialStackFrames = 0;
            int[] iArr = this.ColorUtils;
            int i2 = this.ToggleMessageCompanion - 1;
            iArr[i2] = iArr[i2] + 1;
            return i;
        }
        if (iArtificialStackFrames == 17) {
            this.ICustomTabsCallback = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0, Charsets.UTF_8);
        } else if (iArtificialStackFrames == 9 || iArtificialStackFrames == 8) {
            if (iArtificialStackFrames == 9) {
                strIsEnabledMessage = IsEnabledMessage(WakelockPlusApi);
            } else {
                strIsEnabledMessage = IsEnabledMessage(Messages_gKt);
            }
            this.ICustomTabsCallback = strIsEnabledMessage;
            try {
                int i3 = Integer.parseInt(strIsEnabledMessage);
                this.ArtificialStackFrames = 0;
                int[] iArr2 = this.ColorUtils;
                int i4 = this.ToggleMessageCompanion - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iArtificialStackFrames != 11) {
            StringBuilder sb2 = new StringBuilder("Expected an int but was ");
            sb2.append(WakelockPlusApiCompanionExternalSyntheticLambda1());
            sb2.append(" at path ");
            sb2.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
            throw new JsonDataException(sb2.toString());
        }
        this.ArtificialStackFrames = 11;
        try {
            double d = Double.parseDouble(this.ICustomTabsCallback);
            int i5 = (int) d;
            if (i5 != d) {
                StringBuilder sb3 = new StringBuilder("Expected an int but was ");
                sb3.append(this.ICustomTabsCallback);
                sb3.append(" at path ");
                sb3.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
                throw new JsonDataException(sb3.toString());
            }
            this.ICustomTabsCallback = null;
            this.ArtificialStackFrames = 0;
            int[] iArr3 = this.ColorUtils;
            int i6 = this.ToggleMessageCompanion - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return i5;
        } catch (NumberFormatException unused2) {
            StringBuilder sb4 = new StringBuilder("Expected an int but was ");
            sb4.append(this.ICustomTabsCallback);
            sb4.append(" at path ");
            sb4.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
            throw new JsonDataException(sb4.toString());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.ArtificialStackFrames = 0;
        this.ColorUtilsCompanion[0] = 8;
        this.ToggleMessageCompanion = 1;
        Buffer buffer = this.WakelockPlusApiCompanioncodec2;
        buffer.WakelockPlusApiCompanion(buffer.size);
        this.ICustomTabsCallbackDefault.close();
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void WakelockPlusApiCodec() throws IOException {
        if (this.FlutterError) {
            StringBuilder sb = new StringBuilder("Cannot skip unexpected ");
            sb.append(WakelockPlusApiCompanionExternalSyntheticLambda1());
            sb.append(" at ");
            sb.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
            throw new JsonDataException(sb.toString());
        }
        int i = 0;
        do {
            int iArtificialStackFrames = this.ArtificialStackFrames;
            if (iArtificialStackFrames == 0) {
                iArtificialStackFrames = ArtificialStackFrames();
            }
            if (iArtificialStackFrames == 3) {
                FlutterError(1);
            } else if (iArtificialStackFrames == 1) {
                FlutterError(3);
            } else {
                if (iArtificialStackFrames == 4) {
                    i--;
                    if (i < 0) {
                        StringBuilder sb2 = new StringBuilder("Expected a value but was ");
                        sb2.append(WakelockPlusApiCompanionExternalSyntheticLambda1());
                        sb2.append(" at path ");
                        sb2.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
                        throw new JsonDataException(sb2.toString());
                    }
                    this.ToggleMessageCompanion--;
                } else if (iArtificialStackFrames == 2) {
                    i--;
                    if (i < 0) {
                        StringBuilder sb3 = new StringBuilder("Expected a value but was ");
                        sb3.append(WakelockPlusApiCompanionExternalSyntheticLambda1());
                        sb3.append(" at path ");
                        sb3.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
                        throw new JsonDataException(sb3.toString());
                    }
                    this.ToggleMessageCompanion--;
                } else if (iArtificialStackFrames == 14 || iArtificialStackFrames == 10) {
                    CoroutineDebuggingKt();
                } else if (iArtificialStackFrames == 9 || iArtificialStackFrames == 13) {
                    IsEnabledMessageCompanion(WakelockPlusApi);
                } else if (iArtificialStackFrames == 8 || iArtificialStackFrames == 12) {
                    IsEnabledMessageCompanion(Messages_gKt);
                } else if (iArtificialStackFrames == 17) {
                    this.WakelockPlusApiCompanioncodec2.WakelockPlusApiCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                } else if (iArtificialStackFrames == 18) {
                    StringBuilder sb4 = new StringBuilder("Expected a value but was ");
                    sb4.append(WakelockPlusApiCompanionExternalSyntheticLambda1());
                    sb4.append(" at path ");
                    sb4.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
                    throw new JsonDataException(sb4.toString());
                }
                this.ArtificialStackFrames = 0;
            }
            i++;
            this.ArtificialStackFrames = 0;
        } while (i != 0);
        int[] iArr = this.ColorUtils;
        int i2 = this.ToggleMessageCompanion - 1;
        iArr[i2] = iArr[i2] + 1;
        this.IsEnabledMessage[this.ToggleMessageCompanion - 1] = BuildConfig.TRAVIS;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x007d, code lost:
    
        if (r6.IsEnabledMessageCompanion == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x007f, code lost:
    
        _CREATION();
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0088, code lost:
    
        throw ColorUtils("Use JsonReader.setLenient(true) to accept malformed JSON");
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0089, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0023, code lost:
    
        r6.WakelockPlusApiCompanioncodec2.WakelockPlusApiCompanion(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x002c, code lost:
    
        if (r0 != 47) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0036, code lost:
    
        if (r6.ICustomTabsCallbackDefault.ToggleMessage(2) != false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0038, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x003b, code lost:
    
        if (r6.IsEnabledMessageCompanion == false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x003d, code lost:
    
        r1 = r6.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(1L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0047, code lost:
    
        if (r1 == 42) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0049, code lost:
    
        if (r1 == 47) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x004b, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x004c, code lost:
    
        r6.WakelockPlusApiCompanioncodec2.Messages_gKt();
        r6.WakelockPlusApiCompanioncodec2.Messages_gKt();
        _CREATION();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x005a, code lost:
    
        r6.WakelockPlusApiCompanioncodec2.Messages_gKt();
        r6.WakelockPlusApiCompanioncodec2.Messages_gKt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0068, code lost:
    
        if (ICustomTabsCallback() == false) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0071, code lost:
    
        throw ColorUtils("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0076, code lost:
    
        throw ColorUtils("Use JsonReader.setLenient(true) to accept malformed JSON");
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0079, code lost:
    
        if (r0 != 35) goto L120;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int IsEnabledMessage(boolean r7) throws java.io.IOException {
        /*
            r6 = this;
        L0:
            r0 = 0
        L1:
            okio.BufferedSource r1 = r6.ICustomTabsCallbackDefault
            int r2 = r0 + 1
            long r3 = (long) r2
            boolean r1 = r1.ToggleMessage(r3)
            if (r1 == 0) goto L8d
            okio.Buffer r1 = r6.WakelockPlusApiCompanioncodec2
            long r3 = (long) r0
            byte r0 = r1.IsEnabledMessageCompanion(r3)
            r1 = 10
            if (r0 == r1) goto L8a
            r1 = 32
            if (r0 == r1) goto L8a
            r1 = 13
            if (r0 == r1) goto L8a
            r1 = 9
            if (r0 == r1) goto L8a
            okio.Buffer r1 = r6.WakelockPlusApiCompanioncodec2
            r1.WakelockPlusApiCompanion(r3)
            java.lang.String r1 = "Use JsonReader.setLenient(true) to accept malformed JSON"
            r2 = 47
            if (r0 != r2) goto L77
            okio.BufferedSource r3 = r6.ICustomTabsCallbackDefault
            r4 = 2
            boolean r3 = r3.ToggleMessage(r4)
            if (r3 != 0) goto L39
            return r0
        L39:
            boolean r3 = r6.IsEnabledMessageCompanion
            if (r3 == 0) goto L72
            okio.Buffer r1 = r6.WakelockPlusApiCompanioncodec2
            r3 = 1
            byte r1 = r1.IsEnabledMessageCompanion(r3)
            r3 = 42
            if (r1 == r3) goto L5a
            if (r1 == r2) goto L4c
            return r0
        L4c:
            okio.Buffer r0 = r6.WakelockPlusApiCompanioncodec2
            r0.Messages_gKt()
            okio.Buffer r0 = r6.WakelockPlusApiCompanioncodec2
            r0.Messages_gKt()
            r6._CREATION()
            goto L0
        L5a:
            okio.Buffer r0 = r6.WakelockPlusApiCompanioncodec2
            r0.Messages_gKt()
            okio.Buffer r0 = r6.WakelockPlusApiCompanioncodec2
            r0.Messages_gKt()
            boolean r0 = r6.ICustomTabsCallback()
            if (r0 == 0) goto L6b
            goto L0
        L6b:
            java.lang.String r7 = "Unterminated comment"
            com.airbnb.lottie.parser.moshi.JsonEncodingException r7 = r6.ColorUtils(r7)
            throw r7
        L72:
            com.airbnb.lottie.parser.moshi.JsonEncodingException r7 = r6.ColorUtils(r1)
            throw r7
        L77:
            r2 = 35
            if (r0 != r2) goto L89
            boolean r0 = r6.IsEnabledMessageCompanion
            if (r0 == 0) goto L84
            r6._CREATION()
            goto L0
        L84:
            com.airbnb.lottie.parser.moshi.JsonEncodingException r7 = r6.ColorUtils(r1)
            throw r7
        L89:
            return r0
        L8a:
            r0 = r2
            goto L1
        L8d:
            if (r7 != 0) goto L91
            r7 = -1
            return r7
        L91:
            java.io.EOFException r7 = new java.io.EOFException
            java.lang.String r0 = "End of input"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.JsonUtf8Reader.IsEnabledMessage(boolean):int");
    }

    private void _CREATION() throws IOException {
        long jIsEnabledMessage = this.ICustomTabsCallbackDefault.IsEnabledMessage(ToggleMessage);
        Buffer buffer = this.WakelockPlusApiCompanioncodec2;
        buffer.WakelockPlusApiCompanion(jIsEnabledMessage != -1 ? jIsEnabledMessage + 1 : buffer.size);
    }

    private boolean ICustomTabsCallback() throws IOException {
        long jColorUtilsCompanion;
        BufferedSource bufferedSource = this.ICustomTabsCallbackDefault;
        ByteString byteString = WakelockPlusApiCompanion;
        long jFlutterError = bufferedSource.FlutterError(byteString);
        boolean z = jFlutterError != -1;
        Buffer buffer = this.WakelockPlusApiCompanioncodec2;
        if (z) {
            jColorUtilsCompanion = jFlutterError + ((long) byteString.ColorUtilsCompanion());
        } else {
            jColorUtilsCompanion = buffer.size;
        }
        buffer.WakelockPlusApiCompanion(jColorUtilsCompanion);
        return z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JsonReader(");
        sb.append(this.ICustomTabsCallbackDefault);
        sb.append(")");
        return sb.toString();
    }

    private char ICustomTabsCallbackDefault() throws IOException {
        int i;
        if (!this.ICustomTabsCallbackDefault.ToggleMessage(1L)) {
            throw ColorUtils("Unterminated escape sequence");
        }
        byte bMessages_gKt = this.WakelockPlusApiCompanioncodec2.Messages_gKt();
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
            if (!this.ICustomTabsCallbackDefault.ToggleMessage(4L)) {
                StringBuilder sb = new StringBuilder("Unterminated escape sequence at path ");
                sb.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
                throw new EOFException(sb.toString());
            }
            char c = 0;
            for (int i2 = 0; i2 < 4; i2++) {
                byte bIsEnabledMessageCompanion = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(i2);
                char c2 = (char) (c << 4);
                if (bIsEnabledMessageCompanion >= 48 && bIsEnabledMessageCompanion <= 57) {
                    i = bIsEnabledMessageCompanion - 48;
                } else if (bIsEnabledMessageCompanion >= 97 && bIsEnabledMessageCompanion <= 102) {
                    i = bIsEnabledMessageCompanion - 87;
                } else {
                    if (bIsEnabledMessageCompanion < 65 || bIsEnabledMessageCompanion > 70) {
                        StringBuilder sb2 = new StringBuilder("\\u");
                        sb2.append(this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(4L, Charsets.UTF_8));
                        throw ColorUtils(sb2.toString());
                    }
                    i = bIsEnabledMessageCompanion - 55;
                }
                c = (char) (c2 + i);
            }
            this.WakelockPlusApiCompanioncodec2.WakelockPlusApiCompanion(4L);
            return c;
        }
        if (this.IsEnabledMessageCompanion) {
            return (char) bMessages_gKt;
        }
        StringBuilder sb3 = new StringBuilder("Invalid escape sequence: \\");
        sb3.append((char) bMessages_gKt);
        throw ColorUtils(sb3.toString());
    }

    private boolean ColorUtils(int i) throws IOException {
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
        if (this.IsEnabledMessageCompanion) {
            return false;
        }
        throw ColorUtils("Use JsonReader.setLenient(true) to accept malformed JSON");
    }
}
