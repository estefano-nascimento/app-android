package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
class TypefaceCompatApi21Impl extends TypefaceCompatBaseImpl {
    private static Constructor<?> ColorUtils = null;
    private static Method ColorUtilsCompanion = null;
    private static boolean FlutterError = false;
    private static Method IsEnabledMessage;
    private static Class<?> IsEnabledMessageCompanion;

    TypefaceCompatApi21Impl() {
    }

    private static void IsEnabledMessage() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        if (FlutterError) {
            return;
        }
        FlutterError = true;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        ColorUtils = constructor;
        IsEnabledMessageCompanion = cls;
        IsEnabledMessage = method2;
        ColorUtilsCompanion = method;
    }

    private File FlutterError(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            StringBuilder sb = new StringBuilder("/proc/self/fd/");
            sb.append(parcelFileDescriptor.getFd());
            String str = Os.readlink(sb.toString());
            if (OsConstants.S_ISREG(Os.stat(str).st_mode)) {
                return new File(str);
            }
            return null;
        } catch (ErrnoException unused) {
            return null;
        }
    }

    private static Object FlutterError() {
        IsEnabledMessage();
        try {
            return ColorUtils.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    private static Typeface ColorUtils(Object obj) {
        IsEnabledMessage();
        try {
            Object objNewInstance = Array.newInstance(IsEnabledMessageCompanion, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) ColorUtilsCompanion.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    private static boolean ColorUtils(Object obj, String str, int i, boolean z) {
        IsEnabledMessage();
        try {
            return ((Boolean) IsEnabledMessage.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    public Typeface IsEnabledMessageCompanion(Context context, CancellationSignal cancellationSignal, FontsContractCompat.FontInfo[] fontInfoArr, int i) {
        if (fontInfoArr.length <= 0) {
            return null;
        }
        FontsContractCompat.FontInfo fontInfoFlutterError = FlutterError(fontInfoArr, i);
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(fontInfoFlutterError.ColorUtilsCompanion(), "r", cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                File fileFlutterError = FlutterError(parcelFileDescriptorOpenFileDescriptor);
                if (fileFlutterError != null && fileFlutterError.canRead()) {
                    Typeface typefaceCreateFromFile = Typeface.createFromFile(fileFlutterError);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return typefaceCreateFromFile;
                }
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    Typeface typefaceFlutterError = super.FlutterError(context, fileInputStream);
                    fileInputStream.close();
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return typefaceFlutterError;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    public Typeface IsEnabledMessageCompanion(Context context, FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry, Resources resources, int i) {
        Object objFlutterError = FlutterError();
        for (FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry : fontFamilyFilesResourceEntry.ColorUtilsCompanion()) {
            File fileColorUtilsCompanion = TypefaceCompatUtil.ColorUtilsCompanion(context);
            if (fileColorUtilsCompanion == null) {
                return null;
            }
            try {
                if (!TypefaceCompatUtil.IsEnabledMessageCompanion(fileColorUtilsCompanion, resources, fontFileResourceEntry.IsEnabledMessageCompanion())) {
                    return null;
                }
                if (!ColorUtils(objFlutterError, fileColorUtilsCompanion.getPath(), fontFileResourceEntry.ColorUtils(), fontFileResourceEntry.ToggleMessageCompanion())) {
                    return null;
                }
                fileColorUtilsCompanion.delete();
            } catch (RuntimeException unused) {
                return null;
            } finally {
                fileColorUtilsCompanion.delete();
            }
        }
        return ColorUtils(objFlutterError);
    }
}
