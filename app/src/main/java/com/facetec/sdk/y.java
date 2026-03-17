package com.facetec.sdk;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class y {
    q d = new q();
    w b = new w();
    boolean e = false;
    boolean a = false;
    boolean c = false;

    y() {
    }

    final boolean e(List<List<Integer>> list, int i, u uVar) {
        int iMax;
        int i2;
        List list2;
        List<Integer> list3;
        int i3;
        int i4;
        ArrayList arrayList;
        List<Integer> list4;
        int i5;
        boolean z;
        int i6;
        int i7;
        int i8;
        ArrayList arrayList2;
        aa aaVar;
        int iIntValue;
        List<List<Integer>> list5 = list;
        int i9 = i;
        int i10 = 0;
        if (list.size() <= i9) {
            return false;
        }
        List listAsList = Arrays.asList(ad.c(ad.i(list5.subList(0, i9))));
        int i11 = i9;
        int i12 = 0;
        while (true) {
            int i13 = 1;
            if (i11 >= list.size()) {
                return i12 > 0;
            }
            List<Integer> list6 = list5.get(i11);
            int i14 = i10;
            while (true) {
                if (i14 >= list6.size()) {
                    iMax = i10;
                    i2 = iMax;
                    break;
                }
                if (listAsList.contains(list6.get(i14))) {
                    iMax = Math.max(i10, i14 - 4);
                    i2 = 1;
                    break;
                }
                i14 += 3;
            }
            if (uVar == u.INTRA_SESSION || i2 != 0) {
                while (iMax < list6.size()) {
                    ArrayList arrayList3 = new ArrayList();
                    int i15 = i10;
                    while (true) {
                        int i16 = iMax + i15;
                        if (i16 >= list6.size()) {
                            break;
                        }
                        int iIntValue2 = list6.get(i16).intValue();
                        arrayList3.add(Integer.valueOf(iIntValue2));
                        if (e(arrayList3)) {
                            break;
                        }
                        if (iIntValue2 == ((Integer) arrayList3.get(arrayList3.size() - i13)).intValue()) {
                            while (true) {
                                i16 += i13;
                                if (i16 >= list6.size() || iIntValue2 != (iIntValue = list6.get(i16).intValue())) {
                                    break;
                                }
                                arrayList3.add(Integer.valueOf(iIntValue));
                                i15++;
                            }
                        }
                        i15 += i13;
                    }
                    if (e(arrayList3)) {
                        int i17 = i10;
                        while (i17 < list.size() && (uVar == u.INTRA_SESSION || i17 < i9)) {
                            List<Integer> list7 = list5.get(i17);
                            int i18 = i10;
                            while (i18 < list7.size() - arrayList3.size()) {
                                ArrayList arrayList4 = new ArrayList();
                                int i19 = i10;
                                while (i19 < arrayList3.size()) {
                                    int iIntValue3 = list7.get(i18 + i19).intValue();
                                    boolean z2 = iIntValue3 == ((Integer) arrayList3.get(i19)).intValue();
                                    boolean z3 = i18 == iMax && i17 == i11;
                                    if (!z2 || z3) {
                                        break;
                                    }
                                    arrayList4.add(Integer.valueOf(iIntValue3));
                                    if (arrayList4.size() == arrayList3.size()) {
                                        int i20 = i12 + 1;
                                        ArrayList arrayList5 = new ArrayList();
                                        ArrayList arrayList6 = new ArrayList();
                                        list2 = listAsList;
                                        if (uVar == u.INTER_FACETEC_SESSION) {
                                            int i21 = 0;
                                            while (i21 < arrayList3.size()) {
                                                int i22 = iMax + i21;
                                                List<Integer> list8 = list6;
                                                List<Integer> list9 = list7;
                                                int i23 = 0;
                                                int i24 = 0;
                                                while (true) {
                                                    if (i23 < this.b.d.size()) {
                                                        q qVar = this.b.d.get(i23);
                                                        i6 = i20;
                                                        i7 = i19;
                                                        i8 = iMax;
                                                        int i25 = i24;
                                                        int i26 = 0;
                                                        int size = 0;
                                                        while (i26 < qVar.e.size()) {
                                                            List<Integer> list10 = qVar.e.get(i26);
                                                            arrayList2 = arrayList3;
                                                            int i27 = i22 + size;
                                                            int i28 = i22;
                                                            if (i25 == i11 && i27 < qVar.b.size()) {
                                                                aaVar = qVar.b.get(i27);
                                                                break;
                                                            }
                                                            i25++;
                                                            size += list10.size();
                                                            i26++;
                                                            arrayList3 = arrayList2;
                                                            i22 = i28;
                                                        }
                                                        i23++;
                                                        i24 = i25;
                                                        i19 = i7;
                                                        i20 = i6;
                                                        iMax = i8;
                                                    } else {
                                                        i6 = i20;
                                                        i7 = i19;
                                                        i8 = iMax;
                                                        arrayList2 = arrayList3;
                                                        aaVar = new aa();
                                                        break;
                                                    }
                                                }
                                                arrayList5.add(aaVar);
                                                i21++;
                                                list6 = list8;
                                                list7 = list9;
                                                i19 = i7;
                                                i20 = i6;
                                                iMax = i8;
                                                arrayList3 = arrayList2;
                                            }
                                            i5 = i20;
                                            list3 = list6;
                                            i3 = i19;
                                            i4 = iMax;
                                            arrayList = arrayList3;
                                            list4 = list7;
                                            for (int i29 = 0; i29 < arrayList4.size(); i29++) {
                                                arrayList6.add(b(i17, i18 + i29));
                                            }
                                            this.d.g.add(new ArrayList(Arrays.asList(arrayList5, arrayList6)));
                                            z = true;
                                        } else {
                                            i5 = i20;
                                            list3 = list6;
                                            i3 = i19;
                                            i4 = iMax;
                                            arrayList = arrayList3;
                                            list4 = list7;
                                            int i30 = uVar != u.INTRA_SESSION ? 0 : this.b.a;
                                            for (int i31 = 0; i31 < arrayList.size(); i31++) {
                                                arrayList5.add(b(i30 + i11, i4 + i31));
                                            }
                                            for (int i32 = 0; i32 < arrayList4.size(); i32++) {
                                                arrayList6.add(b(i30 + i17, i18 + i32));
                                            }
                                            if (uVar == u.INTRA_SESSION) {
                                                z = true;
                                                this.d.d.add(new ArrayList(Arrays.asList(arrayList5, arrayList6)));
                                            } else {
                                                z = true;
                                                this.d.c.add(new ArrayList(Arrays.asList(arrayList5, arrayList6)));
                                            }
                                        }
                                        i12 = i5;
                                        if (i12 == 5) {
                                            return z;
                                        }
                                    } else {
                                        list2 = listAsList;
                                        list3 = list6;
                                        i3 = i19;
                                        i4 = iMax;
                                        arrayList = arrayList3;
                                        list4 = list7;
                                    }
                                    i19 = i3 + 1;
                                    listAsList = list2;
                                    list6 = list3;
                                    list7 = list4;
                                    iMax = i4;
                                    arrayList3 = arrayList;
                                }
                                i18++;
                                listAsList = listAsList;
                                list6 = list6;
                                list7 = list7;
                                iMax = iMax;
                                arrayList3 = arrayList3;
                                i10 = 0;
                            }
                            i17++;
                            list5 = list;
                            i9 = i;
                            i10 = 0;
                        }
                    }
                    iMax++;
                    list5 = list;
                    i9 = i;
                    listAsList = listAsList;
                    list6 = list6;
                    i10 = 0;
                    i13 = 1;
                }
            }
            i11++;
            list5 = list;
            i9 = i;
            listAsList = listAsList;
            i10 = 0;
        }
    }

    private aa b(int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < this.b.c.size(); i4++) {
            q qVar = this.b.c.get(i4);
            int size = 0;
            for (int i5 = 0; i5 < qVar.e.size(); i5++) {
                List<Integer> list = qVar.e.get(i5);
                int i6 = i2 + size;
                if (i3 == i && i6 < qVar.b.size()) {
                    return qVar.b.get(i6);
                }
                i3++;
                size += list.size();
            }
        }
        return new aa();
    }

    private static boolean e(List<Integer> list) {
        return list.size() >= 3 && ad.h(list);
    }
}
