package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class SurfaceCombination {
    public final List<SurfaceConfig> IsEnabledMessage = new ArrayList();

    private static void IsEnabledMessage(List<int[]> list, int i, int[] iArr, int i2) {
        int i3;
        if (i2 >= iArr.length) {
            list.add((int[]) iArr.clone());
            return;
        }
        for (int i4 = 0; i4 < i; i4++) {
            while (true) {
                if (i3 < i2) {
                    i3 = i4 != iArr[i3] ? i3 + 1 : 0;
                } else {
                    iArr[i2] = i4;
                    IsEnabledMessage(list, i, iArr, i2 + 1);
                    break;
                }
            }
        }
    }

    public final boolean IsEnabledMessage(List<SurfaceConfig> list) {
        if (list.isEmpty()) {
            return true;
        }
        if (list.size() > this.IsEnabledMessage.size()) {
            return false;
        }
        int size = this.IsEnabledMessage.size();
        ArrayList<int[]> arrayList = new ArrayList();
        IsEnabledMessage(arrayList, size, new int[size], 0);
        for (int[] iArr : arrayList) {
            boolean zIsEnabledMessage = true;
            for (int i = 0; i < this.IsEnabledMessage.size() && (iArr[i] >= list.size() || ((zIsEnabledMessage = zIsEnabledMessage & this.IsEnabledMessage.get(i).IsEnabledMessage(list.get(iArr[i]))))); i++) {
            }
            if (zIsEnabledMessage) {
                return true;
            }
        }
        return false;
    }
}
