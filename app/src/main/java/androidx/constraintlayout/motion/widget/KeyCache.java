package androidx.constraintlayout.motion.widget;

import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class KeyCache {
    HashMap<Object, HashMap<String, float[]>> ColorUtils = new HashMap<>();

    final float FlutterError(Object obj, String str) {
        if (!this.ColorUtils.containsKey(obj)) {
            return Float.NaN;
        }
        HashMap<String, float[]> map = this.ColorUtils.get(obj);
        if (!map.containsKey(str)) {
            return Float.NaN;
        }
        float[] fArr = map.get(str);
        if (fArr.length > 0) {
            return fArr[0];
        }
        return Float.NaN;
    }
}
