package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.text2.input.internal.ChangeTracker;
import androidx.compose.foundation.text2.input.internal.PartialGapBuffer;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001'B'\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u0004\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000b\u001a\u00060\u0001j\u0002`\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000b\u0010\u000eJ-\u0010\u000b\u001a\u00060\u0001j\u0002`\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u000b\u0010\u0010J'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0019ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\rH\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0012\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R!\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00198\u0007@BX\u0086\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001b\u0010%R\u0014\u0010\"\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010&\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text2/input/TextFieldBuffer;", "Ljava/lang/Appendable;", "Lkotlin/text/ColorUtilsCompanion;", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "p0", "Landroidx/compose/foundation/text2/input/internal/ChangeTracker;", "p1", "p2", "<init>", "(Landroidx/compose/foundation/text2/input/TextFieldCharSequence;Landroidx/compose/foundation/text2/input/internal/ChangeTracker;Landroidx/compose/foundation/text2/input/TextFieldCharSequence;)V", "", "append", "(C)Ljava/lang/Appendable;", "", "(Ljava/lang/CharSequence;)Ljava/lang/Appendable;", "", "(Ljava/lang/CharSequence;II)Ljava/lang/Appendable;", "", "ColorUtils", "(III)V", "p3", "p4", "(IILjava/lang/CharSequence;II)V", "ColorUtilsCompanion", "()V", "Landroidx/compose/ui/text/TextRange;", "(J)V", "IsEnabledMessageCompanion", "(Ljava/lang/CharSequence;)V", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/text2/input/internal/PartialGapBuffer;", "Landroidx/compose/foundation/text2/input/internal/PartialGapBuffer;", "IsEnabledMessage", "Landroidx/compose/foundation/text2/input/internal/ChangeTracker;", "FlutterError", "J", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "ChangeList"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldBuffer implements Appendable {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final TextFieldCharSequence IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final PartialGapBuffer ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public ChangeTracker FlutterError;
    public long IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text2/input/TextFieldBuffer$ChangeList;", "", "", "p0", "Landroidx/compose/ui/text/TextRange;", "IsEnabledMessage", "(I)J", "ColorUtils", "ColorUtilsCompanion", "()I", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface ChangeList {
        long ColorUtils(int p0);

        int ColorUtilsCompanion();

        long IsEnabledMessage(int p0);
    }

    public TextFieldBuffer(TextFieldCharSequence textFieldCharSequence, ChangeTracker changeTracker, TextFieldCharSequence textFieldCharSequence2) {
        this.IsEnabledMessage = textFieldCharSequence2;
        this.ColorUtils = new PartialGapBuffer(textFieldCharSequence);
        this.FlutterError = changeTracker != null ? new ChangeTracker(changeTracker) : null;
        this.IsEnabledMessageCompanion = textFieldCharSequence.ColorUtils();
    }

    public /* synthetic */ TextFieldBuffer(TextFieldCharSequence textFieldCharSequence, ChangeTracker changeTracker, TextFieldCharSequence textFieldCharSequence2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textFieldCharSequence, (i & 2) != 0 ? null : changeTracker, (i & 4) != 0 ? textFieldCharSequence : textFieldCharSequence2);
    }

    public final void ColorUtils(int p0, int p1, CharSequence p2, int p3, int p4) {
        if (p0 > p1) {
            StringBuilder sb = new StringBuilder("Expected start=");
            sb.append(p0);
            sb.append(" <= end=");
            sb.append(p1);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (p3 > p4) {
            StringBuilder sb2 = new StringBuilder("Expected textStart=");
            sb2.append(p3);
            sb2.append(" <= textEnd=");
            sb2.append(p4);
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        ColorUtils(p0, p1, p4 - p3);
        this.ColorUtils.IsEnabledMessageCompanion(p0, p1, p2, p3, p4);
    }

    public final void IsEnabledMessageCompanion(CharSequence p0) {
        int i;
        int i2;
        int i3;
        int i4;
        PartialGapBuffer partialGapBuffer = this.ColorUtils;
        int length = partialGapBuffer.length();
        int length2 = p0.length();
        int i5 = 0;
        if (partialGapBuffer.length() <= 0 || p0.length() <= 0) {
            i = length;
            i2 = length2;
            i3 = 0;
            i4 = 0;
        } else {
            boolean z = false;
            int i6 = 0;
            boolean z2 = false;
            while (true) {
                if (!z) {
                    if (partialGapBuffer.charAt(i5) == p0.charAt(i6)) {
                        i5++;
                        i6++;
                    } else {
                        z = true;
                    }
                }
                if (!z2) {
                    int i7 = length - 1;
                    int i8 = length2 - 1;
                    if (partialGapBuffer.charAt(i7) == p0.charAt(i8)) {
                        length = i7;
                        length2 = i8;
                    } else {
                        z2 = true;
                    }
                }
                if (i5 >= length || i6 >= length2 || (z && z2)) {
                    break;
                }
            }
            i = length;
            i2 = length2;
            i3 = i5;
            i4 = i6;
        }
        if (i3 < i || i4 < i2) {
            ColorUtils(i3, i, p0, i4, i2);
        }
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence p0) {
        if (p0 != null) {
            ColorUtils(this.ColorUtils.length(), this.ColorUtils.length(), p0.length());
            PartialGapBuffer partialGapBuffer = this.ColorUtils;
            partialGapBuffer.IsEnabledMessageCompanion(partialGapBuffer.length(), this.ColorUtils.length(), p0, 0, p0.length());
        }
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence p0, int p1, int p2) {
        if (p0 != null) {
            ColorUtils(this.ColorUtils.length(), this.ColorUtils.length(), p2 - p1);
            PartialGapBuffer partialGapBuffer = this.ColorUtils;
            int length = partialGapBuffer.length();
            int length2 = this.ColorUtils.length();
            CharSequence charSequenceSubSequence = p0.subSequence(p1, p2);
            partialGapBuffer.IsEnabledMessageCompanion(length, length2, charSequenceSubSequence, 0, charSequenceSubSequence.length());
        }
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char p0) {
        ColorUtils(this.ColorUtils.length(), this.ColorUtils.length(), 1);
        PartialGapBuffer partialGapBuffer = this.ColorUtils;
        int length = partialGapBuffer.length();
        int length2 = this.ColorUtils.length();
        String strValueOf = String.valueOf(p0);
        partialGapBuffer.IsEnabledMessageCompanion(length, length2, strValueOf, 0, strValueOf.length());
        return this;
    }

    private final void ColorUtils(int p0, int p1, int p2) {
        int i;
        ChangeTracker changeTracker = this.FlutterError;
        if (changeTracker == null) {
            changeTracker = new ChangeTracker(null, 1, 0 == true ? 1 : 0);
            this.FlutterError = changeTracker;
        }
        changeTracker.IsEnabledMessageCompanion(p0, p1, p2);
        int iMin = Math.min(p0, p1);
        int iMax = Math.max(p0, p1);
        int iToggleMessageCompanion = TextRange.ToggleMessageCompanion(this.IsEnabledMessageCompanion);
        int iToggleMessage = TextRange.ToggleMessage(this.IsEnabledMessageCompanion);
        if (iToggleMessage < iMin) {
            return;
        }
        if (iToggleMessageCompanion <= iMin && iMax <= iToggleMessage) {
            i = p2 - (iMax - iMin);
            if (iToggleMessageCompanion == iToggleMessage) {
                iToggleMessageCompanion += i;
            }
            iMin = iToggleMessage + i;
        } else if (iToggleMessageCompanion > iMin && iToggleMessage < iMax) {
            iMin += p2;
            iToggleMessageCompanion = iMin;
        } else if (iToggleMessageCompanion >= iMax) {
            i = p2 - (iMax - iMin);
            iToggleMessageCompanion += i;
            iMin = iToggleMessage + i;
        } else if (iMin < iToggleMessageCompanion) {
            iToggleMessageCompanion = iMin + p2;
            i = p2 - (iMax - iMin);
            iMin = iToggleMessage + i;
        }
        this.IsEnabledMessageCompanion = TextRangeKt.FlutterError(iToggleMessageCompanion, iMin);
    }

    public final String toString() {
        return this.ColorUtils.toString();
    }

    public final void ColorUtilsCompanion() {
        int length = this.ColorUtils.length();
        String string = this.IsEnabledMessage.toString();
        ColorUtils(0, length, string, 0, string.length());
        this.IsEnabledMessageCompanion = this.IsEnabledMessage.ColorUtils();
        ChangeTracker changeTracker = this.FlutterError;
        if (changeTracker != null) {
            changeTracker.IsEnabledMessage.FlutterError();
        }
    }

    public final void ColorUtils(long p0) {
        long jFlutterError = TextRangeKt.FlutterError(0, this.ColorUtils.length());
        if (TextRange.ColorUtilsCompanion(jFlutterError, p0)) {
            this.IsEnabledMessageCompanion = p0;
            return;
        }
        StringBuilder sb = new StringBuilder("Expected ");
        sb.append((Object) TextRange.WakelockPlusApiCompanioncodec2(p0));
        sb.append(" to be in ");
        sb.append((Object) TextRange.WakelockPlusApiCompanioncodec2(jFlutterError));
        sb.append(" (");
        sb.append("chars");
        sb.append(')');
        throw new IllegalArgumentException(sb.toString().toString());
    }
}
