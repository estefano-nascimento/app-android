package com.xpinc.soma.donutchart;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u001a)\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u00042\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "p0", "", "p1", "", "ColorUtilsCompanion", "(I[Ljava/lang/Integer;)Ljava/util/List;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SomaDonutChartColorPaletteKt {
    public static final List<Integer> ColorUtilsCompanion(int i, Integer[] numArr) {
        Intrinsics.checkNotNullParameter(numArr, "");
        int length = i - numArr.length;
        int i2 = 0;
        if (length <= 0) {
            if (length != 0) {
                ArrayList arrayList = new ArrayList();
                while (i2 < i) {
                    arrayList.add(numArr[i2]);
                    i2++;
                }
                return arrayList;
            }
            ArrayList arrayList2 = new ArrayList(numArr.length);
            int length2 = numArr.length;
            while (i2 < length2) {
                arrayList2.add(Integer.valueOf(numArr[i2].intValue()));
                i2++;
            }
            return arrayList2;
        }
        int i3 = i - 1;
        List listMutableListOf = CollectionsKt.mutableListOf(Integer.valueOf(((Number) ArraysKt.first(numArr)).intValue()));
        List listSubList = ArraysKt.asList(numArr).subList(1, numArr.length);
        int size = listSubList.size();
        int i4 = i3 % size;
        int i5 = i3 - i4;
        if (i5 > 0) {
            int i6 = i5 / size;
            for (int i7 = 0; i7 < i6; i7++) {
                CollectionsKt.addAll(listMutableListOf, listSubList);
            }
        }
        if (i4 > 0) {
            while (i2 < i4) {
                listMutableListOf.add(listSubList.get(i2));
                i2++;
            }
        }
        List list = listMutableListOf;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(Integer.valueOf(((Number) it.next()).intValue()));
        }
        return arrayList3;
    }
}
