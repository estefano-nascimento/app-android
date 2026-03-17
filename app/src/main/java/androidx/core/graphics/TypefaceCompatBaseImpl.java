package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import com.google.logging.type.LogSeverity;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
class TypefaceCompatBaseImpl {
    private ConcurrentHashMap<Long, FontResourcesParserCompat.FontFamilyFilesResourceEntry> ColorUtils = new ConcurrentHashMap<>();

    interface StyleExtractor<T> {
        boolean IsEnabledMessage(T t);

        int IsEnabledMessageCompanion(T t);
    }

    TypefaceCompatBaseImpl() {
    }

    private static <T> T ColorUtilsCompanion(T[] tArr, int i, StyleExtractor<T> styleExtractor) {
        return (T) ColorUtils(tArr, (i & 1) == 0 ? 400 : LogSeverity.ALERT_VALUE, (i & 2) != 0, styleExtractor);
    }

    private static <T> T ColorUtils(T[] tArr, int i, boolean z, StyleExtractor<T> styleExtractor) {
        T t = null;
        int i2 = Integer.MAX_VALUE;
        for (T t2 : tArr) {
            int iAbs = (Math.abs(styleExtractor.IsEnabledMessageCompanion(t2) - i) * 2) + (styleExtractor.IsEnabledMessage(t2) == z ? 0 : 1);
            if (t == null || i2 > iAbs) {
                t = t2;
                i2 = iAbs;
            }
        }
        return t;
    }

    private static long ColorUtilsCompanion(Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException | NoSuchFieldException unused) {
            return 0L;
        }
    }

    protected FontsContractCompat.FontInfo FlutterError(FontsContractCompat.FontInfo[] fontInfoArr, int i) {
        return (FontsContractCompat.FontInfo) ColorUtilsCompanion(fontInfoArr, i, new StyleExtractor<FontsContractCompat.FontInfo>() { // from class: androidx.core.graphics.TypefaceCompatBaseImpl.1
            @Override // androidx.core.graphics.TypefaceCompatBaseImpl.StyleExtractor
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public int IsEnabledMessageCompanion(FontsContractCompat.FontInfo fontInfo) {
                return fontInfo.IsEnabledMessageCompanion();
            }

            @Override // androidx.core.graphics.TypefaceCompatBaseImpl.StyleExtractor
            public boolean IsEnabledMessage(FontsContractCompat.FontInfo fontInfo) {
                return fontInfo.FlutterError();
            }
        });
    }

    protected Typeface FlutterError(Context context, InputStream inputStream) {
        File fileColorUtilsCompanion = TypefaceCompatUtil.ColorUtilsCompanion(context);
        if (fileColorUtilsCompanion == null) {
            return null;
        }
        try {
            if (TypefaceCompatUtil.FlutterError(fileColorUtilsCompanion, inputStream)) {
                return Typeface.createFromFile(fileColorUtilsCompanion.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileColorUtilsCompanion.delete();
        }
    }

    public Typeface IsEnabledMessageCompanion(Context context, CancellationSignal cancellationSignal, FontsContractCompat.FontInfo[] fontInfoArr, int i) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (fontInfoArr.length <= 0) {
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(FlutterError(fontInfoArr, i).ColorUtilsCompanion());
            try {
                Typeface typefaceFlutterError = FlutterError(context, inputStreamOpenInputStream);
                TypefaceCompatUtil.IsEnabledMessageCompanion(inputStreamOpenInputStream);
                return typefaceFlutterError;
            } catch (IOException unused) {
                TypefaceCompatUtil.IsEnabledMessageCompanion(inputStreamOpenInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                TypefaceCompatUtil.IsEnabledMessageCompanion(inputStream);
                throw th;
            }
        } catch (IOException unused2) {
            inputStreamOpenInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private FontResourcesParserCompat.FontFileResourceEntry ColorUtilsCompanion(FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry, int i) {
        return (FontResourcesParserCompat.FontFileResourceEntry) ColorUtilsCompanion(fontFamilyFilesResourceEntry.ColorUtilsCompanion(), i, new StyleExtractor<FontResourcesParserCompat.FontFileResourceEntry>() { // from class: androidx.core.graphics.TypefaceCompatBaseImpl.2
            @Override // androidx.core.graphics.TypefaceCompatBaseImpl.StyleExtractor
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public int IsEnabledMessageCompanion(FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry) {
                return fontFileResourceEntry.ColorUtils();
            }

            @Override // androidx.core.graphics.TypefaceCompatBaseImpl.StyleExtractor
            public boolean IsEnabledMessage(FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry) {
                return fontFileResourceEntry.ToggleMessageCompanion();
            }
        });
    }

    /* JADX INFO: renamed from: androidx.core.graphics.TypefaceCompatBaseImpl$3, reason: invalid class name */
    class AnonymousClass3 implements StyleExtractor<FontResourcesParserCompat.FontFileResourceEntry> {
        @Override // androidx.core.graphics.TypefaceCompatBaseImpl.StyleExtractor
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public int IsEnabledMessageCompanion(FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry) {
            return fontFileResourceEntry.ColorUtils();
        }

        @Override // androidx.core.graphics.TypefaceCompatBaseImpl.StyleExtractor
        public boolean IsEnabledMessage(FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry) {
            return fontFileResourceEntry.ToggleMessageCompanion();
        }
    }

    public Typeface IsEnabledMessageCompanion(Context context, FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry, Resources resources, int i) {
        FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntryColorUtilsCompanion = ColorUtilsCompanion(fontFamilyFilesResourceEntry, i);
        if (fontFileResourceEntryColorUtilsCompanion == null) {
            return null;
        }
        Typeface typefaceIsEnabledMessageCompanion = TypefaceCompat.IsEnabledMessageCompanion(context, resources, fontFileResourceEntryColorUtilsCompanion.IsEnabledMessageCompanion(), fontFileResourceEntryColorUtilsCompanion.IsEnabledMessage(), 0, i);
        IsEnabledMessage(typefaceIsEnabledMessageCompanion, fontFamilyFilesResourceEntry);
        return typefaceIsEnabledMessageCompanion;
    }

    public Typeface IsEnabledMessageCompanion(Context context, Resources resources, int i, String str, int i2) {
        File fileColorUtilsCompanion = TypefaceCompatUtil.ColorUtilsCompanion(context);
        if (fileColorUtilsCompanion == null) {
            return null;
        }
        try {
            if (TypefaceCompatUtil.IsEnabledMessageCompanion(fileColorUtilsCompanion, resources, i)) {
                return Typeface.createFromFile(fileColorUtilsCompanion.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileColorUtilsCompanion.delete();
        }
    }

    private void IsEnabledMessage(Typeface typeface, FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry) {
        long jColorUtilsCompanion = ColorUtilsCompanion(typeface);
        if (jColorUtilsCompanion != 0) {
            this.ColorUtils.put(Long.valueOf(jColorUtilsCompanion), fontFamilyFilesResourceEntry);
        }
    }
}
