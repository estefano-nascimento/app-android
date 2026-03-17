package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import androidx.collection.SimpleArrayMap;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class TypefaceCompatApi24Impl extends TypefaceCompatBaseImpl {
    private static final Method ColorUtils;
    private static final Method ColorUtilsCompanion;
    private static final Constructor<?> IsEnabledMessage;
    private static final Class<?> IsEnabledMessageCompanion;

    public static boolean IsEnabledMessageCompanion() {
        return ColorUtilsCompanion != null;
    }

    TypefaceCompatApi24Impl() {
    }

    static {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, Integer.TYPE, List.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        IsEnabledMessage = constructor;
        IsEnabledMessageCompanion = cls;
        ColorUtilsCompanion = method2;
        ColorUtils = method;
    }

    private static Object IsEnabledMessage() {
        try {
            return IsEnabledMessage.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    private static boolean FlutterError(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) ColorUtilsCompanion.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private static Typeface IsEnabledMessage(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(IsEnabledMessageCompanion, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) ColorUtils.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    public Typeface IsEnabledMessageCompanion(Context context, CancellationSignal cancellationSignal, FontsContractCompat.FontInfo[] fontInfoArr, int i) {
        Object objIsEnabledMessage = IsEnabledMessage();
        if (objIsEnabledMessage == null) {
            return null;
        }
        SimpleArrayMap simpleArrayMap = new SimpleArrayMap();
        for (FontsContractCompat.FontInfo fontInfo : fontInfoArr) {
            Uri uriColorUtilsCompanion = fontInfo.ColorUtilsCompanion();
            ByteBuffer byteBufferFlutterError = (ByteBuffer) simpleArrayMap.get(uriColorUtilsCompanion);
            if (byteBufferFlutterError == null) {
                byteBufferFlutterError = TypefaceCompatUtil.FlutterError(context, cancellationSignal, uriColorUtilsCompanion);
                simpleArrayMap.put(uriColorUtilsCompanion, byteBufferFlutterError);
            }
            if (byteBufferFlutterError == null || !FlutterError(objIsEnabledMessage, byteBufferFlutterError, fontInfo.IsEnabledMessage(), fontInfo.IsEnabledMessageCompanion(), fontInfo.FlutterError())) {
                return null;
            }
        }
        Typeface typefaceIsEnabledMessage = IsEnabledMessage(objIsEnabledMessage);
        if (typefaceIsEnabledMessage == null) {
            return null;
        }
        return Typeface.create(typefaceIsEnabledMessage, i);
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    public Typeface IsEnabledMessageCompanion(Context context, FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry, Resources resources, int i) {
        Object objIsEnabledMessage = IsEnabledMessage();
        if (objIsEnabledMessage == null) {
            return null;
        }
        for (FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry : fontFamilyFilesResourceEntry.ColorUtilsCompanion()) {
            ByteBuffer byteBufferIsEnabledMessage = TypefaceCompatUtil.IsEnabledMessage(context, resources, fontFileResourceEntry.IsEnabledMessageCompanion());
            if (byteBufferIsEnabledMessage == null || !FlutterError(objIsEnabledMessage, byteBufferIsEnabledMessage, fontFileResourceEntry.FlutterError(), fontFileResourceEntry.ColorUtils(), fontFileResourceEntry.ToggleMessageCompanion())) {
                return null;
            }
        }
        return IsEnabledMessage(objIsEnabledMessage);
    }
}
