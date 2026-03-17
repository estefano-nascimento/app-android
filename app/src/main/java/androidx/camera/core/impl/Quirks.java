package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Quirks {
    private final List<Quirk> IsEnabledMessage;

    public Quirks(List<Quirk> list) {
        this.IsEnabledMessage = new ArrayList(list);
    }

    public final <T extends Quirk> T IsEnabledMessageCompanion(Class<T> cls) {
        Iterator<Quirk> it = this.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            T t = (T) it.next();
            if (t.getClass() == cls) {
                return t;
            }
        }
        return null;
    }

    public final boolean ColorUtilsCompanion(Class<? extends Quirk> cls) {
        Iterator<Quirk> it = this.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(it.next().getClass())) {
                return true;
            }
        }
        return false;
    }
}
