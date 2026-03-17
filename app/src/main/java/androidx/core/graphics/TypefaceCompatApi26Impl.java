package androidx.core.graphics;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TypefaceCompatApi26Impl extends TypefaceCompatApi21Impl {
    protected final Method ColorUtils;
    protected final Method ColorUtilsCompanion;
    protected final Method FlutterError;
    protected final Method IsEnabledMessage;
    protected final Class<?> IsEnabledMessageCompanion;
    protected final Method Messages_gKt;
    protected final Constructor<?> ToggleMessage;

    private boolean ColorUtils() {
        return this.IsEnabledMessage != null;
    }

    public TypefaceCompatApi26Impl() {
        Class<?> clsFlutterError;
        Constructor<?> constructorIsEnabledMessage;
        Method methodColorUtils;
        Method methodColorUtilsCompanion;
        Method methodMessages_gKt;
        Method methodIsEnabledMessageCompanion;
        Method methodFlutterError;
        try {
            clsFlutterError = FlutterError();
            constructorIsEnabledMessage = IsEnabledMessage(clsFlutterError);
            methodColorUtils = ColorUtils(clsFlutterError);
            methodColorUtilsCompanion = ColorUtilsCompanion(clsFlutterError);
            methodMessages_gKt = Messages_gKt(clsFlutterError);
            methodIsEnabledMessageCompanion = IsEnabledMessageCompanion(clsFlutterError);
            methodFlutterError = FlutterError(clsFlutterError);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            clsFlutterError = null;
            constructorIsEnabledMessage = null;
            methodColorUtils = null;
            methodColorUtilsCompanion = null;
            methodMessages_gKt = null;
            methodIsEnabledMessageCompanion = null;
            methodFlutterError = null;
        }
        this.IsEnabledMessageCompanion = clsFlutterError;
        this.ToggleMessage = constructorIsEnabledMessage;
        this.IsEnabledMessage = methodColorUtils;
        this.ColorUtilsCompanion = methodColorUtilsCompanion;
        this.Messages_gKt = methodMessages_gKt;
        this.ColorUtils = methodIsEnabledMessageCompanion;
        this.FlutterError = methodFlutterError;
    }

    private Object IsEnabledMessage() {
        try {
            return this.ToggleMessage.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    private boolean iu_(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.IsEnabledMessage.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean FlutterError(Object obj, ByteBuffer byteBuffer, int i, int i2, int i3) {
        try {
            return ((Boolean) this.ColorUtilsCompanion.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    protected Typeface ColorUtils(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.IsEnabledMessageCompanion, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.FlutterError.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    private boolean ColorUtilsCompanion(Object obj) {
        try {
            return ((Boolean) this.Messages_gKt.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private void IsEnabledMessageCompanion(Object obj) {
        try {
            this.ColorUtils.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatApi21Impl, androidx.core.graphics.TypefaceCompatBaseImpl
    public Typeface IsEnabledMessageCompanion(Context context, FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry, Resources resources, int i) {
        if (!ColorUtils()) {
            return super.IsEnabledMessageCompanion(context, fontFamilyFilesResourceEntry, resources, i);
        }
        Object objIsEnabledMessage = IsEnabledMessage();
        if (objIsEnabledMessage == null) {
            return null;
        }
        for (FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry : fontFamilyFilesResourceEntry.ColorUtilsCompanion()) {
            if (!iu_(context, objIsEnabledMessage, fontFileResourceEntry.IsEnabledMessage(), fontFileResourceEntry.FlutterError(), fontFileResourceEntry.ColorUtils(), fontFileResourceEntry.ToggleMessageCompanion() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(fontFileResourceEntry.ColorUtilsCompanion()))) {
                IsEnabledMessageCompanion(objIsEnabledMessage);
                return null;
            }
        }
        if (ColorUtilsCompanion(objIsEnabledMessage)) {
            return ColorUtils(objIsEnabledMessage);
        }
        return null;
    }

    @Override // androidx.core.graphics.TypefaceCompatApi21Impl, androidx.core.graphics.TypefaceCompatBaseImpl
    public Typeface IsEnabledMessageCompanion(Context context, CancellationSignal cancellationSignal, FontsContractCompat.FontInfo[] fontInfoArr, int i) {
        Typeface typefaceColorUtils;
        if (fontInfoArr.length <= 0) {
            return null;
        }
        if (!ColorUtils()) {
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
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(fontInfoFlutterError.IsEnabledMessageCompanion()).setItalic(fontInfoFlutterError.FlutterError()).build();
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return typefaceBuild;
                } finally {
                }
            } catch (IOException unused) {
                return null;
            }
        }
        Map<Uri, ByteBuffer> mapFlutterError = TypefaceCompatUtil.FlutterError(context, fontInfoArr, cancellationSignal);
        Object objIsEnabledMessage = IsEnabledMessage();
        if (objIsEnabledMessage == null) {
            return null;
        }
        boolean z = false;
        for (FontsContractCompat.FontInfo fontInfo : fontInfoArr) {
            ByteBuffer byteBuffer = mapFlutterError.get(fontInfo.ColorUtilsCompanion());
            if (byteBuffer != null) {
                if (!FlutterError(objIsEnabledMessage, byteBuffer, fontInfo.IsEnabledMessage(), fontInfo.IsEnabledMessageCompanion(), fontInfo.FlutterError() ? 1 : 0)) {
                    IsEnabledMessageCompanion(objIsEnabledMessage);
                    return null;
                }
                z = true;
            }
        }
        if (!z) {
            IsEnabledMessageCompanion(objIsEnabledMessage);
            return null;
        }
        if (ColorUtilsCompanion(objIsEnabledMessage) && (typefaceColorUtils = ColorUtils(objIsEnabledMessage)) != null) {
            return Typeface.create(typefaceColorUtils, i);
        }
        return null;
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    public Typeface IsEnabledMessageCompanion(Context context, Resources resources, int i, String str, int i2) {
        if (!ColorUtils()) {
            return super.IsEnabledMessageCompanion(context, resources, i, str, i2);
        }
        Object objIsEnabledMessage = IsEnabledMessage();
        if (objIsEnabledMessage == null) {
            return null;
        }
        if (!iu_(context, objIsEnabledMessage, str, 0, -1, -1, null)) {
            IsEnabledMessageCompanion(objIsEnabledMessage);
            return null;
        }
        if (ColorUtilsCompanion(objIsEnabledMessage)) {
            return ColorUtils(objIsEnabledMessage);
        }
        return null;
    }

    protected Class<?> FlutterError() throws ClassNotFoundException {
        return Class.forName("android.graphics.FontFamily");
    }

    protected Constructor<?> IsEnabledMessage(Class<?> cls) throws NoSuchMethodException {
        return cls.getConstructor(new Class[0]);
    }

    protected Method ColorUtils(Class<?> cls) throws NoSuchMethodException {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    protected Method ColorUtilsCompanion(Class<?> cls) throws NoSuchMethodException {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    protected Method Messages_gKt(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod("freeze", new Class[0]);
    }

    protected Method IsEnabledMessageCompanion(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod("abortCreation", new Class[0]);
    }

    protected Method FlutterError(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
