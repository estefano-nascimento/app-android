package androidx.recyclerview.widget;

import androidx.recyclerview.widget.AdapterHelper;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class OpReorderer {
    final Callback IsEnabledMessage;

    interface Callback {
        AdapterHelper.UpdateOp FlutterError(int i, int i2, int i3, Object obj);

        void FlutterError(AdapterHelper.UpdateOp updateOp);
    }

    OpReorderer(Callback callback) {
        this.IsEnabledMessage = callback;
    }

    static void FlutterError(List<AdapterHelper.UpdateOp> list, int i, AdapterHelper.UpdateOp updateOp, int i2, AdapterHelper.UpdateOp updateOp2) {
        int i3 = updateOp.ColorUtils < updateOp2.FlutterError ? -1 : 0;
        if (updateOp.FlutterError < updateOp2.FlutterError) {
            i3++;
        }
        if (updateOp2.FlutterError <= updateOp.FlutterError) {
            updateOp.FlutterError += updateOp2.ColorUtils;
        }
        if (updateOp2.FlutterError <= updateOp.ColorUtils) {
            updateOp.ColorUtils += updateOp2.ColorUtils;
        }
        updateOp2.FlutterError += i3;
        list.set(i, updateOp2);
        list.set(i2, updateOp);
    }

    static int IsEnabledMessage(List<AdapterHelper.UpdateOp> list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).ColorUtilsCompanion != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }
}
