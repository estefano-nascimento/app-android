package androidx.core.util;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectsCompat {
    public static <T> T ColorUtilsCompanion(T t) {
        return t;
    }

    private ObjectsCompat() {
    }

    public static boolean IsEnabledMessageCompanion(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    public static int IsEnabledMessage(Object... objArr) {
        return Objects.hash(objArr);
    }

    public static String FlutterError(Object obj, String str) {
        return obj != null ? obj.toString() : str;
    }

    public static <T> T ColorUtils(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }
}
