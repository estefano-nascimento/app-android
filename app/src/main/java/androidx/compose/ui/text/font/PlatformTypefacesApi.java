package androidx.compose.ui.text.font;

import android.content.Context;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontVariation;
import androidx.compose.ui.text.font.FontWeight;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\rJ*\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J,\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\fJ<\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/text/font/PlatformTypefacesApi;", "Landroidx/compose/ui/text/font/PlatformTypefaces;", "<init>", "()V", "", "p0", "Landroidx/compose/ui/text/font/FontWeight;", "p1", "Landroidx/compose/ui/text/font/FontStyle;", "p2", "Landroid/graphics/Typeface;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Landroidx/compose/ui/text/font/FontWeight;I)Landroid/graphics/Typeface;", "(Landroidx/compose/ui/text/font/FontWeight;I)Landroid/graphics/Typeface;", "Landroidx/compose/ui/text/font/GenericFontFamily;", "FlutterError", "(Landroidx/compose/ui/text/font/GenericFontFamily;Landroidx/compose/ui/text/font/FontWeight;I)Landroid/graphics/Typeface;", "ColorUtils", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "p3", "Landroid/content/Context;", "p4", "(Ljava/lang/String;Landroidx/compose/ui/text/font/FontWeight;ILandroidx/compose/ui/text/font/FontVariation$Settings;Landroid/content/Context;)Landroid/graphics/Typeface;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class PlatformTypefacesApi implements PlatformTypefaces {
    @Override // androidx.compose.ui.text.font.PlatformTypefaces
    public final android.graphics.Typeface IsEnabledMessageCompanion(FontWeight p0, int p1) {
        return IsEnabledMessageCompanion(null, p0, p1);
    }

    @Override // androidx.compose.ui.text.font.PlatformTypefaces
    public final android.graphics.Typeface FlutterError(GenericFontFamily p0, FontWeight p1, int p2) {
        android.graphics.Typeface typefaceColorUtils = ColorUtils(PlatformTypefaces_androidKt.IsEnabledMessage(p0.getColorUtils(), p1), p1, p2);
        return typefaceColorUtils == null ? IsEnabledMessageCompanion(p0.getColorUtils(), p1, p2) : typefaceColorUtils;
    }

    @Override // androidx.compose.ui.text.font.PlatformTypefaces
    public final android.graphics.Typeface FlutterError(String p0, FontWeight p1, int p2, FontVariation.Settings p3, Context p4) {
        android.graphics.Typeface typefaceColorUtils;
        FontFamily.Companion companion = FontFamily.INSTANCE;
        if (Intrinsics.areEqual(p0, FontFamily.Companion.ColorUtils().getColorUtils())) {
            FontFamily.Companion companion2 = FontFamily.INSTANCE;
            typefaceColorUtils = FlutterError(FontFamily.Companion.ColorUtils(), p1, p2);
        } else {
            FontFamily.Companion companion3 = FontFamily.INSTANCE;
            if (Intrinsics.areEqual(p0, FontFamily.Companion.IsEnabledMessage().getColorUtils())) {
                FontFamily.Companion companion4 = FontFamily.INSTANCE;
                typefaceColorUtils = FlutterError(FontFamily.Companion.IsEnabledMessage(), p1, p2);
            } else {
                FontFamily.Companion companion5 = FontFamily.INSTANCE;
                if (Intrinsics.areEqual(p0, FontFamily.Companion.IsEnabledMessageCompanion().getColorUtils())) {
                    FontFamily.Companion companion6 = FontFamily.INSTANCE;
                    typefaceColorUtils = FlutterError(FontFamily.Companion.IsEnabledMessageCompanion(), p1, p2);
                } else {
                    FontFamily.Companion companion7 = FontFamily.INSTANCE;
                    if (Intrinsics.areEqual(p0, FontFamily.Companion.ColorUtilsCompanion().getColorUtils())) {
                        FontFamily.Companion companion8 = FontFamily.INSTANCE;
                        typefaceColorUtils = FlutterError(FontFamily.Companion.ColorUtilsCompanion(), p1, p2);
                    } else {
                        typefaceColorUtils = ColorUtils(p0, p1, p2);
                    }
                }
            }
        }
        return PlatformTypefaces_androidKt.ColorUtilsCompanion(typefaceColorUtils, p3, p4);
    }

    private final android.graphics.Typeface ColorUtils(String p0, FontWeight p1, int p2) {
        if (p0.length() == 0) {
            return null;
        }
        android.graphics.Typeface typefaceIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0, p1, p2);
        if (Intrinsics.areEqual(typefaceIsEnabledMessageCompanion, android.graphics.Typeface.create(android.graphics.Typeface.DEFAULT, AndroidFontUtils_androidKt.ColorUtilsCompanion(p1, p2))) || Intrinsics.areEqual(typefaceIsEnabledMessageCompanion, IsEnabledMessageCompanion(null, p1, p2))) {
            return null;
        }
        return typefaceIsEnabledMessageCompanion;
    }

    private final android.graphics.Typeface IsEnabledMessageCompanion(String p0, FontWeight p1, int p2) {
        String str;
        FontStyle.Companion companion = FontStyle.INSTANCE;
        if (FontStyle.IsEnabledMessageCompanion(p2, FontStyle.Companion.ColorUtilsCompanion())) {
            FontWeight.Companion companion2 = FontWeight.INSTANCE;
            if (Intrinsics.areEqual(p1, FontWeight.Companion.IsEnabledMessageCompanion()) && ((str = p0) == null || str.length() == 0)) {
                return android.graphics.Typeface.DEFAULT;
            }
        }
        int iColorUtilsCompanion = AndroidFontUtils_androidKt.ColorUtilsCompanion(p1, p2);
        String str2 = p0;
        if (str2 == null || str2.length() == 0) {
            return android.graphics.Typeface.defaultFromStyle(iColorUtilsCompanion);
        }
        return android.graphics.Typeface.create(p0, iColorUtilsCompanion);
    }
}
