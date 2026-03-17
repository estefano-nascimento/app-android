package androidx.core.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class ResourcesCompat {
    private static final ThreadLocal<TypedValue> FlutterError = new ThreadLocal<>();
    private static final WeakHashMap<ColorStateListCacheKey, SparseArray<ColorStateListCacheEntry>> ColorUtilsCompanion = new WeakHashMap<>(0);
    private static final Object IsEnabledMessageCompanion = new Object();

    public static Drawable ColorUtilsCompanion(Resources resources, int i, Resources.Theme theme) throws Resources.NotFoundException {
        return Api21Impl.ColorUtils(resources, i, theme);
    }

    public static Drawable ColorUtils(Resources resources, int i, int i2, Resources.Theme theme) throws Resources.NotFoundException {
        return Api21Impl.IsEnabledMessage(resources, i, i2, theme);
    }

    public static int FlutterError(Resources resources, int i, Resources.Theme theme) throws Resources.NotFoundException {
        return Api23Impl.ColorUtils(resources, i, theme);
    }

    public static ColorStateList ColorUtils(Resources resources, int i, Resources.Theme theme) throws Resources.NotFoundException {
        ColorStateListCacheKey colorStateListCacheKey = new ColorStateListCacheKey(resources, theme);
        ColorStateList colorStateListColorUtilsCompanion = ColorUtilsCompanion(colorStateListCacheKey, i);
        if (colorStateListColorUtilsCompanion != null) {
            return colorStateListColorUtilsCompanion;
        }
        ColorStateList colorStateListIsEnabledMessageCompanion = IsEnabledMessageCompanion(resources, i, theme);
        if (colorStateListIsEnabledMessageCompanion != null) {
            ColorUtilsCompanion(colorStateListCacheKey, i, colorStateListIsEnabledMessageCompanion, theme);
            return colorStateListIsEnabledMessageCompanion;
        }
        return Api23Impl.IsEnabledMessageCompanion(resources, i, theme);
    }

    private static ColorStateList IsEnabledMessageCompanion(Resources resources, int i, Resources.Theme theme) {
        if (ColorUtils(resources, i)) {
            return null;
        }
        try {
            return ColorStateListInflaterCompat.IsEnabledMessage(resources, resources.getXml(i), theme);
        } catch (Exception unused) {
            return null;
        }
    }

    private static ColorStateList ColorUtilsCompanion(ColorStateListCacheKey colorStateListCacheKey, int i) {
        ColorStateListCacheEntry colorStateListCacheEntry;
        synchronized (IsEnabledMessageCompanion) {
            SparseArray<ColorStateListCacheEntry> sparseArray = ColorUtilsCompanion.get(colorStateListCacheKey);
            if (sparseArray != null && sparseArray.size() > 0 && (colorStateListCacheEntry = sparseArray.get(i)) != null) {
                if (colorStateListCacheEntry.FlutterError.equals(colorStateListCacheKey.ColorUtilsCompanion.getConfiguration()) && ((colorStateListCacheKey.IsEnabledMessage == null && colorStateListCacheEntry.ColorUtils == 0) || (colorStateListCacheKey.IsEnabledMessage != null && colorStateListCacheEntry.ColorUtils == colorStateListCacheKey.IsEnabledMessage.hashCode()))) {
                    return colorStateListCacheEntry.IsEnabledMessageCompanion;
                }
                sparseArray.remove(i);
            }
            return null;
        }
    }

    private static void ColorUtilsCompanion(ColorStateListCacheKey colorStateListCacheKey, int i, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (IsEnabledMessageCompanion) {
            WeakHashMap<ColorStateListCacheKey, SparseArray<ColorStateListCacheEntry>> weakHashMap = ColorUtilsCompanion;
            SparseArray<ColorStateListCacheEntry> sparseArray = weakHashMap.get(colorStateListCacheKey);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                weakHashMap.put(colorStateListCacheKey, sparseArray);
            }
            sparseArray.append(i, new ColorStateListCacheEntry(colorStateList, colorStateListCacheKey.ColorUtilsCompanion.getConfiguration(), theme));
        }
    }

    private static boolean ColorUtils(Resources resources, int i) {
        TypedValue typedValueColorUtilsCompanion = ColorUtilsCompanion();
        resources.getValue(i, typedValueColorUtilsCompanion, true);
        return typedValueColorUtilsCompanion.type >= 28 && typedValueColorUtilsCompanion.type <= 31;
    }

    private static TypedValue ColorUtilsCompanion() {
        ThreadLocal<TypedValue> threadLocal = FlutterError;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class ColorStateListCacheKey {
        final Resources ColorUtilsCompanion;
        final Resources.Theme IsEnabledMessage;

        ColorStateListCacheKey(Resources resources, Resources.Theme theme) {
            this.ColorUtilsCompanion = resources;
            this.IsEnabledMessage = theme;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ColorStateListCacheKey colorStateListCacheKey = (ColorStateListCacheKey) obj;
            return this.ColorUtilsCompanion.equals(colorStateListCacheKey.ColorUtilsCompanion) && ObjectsCompat.IsEnabledMessageCompanion(this.IsEnabledMessage, colorStateListCacheKey.IsEnabledMessage);
        }

        public final int hashCode() {
            return ObjectsCompat.IsEnabledMessage(this.ColorUtilsCompanion, this.IsEnabledMessage);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class ColorStateListCacheEntry {
        final int ColorUtils;
        final Configuration FlutterError;
        final ColorStateList IsEnabledMessageCompanion;

        ColorStateListCacheEntry(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.IsEnabledMessageCompanion = colorStateList;
            this.FlutterError = configuration;
            this.ColorUtils = theme == null ? 0 : theme.hashCode();
        }
    }

    public static Typeface ColorUtils(Context context, int i) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return FlutterError(context, i, new TypedValue(), 0, null, null, false, false);
    }

    public static Typeface IsEnabledMessage(Context context, int i) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return FlutterError(context, i, new TypedValue(), 0, null, null, false, true);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static abstract class FontCallback {
        /* JADX INFO: renamed from: onFontRetrievalFailed, reason: merged with bridge method [inline-methods] */
        public abstract void m9xb24343b7(int i);

        /* JADX INFO: renamed from: onFontRetrieved, reason: merged with bridge method [inline-methods] */
        public abstract void m10x46c88379(Typeface typeface);

        public final void callbackSuccessAsync(final Typeface typeface, Handler handler) {
            getHandler(handler).post(new Runnable() { // from class: androidx.core.content.res.ResourcesCompat$FontCallback$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.FlutterError.m10x46c88379(typeface);
                }
            });
        }

        public final void callbackFailAsync(final int i, Handler handler) {
            getHandler(handler).post(new Runnable() { // from class: androidx.core.content.res.ResourcesCompat$FontCallback$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.IsEnabledMessage.m9xb24343b7(i);
                }
            });
        }

        public static Handler getHandler(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }
    }

    public static void FlutterError(Context context, int i, FontCallback fontCallback, Handler handler) throws Resources.NotFoundException {
        Preconditions.IsEnabledMessage(fontCallback);
        if (context.isRestricted()) {
            fontCallback.callbackFailAsync(-4, handler);
        } else {
            FlutterError(context, i, new TypedValue(), 0, fontCallback, handler, false, false);
        }
    }

    public static Typeface FlutterError(Context context, int i, TypedValue typedValue, int i2, FontCallback fontCallback) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return FlutterError(context, i, typedValue, i2, fontCallback, null, true, false);
    }

    private static Typeface FlutterError(Context context, int i, TypedValue typedValue, int i2, FontCallback fontCallback, Handler handler, boolean z, boolean z2) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        Typeface typefaceFlutterError = FlutterError(context, resources, typedValue, i, i2, fontCallback, handler, z, z2);
        if (typefaceFlutterError != null || fontCallback != null || z2) {
            return typefaceFlutterError;
        }
        StringBuilder sb = new StringBuilder("Font resource ID #0x");
        sb.append(Integer.toHexString(i));
        sb.append(" could not be retrieved.");
        throw new Resources.NotFoundException(sb.toString());
    }

    private static Typeface FlutterError(Context context, Resources resources, TypedValue typedValue, int i, int i2, FontCallback fontCallback, Handler handler, boolean z, boolean z2) {
        if (typedValue.string == null) {
            StringBuilder sb = new StringBuilder("Resource \"");
            sb.append(resources.getResourceName(i));
            sb.append("\" (");
            sb.append(Integer.toHexString(i));
            sb.append(") is not a Font: ");
            sb.append(typedValue);
            throw new Resources.NotFoundException(sb.toString());
        }
        String string = typedValue.string.toString();
        if (!string.startsWith("res/")) {
            if (fontCallback != null) {
                fontCallback.callbackFailAsync(-3, handler);
            }
            return null;
        }
        Typeface typefaceColorUtils = TypefaceCompat.ColorUtils(resources, i, string, typedValue.assetCookie, i2);
        if (typefaceColorUtils != null) {
            if (fontCallback != null) {
                fontCallback.callbackSuccessAsync(typefaceColorUtils, handler);
            }
            return typefaceColorUtils;
        }
        if (z2) {
            return null;
        }
        try {
            if (string.toLowerCase().endsWith(".xml")) {
                FontResourcesParserCompat.FamilyResourceEntry familyResourceEntryColorUtils = FontResourcesParserCompat.ColorUtils(resources.getXml(i), resources);
                if (familyResourceEntryColorUtils != null) {
                    return TypefaceCompat.IsEnabledMessage(context, familyResourceEntryColorUtils, resources, i, string, typedValue.assetCookie, i2, fontCallback, handler, z);
                }
                if (fontCallback != null) {
                    fontCallback.callbackFailAsync(-3, handler);
                }
                return null;
            }
            Typeface typefaceIsEnabledMessageCompanion = TypefaceCompat.IsEnabledMessageCompanion(context, resources, i, string, typedValue.assetCookie, i2);
            if (fontCallback != null) {
                if (typefaceIsEnabledMessageCompanion != null) {
                    fontCallback.callbackSuccessAsync(typefaceIsEnabledMessageCompanion, handler);
                } else {
                    fontCallback.callbackFailAsync(-3, handler);
                }
            }
            return typefaceIsEnabledMessageCompanion;
        } catch (IOException | XmlPullParserException unused) {
            if (fontCallback != null) {
                fontCallback.callbackFailAsync(-3, handler);
            }
            return null;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api29Impl {
        private Api29Impl() {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Api23Impl {
        private Api23Impl() {
        }

        static ColorStateList IsEnabledMessageCompanion(Resources resources, int i, Resources.Theme theme) {
            return resources.getColorStateList(i, theme);
        }

        static int ColorUtils(Resources resources, int i, Resources.Theme theme) {
            return resources.getColor(i, theme);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Api21Impl {
        private Api21Impl() {
        }

        static Drawable ColorUtils(Resources resources, int i, Resources.Theme theme) {
            return resources.getDrawable(i, theme);
        }

        static Drawable IsEnabledMessage(Resources resources, int i, int i2, Resources.Theme theme) {
            return resources.getDrawableForDensity(i, i2, theme);
        }
    }

    private ResourcesCompat() {
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class ThemeCompat {
        private ThemeCompat() {
        }

        public static void ColorUtils(Resources.Theme theme) {
            if (Build.VERSION.SDK_INT >= 29) {
                Api29Impl.IsEnabledMessage(theme);
            } else {
                Api23Impl.FlutterError(theme);
            }
        }

        static class Api29Impl {
            private Api29Impl() {
            }

            static void IsEnabledMessage(Resources.Theme theme) {
                theme.rebase();
            }
        }

        static class Api23Impl {
            private static final Object ColorUtils = new Object();
            private static boolean ColorUtilsCompanion;
            private static Method IsEnabledMessage;

            private Api23Impl() {
            }

            static void FlutterError(Resources.Theme theme) {
                synchronized (ColorUtils) {
                    if (!ColorUtilsCompanion) {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                            IsEnabledMessage = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException unused) {
                        }
                        ColorUtilsCompanion = true;
                    }
                    Method method = IsEnabledMessage;
                    if (method != null) {
                        try {
                            method.invoke(theme, new Object[0]);
                        } catch (IllegalAccessException | InvocationTargetException unused2) {
                            IsEnabledMessage = null;
                        }
                    }
                }
            }
        }
    }
}
