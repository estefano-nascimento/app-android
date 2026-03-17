package androidx.compose.ui.text;

import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\u0010\u000e\n\u0000\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0006\u001a\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\u0006\u001a$\u0010\t\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001c\u0010\b\u001a\u00020\f*\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"", "p0", "Landroidx/compose/ui/text/TextRange;", "FlutterError", "(I)J", "p1", "(II)J", "", "ColorUtilsCompanion", "ColorUtils", "(JI)J", "", "", "(Ljava/lang/CharSequence;J)Ljava/lang/String;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextRangeKt {
    public static final String ColorUtilsCompanion(CharSequence charSequence, long j) {
        return charSequence.subSequence(TextRange.ToggleMessageCompanion(j), TextRange.ToggleMessage(j)).toString();
    }

    public static final long FlutterError(int i, int i2) {
        return TextRange.IsEnabledMessageCompanion(ColorUtilsCompanion(i, i2));
    }

    public static final long ColorUtils(long j, int i) {
        int iCoerceIn = RangesKt.coerceIn(TextRange.Messages_gKt(j), 0, i);
        int iCoerceIn2 = RangesKt.coerceIn(TextRange.IsEnabledMessage(j), 0, i);
        return (iCoerceIn == TextRange.Messages_gKt(j) && iCoerceIn2 == TextRange.IsEnabledMessage(j)) ? j : TextRange.IsEnabledMessageCompanion(ColorUtilsCompanion(iCoerceIn, iCoerceIn2));
    }

    private static final long ColorUtilsCompanion(int i, int i2) {
        if (i < 0) {
            StringBuilder sb = new StringBuilder("start cannot be negative. [start: ");
            sb.append(i);
            sb.append(", end: ");
            sb.append(i2);
            sb.append(']');
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (i2 >= 0) {
            return (((long) i2) & KeyboardMap.kValueMask) | (((long) i) << 32);
        }
        StringBuilder sb2 = new StringBuilder("end cannot be negative. [start: ");
        sb2.append(i);
        sb2.append(", end: ");
        sb2.append(i2);
        sb2.append(']');
        throw new IllegalArgumentException(sb2.toString().toString());
    }

    public static final long FlutterError(int i) {
        return TextRange.IsEnabledMessageCompanion(ColorUtilsCompanion(i, i));
    }
}
