package androidx.appcompat.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.LongSparseArray;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
class ResourcesFlusher {
    private static boolean ColorUtils;
    private static Field ColorUtilsCompanion;
    private static boolean FlutterError;
    private static Class<?> IsEnabledMessage;
    private static Field IsEnabledMessageCompanion;
    private static boolean Messages_gKt;
    private static boolean ToggleMessageCompanion;
    private static Field WakelockPlusApi;

    static void ColorUtilsCompanion(Resources resources) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        Object obj2 = null;
        if (Build.VERSION.SDK_INT >= 24) {
            if (!FlutterError) {
                try {
                    Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                    ColorUtilsCompanion = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException unused) {
                }
                FlutterError = true;
            }
            Field field = ColorUtilsCompanion;
            if (field != null) {
                try {
                    obj = field.get(resources);
                } catch (IllegalAccessException unused2) {
                    obj = null;
                }
                if (obj != null) {
                    if (!ColorUtils) {
                        try {
                            Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                            IsEnabledMessageCompanion = declaredField2;
                            declaredField2.setAccessible(true);
                        } catch (NoSuchFieldException unused3) {
                        }
                        ColorUtils = true;
                    }
                    Field field2 = IsEnabledMessageCompanion;
                    if (field2 != null) {
                        try {
                            obj2 = field2.get(obj);
                        } catch (IllegalAccessException unused4) {
                        }
                    }
                    if (obj2 != null) {
                        FlutterError(obj2);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!ColorUtils) {
            try {
                Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                IsEnabledMessageCompanion = declaredField3;
                declaredField3.setAccessible(true);
            } catch (NoSuchFieldException unused5) {
            }
            ColorUtils = true;
        }
        Field field3 = IsEnabledMessageCompanion;
        if (field3 != null) {
            try {
                obj2 = field3.get(resources);
            } catch (IllegalAccessException unused6) {
            }
        }
        if (obj2 != null) {
            FlutterError(obj2);
        }
    }

    private static void FlutterError(Object obj) {
        LongSparseArray longSparseArray;
        if (!Messages_gKt) {
            try {
                IsEnabledMessage = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException unused) {
            }
            Messages_gKt = true;
        }
        Class<?> cls = IsEnabledMessage;
        if (cls == null) {
            return;
        }
        if (!ToggleMessageCompanion) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                WakelockPlusApi = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused2) {
            }
            ToggleMessageCompanion = true;
        }
        Field field = WakelockPlusApi;
        if (field == null) {
            return;
        }
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException unused3) {
            longSparseArray = null;
        }
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
    }

    private ResourcesFlusher() {
    }
}
