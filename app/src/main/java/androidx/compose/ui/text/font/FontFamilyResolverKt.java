package androidx.compose.ui.text.font;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u001a\u0010\u0005\u001a\u00020\u00008\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0001\u001a\u00020\u00068\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t"}, d2 = {"Landroidx/compose/ui/text/font/AsyncTypefaceCache;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/font/AsyncTypefaceCache;", "ColorUtilsCompanion", "()Landroidx/compose/ui/text/font/AsyncTypefaceCache;", "FlutterError", "Landroidx/compose/ui/text/font/TypefaceRequestCache;", "ColorUtils", "Landroidx/compose/ui/text/font/TypefaceRequestCache;", "()Landroidx/compose/ui/text/font/TypefaceRequestCache;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FontFamilyResolverKt {
    private static final TypefaceRequestCache ColorUtils = new TypefaceRequestCache();
    private static final AsyncTypefaceCache IsEnabledMessageCompanion = new AsyncTypefaceCache();

    public static final TypefaceRequestCache ColorUtils() {
        return ColorUtils;
    }

    public static final AsyncTypefaceCache ColorUtilsCompanion() {
        return IsEnabledMessageCompanion;
    }
}
