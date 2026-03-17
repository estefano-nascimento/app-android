package androidx.camera.core.impl;

import android.util.ArrayMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class TagBundle {
    private static final TagBundle IsEnabledMessage = new TagBundle(new ArrayMap());
    protected final Map<String, Integer> FlutterError;

    protected TagBundle(Map<String, Integer> map) {
        this.FlutterError = map;
    }

    public static TagBundle IsEnabledMessage(TagBundle tagBundle) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : tagBundle.FlutterError.keySet()) {
            arrayMap.put(str, tagBundle.FlutterError.get(str));
        }
        return new TagBundle(arrayMap);
    }

    public final Integer IsEnabledMessage(String str) {
        return this.FlutterError.get(str);
    }

    public final Set<String> IsEnabledMessage() {
        return this.FlutterError.keySet();
    }

    public static TagBundle IsEnabledMessageCompanion() {
        return IsEnabledMessage;
    }
}
