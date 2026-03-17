package androidx.compose.ui.text.font;

import android.content.Context;
import android.os.Build;
import androidx.compose.ui.text.font.FontVariation;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001f\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\f\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/ui/text/font/PlatformTypefaces;", "FlutterError", "()Landroidx/compose/ui/text/font/PlatformTypefaces;", "", "p0", "Landroidx/compose/ui/text/font/FontWeight;", "p1", "IsEnabledMessage", "(Ljava/lang/String;Landroidx/compose/ui/text/font/FontWeight;)Ljava/lang/String;", "Landroid/graphics/Typeface;", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "Landroid/content/Context;", "ColorUtilsCompanion", "(Landroid/graphics/Typeface;Landroidx/compose/ui/text/font/FontVariation$Settings;Landroid/content/Context;)Landroid/graphics/Typeface;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PlatformTypefaces_androidKt {
    public static final PlatformTypefaces FlutterError() {
        if (Build.VERSION.SDK_INT >= 28) {
            return new PlatformTypefacesApi28();
        }
        return new PlatformTypefacesApi();
    }

    public static final android.graphics.Typeface ColorUtilsCompanion(android.graphics.Typeface typeface, FontVariation.Settings settings, Context context) {
        return Build.VERSION.SDK_INT >= 26 ? TypefaceCompatApi26.INSTANCE.IsEnabledMessage(typeface, settings, context) : typeface;
    }

    public static final String IsEnabledMessage(String str, FontWeight fontWeight) {
        int flutterError = fontWeight.getFlutterError() / 100;
        if (flutterError >= 0 && flutterError < 2) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("-thin");
            return sb.toString();
        }
        if (2 <= flutterError && flutterError < 4) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append("-light");
            return sb2.toString();
        }
        if (flutterError == 4) {
            return str;
        }
        if (flutterError == 5) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(str);
            sb3.append("-medium");
            return sb3.toString();
        }
        if ((6 <= flutterError && flutterError < 8) || 8 > flutterError || flutterError >= 11) {
            return str;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(str);
        sb4.append("-black");
        return sb4.toString();
    }
}
