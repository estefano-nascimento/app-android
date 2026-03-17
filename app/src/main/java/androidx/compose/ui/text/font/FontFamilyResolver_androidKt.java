package androidx.compose.ui.text.font;

import android.content.Context;
import androidx.compose.ui.text.font.FontFamily;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/Context;", "p0", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "FlutterError", "(Landroid/content/Context;)Landroidx/compose/ui/text/font/FontFamily$Resolver;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FontFamilyResolver_androidKt {
    public static final FontFamily.Resolver FlutterError(Context context) {
        return new FontFamilyResolverImpl(new AndroidFontLoader(context), AndroidFontResolveInterceptor_androidKt.IsEnabledMessage(context), null, null, null, 28, null);
    }
}
