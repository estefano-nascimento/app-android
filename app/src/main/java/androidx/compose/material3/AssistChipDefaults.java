package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.material3.tokens.AssistChipTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ8\u0010\u0015\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010#Jb\u0010\"\u001a\u00020\u000f2\b\b\u0002\u0010$\u001a\u00020\u00182\b\b\u0002\u0010%\u001a\u00020\u00182\b\b\u0002\u0010&\u001a\u00020\u00182\b\b\u0002\u0010'\u001a\u00020\u00182\b\b\u0002\u0010(\u001a\u00020\u00182\b\b\u0002\u0010)\u001a\u00020\u00182\b\b\u0002\u0010*\u001a\u00020\u00182\b\b\u0002\u0010+\u001a\u00020\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b,\u0010-JN\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020\u00042\b\b\u0002\u00101\u001a\u00020\u00042\b\b\u0002\u00102\u001a\u00020\u00042\b\b\u0002\u00103\u001a\u00020\u00042\b\b\u0002\u00104\u001a\u00020\u00042\b\b\u0002\u00105\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010#Jb\u00108\u001a\u00020\u000f2\b\b\u0002\u0010$\u001a\u00020\u00182\b\b\u0002\u0010%\u001a\u00020\u00182\b\b\u0002\u0010&\u001a\u00020\u00182\b\b\u0002\u0010'\u001a\u00020\u00182\b\b\u0002\u0010(\u001a\u00020\u00182\b\b\u0002\u0010)\u001a\u00020\u00182\b\b\u0002\u0010*\u001a\u00020\u00182\b\b\u0002\u0010+\u001a\u00020\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b9\u0010-JN\u0010:\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020\u00042\b\b\u0002\u00101\u001a\u00020\u00042\b\b\u0002\u00102\u001a\u00020\u00042\b\b\u0002\u00103\u001a\u00020\u00042\b\b\u0002\u00104\u001a\u00020\u00042\b\b\u0002\u00105\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b;\u00107R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0011\u0010\n\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u000f*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u00020\u000f*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006<"}, d2 = {"Landroidx/compose/material3/AssistChipDefaults;", "", "()V", "Height", "Landroidx/compose/ui/unit/Dp;", "getHeight-D9Ej5fM", "()F", CoreConstants.Wrapper.Type.FLUTTER, "IconSize", "getIconSize-D9Ej5fM", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "defaultAssistChipColors", "Landroidx/compose/material3/ChipColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultAssistChipColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/ChipColors;", "defaultElevatedAssistChipColors", "getDefaultElevatedAssistChipColors$material3_release", "assistChipBorder", "Landroidx/compose/material3/ChipBorder;", "borderColor", "Landroidx/compose/ui/graphics/Color;", "disabledBorderColor", "borderWidth", "assistChipBorder-d_3_b6Q", "(JJFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipBorder;", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "assistChipBorder-h1eT-Ww", "(ZJJFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "assistChipColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ChipColors;", "containerColor", "labelColor", "leadingIconContentColor", "trailingIconContentColor", "disabledContainerColor", "disabledLabelColor", "disabledLeadingIconContentColor", "disabledTrailingIconContentColor", "assistChipColors-oq7We08", "(JJJJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipColors;", "assistChipElevation", "Landroidx/compose/material3/ChipElevation;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "assistChipElevation-aqJV_2Y", "(FFFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipElevation;", "elevatedAssistChipColors", "elevatedAssistChipColors-oq7We08", "elevatedAssistChipElevation", "elevatedAssistChipElevation-aqJV_2Y", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AssistChipDefaults {
    private static final float ColorUtils;
    public static final AssistChipDefaults ColorUtilsCompanion = new AssistChipDefaults();
    private static final float IsEnabledMessageCompanion;

    private AssistChipDefaults() {
    }

    static {
        AssistChipTokens assistChipTokens = AssistChipTokens.INSTANCE;
        ColorUtils = AssistChipTokens.IsEnabledMessageCompanion();
        AssistChipTokens assistChipTokens2 = AssistChipTokens.INSTANCE;
        IsEnabledMessageCompanion = AssistChipTokens.ICustomTabsCallback();
    }

    public static ChipColors IsEnabledMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(1961061417);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        ColorScheme colorSchemeFlutterError = MaterialTheme.FlutterError(composer);
        ChipColors chipColors = colorSchemeFlutterError.IsEnabledMessageCompanion;
        if (chipColors == null) {
            Color.Companion companion = Color.INSTANCE;
            long jIsEnabledMessage = Color.Companion.IsEnabledMessage();
            AssistChipTokens assistChipTokens = AssistChipTokens.INSTANCE;
            long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, AssistChipTokens._BOUNDARY());
            AssistChipTokens assistChipTokens2 = AssistChipTokens.INSTANCE;
            long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, AssistChipTokens._CREATION());
            AssistChipTokens assistChipTokens3 = AssistChipTokens.INSTANCE;
            long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, AssistChipTokens._CREATION());
            Color.Companion companion2 = Color.INSTANCE;
            long jIsEnabledMessage2 = Color.Companion.IsEnabledMessage();
            AssistChipTokens assistChipTokens4 = AssistChipTokens.INSTANCE;
            long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, AssistChipTokens.ColorUtils()), 0.38f);
            AssistChipTokens assistChipTokens5 = AssistChipTokens.INSTANCE;
            long jFlutterError2 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, AssistChipTokens.ColorUtilsCompanion()), 0.38f);
            AssistChipTokens assistChipTokens6 = AssistChipTokens.INSTANCE;
            chipColors = new ChipColors(jIsEnabledMessage, jColorUtilsCompanion, jColorUtilsCompanion2, jColorUtilsCompanion3, jIsEnabledMessage2, jFlutterError, jFlutterError2, Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, AssistChipTokens.ColorUtilsCompanion()), 0.38f), null);
            colorSchemeFlutterError.IsEnabledMessageCompanion = chipColors;
        }
        composer.Messages_gKt();
        return chipColors;
    }

    public static ChipElevation IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(245366099);
        AssistChipTokens assistChipTokens = AssistChipTokens.INSTANCE;
        float fWakelockPlusApiCodec = AssistChipTokens.WakelockPlusApiCodec();
        AssistChipTokens assistChipTokens2 = AssistChipTokens.INSTANCE;
        ChipElevation chipElevation = new ChipElevation(fWakelockPlusApiCodec, fWakelockPlusApiCodec, fWakelockPlusApiCodec, fWakelockPlusApiCodec, AssistChipTokens.IsEnabledMessage(), fWakelockPlusApiCodec, (byte) 0);
        composer.Messages_gKt();
        return chipElevation;
    }

    public static BorderStroke FlutterError(boolean z, Composer composer) {
        composer.IsEnabledMessage(-1458649561);
        AssistChipTokens assistChipTokens = AssistChipTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(AssistChipTokens.WakelockPlusApiCompanionExternalSyntheticLambda1(), composer);
        AssistChipTokens assistChipTokens2 = AssistChipTokens.INSTANCE;
        long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(AssistChipTokens.WakelockPlusApiCompanionExternalSyntheticLambda0(), composer), 0.12f);
        AssistChipTokens assistChipTokens3 = AssistChipTokens.INSTANCE;
        float fICustomTabsCallbackDefault = AssistChipTokens.ICustomTabsCallbackDefault();
        if (!z) {
            jColorUtilsCompanion = jFlutterError;
        }
        BorderStroke borderStrokeIsEnabledMessageCompanion = BorderStrokeKt.IsEnabledMessageCompanion(fICustomTabsCallbackDefault, jColorUtilsCompanion);
        composer.Messages_gKt();
        return borderStrokeIsEnabledMessageCompanion;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Maintained for binary compatibility. Use the assistChipBorder function that returns BorderStroke instead", replaceWith = @ReplaceWith(expression = "assistChipBorder(enabled, borderColor, disabledBorderColor, borderWidth)", imports = {}))
    public static ChipBorder ColorUtils(Composer composer) {
        composer.IsEnabledMessage(382372847);
        AssistChipTokens assistChipTokens = AssistChipTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(AssistChipTokens.WakelockPlusApiCompanionExternalSyntheticLambda1(), composer);
        AssistChipTokens assistChipTokens2 = AssistChipTokens.INSTANCE;
        long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(AssistChipTokens.WakelockPlusApiCompanionExternalSyntheticLambda0(), composer), 0.12f);
        AssistChipTokens assistChipTokens3 = AssistChipTokens.INSTANCE;
        ChipBorder chipBorder = new ChipBorder(jColorUtilsCompanion, jFlutterError, AssistChipTokens.ICustomTabsCallbackDefault(), null);
        composer.Messages_gKt();
        return chipBorder;
    }

    public static ChipColors ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(655175583);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        ColorScheme colorSchemeFlutterError = MaterialTheme.FlutterError(composer);
        ChipColors chipColors = colorSchemeFlutterError.Messages_gKt;
        if (chipColors == null) {
            AssistChipTokens assistChipTokens = AssistChipTokens.INSTANCE;
            long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, AssistChipTokens.ToggleMessage());
            AssistChipTokens assistChipTokens2 = AssistChipTokens.INSTANCE;
            long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, AssistChipTokens._BOUNDARY());
            AssistChipTokens assistChipTokens3 = AssistChipTokens.INSTANCE;
            long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, AssistChipTokens._CREATION());
            AssistChipTokens assistChipTokens4 = AssistChipTokens.INSTANCE;
            long jColorUtilsCompanion4 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, AssistChipTokens._CREATION());
            AssistChipTokens assistChipTokens5 = AssistChipTokens.INSTANCE;
            long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, AssistChipTokens.WakelockPlusApiCompanion()), 0.12f);
            AssistChipTokens assistChipTokens6 = AssistChipTokens.INSTANCE;
            long jFlutterError2 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, AssistChipTokens.ColorUtils()), 0.38f);
            AssistChipTokens assistChipTokens7 = AssistChipTokens.INSTANCE;
            long jFlutterError3 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, AssistChipTokens.ColorUtilsCompanion()), 0.38f);
            AssistChipTokens assistChipTokens8 = AssistChipTokens.INSTANCE;
            chipColors = new ChipColors(jColorUtilsCompanion, jColorUtilsCompanion2, jColorUtilsCompanion3, jColorUtilsCompanion4, jFlutterError, jFlutterError2, jFlutterError3, Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, AssistChipTokens.ColorUtilsCompanion()), 0.38f), null);
            colorSchemeFlutterError.Messages_gKt = chipColors;
        }
        composer.Messages_gKt();
        return chipColors;
    }

    public static ChipElevation FlutterError(Composer composer) {
        composer.IsEnabledMessage(1457698077);
        AssistChipTokens assistChipTokens = AssistChipTokens.INSTANCE;
        float fWakelockPlusApi = AssistChipTokens.WakelockPlusApi();
        AssistChipTokens assistChipTokens2 = AssistChipTokens.INSTANCE;
        float fArtificialStackFrames = AssistChipTokens.ArtificialStackFrames();
        AssistChipTokens assistChipTokens3 = AssistChipTokens.INSTANCE;
        float fToggleMessageCompanion = AssistChipTokens.ToggleMessageCompanion();
        AssistChipTokens assistChipTokens4 = AssistChipTokens.INSTANCE;
        float fWakelockPlusApiCompanioncodec2 = AssistChipTokens.WakelockPlusApiCompanioncodec2();
        AssistChipTokens assistChipTokens5 = AssistChipTokens.INSTANCE;
        float fIsEnabledMessage = AssistChipTokens.IsEnabledMessage();
        AssistChipTokens assistChipTokens6 = AssistChipTokens.INSTANCE;
        ChipElevation chipElevation = new ChipElevation(fWakelockPlusApi, fArtificialStackFrames, fToggleMessageCompanion, fWakelockPlusApiCompanioncodec2, fIsEnabledMessage, AssistChipTokens.Messages_gKt(), (byte) 0);
        composer.Messages_gKt();
        return chipElevation;
    }

    public static Shape ToggleMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(1988153916);
        AssistChipTokens assistChipTokens = AssistChipTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(AssistChipTokens.FlutterError(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static float ColorUtilsCompanion() {
        return ColorUtils;
    }
}
