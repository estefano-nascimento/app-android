package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.material3.tokens.AssistChipTokens;
import androidx.compose.material3.tokens.SuggestionChipTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0013\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0014JN\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJN\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020\u00042\b\b\u0002\u0010#\u001a\u00020\u00042\b\b\u0002\u0010$\u001a\u00020\u00042\b\b\u0002\u0010%\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'J0\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020\u00162\b\b\u0002\u0010+\u001a\u00020\u00162\b\b\u0002\u0010,\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b-\u0010.J8\u0010(\u001a\u00020/2\u0006\u00100\u001a\u0002012\b\b\u0002\u0010*\u001a\u00020\u00162\b\b\u0002\u0010+\u001a\u00020\u00162\b\b\u0002\u0010,\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0014JN\u00104\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b5\u0010\u001dJN\u00106\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020\u00042\b\b\u0002\u0010#\u001a\u00020\u00042\b\b\u0002\u0010$\u001a\u00020\u00042\b\b\u0002\u0010%\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b7\u0010'R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0011\u0010\n\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u000f*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00068"}, d2 = {"Landroidx/compose/material3/SuggestionChipDefaults;", "", "()V", "Height", "Landroidx/compose/ui/unit/Dp;", "getHeight-D9Ej5fM", "()F", CoreConstants.Wrapper.Type.FLUTTER, "IconSize", "getIconSize-D9Ej5fM", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "defaultElevatedSuggestionChipColors", "Landroidx/compose/material3/ChipColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultElevatedSuggestionChipColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/ChipColors;", "elevatedSuggestionChipColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ChipColors;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "labelColor", "iconContentColor", "disabledContainerColor", "disabledLabelColor", "disabledIconContentColor", "elevatedSuggestionChipColors-5tl4gsc", "(JJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipColors;", "elevatedSuggestionChipElevation", "Landroidx/compose/material3/ChipElevation;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "elevatedSuggestionChipElevation-aqJV_2Y", "(FFFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipElevation;", "suggestionChipBorder", "Landroidx/compose/material3/ChipBorder;", "borderColor", "disabledBorderColor", "borderWidth", "suggestionChipBorder-d_3_b6Q", "(JJFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipBorder;", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "suggestionChipBorder-h1eT-Ww", "(ZJJFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "suggestionChipColors", "suggestionChipColors-5tl4gsc", "suggestionChipElevation", "suggestionChipElevation-aqJV_2Y", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SuggestionChipDefaults {
    private static final float ColorUtilsCompanion;
    private static final float IsEnabledMessage;
    public static final SuggestionChipDefaults IsEnabledMessageCompanion = new SuggestionChipDefaults();

    private SuggestionChipDefaults() {
    }

    static {
        SuggestionChipTokens suggestionChipTokens = SuggestionChipTokens.INSTANCE;
        IsEnabledMessage = SuggestionChipTokens.IsEnabledMessage();
        SuggestionChipTokens suggestionChipTokens2 = SuggestionChipTokens.INSTANCE;
        ColorUtilsCompanion = SuggestionChipTokens._CREATION();
    }

    public static ChipColors IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(1918570697);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        ChipColors chipColorsIsEnabledMessageCompanion = ChipKt.IsEnabledMessageCompanion(MaterialTheme.FlutterError(composer));
        composer.Messages_gKt();
        return chipColorsIsEnabledMessageCompanion;
    }

    public static ChipElevation WakelockPlusApi(Composer composer) {
        composer.IsEnabledMessage(1929994057);
        SuggestionChipTokens suggestionChipTokens = SuggestionChipTokens.INSTANCE;
        float fWakelockPlusApiCompanioncodec2 = SuggestionChipTokens.WakelockPlusApiCompanioncodec2();
        SuggestionChipTokens suggestionChipTokens2 = SuggestionChipTokens.INSTANCE;
        ChipElevation chipElevation = new ChipElevation(fWakelockPlusApiCompanioncodec2, fWakelockPlusApiCompanioncodec2, fWakelockPlusApiCompanioncodec2, fWakelockPlusApiCompanioncodec2, SuggestionChipTokens.IsEnabledMessageCompanion(), fWakelockPlusApiCompanioncodec2, (byte) 0);
        composer.Messages_gKt();
        return chipElevation;
    }

    public static BorderStroke FlutterError(boolean z, Composer composer) {
        composer.IsEnabledMessage(-637354809);
        SuggestionChipTokens suggestionChipTokens = SuggestionChipTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(SuggestionChipTokens.ArtificialStackFrames(), composer);
        SuggestionChipTokens suggestionChipTokens2 = SuggestionChipTokens.INSTANCE;
        long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(SuggestionChipTokens.WakelockPlusApiCompanionExternalSyntheticLambda1(), composer), 0.12f);
        SuggestionChipTokens suggestionChipTokens3 = SuggestionChipTokens.INSTANCE;
        float f_BOUNDARY = SuggestionChipTokens._BOUNDARY();
        if (!z) {
            jColorUtilsCompanion = jFlutterError;
        }
        BorderStroke borderStrokeIsEnabledMessageCompanion = BorderStrokeKt.IsEnabledMessageCompanion(f_BOUNDARY, jColorUtilsCompanion);
        composer.Messages_gKt();
        return borderStrokeIsEnabledMessageCompanion;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Maintained for binary compatibility. Use the suggestChipBorder functions instead", replaceWith = @ReplaceWith(expression = "suggestionChipBorder(enabled, borderColor, disabledBorderColor, borderWidth)", imports = {}))
    public static ChipBorder FlutterError(Composer composer) {
        composer.IsEnabledMessage(439283919);
        SuggestionChipTokens suggestionChipTokens = SuggestionChipTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(SuggestionChipTokens.ArtificialStackFrames(), composer);
        SuggestionChipTokens suggestionChipTokens2 = SuggestionChipTokens.INSTANCE;
        long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(SuggestionChipTokens.WakelockPlusApiCompanionExternalSyntheticLambda1(), composer), 0.12f);
        SuggestionChipTokens suggestionChipTokens3 = SuggestionChipTokens.INSTANCE;
        ChipBorder chipBorder = new ChipBorder(jColorUtilsCompanion, jFlutterError, SuggestionChipTokens._BOUNDARY(), null);
        composer.Messages_gKt();
        return chipBorder;
    }

    public static ChipColors ColorUtils(Composer composer) {
        composer.IsEnabledMessage(1671233087);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        ColorScheme colorSchemeFlutterError = MaterialTheme.FlutterError(composer);
        ChipColors chipColors = colorSchemeFlutterError.WakelockPlusApiCompanioncodec2;
        if (chipColors == null) {
            SuggestionChipTokens suggestionChipTokens = SuggestionChipTokens.INSTANCE;
            long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, SuggestionChipTokens.ToggleMessageCompanion());
            SuggestionChipTokens suggestionChipTokens2 = SuggestionChipTokens.INSTANCE;
            long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, SuggestionChipTokens.ICustomTabsCallback());
            SuggestionChipTokens suggestionChipTokens3 = SuggestionChipTokens.INSTANCE;
            long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, SuggestionChipTokens.CoroutineDebuggingKt());
            Color.Companion companion = Color.INSTANCE;
            long jFlutterError = Color.Companion.FlutterError();
            SuggestionChipTokens suggestionChipTokens4 = SuggestionChipTokens.INSTANCE;
            long jFlutterError2 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, SuggestionChipTokens.WakelockPlusApi()), 0.12f);
            SuggestionChipTokens suggestionChipTokens5 = SuggestionChipTokens.INSTANCE;
            long jFlutterError3 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, SuggestionChipTokens.FlutterError()), 0.38f);
            AssistChipTokens assistChipTokens = AssistChipTokens.INSTANCE;
            long jFlutterError4 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, AssistChipTokens.ColorUtilsCompanion()), 0.38f);
            Color.Companion companion2 = Color.INSTANCE;
            chipColors = new ChipColors(jColorUtilsCompanion, jColorUtilsCompanion2, jColorUtilsCompanion3, jFlutterError, jFlutterError2, jFlutterError3, jFlutterError4, Color.Companion.FlutterError(), null);
            colorSchemeFlutterError.WakelockPlusApiCompanioncodec2 = chipColors;
        }
        composer.Messages_gKt();
        return chipColors;
    }

    public static ChipElevation IsEnabledMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(1118088467);
        SuggestionChipTokens suggestionChipTokens = SuggestionChipTokens.INSTANCE;
        float fToggleMessage = SuggestionChipTokens.ToggleMessage();
        SuggestionChipTokens suggestionChipTokens2 = SuggestionChipTokens.INSTANCE;
        float fWakelockPlusApiCompanionExternalSyntheticLambda0 = SuggestionChipTokens.WakelockPlusApiCompanionExternalSyntheticLambda0();
        SuggestionChipTokens suggestionChipTokens3 = SuggestionChipTokens.INSTANCE;
        float fMessages_gKt = SuggestionChipTokens.Messages_gKt();
        SuggestionChipTokens suggestionChipTokens4 = SuggestionChipTokens.INSTANCE;
        float fWakelockPlusApiCodec = SuggestionChipTokens.WakelockPlusApiCodec();
        SuggestionChipTokens suggestionChipTokens5 = SuggestionChipTokens.INSTANCE;
        float fIsEnabledMessageCompanion = SuggestionChipTokens.IsEnabledMessageCompanion();
        SuggestionChipTokens suggestionChipTokens6 = SuggestionChipTokens.INSTANCE;
        ChipElevation chipElevation = new ChipElevation(fToggleMessage, fWakelockPlusApiCompanionExternalSyntheticLambda0, fMessages_gKt, fWakelockPlusApiCodec, fIsEnabledMessageCompanion, SuggestionChipTokens.WakelockPlusApiCompanion(), (byte) 0);
        composer.Messages_gKt();
        return chipElevation;
    }

    public static Shape ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(641188183);
        SuggestionChipTokens suggestionChipTokens = SuggestionChipTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(SuggestionChipTokens.ColorUtilsCompanion(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static float FlutterError() {
        return IsEnabledMessage;
    }
}
