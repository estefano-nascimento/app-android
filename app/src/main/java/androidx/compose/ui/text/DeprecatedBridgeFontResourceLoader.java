package androidx.compose.ui.text;

import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontKt;
import androidx.compose.ui.text.platform.Synchronization_jvmKt;
import androidx.compose.ui.text.platform.SynchronizedObject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/ui/text/DeprecatedBridgeFontResourceLoader;", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "Landroidx/compose/ui/text/font/Font;", "p0", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/text/font/Font;)Ljava/lang/Object;", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "IsEnabledMessage", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DeprecatedBridgeFontResourceLoader implements Font.ResourceLoader {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FontFamily.Resolver IsEnabledMessageCompanion;
    public static Map<FontFamily.Resolver, Font.ResourceLoader> FlutterError = new LinkedHashMap();
    private static final SynchronizedObject ColorUtils = Synchronization_jvmKt.IsEnabledMessage();

    @Override // androidx.compose.ui.text.font.Font.ResourceLoader
    @Deprecated(message = "Replaced by FontFamily.Resolver, this method should not be called", replaceWith = @ReplaceWith(expression = "FontFamily.Resolver.resolve(font, )", imports = {}))
    public final Object ColorUtilsCompanion(Font p0) {
        return FontFamily.Resolver.CC.FlutterError(this.IsEnabledMessageCompanion, FontKt.IsEnabledMessageCompanion(p0), p0.getFlutterError(), p0.getIsEnabledMessage(), 0, 8).getIsEnabledMessage();
    }
}
