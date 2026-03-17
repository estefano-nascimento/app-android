package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Paint;
import androidx.compose.ui.text.font.FontVariation;
import androidx.compose.ui.unit.AndroidDensity_androidKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.util.ListUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u00020\f*\u00020\u00062\u0006\u0010\u0005\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0011"}, d2 = {"Landroidx/compose/ui/text/font/TypefaceCompatApi26;", "", "<init>", "()V", "Landroid/graphics/Typeface;", "p0", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "p1", "Landroid/content/Context;", "p2", "IsEnabledMessage", "(Landroid/graphics/Typeface;Landroidx/compose/ui/text/font/FontVariation$Settings;Landroid/content/Context;)Landroid/graphics/Typeface;", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/text/font/FontVariation$Settings;Landroid/content/Context;)Ljava/lang/String;", "Ljava/lang/ThreadLocal;", "Landroid/graphics/Paint;", "Ljava/lang/ThreadLocal;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class TypefaceCompatApi26 {
    public static final TypefaceCompatApi26 INSTANCE = new TypefaceCompatApi26();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static ThreadLocal<Paint> ColorUtils = new ThreadLocal<>();

    private TypefaceCompatApi26() {
    }

    public final android.graphics.Typeface IsEnabledMessage(android.graphics.Typeface p0, FontVariation.Settings p1, Context p2) {
        if (p0 == null) {
            return null;
        }
        if (p1.IsEnabledMessageCompanion().isEmpty()) {
            return p0;
        }
        Paint paint = ColorUtils.get();
        if (paint == null) {
            paint = new Paint();
            ColorUtils.set(paint);
        }
        paint.setTypeface(p0);
        paint.setFontVariationSettings(ColorUtilsCompanion(p1, p2));
        return paint.getTypeface();
    }

    private final String ColorUtilsCompanion(FontVariation.Settings settings, Context context) {
        final Density densityIsEnabledMessageCompanion = AndroidDensity_androidKt.IsEnabledMessageCompanion(context);
        return ListUtilsKt.IsEnabledMessageCompanion(settings.IsEnabledMessageCompanion(), null, null, null, 0, null, new Function1<FontVariation.Setting, CharSequence>() { // from class: androidx.compose.ui.text.font.TypefaceCompatApi26$toAndroidString$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(FontVariation.Setting setting) {
                StringBuilder sb = new StringBuilder("'");
                sb.append(setting.getColorUtils());
                sb.append("' ");
                sb.append(setting.ColorUtilsCompanion(densityIsEnabledMessageCompanion));
                return sb.toString();
            }

            {
                super(1);
            }
        }, 31);
    }
}
