package androidx.compose.material3;

import androidx.compose.material3.tokens.PlainTooltipTokens;
import androidx.compose.material3.tokens.RichTooltipTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u001c\u0010\u001e\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u001dJ\r\u0010 \u001a\u00020\u0014H\u0007¢\u0006\u0002\u0010!J:\u0010 \u001a\u00020\u00142\b\b\u0002\u0010\"\u001a\u00020\b2\b\b\u0002\u0010#\u001a\u00020\b2\b\b\u0002\u0010$\u001a\u00020\b2\b\b\u0002\u0010%\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0011\u0010\u0011\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u0018\u0010\u0013\u001a\u00020\u0014*\u00020\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006("}, d2 = {"Landroidx/compose/material3/TooltipDefaults;", "", "()V", "caretProperties", "Landroidx/compose/material3/CaretProperties;", "getCaretProperties", "()Landroidx/compose/material3/CaretProperties;", "plainTooltipContainerColor", "Landroidx/compose/ui/graphics/Color;", "getPlainTooltipContainerColor", "(Landroidx/compose/runtime/Composer;I)J", "plainTooltipContainerShape", "Landroidx/compose/ui/graphics/Shape;", "getPlainTooltipContainerShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "plainTooltipContentColor", "getPlainTooltipContentColor", "richTooltipContainerShape", "getRichTooltipContainerShape", "defaultRichTooltipColors", "Landroidx/compose/material3/RichTooltipColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultRichTooltipColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/RichTooltipColors;", "rememberPlainTooltipPositionProvider", "Landroidx/compose/ui/window/PopupPositionProvider;", "spacingBetweenTooltipAndAnchor", "Landroidx/compose/ui/unit/Dp;", "rememberPlainTooltipPositionProvider-kHDZbjc", "(FLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/window/PopupPositionProvider;", "rememberRichTooltipPositionProvider", "rememberRichTooltipPositionProvider-kHDZbjc", "richTooltipColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/RichTooltipColors;", "containerColor", "contentColor", "titleContentColor", "actionContentColor", "richTooltipColors-ro_MJ88", "(JJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/RichTooltipColors;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TooltipDefaults {
    public static final TooltipDefaults ColorUtilsCompanion = new TooltipDefaults();
    private static final CaretProperties FlutterError = new CaretProperties(Dp.FlutterError(8.0f), Dp.FlutterError(16.0f), null);

    private TooltipDefaults() {
    }

    public static Shape IsEnabledMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(49570325);
        PlainTooltipTokens plainTooltipTokens = PlainTooltipTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(PlainTooltipTokens.IsEnabledMessageCompanion(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static long ColorUtils(Composer composer) {
        composer.IsEnabledMessage(102696215);
        PlainTooltipTokens plainTooltipTokens = PlainTooltipTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(PlainTooltipTokens.ColorUtilsCompanion(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }

    public static long ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(-1982928937);
        PlainTooltipTokens plainTooltipTokens = PlainTooltipTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(PlainTooltipTokens.IsEnabledMessage(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }

    public static Shape IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(1138709783);
        RichTooltipTokens richTooltipTokens = RichTooltipTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(RichTooltipTokens.FlutterError(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static PopupPositionProvider FlutterError(Composer composer) {
        composer.IsEnabledMessage(1047866909);
        final int iColorUtils = ((Density) composer.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage())).ColorUtils(TooltipKt.ToggleMessageCompanion());
        composer.IsEnabledMessage(-2013870024);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(iColorUtils);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = new PopupPositionProvider() { // from class: androidx.compose.material3.TooltipDefaults$rememberPlainTooltipPositionProvider$1$1
                @Override // androidx.compose.ui.window.PopupPositionProvider
                public final long ColorUtils(IntRect p0, long p1, LayoutDirection p2, long p3) {
                    int colorUtilsCompanion = p0.getColorUtilsCompanion();
                    int iColorUtilsCompanion = ((p0.IsEnabledMessage - p0.ColorUtilsCompanion) - IntSize.ColorUtilsCompanion(p3)) / 2;
                    int colorUtils = (p0.getColorUtils() - IntSize.IsEnabledMessageCompanion(p3)) - iColorUtils;
                    if (colorUtils < 0) {
                        colorUtils = iColorUtils + p0.getIsEnabledMessageCompanion();
                    }
                    return IntOffsetKt.ColorUtilsCompanion(colorUtilsCompanion + iColorUtilsCompanion, colorUtils);
                }
            };
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        composer.Messages_gKt();
        return (TooltipDefaults$rememberPlainTooltipPositionProvider$1$1) objICustomTabsCallback_Parcel;
    }
}
