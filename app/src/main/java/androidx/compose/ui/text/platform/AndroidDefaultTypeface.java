package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import android.os.Build;
import androidx.compose.ui.text.font.AndroidFontUtils_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.TypefaceHelperMethodsApi28;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "This path for preloading fonts is not supported")
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/text/platform/AndroidDefaultTypeface;", "Landroidx/compose/ui/text/platform/AndroidTypeface;", "<init>", "()V", "Landroidx/compose/ui/text/font/FontWeight;", "p0", "Landroidx/compose/ui/text/font/FontStyle;", "p1", "Landroidx/compose/ui/text/font/FontSynthesis;", "p2", "Landroid/graphics/Typeface;", "ColorUtilsCompanion", "(Landroidx/compose/ui/text/font/FontWeight;II)Landroid/graphics/Typeface;", "Landroidx/compose/ui/text/font/FontFamily;", "FlutterError", "Landroidx/compose/ui/text/font/FontFamily;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidDefaultTypeface implements AndroidTypeface {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FontFamily ColorUtils;

    public AndroidDefaultTypeface() {
        FontFamily.Companion companion = FontFamily.INSTANCE;
        this.ColorUtils = FontFamily.Companion.FlutterError();
    }

    @Override // androidx.compose.ui.text.platform.AndroidTypeface
    public final Typeface ColorUtilsCompanion(FontWeight p0, int p1, int p2) {
        if (Build.VERSION.SDK_INT < 28) {
            return Typeface.defaultFromStyle(AndroidFontUtils_androidKt.ColorUtilsCompanion(p0, p1));
        }
        TypefaceHelperMethodsApi28 typefaceHelperMethodsApi28 = TypefaceHelperMethodsApi28.INSTANCE;
        Typeface typeface = Typeface.DEFAULT;
        int flutterError = p0.getFlutterError();
        FontStyle.Companion companion = FontStyle.INSTANCE;
        return typefaceHelperMethodsApi28.FlutterError(typeface, flutterError, FontStyle.IsEnabledMessageCompanion(p1, FontStyle.Companion.FlutterError()));
    }
}
