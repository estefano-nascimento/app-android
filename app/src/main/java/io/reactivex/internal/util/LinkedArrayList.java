package io.reactivex.internal.util;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes11.dex */
public class LinkedArrayList {
    final int FlutterError;
    Object[] IsEnabledMessage;
    volatile int IsEnabledMessageCompanion;

    public String toString() {
        int i = this.FlutterError;
        int i2 = this.IsEnabledMessageCompanion;
        ArrayList arrayList = new ArrayList(i2 + 1);
        Object[] objArr = this.IsEnabledMessage;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            arrayList.add(objArr[i4]);
            i3++;
            i4++;
            if (i4 == i) {
                objArr = (Object[]) objArr[i];
                i4 = 0;
            }
        }
        return arrayList.toString();
    }
}
