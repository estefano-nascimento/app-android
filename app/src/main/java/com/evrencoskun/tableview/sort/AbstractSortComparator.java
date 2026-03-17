package com.evrencoskun.tableview.sort;

import java.util.Date;

/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractSortComparator {
    protected SortState IsEnabledMessage;

    protected static int FlutterError(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return 0;
        }
        if (obj == null) {
            return -1;
        }
        if (obj2 == null) {
            return 1;
        }
        Class<?> cls = obj.getClass();
        if (Comparable.class.isAssignableFrom(cls)) {
            return ((Comparable) obj).compareTo(obj2);
        }
        if (cls.getSuperclass() != Number.class) {
            if (cls == String.class) {
                return ((String) obj).compareTo((String) obj2);
            }
            if (cls != Date.class) {
                if (cls != Boolean.class) {
                    return ((String) obj).compareTo((String) obj2);
                }
                return Boolean.compare(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
            }
            return Long.compare(((Date) obj).getTime(), ((Date) obj2).getTime());
        }
        return Double.compare(((Number) obj).doubleValue(), ((Number) obj2).doubleValue());
    }
}
