package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u000e\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u000e\u0010\u0012J\u0017\u0010\u000e\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u000e\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\bR\u0014\u0010\u001a\u001a\u00020\u00028\u0015X\u0095\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lkotlinx/serialization/json/internal/StringJsonLexer;", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "IsEnabledMessageCompanion", "()Z", "ColorUtilsCompanion", "()Ljava/lang/String;", "p1", "(Ljava/lang/String;Z)Ljava/lang/String;", "", "IsEnabledMessage", "()B", "", "", "(C)V", "", "(I)I", "WakelockPlusApiCodec", "()I", "_CREATION", "ColorUtils", "Ljava/lang/String;", "FlutterError"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class StringJsonLexer extends AbstractJsonLexer {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String FlutterError;

    public StringJsonLexer(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.FlutterError = str;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final boolean _CREATION() {
        int iWakelockPlusApiCodec = WakelockPlusApiCodec();
        if (iWakelockPlusApiCodec == this.FlutterError.length() || iWakelockPlusApiCodec == -1 || this.FlutterError.charAt(iWakelockPlusApiCodec) != ',') {
            return false;
        }
        this.IsEnabledMessageCompanion++;
        int i = this.IsEnabledMessageCompanion;
        return true;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final boolean IsEnabledMessageCompanion() {
        int i = this.IsEnabledMessageCompanion;
        if (i == -1) {
            return false;
        }
        while (i < this.FlutterError.length()) {
            char cCharAt = this.FlutterError.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.IsEnabledMessageCompanion = i;
                return IsEnabledMessageCompanion(cCharAt);
            }
            i++;
        }
        this.IsEnabledMessageCompanion = i;
        return false;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final int WakelockPlusApiCodec() {
        char cCharAt;
        int i = this.IsEnabledMessageCompanion;
        if (i == -1) {
            return i;
        }
        while (i < this.FlutterError.length() && ((cCharAt = this.FlutterError.charAt(i)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i++;
        }
        this.IsEnabledMessageCompanion = i;
        return i;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final void IsEnabledMessage(char p0) {
        if (this.IsEnabledMessageCompanion == -1) {
            FlutterError(p0);
        }
        String str = this.FlutterError;
        while (this.IsEnabledMessageCompanion < str.length()) {
            int i = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt == p0) {
                    return;
                } else {
                    FlutterError(p0);
                }
            }
        }
        FlutterError(p0);
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final String ColorUtilsCompanion() {
        IsEnabledMessage('\"');
        int i = this.IsEnabledMessageCompanion;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) this.FlutterError, '\"', i, false, 4, (Object) null);
        if (iIndexOf$default == -1) {
            ColorUtilsCompanion((byte) 1);
            throw new KotlinNothingValueException();
        }
        for (int i2 = i; i2 < iIndexOf$default; i2++) {
            if (this.FlutterError.charAt(i2) == '\\') {
                return FlutterError(this.FlutterError, this.IsEnabledMessageCompanion, i2);
            }
        }
        this.IsEnabledMessageCompanion = iIndexOf$default + 1;
        String strSubstring = this.FlutterError.substring(i, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "");
        return strSubstring;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final String ColorUtilsCompanion(String p0, boolean p1) {
        String strWakelockPlusApiCompanion;
        Intrinsics.checkNotNullParameter(p0, "");
        int i = this.IsEnabledMessageCompanion;
        try {
            if (IsEnabledMessage() != 6) {
                return null;
            }
            if (!Intrinsics.areEqual(p1 ? ColorUtilsCompanion() : WakelockPlusApiCompanion(), p0)) {
                return null;
            }
            if (IsEnabledMessage() != 5) {
                return null;
            }
            if (p1) {
                if (this.ColorUtilsCompanion != null) {
                    strWakelockPlusApiCompanion = this.ColorUtilsCompanion;
                    Intrinsics.checkNotNull(strWakelockPlusApiCompanion);
                    this.ColorUtilsCompanion = null;
                } else {
                    strWakelockPlusApiCompanion = ColorUtilsCompanion();
                }
            } else {
                strWakelockPlusApiCompanion = WakelockPlusApiCompanion();
            }
            return strWakelockPlusApiCompanion;
        } finally {
            this.IsEnabledMessageCompanion = i;
        }
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final byte IsEnabledMessage() {
        String str = this.FlutterError;
        while (this.IsEnabledMessageCompanion != -1 && this.IsEnabledMessageCompanion < str.length()) {
            int i = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = i + 1;
            byte bIsEnabledMessage = AbstractJsonLexerKt.IsEnabledMessage(str.charAt(i));
            if (bIsEnabledMessage != 3) {
                return bIsEnabledMessage;
            }
        }
        return (byte) 10;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final /* bridge */ /* synthetic */ CharSequence WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.FlutterError;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final int IsEnabledMessage(int p0) {
        if (p0 >= this.FlutterError.length()) {
            return -1;
        }
        return p0;
    }
}
