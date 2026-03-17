package androidx.compose.ui.text;

import androidx.compose.ui.text.AnnotatedString;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a/\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\u0007\u001a1\u0010\t\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0018\u00010\f*\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\u000f\u001a'\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\r0\f*\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\t\u0010\u0011\"\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012"}, d2 = {"", "p0", "p1", "p2", "p3", "", "IsEnabledMessageCompanion", "(IIII)Z", "Landroidx/compose/ui/text/AnnotatedString;", "ColorUtils", "()Landroidx/compose/ui/text/AnnotatedString;", "ColorUtilsCompanion", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/SpanStyle;", "(Landroidx/compose/ui/text/AnnotatedString;II)Ljava/util/List;", "Landroidx/compose/ui/text/ParagraphStyle;", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/ParagraphStyle;)Ljava/util/List;", "Landroidx/compose/ui/text/AnnotatedString;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AnnotatedStringKt {
    private static final AnnotatedString ColorUtils = new AnnotatedString("", null, null, 6, null);

    private static boolean IsEnabledMessageCompanion(int i, int i2, int i3, int i4) {
        if (i > i3 || i4 > i2) {
            return false;
        }
        if (i2 == i4) {
            if ((i3 == i4) != (i == i2)) {
                return false;
            }
        }
        return true;
    }

    public static final List<AnnotatedString.Range<ParagraphStyle>> ColorUtils(AnnotatedString annotatedString, ParagraphStyle paragraphStyle) {
        int length = annotatedString.getColorUtils().length();
        List<AnnotatedString.Range<ParagraphStyle>> listColorUtilsCompanion = annotatedString.ColorUtilsCompanion();
        if (listColorUtilsCompanion == null) {
            listColorUtilsCompanion = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = listColorUtilsCompanion.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            AnnotatedString.Range<ParagraphStyle> range = listColorUtilsCompanion.get(i);
            ParagraphStyle paragraphStyle2 = range.IsEnabledMessageCompanion;
            int i3 = range.ColorUtils;
            int i4 = range.FlutterError;
            if (i3 != i2) {
                arrayList.add(new AnnotatedString.Range(paragraphStyle, i2, i3));
            }
            arrayList.add(new AnnotatedString.Range(paragraphStyle.IsEnabledMessageCompanion(paragraphStyle2), i3, i4));
            i++;
            i2 = i4;
        }
        if (i2 != length) {
            arrayList.add(new AnnotatedString.Range(paragraphStyle, i2, length));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new AnnotatedString.Range(paragraphStyle, 0, 0));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<AnnotatedString.Range<SpanStyle>> ColorUtils(AnnotatedString annotatedString, int i, int i2) {
        List<AnnotatedString.Range<SpanStyle>> listFlutterError;
        if (i == i2 || (listFlutterError = annotatedString.FlutterError()) == null) {
            return null;
        }
        if (i == 0 && i2 >= annotatedString.getColorUtils().length()) {
            return listFlutterError;
        }
        ArrayList arrayList = new ArrayList(listFlutterError.size());
        int size = listFlutterError.size();
        for (int i3 = 0; i3 < size; i3++) {
            AnnotatedString.Range<SpanStyle> range = listFlutterError.get(i3);
            AnnotatedString.Range<SpanStyle> range2 = range;
            if (ColorUtilsCompanion(i, i2, range2.getColorUtils(), range2.getFlutterError())) {
                arrayList.add(range);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            AnnotatedString.Range range3 = (AnnotatedString.Range) arrayList2.get(i4);
            arrayList3.add(new AnnotatedString.Range(range3.ColorUtilsCompanion(), RangesKt.coerceIn(range3.getColorUtils(), i, i2) - i, RangesKt.coerceIn(range3.getFlutterError(), i, i2) - i));
        }
        return arrayList3;
    }

    public static final boolean ColorUtilsCompanion(int i, int i2, int i3, int i4) {
        return Math.max(i, i3) < Math.min(i2, i4) || IsEnabledMessageCompanion(i, i2, i3, i4) || IsEnabledMessageCompanion(i3, i4, i, i2);
    }

    public static final /* synthetic */ List ColorUtilsCompanion(List list, int i, int i2) {
        if (i > i2) {
            StringBuilder sb = new StringBuilder("start (");
            sb.append(i);
            sb.append(") should be less than or equal to end (");
            sb.append(i2);
            sb.append(')');
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            AnnotatedString.Range range = (AnnotatedString.Range) obj;
            if (ColorUtilsCompanion(i, i2, range.getColorUtils(), range.getFlutterError())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            AnnotatedString.Range range2 = (AnnotatedString.Range) arrayList2.get(i4);
            arrayList3.add(new AnnotatedString.Range(range2.ColorUtilsCompanion(), Math.max(i, range2.getColorUtils()) - i, Math.min(i2, range2.getFlutterError()) - i, range2.getIsEnabledMessage()));
        }
        ArrayList arrayList4 = arrayList3;
        return arrayList4.isEmpty() ? null : arrayList4;
    }

    public static final /* synthetic */ List IsEnabledMessageCompanion(AnnotatedString annotatedString, int i, int i2) {
        List<AnnotatedString.Range<? extends Object>> listColorUtils;
        if (i == i2 || (listColorUtils = annotatedString.ColorUtils()) == null) {
            return null;
        }
        if (i == 0 && i2 >= annotatedString.getColorUtils().length()) {
            return listColorUtils;
        }
        ArrayList arrayList = new ArrayList(listColorUtils.size());
        int size = listColorUtils.size();
        for (int i3 = 0; i3 < size; i3++) {
            AnnotatedString.Range<? extends Object> range = listColorUtils.get(i3);
            AnnotatedString.Range<? extends Object> range2 = range;
            if (ColorUtilsCompanion(i, i2, range2.getColorUtils(), range2.getFlutterError())) {
                arrayList.add(range);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            AnnotatedString.Range range3 = (AnnotatedString.Range) arrayList2.get(i4);
            arrayList3.add(new AnnotatedString.Range(range3.ColorUtilsCompanion(), RangesKt.coerceIn(range3.getColorUtils(), i, i2) - i, RangesKt.coerceIn(range3.getFlutterError(), i, i2) - i, range3.getIsEnabledMessage()));
        }
        return arrayList3;
    }

    public static final /* synthetic */ List ColorUtilsCompanion(AnnotatedString annotatedString, int i, int i2) {
        List<AnnotatedString.Range<ParagraphStyle>> listColorUtilsCompanion;
        if (i == i2 || (listColorUtilsCompanion = annotatedString.ColorUtilsCompanion()) == null) {
            return null;
        }
        if (i == 0 && i2 >= annotatedString.getColorUtils().length()) {
            return listColorUtilsCompanion;
        }
        ArrayList arrayList = new ArrayList(listColorUtilsCompanion.size());
        int size = listColorUtilsCompanion.size();
        for (int i3 = 0; i3 < size; i3++) {
            AnnotatedString.Range<ParagraphStyle> range = listColorUtilsCompanion.get(i3);
            AnnotatedString.Range<ParagraphStyle> range2 = range;
            if (ColorUtilsCompanion(i, i2, range2.getColorUtils(), range2.getFlutterError())) {
                arrayList.add(range);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            AnnotatedString.Range range3 = (AnnotatedString.Range) arrayList2.get(i4);
            arrayList3.add(new AnnotatedString.Range(range3.ColorUtilsCompanion(), RangesKt.coerceIn(range3.getColorUtils(), i, i2) - i, RangesKt.coerceIn(range3.getFlutterError(), i, i2) - i));
        }
        return arrayList3;
    }

    public static final /* synthetic */ AnnotatedString FlutterError(AnnotatedString annotatedString, int i, int i2) {
        String str;
        if (i == i2) {
            str = "";
        } else {
            String strSubstring = annotatedString.getColorUtils().substring(i, i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "");
            str = strSubstring;
        }
        return new AnnotatedString(str, ColorUtils(annotatedString, i, i2), null, null, 12, null);
    }

    public static final AnnotatedString ColorUtils() {
        return ColorUtils;
    }
}
