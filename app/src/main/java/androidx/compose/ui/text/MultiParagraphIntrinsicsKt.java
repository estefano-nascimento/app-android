package androidx.compose.ui.text;

import androidx.compose.ui.text.AnnotatedString;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MultiParagraphIntrinsicsKt {
    public static final /* synthetic */ List IsEnabledMessageCompanion(List list, int i, int i2) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            AnnotatedString.Range range = (AnnotatedString.Range) obj;
            if (AnnotatedStringKt.ColorUtilsCompanion(i, i2, range.getColorUtils(), range.getFlutterError())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            ArrayList arrayList4 = arrayList3;
            AnnotatedString.Range range2 = (AnnotatedString.Range) arrayList2.get(i4);
            if (i > range2.getColorUtils() || range2.getFlutterError() > i2) {
                throw new IllegalArgumentException("placeholder can not overlap with paragraph.".toString());
            }
            arrayList4.add(new AnnotatedString.Range(range2.ColorUtilsCompanion(), range2.getColorUtils() - i, range2.getFlutterError() - i));
        }
        return arrayList3;
    }
}
