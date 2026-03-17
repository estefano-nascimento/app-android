package androidx.compose.material3;

import androidx.compose.material3.tokens.ListTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Jl\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\t2\b\b\u0002\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u001a\u001a\u00020\t2\b\b\u0002\u0010\u001b\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\t8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\t8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u000f8G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, d2 = {"Landroidx/compose/material3/ListItemDefaults;", "", "()V", "Elevation", "Landroidx/compose/ui/unit/Dp;", "getElevation-D9Ej5fM", "()F", CoreConstants.Wrapper.Type.FLUTTER, "containerColor", "Landroidx/compose/ui/graphics/Color;", "getContainerColor", "(Landroidx/compose/runtime/Composer;I)J", "contentColor", "getContentColor", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "colors", "Landroidx/compose/material3/ListItemColors;", "headlineColor", "leadingIconColor", "overlineColor", "supportingColor", "trailingIconColor", "disabledHeadlineColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "colors-J08w3-E", "(JJJJJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ListItemColors;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ListItemDefaults {
    private static final float ColorUtilsCompanion;
    public static final ListItemDefaults IsEnabledMessageCompanion = new ListItemDefaults();

    public static Shape ColorUtils(Composer composer) {
        ListTokens listTokens = ListTokens.INSTANCE;
        return ShapesKt.ColorUtilsCompanion(ListTokens.ColorUtilsCompanion(), composer);
    }

    private ListItemDefaults() {
    }

    static {
        ListTokens listTokens = ListTokens.INSTANCE;
        ColorUtilsCompanion = ListTokens.ColorUtils();
    }

    public static ListItemColors ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(-352515689);
        ListTokens listTokens = ListTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(ListTokens.FlutterError(), composer);
        ListTokens listTokens2 = ListTokens.INSTANCE;
        long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(ListTokens.ToggleMessage(), composer);
        ListTokens listTokens3 = ListTokens.INSTANCE;
        long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(ListTokens.WakelockPlusApiCodec(), composer);
        ListTokens listTokens4 = ListTokens.INSTANCE;
        long jColorUtilsCompanion4 = ColorSchemeKt.ColorUtilsCompanion(ListTokens.WakelockPlusApiCompanionExternalSyntheticLambda1(), composer);
        ListTokens listTokens5 = ListTokens.INSTANCE;
        long jColorUtilsCompanion5 = ColorSchemeKt.ColorUtilsCompanion(ListTokens._BOUNDARY(), composer);
        ListTokens listTokens6 = ListTokens.INSTANCE;
        long jColorUtilsCompanion6 = ColorSchemeKt.ColorUtilsCompanion(ListTokens._CREATION(), composer);
        ListTokens listTokens7 = ListTokens.INSTANCE;
        long jColorUtilsCompanion7 = ColorSchemeKt.ColorUtilsCompanion(ListTokens.IsEnabledMessage(), composer);
        ListTokens listTokens8 = ListTokens.INSTANCE;
        long jFlutterError = Color.FlutterError(jColorUtilsCompanion7, ListTokens.IsEnabledMessageCompanion());
        ListTokens listTokens9 = ListTokens.INSTANCE;
        long jColorUtilsCompanion8 = ColorSchemeKt.ColorUtilsCompanion(ListTokens.WakelockPlusApiCompanion(), composer);
        ListTokens listTokens10 = ListTokens.INSTANCE;
        long jFlutterError2 = Color.FlutterError(jColorUtilsCompanion8, ListTokens.ToggleMessageCompanion());
        ListTokens listTokens11 = ListTokens.INSTANCE;
        long jColorUtilsCompanion9 = ColorSchemeKt.ColorUtilsCompanion(ListTokens.Messages_gKt(), composer);
        ListTokens listTokens12 = ListTokens.INSTANCE;
        ListItemColors listItemColors = new ListItemColors(jColorUtilsCompanion, jColorUtilsCompanion2, jColorUtilsCompanion3, jColorUtilsCompanion4, jColorUtilsCompanion5, jColorUtilsCompanion6, jFlutterError, jFlutterError2, Color.FlutterError(jColorUtilsCompanion9, ListTokens.WakelockPlusApi()), null);
        composer.Messages_gKt();
        return listItemColors;
    }

    public static float FlutterError() {
        return ColorUtilsCompanion;
    }
}
