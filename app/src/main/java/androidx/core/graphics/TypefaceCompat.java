package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.collection.LruCache;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.provider.FontsContractCompat;

/* JADX INFO: loaded from: classes2.dex */
public class TypefaceCompat {
    private static final LruCache<String, Typeface> ColorUtils;
    private static final TypefaceCompatBaseImpl FlutterError;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            FlutterError = new TypefaceCompatApi29Impl();
        } else if (Build.VERSION.SDK_INT >= 28) {
            FlutterError = new TypefaceCompatApi28Impl();
        } else if (Build.VERSION.SDK_INT >= 26) {
            FlutterError = new TypefaceCompatApi26Impl();
        } else if (Build.VERSION.SDK_INT >= 24 && TypefaceCompatApi24Impl.IsEnabledMessageCompanion()) {
            FlutterError = new TypefaceCompatApi24Impl();
        } else {
            FlutterError = new TypefaceCompatApi21Impl();
        }
        ColorUtils = new LruCache<>(16);
    }

    private TypefaceCompat() {
    }

    public static Typeface ColorUtils(Resources resources, int i, String str, int i2, int i3) {
        return ColorUtils.get(IsEnabledMessage(resources, i, str, i2, i3));
    }

    private static String IsEnabledMessage(Resources resources, int i, String str, int i2, int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append(resources.getResourcePackageName(i));
        sb.append('-');
        sb.append(str);
        sb.append('-');
        sb.append(i2);
        sb.append('-');
        sb.append(i);
        sb.append('-');
        sb.append(i3);
        return sb.toString();
    }

    private static Typeface IsEnabledMessage(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface typefaceCreate = Typeface.create(str, 0);
        Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
        if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
            return null;
        }
        return typefaceCreate;
    }

    public static Typeface IsEnabledMessage(Context context, FontResourcesParserCompat.FamilyResourceEntry familyResourceEntry, Resources resources, int i, String str, int i2, int i3, ResourcesCompat.FontCallback fontCallback, Handler handler, boolean z) {
        Typeface typefaceIsEnabledMessageCompanion;
        if (familyResourceEntry instanceof FontResourcesParserCompat.ProviderResourceEntry) {
            FontResourcesParserCompat.ProviderResourceEntry providerResourceEntry = (FontResourcesParserCompat.ProviderResourceEntry) familyResourceEntry;
            Typeface typefaceIsEnabledMessage = IsEnabledMessage(providerResourceEntry.ColorUtils());
            if (typefaceIsEnabledMessage != null) {
                if (fontCallback != null) {
                    fontCallback.callbackSuccessAsync(typefaceIsEnabledMessage, handler);
                }
                return typefaceIsEnabledMessage;
            }
            boolean z2 = !z ? fontCallback != null : providerResourceEntry.FlutterError() != 0;
            int iColorUtilsCompanion = z ? providerResourceEntry.ColorUtilsCompanion() : -1;
            typefaceIsEnabledMessageCompanion = FontsContractCompat.IsEnabledMessage(context, providerResourceEntry.IsEnabledMessage(), i3, z2, iColorUtilsCompanion, ResourcesCompat.FontCallback.getHandler(handler), new ResourcesCallbackAdapter(fontCallback));
        } else {
            typefaceIsEnabledMessageCompanion = FlutterError.IsEnabledMessageCompanion(context, (FontResourcesParserCompat.FontFamilyFilesResourceEntry) familyResourceEntry, resources, i3);
            if (fontCallback != null) {
                if (typefaceIsEnabledMessageCompanion != null) {
                    fontCallback.callbackSuccessAsync(typefaceIsEnabledMessageCompanion, handler);
                } else {
                    fontCallback.callbackFailAsync(-3, handler);
                }
            }
        }
        if (typefaceIsEnabledMessageCompanion != null) {
            ColorUtils.put(IsEnabledMessage(resources, i, str, i2, i3), typefaceIsEnabledMessageCompanion);
        }
        return typefaceIsEnabledMessageCompanion;
    }

    public static Typeface IsEnabledMessageCompanion(Context context, Resources resources, int i, String str, int i2, int i3) {
        Typeface typefaceIsEnabledMessageCompanion = FlutterError.IsEnabledMessageCompanion(context, resources, i, str, i3);
        if (typefaceIsEnabledMessageCompanion != null) {
            ColorUtils.put(IsEnabledMessage(resources, i, str, i2, i3), typefaceIsEnabledMessageCompanion);
        }
        return typefaceIsEnabledMessageCompanion;
    }

    public static Typeface IsEnabledMessage(Context context, CancellationSignal cancellationSignal, FontsContractCompat.FontInfo[] fontInfoArr, int i) {
        return FlutterError.IsEnabledMessageCompanion(context, cancellationSignal, fontInfoArr, i);
    }

    public static Typeface IsEnabledMessageCompanion(Context context, Typeface typeface, int i) {
        if (context == null) {
            throw new IllegalArgumentException("Context cannot be null");
        }
        return Typeface.create(typeface, i);
    }

    public static class ResourcesCallbackAdapter extends FontsContractCompat.FontRequestCallback {
        private ResourcesCompat.FontCallback IsEnabledMessage;

        public ResourcesCallbackAdapter(ResourcesCompat.FontCallback fontCallback) {
            this.IsEnabledMessage = fontCallback;
        }

        @Override // androidx.core.provider.FontsContractCompat.FontRequestCallback
        public void IsEnabledMessageCompanion(Typeface typeface) {
            ResourcesCompat.FontCallback fontCallback = this.IsEnabledMessage;
            if (fontCallback != null) {
                fontCallback.m10x46c88379(typeface);
            }
        }

        @Override // androidx.core.provider.FontsContractCompat.FontRequestCallback
        public void ColorUtils(int i) {
            ResourcesCompat.FontCallback fontCallback = this.IsEnabledMessage;
            if (fontCallback != null) {
                fontCallback.m9xb24343b7(i);
            }
        }
    }
}
