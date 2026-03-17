package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import android.os.Build;
import androidx.compose.ui.text.font.AndroidFontUtils_androidKt;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.TypefaceHelperMethodsApi28;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "This path for preloading loading fonts is not supported.")
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/text/platform/AndroidGenericFontFamilyTypeface;", "Landroidx/compose/ui/text/platform/AndroidTypeface;", "Landroidx/compose/ui/text/font/FontWeight;", "p0", "Landroidx/compose/ui/text/font/FontStyle;", "p1", "Landroidx/compose/ui/text/font/FontSynthesis;", "p2", "Landroid/graphics/Typeface;", "ColorUtilsCompanion", "(Landroidx/compose/ui/text/font/FontWeight;II)Landroid/graphics/Typeface;", "IsEnabledMessage", "Landroid/graphics/Typeface;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidGenericFontFamilyTypeface implements AndroidTypeface {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Typeface IsEnabledMessageCompanion;

    @Override // androidx.compose.ui.text.platform.AndroidTypeface
    public final Typeface ColorUtilsCompanion(FontWeight p0, int p1, int p2) {
        if (Build.VERSION.SDK_INT < 28) {
            return Typeface.create(this.IsEnabledMessageCompanion, AndroidFontUtils_androidKt.ColorUtilsCompanion(p0, p1));
        }
        TypefaceHelperMethodsApi28 typefaceHelperMethodsApi28 = TypefaceHelperMethodsApi28.INSTANCE;
        Typeface typeface = this.IsEnabledMessageCompanion;
        int flutterError = p0.getFlutterError();
        FontStyle.Companion companion = FontStyle.INSTANCE;
        return typefaceHelperMethodsApi28.FlutterError(typeface, flutterError, FontStyle.IsEnabledMessageCompanion(p1, FontStyle.Companion.FlutterError()));
    }
}
