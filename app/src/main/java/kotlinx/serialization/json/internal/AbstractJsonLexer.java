package kotlinx.serialization.json.internal;

import com.appsamurai.storyly.util.ui.blur.c;
import com.dynatrace.android.agent.Global;
import com.google.maps.android.BuildConfig;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0001\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\r\b \u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0002J\u0018\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0002J\u0018\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0004H\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004H\u0014J\b\u0010\u001f\u001a\u00020 H&J\u0006\u0010!\u001a\u00020 J\u0010\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0004H\u0003J\u0006\u0010#\u001a\u00020 J\u0018\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0004H\u0002J\b\u0010&\u001a\u00020\u000fH&J\u001a\u0010'\u001a\u0004\u0018\u00010\u000f2\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020 H&J\b\u0010*\u001a\u00020+H&J\u000e\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+J\u0010\u0010*\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020-H\u0016J\u0006\u0010.\u001a\u00020/J\u0006\u00100\u001a\u00020\u000fJ \u00100\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0005J\u0006\u00101\u001a\u00020\u000fJ\u0006\u00102\u001a\u00020\u000fJ\u0018\u00103\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\b\u00104\u001a\u00020\u001cH\u0016J\u0006\u00105\u001a\u00020\u001cJ\u0015\u00106\u001a\u0002072\u0006\u00108\u001a\u00020+H\u0000¢\u0006\u0002\b9J\"\u00106\u001a\u0002072\u0006\u0010:\u001a\u00020\u000f2\b\b\u0002\u0010;\u001a\u00020\u00042\b\b\u0002\u0010<\u001a\u00020\u000fJ\u000e\u0010=\u001a\u00020\u001c2\u0006\u0010>\u001a\u00020\u000fJ\u0018\u0010?\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0018\u0010@\u001a\u00020\u00042\u0006\u0010A\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\u0004H\u0016J\u0006\u0010B\u001a\u00020 J\u0010\u0010C\u001a\u00020 2\u0006\u0010D\u001a\u00020-H\u0004J\u0006\u0010E\u001a\u00020+J\u0010\u0010F\u001a\u0004\u0018\u00010\u000f2\u0006\u0010)\u001a\u00020 J\u0010\u0010G\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u0004H&J1\u0010H\u001a\u00020\u001c2\u0006\u0010I\u001a\u00020 2\b\b\u0002\u0010;\u001a\u00020\u00042\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000f0JH\u0080\bø\u0001\u0000¢\u0006\u0002\bKJ\u000e\u0010L\u001a\u00020\u001c2\u0006\u0010M\u001a\u00020 J\b\u0010N\u001a\u00020\u0004H\u0016J\u0018\u0010O\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u0004H\u0016J\b\u0010Q\u001a\u00020\u000fH\u0002J\b\u0010R\u001a\u00020\u000fH\u0016J\b\u0010S\u001a\u00020 H&J\u0006\u0010T\u001a\u00020 J\u0010\u0010U\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020-H\u0004J\b\u0010V\u001a\u00020 H\u0002R\u0012\u0010\u0003\u001a\u00020\u00048\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\u0011X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006W"}, d2 = {"Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "", "()V", "currentPosition", "", "escapedString", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "getEscapedString", "()Ljava/lang/StringBuilder;", "setEscapedString", "(Ljava/lang/StringBuilder;)V", "path", "Lkotlinx/serialization/json/internal/JsonPath;", "peekedString", "", "source", "", "getSource", "()Ljava/lang/CharSequence;", "appendEsc", "startPosition", "appendEscape", "lastPosition", "current", "appendHex", "startPos", "appendRange", "", "fromIndex", "toIndex", "canConsumeValue", "", "consumeBoolean", "start", "consumeBooleanLenient", "consumeBooleanLiteral", "literalSuffix", "consumeKeyString", "consumeLeadingMatchingValue", "keyToMatch", "isLenient", "consumeNextToken", "", "expected", "", "consumeNumericLiteral", "", "consumeString", "consumeStringLenient", "consumeStringLenientNotNull", "decodedString", "ensureHaveChars", "expectEof", "fail", "", "expectedToken", "fail$kotlinx_serialization_json", "message", "position", "hint", "failOnUnknownKey", Constants.KEY, "fromHexChar", "indexOf", "char", "isNotEof", "isValidValueStart", c.c, "peekNextToken", "peekString", "prefetchOrEof", "require", "condition", "Lkotlin/Function0;", "require$kotlinx_serialization_json", "skipElement", "allowLenientStrings", "skipWhitespaces", "substring", "endPos", "takePeeked", "toString", "tryConsumeComma", "tryConsumeNotNull", "unexpectedToken", "wasUnquotedString", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class AbstractJsonLexer {
    String ColorUtilsCompanion;
    protected int IsEnabledMessageCompanion;
    public final JsonPath IsEnabledMessage = new JsonPath();
    private StringBuilder ColorUtils = new StringBuilder();

    protected static boolean IsEnabledMessageCompanion(char c) {
        return !(c == '}' || c == ']' || c == ':' || c == ',');
    }

    public abstract String ColorUtilsCompanion();

    public abstract String ColorUtilsCompanion(String str, boolean z);

    public abstract byte IsEnabledMessage();

    public abstract int IsEnabledMessage(int i);

    public abstract boolean IsEnabledMessageCompanion();

    public void WakelockPlusApi() {
    }

    protected abstract CharSequence WakelockPlusApiCompanionExternalSyntheticLambda1();

    public abstract boolean _CREATION();

    public final boolean ArtificialStackFrames() {
        return WakelockPlusApiCompanioncodec2() != 10;
    }

    public final void ToggleMessageCompanion() {
        if (IsEnabledMessage() == 10) {
            return;
        }
        StringBuilder sb = new StringBuilder("Expected EOF after parsing, but had ");
        sb.append(WakelockPlusApiCompanionExternalSyntheticLambda1().charAt(this.IsEnabledMessageCompanion - 1));
        sb.append(" instead");
        IsEnabledMessageCompanion(sb.toString(), this.IsEnabledMessageCompanion, "");
        throw new KotlinNothingValueException();
    }

    public final byte FlutterError(byte b) {
        byte bIsEnabledMessage = IsEnabledMessage();
        if (bIsEnabledMessage == b) {
            return bIsEnabledMessage;
        }
        ColorUtilsCompanion(b);
        throw new KotlinNothingValueException();
    }

    public void IsEnabledMessage(char c) {
        WakelockPlusApi();
        CharSequence charSequenceWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
        int i = this.IsEnabledMessageCompanion;
        while (true) {
            int iIsEnabledMessage = IsEnabledMessage(i);
            if (iIsEnabledMessage != -1) {
                int i2 = iIsEnabledMessage + 1;
                char cCharAt = charSequenceWakelockPlusApiCompanionExternalSyntheticLambda1.charAt(iIsEnabledMessage);
                if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                    this.IsEnabledMessageCompanion = i2;
                    if (cCharAt == c) {
                        return;
                    } else {
                        FlutterError(c);
                    }
                }
                i = i2;
            } else {
                this.IsEnabledMessageCompanion = iIsEnabledMessage;
                FlutterError(c);
                return;
            }
        }
    }

    protected final void FlutterError(char c) {
        int i = this.IsEnabledMessageCompanion - 1;
        this.IsEnabledMessageCompanion = i;
        if (i >= 0 && c == '\"' && Intrinsics.areEqual(Messages_gKt(), BuildConfig.TRAVIS)) {
            IsEnabledMessageCompanion("Expected string literal but 'null' literal was found", this.IsEnabledMessageCompanion - 4, "Use 'coerceInputValues = true' in 'Json {}` builder to coerce nulls to default values.");
            throw new KotlinNothingValueException();
        }
        ColorUtilsCompanion(AbstractJsonLexerKt.IsEnabledMessage(c));
        throw new KotlinNothingValueException();
    }

    public final Void ColorUtilsCompanion(byte b) {
        String str = b == 1 ? "quotation mark '\"'" : b == 4 ? "comma ','" : b == 5 ? "colon ':'" : b == 6 ? "start of the object '{'" : b == 7 ? "end of the object '}'" : b == 8 ? "start of the array '['" : b == 9 ? "end of the array ']'" : "valid token";
        String strValueOf = (this.IsEnabledMessageCompanion == WakelockPlusApiCompanionExternalSyntheticLambda1().length() || this.IsEnabledMessageCompanion <= 0) ? "EOF" : String.valueOf(WakelockPlusApiCompanionExternalSyntheticLambda1().charAt(this.IsEnabledMessageCompanion - 1));
        StringBuilder sb = new StringBuilder("Expected ");
        sb.append(str);
        sb.append(", but had '");
        sb.append(strValueOf);
        sb.append("' instead");
        IsEnabledMessageCompanion(sb.toString(), this.IsEnabledMessageCompanion - 1, "");
        throw new KotlinNothingValueException();
    }

    public final byte WakelockPlusApiCompanioncodec2() {
        CharSequence charSequenceWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
        int i = this.IsEnabledMessageCompanion;
        while (true) {
            int iIsEnabledMessage = IsEnabledMessage(i);
            if (iIsEnabledMessage == -1) {
                this.IsEnabledMessageCompanion = iIsEnabledMessage;
                return (byte) 10;
            }
            char cCharAt = charSequenceWakelockPlusApiCompanionExternalSyntheticLambda1.charAt(iIsEnabledMessage);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.IsEnabledMessageCompanion = iIsEnabledMessage;
                return AbstractJsonLexerKt.IsEnabledMessage(cCharAt);
            }
            i = iIsEnabledMessage + 1;
        }
    }

    public final boolean _BOUNDARY() {
        int iIsEnabledMessage = IsEnabledMessage(WakelockPlusApiCodec());
        int length = WakelockPlusApiCompanionExternalSyntheticLambda1().length() - iIsEnabledMessage;
        if (length < 4 || iIsEnabledMessage == -1) {
            return true;
        }
        for (int i = 0; i < 4; i++) {
            if (BuildConfig.TRAVIS.charAt(i) != WakelockPlusApiCompanionExternalSyntheticLambda1().charAt(iIsEnabledMessage + i)) {
                return true;
            }
        }
        if (length > 4 && AbstractJsonLexerKt.IsEnabledMessage(WakelockPlusApiCompanionExternalSyntheticLambda1().charAt(iIsEnabledMessage + 4)) == 0) {
            return true;
        }
        this.IsEnabledMessageCompanion = iIsEnabledMessage + 4;
        return false;
    }

    public int WakelockPlusApiCodec() {
        int iIsEnabledMessage;
        char cCharAt;
        int i = this.IsEnabledMessageCompanion;
        while (true) {
            iIsEnabledMessage = IsEnabledMessage(i);
            if (iIsEnabledMessage == -1 || !((cCharAt = WakelockPlusApiCompanionExternalSyntheticLambda1().charAt(iIsEnabledMessage)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i = iIsEnabledMessage + 1;
        }
        this.IsEnabledMessageCompanion = iIsEnabledMessage;
        return iIsEnabledMessage;
    }

    public final String IsEnabledMessage(boolean z) {
        String strColorUtilsCompanion;
        byte bWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
        if (z) {
            if (bWakelockPlusApiCompanioncodec2 != 1 && bWakelockPlusApiCompanioncodec2 != 0) {
                return null;
            }
            strColorUtilsCompanion = Messages_gKt();
        } else {
            if (bWakelockPlusApiCompanioncodec2 != 1) {
                return null;
            }
            strColorUtilsCompanion = this.ColorUtilsCompanion;
            if (strColorUtilsCompanion == null) {
                strColorUtilsCompanion = ColorUtilsCompanion();
            } else {
                Intrinsics.checkNotNull(strColorUtilsCompanion);
                this.ColorUtilsCompanion = null;
            }
        }
        this.ColorUtilsCompanion = strColorUtilsCompanion;
        return strColorUtilsCompanion;
    }

    public String FlutterError(int i, int i2) {
        return WakelockPlusApiCompanionExternalSyntheticLambda1().subSequence(i, i2).toString();
    }

    protected final String FlutterError(CharSequence charSequence, int i, int i2) {
        String string;
        Intrinsics.checkNotNullParameter(charSequence, "");
        char cCharAt = charSequence.charAt(i2);
        boolean z = false;
        while (cCharAt != '\"') {
            if (cCharAt != '\\') {
                i2++;
                if (i2 >= charSequence.length()) {
                    IsEnabledMessageCompanion(i, i2);
                    i = IsEnabledMessage(i2);
                    if (i == -1) {
                        IsEnabledMessageCompanion("EOF", i, "");
                        throw new KotlinNothingValueException();
                    }
                } else {
                    continue;
                    cCharAt = charSequence.charAt(i2);
                }
            } else {
                IsEnabledMessageCompanion(i, i2);
                int iIsEnabledMessage = IsEnabledMessage(i2 + 1);
                if (iIsEnabledMessage == -1) {
                    IsEnabledMessageCompanion("Expected escape sequence to continue, got EOF", this.IsEnabledMessageCompanion, "");
                    throw new KotlinNothingValueException();
                }
                int i3 = iIsEnabledMessage + 1;
                char cCharAt2 = WakelockPlusApiCompanionExternalSyntheticLambda1().charAt(iIsEnabledMessage);
                if (cCharAt2 == 'u') {
                    CharSequence charSequenceWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
                    while (true) {
                        int i4 = i3 + 4;
                        if (i4 >= charSequenceWakelockPlusApiCompanionExternalSyntheticLambda1.length()) {
                            this.IsEnabledMessageCompanion = i3;
                            WakelockPlusApi();
                            if (this.IsEnabledMessageCompanion + 4 >= charSequenceWakelockPlusApiCompanionExternalSyntheticLambda1.length()) {
                                IsEnabledMessageCompanion("Unexpected EOF during unicode escape", this.IsEnabledMessageCompanion, "");
                                throw new KotlinNothingValueException();
                            }
                            i3 = this.IsEnabledMessageCompanion;
                        } else {
                            this.ColorUtils.append((char) ((IsEnabledMessageCompanion(charSequenceWakelockPlusApiCompanionExternalSyntheticLambda1, i3) << 12) + (IsEnabledMessageCompanion(charSequenceWakelockPlusApiCompanionExternalSyntheticLambda1, i3 + 1) << 8) + (IsEnabledMessageCompanion(charSequenceWakelockPlusApiCompanionExternalSyntheticLambda1, i3 + 2) << 4) + IsEnabledMessageCompanion(charSequenceWakelockPlusApiCompanionExternalSyntheticLambda1, i3 + 3)));
                            i3 = i4;
                            break;
                        }
                    }
                } else {
                    char cFlutterError = AbstractJsonLexerKt.FlutterError(cCharAt2);
                    if (cFlutterError == 0) {
                        StringBuilder sb = new StringBuilder("Invalid escaped char '");
                        sb.append(cCharAt2);
                        sb.append('\'');
                        IsEnabledMessageCompanion(sb.toString(), this.IsEnabledMessageCompanion, "");
                        throw new KotlinNothingValueException();
                    }
                    this.ColorUtils.append(cFlutterError);
                }
                i = IsEnabledMessage(i3);
                if (i == -1) {
                    IsEnabledMessageCompanion("EOF", i, "");
                    throw new KotlinNothingValueException();
                }
            }
            i2 = i;
            z = true;
            cCharAt = charSequence.charAt(i2);
        }
        if (!z) {
            string = FlutterError(i, i2);
        } else {
            IsEnabledMessageCompanion(i, i2);
            string = this.ColorUtils.toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            this.ColorUtils.setLength(0);
        }
        this.IsEnabledMessageCompanion = i2 + 1;
        return string;
    }

    public final String WakelockPlusApiCompanion() {
        String strMessages_gKt = Messages_gKt();
        if (!Intrinsics.areEqual(strMessages_gKt, BuildConfig.TRAVIS) || WakelockPlusApiCompanionExternalSyntheticLambda1().charAt(this.IsEnabledMessageCompanion - 1) == '\"') {
            return strMessages_gKt;
        }
        IsEnabledMessageCompanion("Unexpected 'null' value instead of string literal", this.IsEnabledMessageCompanion, "");
        throw new KotlinNothingValueException();
    }

    protected void IsEnabledMessageCompanion(int i, int i2) {
        this.ColorUtils.append(WakelockPlusApiCompanionExternalSyntheticLambda1(), i, i2);
    }

    private final int IsEnabledMessageCompanion(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        StringBuilder sb = new StringBuilder("Invalid toHexChar char '");
        sb.append(cCharAt);
        sb.append("' in unicode escape");
        IsEnabledMessageCompanion(sb.toString(), this.IsEnabledMessageCompanion, "");
        throw new KotlinNothingValueException();
    }

    public final void ColorUtils(boolean z) {
        ArrayList arrayList = new ArrayList();
        byte bWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
        if (bWakelockPlusApiCompanioncodec2 != 8 && bWakelockPlusApiCompanioncodec2 != 6) {
            Messages_gKt();
            return;
        }
        while (true) {
            byte bWakelockPlusApiCompanioncodec22 = WakelockPlusApiCompanioncodec2();
            if (bWakelockPlusApiCompanioncodec22 != 1) {
                if (bWakelockPlusApiCompanioncodec22 == 8 || bWakelockPlusApiCompanioncodec22 == 6) {
                    arrayList.add(Byte.valueOf(bWakelockPlusApiCompanioncodec22));
                } else if (bWakelockPlusApiCompanioncodec22 == 9) {
                    if (((Number) CollectionsKt.last((List) arrayList)).byteValue() != 8) {
                        int i = this.IsEnabledMessageCompanion;
                        StringBuilder sb = new StringBuilder("found ] instead of } at path: ");
                        sb.append(this.IsEnabledMessage);
                        throw JsonExceptionsKt.IsEnabledMessageCompanion(i, sb.toString(), WakelockPlusApiCompanionExternalSyntheticLambda1());
                    }
                    CollectionsKt.removeLast(arrayList);
                } else if (bWakelockPlusApiCompanioncodec22 == 7) {
                    if (((Number) CollectionsKt.last((List) arrayList)).byteValue() != 6) {
                        int i2 = this.IsEnabledMessageCompanion;
                        StringBuilder sb2 = new StringBuilder("found } instead of ] at path: ");
                        sb2.append(this.IsEnabledMessage);
                        throw JsonExceptionsKt.IsEnabledMessageCompanion(i2, sb2.toString(), WakelockPlusApiCompanionExternalSyntheticLambda1());
                    }
                    CollectionsKt.removeLast(arrayList);
                } else if (bWakelockPlusApiCompanioncodec22 == 10) {
                    IsEnabledMessageCompanion("Unexpected end of input due to malformed JSON during ignoring unknown keys", this.IsEnabledMessageCompanion, "");
                    throw new KotlinNothingValueException();
                }
                IsEnabledMessage();
                if (arrayList.size() == 0) {
                    return;
                }
            } else if (z) {
                Messages_gKt();
            } else {
                ColorUtilsCompanion();
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("JsonReader(source='");
        sb.append((Object) WakelockPlusApiCompanionExternalSyntheticLambda1());
        sb.append("', currentPosition=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final void IsEnabledMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) FlutterError(0, this.IsEnabledMessageCompanion), str, 0, false, 6, (Object) null);
        StringBuilder sb = new StringBuilder("Encountered an unknown key '");
        sb.append(str);
        sb.append('\'');
        IsEnabledMessageCompanion(sb.toString(), iLastIndexOf$default, "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ Void FlutterError(AbstractJsonLexer abstractJsonLexer, String str, int i, String str2, int i2) {
        if ((i2 & 2) != 0) {
            i = abstractJsonLexer.IsEnabledMessageCompanion;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        return abstractJsonLexer.IsEnabledMessageCompanion(str, i, str2);
    }

    private Void IsEnabledMessageCompanion(String str, int i, String str2) {
        String string = "";
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        if (str2.length() != 0) {
            StringBuilder sb = new StringBuilder(Global.NEWLINE);
            sb.append(str2);
            string = sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" at path: ");
        sb2.append(this.IsEnabledMessage.ColorUtils());
        sb2.append(string);
        throw JsonExceptionsKt.IsEnabledMessageCompanion(i, sb2.toString(), WakelockPlusApiCompanionExternalSyntheticLambda1());
    }

    public final long ToggleMessage() {
        boolean z;
        int iIsEnabledMessage = IsEnabledMessage(WakelockPlusApiCodec());
        if (iIsEnabledMessage < WakelockPlusApiCompanionExternalSyntheticLambda1().length() && iIsEnabledMessage != -1) {
            if (WakelockPlusApiCompanionExternalSyntheticLambda1().charAt(iIsEnabledMessage) == '\"') {
                iIsEnabledMessage++;
                if (iIsEnabledMessage == WakelockPlusApiCompanionExternalSyntheticLambda1().length()) {
                    IsEnabledMessageCompanion("EOF", this.IsEnabledMessageCompanion, "");
                    throw new KotlinNothingValueException();
                }
                z = true;
            } else {
                z = false;
            }
            int i = iIsEnabledMessage;
            long j = 0;
            boolean z2 = true;
            boolean z3 = false;
            while (z2) {
                char cCharAt = WakelockPlusApiCompanionExternalSyntheticLambda1().charAt(i);
                if (cCharAt != '-') {
                    if (AbstractJsonLexerKt.IsEnabledMessage(cCharAt) != 0) {
                        break;
                    }
                    i++;
                    z2 = i != WakelockPlusApiCompanionExternalSyntheticLambda1().length();
                    int i2 = cCharAt - '0';
                    if (i2 < 0 || i2 >= 10) {
                        StringBuilder sb = new StringBuilder("Unexpected symbol '");
                        sb.append(cCharAt);
                        sb.append("' in numeric literal");
                        IsEnabledMessageCompanion(sb.toString(), this.IsEnabledMessageCompanion, "");
                        throw new KotlinNothingValueException();
                    }
                    j = (j * 10) - ((long) i2);
                    if (j > 0) {
                        IsEnabledMessageCompanion("Numeric value overflow", this.IsEnabledMessageCompanion, "");
                        throw new KotlinNothingValueException();
                    }
                } else {
                    if (i != iIsEnabledMessage) {
                        IsEnabledMessageCompanion("Unexpected symbol '-' in numeric literal", this.IsEnabledMessageCompanion, "");
                        throw new KotlinNothingValueException();
                    }
                    i++;
                    z3 = true;
                }
            }
            if (iIsEnabledMessage == i || (z3 && iIsEnabledMessage == i - 1)) {
                IsEnabledMessageCompanion("Expected numeric literal", this.IsEnabledMessageCompanion, "");
                throw new KotlinNothingValueException();
            }
            if (z) {
                if (z2) {
                    if (WakelockPlusApiCompanionExternalSyntheticLambda1().charAt(i) != '\"') {
                        IsEnabledMessageCompanion("Expected closing quotation mark", this.IsEnabledMessageCompanion, "");
                        throw new KotlinNothingValueException();
                    }
                    i++;
                } else {
                    IsEnabledMessageCompanion("EOF", this.IsEnabledMessageCompanion, "");
                    throw new KotlinNothingValueException();
                }
            }
            this.IsEnabledMessageCompanion = i;
            if (z3) {
                return j;
            }
            if (j != Long.MIN_VALUE) {
                return -j;
            }
            IsEnabledMessageCompanion("Numeric value overflow", i, "");
            throw new KotlinNothingValueException();
        }
        IsEnabledMessageCompanion("EOF", this.IsEnabledMessageCompanion, "");
        throw new KotlinNothingValueException();
    }

    public final boolean FlutterError() {
        return FlutterError(WakelockPlusApiCodec());
    }

    public final boolean ColorUtils() {
        boolean z;
        int iWakelockPlusApiCodec = WakelockPlusApiCodec();
        if (iWakelockPlusApiCodec != WakelockPlusApiCompanionExternalSyntheticLambda1().length()) {
            if (WakelockPlusApiCompanionExternalSyntheticLambda1().charAt(iWakelockPlusApiCodec) == '\"') {
                iWakelockPlusApiCodec++;
                z = true;
            } else {
                z = false;
            }
            boolean zFlutterError = FlutterError(iWakelockPlusApiCodec);
            if (z) {
                if (this.IsEnabledMessageCompanion != WakelockPlusApiCompanionExternalSyntheticLambda1().length()) {
                    if (WakelockPlusApiCompanionExternalSyntheticLambda1().charAt(this.IsEnabledMessageCompanion) != '\"') {
                        IsEnabledMessageCompanion("Expected closing quotation mark", this.IsEnabledMessageCompanion, "");
                        throw new KotlinNothingValueException();
                    }
                    this.IsEnabledMessageCompanion++;
                } else {
                    IsEnabledMessageCompanion("EOF", this.IsEnabledMessageCompanion, "");
                    throw new KotlinNothingValueException();
                }
            }
            return zFlutterError;
        }
        IsEnabledMessageCompanion("EOF", this.IsEnabledMessageCompanion, "");
        throw new KotlinNothingValueException();
    }

    private final boolean FlutterError(int i) {
        int iIsEnabledMessage = IsEnabledMessage(i);
        if (iIsEnabledMessage >= WakelockPlusApiCompanionExternalSyntheticLambda1().length() || iIsEnabledMessage == -1) {
            IsEnabledMessageCompanion("EOF", this.IsEnabledMessageCompanion, "");
            throw new KotlinNothingValueException();
        }
        int i2 = iIsEnabledMessage + 1;
        int iCharAt = WakelockPlusApiCompanionExternalSyntheticLambda1().charAt(iIsEnabledMessage) | ' ';
        if (iCharAt == 102) {
            IsEnabledMessage("alse", i2);
            return false;
        }
        if (iCharAt == 116) {
            IsEnabledMessage("rue", i2);
            return true;
        }
        StringBuilder sb = new StringBuilder("Expected valid boolean literal prefix, but had '");
        sb.append(Messages_gKt());
        sb.append('\'');
        IsEnabledMessageCompanion(sb.toString(), this.IsEnabledMessageCompanion, "");
        throw new KotlinNothingValueException();
    }

    private final void IsEnabledMessage(String str, int i) {
        if (WakelockPlusApiCompanionExternalSyntheticLambda1().length() - i < str.length()) {
            IsEnabledMessageCompanion("Unexpected end of boolean literal", this.IsEnabledMessageCompanion, "");
            throw new KotlinNothingValueException();
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (WakelockPlusApiCompanionExternalSyntheticLambda1().charAt(i + i2) | ' ')) {
                StringBuilder sb = new StringBuilder("Expected valid boolean literal prefix, but had '");
                sb.append(Messages_gKt());
                sb.append('\'');
                IsEnabledMessageCompanion(sb.toString(), this.IsEnabledMessageCompanion, "");
                throw new KotlinNothingValueException();
            }
        }
        this.IsEnabledMessageCompanion = i + str.length();
    }

    public final String Messages_gKt() {
        String strFlutterError;
        String str = this.ColorUtilsCompanion;
        if (str == null) {
            int iWakelockPlusApiCodec = WakelockPlusApiCodec();
            if (iWakelockPlusApiCodec < WakelockPlusApiCompanionExternalSyntheticLambda1().length() && iWakelockPlusApiCodec != -1) {
                byte bIsEnabledMessage = AbstractJsonLexerKt.IsEnabledMessage(WakelockPlusApiCompanionExternalSyntheticLambda1().charAt(iWakelockPlusApiCodec));
                if (bIsEnabledMessage == 1) {
                    String str2 = this.ColorUtilsCompanion;
                    if (str2 == null) {
                        return ColorUtilsCompanion();
                    }
                    Intrinsics.checkNotNull(str2);
                    this.ColorUtilsCompanion = null;
                    return str2;
                }
                if (bIsEnabledMessage != 0) {
                    StringBuilder sb = new StringBuilder("Expected beginning of the string, but got ");
                    sb.append(WakelockPlusApiCompanionExternalSyntheticLambda1().charAt(iWakelockPlusApiCodec));
                    IsEnabledMessageCompanion(sb.toString(), this.IsEnabledMessageCompanion, "");
                    throw new KotlinNothingValueException();
                }
                boolean z = false;
                while (AbstractJsonLexerKt.IsEnabledMessage(WakelockPlusApiCompanionExternalSyntheticLambda1().charAt(iWakelockPlusApiCodec)) == 0) {
                    iWakelockPlusApiCodec++;
                    if (iWakelockPlusApiCodec >= WakelockPlusApiCompanionExternalSyntheticLambda1().length()) {
                        IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, iWakelockPlusApiCodec);
                        int iIsEnabledMessage = IsEnabledMessage(iWakelockPlusApiCodec);
                        if (iIsEnabledMessage == -1) {
                            this.IsEnabledMessageCompanion = iWakelockPlusApiCodec;
                            IsEnabledMessageCompanion(0, 0);
                            String string = this.ColorUtils.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "");
                            this.ColorUtils.setLength(0);
                            return string;
                        }
                        iWakelockPlusApiCodec = iIsEnabledMessage;
                        z = true;
                    }
                }
                if (!z) {
                    strFlutterError = FlutterError(this.IsEnabledMessageCompanion, iWakelockPlusApiCodec);
                } else {
                    IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, iWakelockPlusApiCodec);
                    String string2 = this.ColorUtils.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "");
                    this.ColorUtils.setLength(0);
                    strFlutterError = string2;
                }
                this.IsEnabledMessageCompanion = iWakelockPlusApiCodec;
                return strFlutterError;
            }
            IsEnabledMessageCompanion("EOF", iWakelockPlusApiCodec, "");
            throw new KotlinNothingValueException();
        }
        Intrinsics.checkNotNull(str);
        this.ColorUtilsCompanion = null;
        return str;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from getter */
    protected final StringBuilder getColorUtils() {
        return this.ColorUtils;
    }
}
