package androidx.compose.ui.text.font;

import android.content.Context;
import androidx.compose.ui.text.font.AndroidFont;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u000b"}, d2 = {"Landroidx/compose/ui/text/font/NamedFontLoader;", "Landroidx/compose/ui/text/font/AndroidFont$TypefaceLoader;", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroidx/compose/ui/text/font/AndroidFont;", "p1", "Landroid/graphics/Typeface;", "FlutterError", "()Ljava/lang/Object;", "(Landroid/content/Context;Landroidx/compose/ui/text/font/AndroidFont;)Landroid/graphics/Typeface;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class NamedFontLoader implements AndroidFont.TypefaceLoader {
    public static final NamedFontLoader INSTANCE = new NamedFontLoader();

    private NamedFontLoader() {
    }

    @Override // androidx.compose.ui.text.font.AndroidFont.TypefaceLoader
    public final android.graphics.Typeface FlutterError(Context p0, AndroidFont p1) {
        DeviceFontFamilyNameFont deviceFontFamilyNameFont = p1 instanceof DeviceFontFamilyNameFont ? (DeviceFontFamilyNameFont) p1 : null;
        if (deviceFontFamilyNameFont != null) {
            return PlatformTypefaces_androidKt.FlutterError().FlutterError(deviceFontFamilyNameFont.ColorUtils, deviceFontFamilyNameFont.getFlutterError(), deviceFontFamilyNameFont.getIsEnabledMessage(), deviceFontFamilyNameFont.getIsEnabledMessageCompanion(), p0);
        }
        return null;
    }

    @Override // androidx.compose.ui.text.font.AndroidFont.TypefaceLoader
    public final Object FlutterError() {
        throw new UnsupportedOperationException("All preloaded fonts are optional local.");
    }
}
