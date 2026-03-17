package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0005\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\b\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/material/MaterialTheme;", "", "<init>", "()V", "Landroidx/compose/material/Colors;", "FlutterError", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/material/Colors;", "Landroidx/compose/material/Shapes;", "IsEnabledMessage", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/material/Shapes;", "Landroidx/compose/material/Typography;", "ColorUtilsCompanion", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/material/Typography;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MaterialTheme {
    public static final MaterialTheme INSTANCE = new MaterialTheme();

    private MaterialTheme() {
    }

    public static Colors FlutterError(Composer composer) {
        return (Colors) composer.IsEnabledMessage((CompositionLocal) ColorsKt.FlutterError());
    }

    public static Typography ColorUtilsCompanion(Composer composer) {
        return (Typography) composer.IsEnabledMessage((CompositionLocal) TypographyKt.ColorUtils());
    }

    public static Shapes IsEnabledMessage(Composer composer) {
        return (Shapes) composer.IsEnabledMessage((CompositionLocal) ShapesKt.FlutterError());
    }
}
