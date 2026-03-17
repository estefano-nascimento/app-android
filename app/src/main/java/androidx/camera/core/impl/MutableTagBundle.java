package androidx.camera.core.impl;

import android.util.ArrayMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MutableTagBundle extends TagBundle {
    private MutableTagBundle(Map<String, Integer> map) {
        super(map);
    }

    public static MutableTagBundle ColorUtils() {
        return new MutableTagBundle(new ArrayMap());
    }

    public static MutableTagBundle FlutterError(TagBundle tagBundle) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : tagBundle.IsEnabledMessage()) {
            arrayMap.put(str, tagBundle.IsEnabledMessage(str));
        }
        return new MutableTagBundle(arrayMap);
    }

    public final void FlutterError(String str, Integer num) {
        this.FlutterError.put(str, num);
    }

    public final void ColorUtils(TagBundle tagBundle) {
        if (this.FlutterError == null || tagBundle.FlutterError == null) {
            return;
        }
        this.FlutterError.putAll(tagBundle.FlutterError);
    }
}
