package com.robinhood.ticker;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class LevenshteinUtils {
    public static int[] FlutterError(char[] cArr, char[] cArr2, Set<Character> set) {
        int i;
        char[] cArr3 = cArr;
        char[] cArr4 = cArr2;
        Set<Character> set2 = set;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = i3 == cArr3.length ? 1 : i2;
            int i6 = i4 == cArr4.length ? 1 : i2;
            if (i5 != 0 && i6 != 0) {
                break;
            }
            if (i5 != 0) {
                int length = cArr4.length - i4;
                for (int i7 = i2; i7 < length; i7++) {
                    arrayList.add(1);
                }
            } else if (i6 != 0) {
                int length2 = cArr3.length - i3;
                for (int i8 = i2; i8 < length2; i8++) {
                    arrayList.add(2);
                }
            } else {
                boolean zContains = set2.contains(Character.valueOf(cArr3[i3]));
                boolean zContains2 = set2.contains(Character.valueOf(cArr4[i4]));
                if (zContains && zContains2) {
                    int length3 = i3 + 1;
                    while (true) {
                        if (length3 < cArr3.length) {
                            if (!set2.contains(Character.valueOf(cArr3[length3]))) {
                                break;
                            }
                            length3++;
                        } else {
                            length3 = cArr3.length;
                            break;
                        }
                    }
                    int i9 = length3;
                    int length4 = i4 + 1;
                    while (true) {
                        if (length4 < cArr4.length) {
                            if (!set2.contains(Character.valueOf(cArr4[length4]))) {
                                break;
                            }
                            length4++;
                        } else {
                            length4 = cArr4.length;
                            break;
                        }
                    }
                    int i10 = length4;
                    int i11 = i9 - i3;
                    int i12 = i10 - i4;
                    int iMax = Math.max(i11, i12);
                    if (i11 == i12) {
                        for (int i13 = i2; i13 < iMax; i13++) {
                            arrayList.add(0);
                        }
                        i = i2;
                    } else {
                        int i14 = i11 + 1;
                        int i15 = i12 + 1;
                        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i14, i15);
                        for (int i16 = 0; i16 < i14; i16++) {
                            iArr[i16][0] = i16;
                        }
                        i = 0;
                        for (int i17 = 0; i17 < i15; i17++) {
                            iArr[0][i17] = i17;
                        }
                        int i18 = 1;
                        while (i18 < i14) {
                            int i19 = 1;
                            while (i19 < i15) {
                                int i20 = i18 - 1;
                                int i21 = i15;
                                int i22 = i19 - 1;
                                int i23 = cArr3[i20 + i3] == cArr4[i22 + i4] ? 0 : 1;
                                int[] iArr2 = iArr[i18];
                                int[] iArr3 = iArr[i20];
                                iArr2[i19] = Math.min(iArr3[i19] + 1, Math.min(iArr2[i22] + 1, iArr3[i22] + i23));
                                i19++;
                                cArr3 = cArr;
                                cArr4 = cArr2;
                                i15 = i21;
                                i11 = i11;
                            }
                            i18++;
                            cArr3 = cArr;
                            cArr4 = cArr2;
                        }
                        ArrayList arrayList2 = new ArrayList(iMax * 2);
                        while (true) {
                            if (i11 <= 0 && i12 <= 0) {
                                break;
                            }
                            if (i11 == 0) {
                                arrayList2.add(1);
                            } else {
                                if (i12 == 0) {
                                    arrayList2.add(2);
                                } else {
                                    int i24 = i12 - 1;
                                    int i25 = iArr[i11][i24];
                                    int[] iArr4 = iArr[i11 - 1];
                                    int i26 = iArr4[i12];
                                    int i27 = iArr4[i24];
                                    if (i25 < i26 && i25 < i27) {
                                        arrayList2.add(1);
                                    } else if (i26 < i27) {
                                        arrayList2.add(2);
                                    } else {
                                        arrayList2.add(0);
                                        i11--;
                                    }
                                }
                                i11--;
                            }
                            i12--;
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            arrayList.add(arrayList2.get(size));
                        }
                    }
                    cArr3 = cArr;
                    cArr4 = cArr2;
                    set2 = set;
                    i3 = i9;
                    i4 = i10;
                } else {
                    i = i2;
                    if (zContains) {
                        arrayList.add(1);
                    } else if (zContains2) {
                        arrayList.add(2);
                        i3++;
                        cArr3 = cArr;
                        cArr4 = cArr2;
                        set2 = set;
                    } else {
                        arrayList.add(0);
                        i3++;
                    }
                    i4++;
                    cArr3 = cArr;
                    cArr4 = cArr2;
                    set2 = set;
                }
                i2 = i;
            }
        }
        int[] iArr5 = new int[arrayList.size()];
        while (i2 < arrayList.size()) {
            iArr5[i2] = ((Integer) arrayList.get(i2)).intValue();
            i2++;
        }
        return iArr5;
    }
}
