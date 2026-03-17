package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000e\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\r"}, d2 = {"Landroidx/compose/material3/MaterialTheme;", "", "<init>", "()V", "Landroidx/compose/material3/ColorScheme;", "FlutterError", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/material3/ColorScheme;", "IsEnabledMessageCompanion", "Landroidx/compose/material3/Shapes;", "ColorUtils", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/material3/Shapes;", "IsEnabledMessage", "Landroidx/compose/material3/Typography;", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/material3/Typography;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MaterialTheme {
    public static final MaterialTheme INSTANCE = new MaterialTheme();

    private MaterialTheme() {
    }

    public static ColorScheme FlutterError(Composer composer) {
        return (ColorScheme) composer.IsEnabledMessage((CompositionLocal) ColorSchemeKt.IsEnabledMessageCompanion());
    }

    public static Typography IsEnabledMessageCompanion(Composer composer) {
        return (Typography) composer.IsEnabledMessage((CompositionLocal) TypographyKt.ColorUtilsCompanion());
    }

    public static Shapes ColorUtils(Composer composer) {
        return (Shapes) composer.IsEnabledMessage((CompositionLocal) ShapesKt.IsEnabledMessage());
    }
}
