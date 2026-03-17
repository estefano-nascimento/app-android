package androidx.compose.ui.text.font;

import android.content.Context;
import androidx.compose.ui.text.font.AndroidFont;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ!\u0010\t\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\f"}, d2 = {"Landroidx/compose/ui/text/font/AndroidPreloadedFontTypefaceLoader;", "Landroidx/compose/ui/text/font/AndroidFont$TypefaceLoader;", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroidx/compose/ui/text/font/AndroidFont;", "p1", "", "FlutterError", "()Ljava/lang/Object;", "Landroid/graphics/Typeface;", "(Landroid/content/Context;Landroidx/compose/ui/text/font/AndroidFont;)Landroid/graphics/Typeface;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class AndroidPreloadedFontTypefaceLoader implements AndroidFont.TypefaceLoader {
    public static final AndroidPreloadedFontTypefaceLoader INSTANCE = new AndroidPreloadedFontTypefaceLoader();

    private AndroidPreloadedFontTypefaceLoader() {
    }

    @Override // androidx.compose.ui.text.font.AndroidFont.TypefaceLoader
    public final android.graphics.Typeface FlutterError(Context p0, AndroidFont p1) {
        AndroidPreloadedFont androidPreloadedFont = p1 instanceof AndroidPreloadedFont ? (AndroidPreloadedFont) p1 : null;
        if (androidPreloadedFont == null) {
            return null;
        }
        if (!androidPreloadedFont.IsEnabledMessageCompanion && androidPreloadedFont.FlutterError == null) {
            androidPreloadedFont.FlutterError = androidPreloadedFont.ColorUtilsCompanion(p0);
        }
        androidPreloadedFont.IsEnabledMessageCompanion = true;
        return androidPreloadedFont.FlutterError;
    }

    @Override // androidx.compose.ui.text.font.AndroidFont.TypefaceLoader
    public final Object FlutterError() {
        throw new UnsupportedOperationException("All preloaded fonts are blocking.");
    }
}
