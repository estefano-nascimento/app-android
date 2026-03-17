package androidx.compose.ui.text;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a%\u0010\u0005\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u0007\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a%\u0010\t\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\n\u001a<\u0010\u0007\u001a\u00020\r2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\fH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"", "Landroidx/compose/ui/text/ParagraphInfo;", "p0", "", "p1", "IsEnabledMessage", "(Ljava/util/List;I)I", "IsEnabledMessageCompanion", "", "ColorUtils", "(Ljava/util/List;F)I", "Landroidx/compose/ui/text/TextRange;", "Lkotlin/Function1;", "", "p2", "(Ljava/util/List;JLkotlin/jvm/functions/Function1;)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MultiParagraphKt {
    public static final void IsEnabledMessageCompanion(List<ParagraphInfo> list, long j, Function1<? super ParagraphInfo, Unit> function1) {
        int size = list.size();
        for (int iIsEnabledMessage = IsEnabledMessage(list, TextRange.ToggleMessageCompanion(j)); iIsEnabledMessage < size; iIsEnabledMessage++) {
            ParagraphInfo paragraphInfo = list.get(iIsEnabledMessage);
            if (paragraphInfo.getIsEnabledMessageCompanion() >= TextRange.ToggleMessage(j)) {
                return;
            }
            if (paragraphInfo.getIsEnabledMessageCompanion() != paragraphInfo.getIsEnabledMessage()) {
                function1.invoke(paragraphInfo);
            }
        }
    }

    public static final int IsEnabledMessage(List<ParagraphInfo> list, int i) {
        byte b;
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            ParagraphInfo paragraphInfo = list.get(i3);
            if (paragraphInfo.getIsEnabledMessageCompanion() > i) {
                b = 1;
            } else {
                b = paragraphInfo.getIsEnabledMessage() <= i ? (byte) -1 : (byte) 0;
            }
            if (b < 0) {
                i2 = i3 + 1;
            } else {
                if (b <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int ColorUtils(List<ParagraphInfo> list, float f) {
        int size = list.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            ParagraphInfo paragraphInfo = list.get(i2);
            byte b = paragraphInfo.WakelockPlusApiCompanion > f ? (byte) 1 : paragraphInfo.ColorUtilsCompanion <= f ? (byte) -1 : (byte) 0;
            if (b < 0) {
                i = i2 + 1;
            } else {
                if (b <= 0) {
                    return i2;
                }
                size = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public static final int IsEnabledMessageCompanion(List<ParagraphInfo> list, int i) {
        byte b;
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            ParagraphInfo paragraphInfo = list.get(i3);
            if (paragraphInfo.ToggleMessage > i) {
                b = 1;
            } else {
                b = paragraphInfo.FlutterError <= i ? (byte) -1 : (byte) 0;
            }
            if (b < 0) {
                i2 = i3 + 1;
            } else {
                if (b <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }
}
