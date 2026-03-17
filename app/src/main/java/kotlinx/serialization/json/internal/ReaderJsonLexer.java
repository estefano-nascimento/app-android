package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u0006\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0006\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0013J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\tR\u0014\u0010\u0006\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0019\u001a\u00020\u001b8\u0015X\u0094\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR\u0016\u0010\u000b\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e"}, d2 = {"Lkotlinx/serialization/json/internal/ReaderJsonLexer;", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "", "p0", "p1", "", "IsEnabledMessageCompanion", "(II)V", "", "()Z", "", "ColorUtilsCompanion", "()Ljava/lang/String;", "(Ljava/lang/String;Z)Ljava/lang/String;", "", "IsEnabledMessage", "()B", "WakelockPlusApi", "()V", "(I)I", "(I)V", "FlutterError", "(II)Ljava/lang/String;", "_CREATION", "Lkotlinx/serialization/json/internal/SerialReader;", "ColorUtils", "Lkotlinx/serialization/json/internal/SerialReader;", "Lkotlinx/serialization/json/internal/ArrayAsSequence;", "Lkotlinx/serialization/json/internal/ArrayAsSequence;", "ToggleMessageCompanion", "I"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ReaderJsonLexer extends AbstractJsonLexer {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SerialReader IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ArrayAsSequence ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final boolean _CREATION() {
        int iWakelockPlusApiCodec = WakelockPlusApiCodec();
        if (iWakelockPlusApiCodec >= this.ColorUtils.getIsEnabledMessage() || iWakelockPlusApiCodec == -1 || this.ColorUtils.charAt(iWakelockPlusApiCodec) != ',') {
            return false;
        }
        this.IsEnabledMessageCompanion++;
        int i = this.IsEnabledMessageCompanion;
        return true;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final void WakelockPlusApi() {
        int isEnabledMessage = this.ColorUtils.getIsEnabledMessage() - this.IsEnabledMessageCompanion;
        if (isEnabledMessage > this.ColorUtilsCompanion) {
            return;
        }
        IsEnabledMessageCompanion(isEnabledMessage);
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final String ColorUtilsCompanion() {
        IsEnabledMessage('\"');
        int i = this.IsEnabledMessageCompanion;
        ArrayAsSequence arrayAsSequence = this.ColorUtils;
        int isEnabledMessage = arrayAsSequence.getIsEnabledMessage();
        int i2 = i;
        while (true) {
            if (i2 >= isEnabledMessage) {
                i2 = -1;
                break;
            }
            if (arrayAsSequence.charAt(i2) == '\"') {
                break;
            }
            i2++;
        }
        if (i2 == -1) {
            int iIsEnabledMessage = IsEnabledMessage(i);
            if (iIsEnabledMessage == -1) {
                ColorUtilsCompanion((byte) 1);
                throw new KotlinNothingValueException();
            }
            return FlutterError(this.ColorUtils, this.IsEnabledMessageCompanion, iIsEnabledMessage);
        }
        for (int i3 = i; i3 < i2; i3++) {
            if (this.ColorUtils.charAt(i3) == '\\') {
                return FlutterError(this.ColorUtils, this.IsEnabledMessageCompanion, i3);
            }
        }
        this.IsEnabledMessageCompanion = i2 + 1;
        ArrayAsSequence arrayAsSequence2 = this.ColorUtils;
        return StringsKt.concatToString(arrayAsSequence2.ColorUtils, i, Math.min(i2, arrayAsSequence2.getIsEnabledMessage()));
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    protected final void IsEnabledMessageCompanion(int p0, int p1) {
        StringBuilder sbWakelockPlusApiCompanionExternalSyntheticLambda0 = getColorUtils();
        sbWakelockPlusApiCompanionExternalSyntheticLambda0.append(this.ColorUtils.ColorUtils, p0, p1 - p0);
        Intrinsics.checkNotNullExpressionValue(sbWakelockPlusApiCompanionExternalSyntheticLambda0, "");
    }

    private final void IsEnabledMessageCompanion(int p0) {
        char[] cArr = this.ColorUtils.ColorUtils;
        if (p0 != 0) {
            ArraysKt.copyInto(cArr, cArr, 0, this.IsEnabledMessageCompanion, this.IsEnabledMessageCompanion + p0);
        }
        int isEnabledMessage = this.ColorUtils.getIsEnabledMessage();
        while (true) {
            if (p0 == isEnabledMessage) {
                break;
            }
            int iColorUtils = this.IsEnabledMessageCompanion.ColorUtils(cArr, p0, isEnabledMessage - p0);
            if (iColorUtils == -1) {
                ArrayAsSequence arrayAsSequence = this.ColorUtils;
                arrayAsSequence.IsEnabledMessage = Math.min(arrayAsSequence.ColorUtils.length, p0);
                this.ColorUtilsCompanion = -1;
                break;
            }
            p0 += iColorUtils;
        }
        this.IsEnabledMessageCompanion = 0;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final boolean IsEnabledMessageCompanion() {
        int isEnabledMessage = this.ColorUtils.getIsEnabledMessage() - this.IsEnabledMessageCompanion;
        if (isEnabledMessage <= this.ColorUtilsCompanion) {
            IsEnabledMessageCompanion(isEnabledMessage);
        }
        int i = this.IsEnabledMessageCompanion;
        while (true) {
            int iIsEnabledMessage = IsEnabledMessage(i);
            if (iIsEnabledMessage != -1) {
                char cCharAt = this.ColorUtils.charAt(iIsEnabledMessage);
                if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                    this.IsEnabledMessageCompanion = iIsEnabledMessage;
                    return IsEnabledMessageCompanion(cCharAt);
                }
                i = iIsEnabledMessage + 1;
            } else {
                this.IsEnabledMessageCompanion = iIsEnabledMessage;
                return false;
            }
        }
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final byte IsEnabledMessage() {
        int isEnabledMessage = this.ColorUtils.getIsEnabledMessage() - this.IsEnabledMessageCompanion;
        if (isEnabledMessage <= this.ColorUtilsCompanion) {
            IsEnabledMessageCompanion(isEnabledMessage);
        }
        ArrayAsSequence arrayAsSequence = this.ColorUtils;
        int i = this.IsEnabledMessageCompanion;
        while (true) {
            int iIsEnabledMessage = IsEnabledMessage(i);
            if (iIsEnabledMessage != -1) {
                int i2 = iIsEnabledMessage + 1;
                byte bIsEnabledMessage = AbstractJsonLexerKt.IsEnabledMessage(arrayAsSequence.charAt(iIsEnabledMessage));
                if (bIsEnabledMessage != 3) {
                    this.IsEnabledMessageCompanion = i2;
                    return bIsEnabledMessage;
                }
                i = i2;
            } else {
                this.IsEnabledMessageCompanion = iIsEnabledMessage;
                return (byte) 10;
            }
        }
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final /* bridge */ /* synthetic */ CharSequence WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.ColorUtils;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final int IsEnabledMessage(int p0) {
        if (p0 < this.ColorUtils.getIsEnabledMessage()) {
            return p0;
        }
        this.IsEnabledMessageCompanion = p0;
        int isEnabledMessage = this.ColorUtils.getIsEnabledMessage() - this.IsEnabledMessageCompanion;
        if (isEnabledMessage <= this.ColorUtilsCompanion) {
            IsEnabledMessageCompanion(isEnabledMessage);
        }
        return (this.IsEnabledMessageCompanion != 0 || this.ColorUtils.length() == 0) ? -1 : 0;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final String FlutterError(int p0, int p1) {
        ArrayAsSequence arrayAsSequence = this.ColorUtils;
        return StringsKt.concatToString(arrayAsSequence.ColorUtils, p0, Math.min(p1, arrayAsSequence.getIsEnabledMessage()));
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public final String ColorUtilsCompanion(String p0, boolean p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return null;
    }
}
