package androidx.compose.ui.platform;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.ResourceFont;
import androidx.core.content.res.ResourcesCompat;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Replaced with PlatformFontLoader during the introduction of async fonts, all usages should be replaced", replaceWith = @ReplaceWith(expression = "PlatformFontLoader", imports = {}))
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/platform/AndroidFontResourceLoader;", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "IsEnabledMessage", "Landroid/content/Context;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidFontResourceLoader implements Font.ResourceLoader {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Context ColorUtilsCompanion;

    public AndroidFontResourceLoader(Context context) {
        this.ColorUtilsCompanion = context;
    }

    @Override // androidx.compose.ui.text.font.Font.ResourceLoader
    public final /* synthetic */ Object ColorUtilsCompanion(Font font) {
        if (!(font instanceof ResourceFont)) {
            StringBuilder sb = new StringBuilder("Unknown font type: ");
            sb.append(font);
            throw new IllegalArgumentException(sb.toString());
        }
        if (Build.VERSION.SDK_INT >= 26) {
            AndroidFontResourceLoaderHelper androidFontResourceLoaderHelper = AndroidFontResourceLoaderHelper.INSTANCE;
            return AndroidFontResourceLoaderHelper.ColorUtils(this.ColorUtilsCompanion, ((ResourceFont) font).getFlutterError());
        }
        Typeface typefaceColorUtils = ResourcesCompat.ColorUtils(this.ColorUtilsCompanion, ((ResourceFont) font).getFlutterError());
        Intrinsics.checkNotNull(typefaceColorUtils);
        return typefaceColorUtils;
    }
}
