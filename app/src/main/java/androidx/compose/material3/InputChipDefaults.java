package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.material3.tokens.InputChipTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J^\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\u00042\b\b\u0002\u0010 \u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0011H\u0007¢\u0006\u0002\u0010$J\u0094\u0001\u0010#\u001a\u00020\u00112\b\b\u0002\u0010%\u001a\u00020\u001b2\b\b\u0002\u0010&\u001a\u00020\u001b2\b\b\u0002\u0010'\u001a\u00020\u001b2\b\b\u0002\u0010(\u001a\u00020\u001b2\b\b\u0002\u0010)\u001a\u00020\u001b2\b\b\u0002\u0010*\u001a\u00020\u001b2\b\b\u0002\u0010+\u001a\u00020\u001b2\b\b\u0002\u0010,\u001a\u00020\u001b2\b\b\u0002\u0010-\u001a\u00020\u001b2\b\b\u0002\u0010.\u001a\u00020\u001b2\b\b\u0002\u0010/\u001a\u00020\u001b2\b\b\u0002\u00100\u001a\u00020\u001b2\b\b\u0002\u00101\u001a\u00020\u001bH\u0007ø\u0001\u0000¢\u0006\u0004\b2\u00103JN\u00104\u001a\u0002052\b\b\u0002\u00106\u001a\u00020\u00042\b\b\u0002\u00107\u001a\u00020\u00042\b\b\u0002\u00108\u001a\u00020\u00042\b\b\u0002\u00109\u001a\u00020\u00042\b\b\u0002\u0010:\u001a\u00020\u00042\b\b\u0002\u0010;\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b<\u0010=R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0011\u0010\f\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u00020\u0011*\u00020\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006>"}, d2 = {"Landroidx/compose/material3/InputChipDefaults;", "", "()V", "AvatarSize", "Landroidx/compose/ui/unit/Dp;", "getAvatarSize-D9Ej5fM", "()F", CoreConstants.Wrapper.Type.FLUTTER, "Height", "getHeight-D9Ej5fM", "IconSize", "getIconSize-D9Ej5fM", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "defaultInputChipColors", "Landroidx/compose/material3/SelectableChipColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultInputChipColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/SelectableChipColors;", "inputChipBorder", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "selected", "borderColor", "Landroidx/compose/ui/graphics/Color;", "selectedBorderColor", "disabledBorderColor", "disabledSelectedBorderColor", "borderWidth", "selectedBorderWidth", "inputChipBorder-_7El2pE", "(ZZJJJJFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "inputChipColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/SelectableChipColors;", "containerColor", "labelColor", "leadingIconColor", "trailingIconColor", "disabledContainerColor", "disabledLabelColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "selectedContainerColor", "disabledSelectedContainerColor", "selectedLabelColor", "selectedLeadingIconColor", "selectedTrailingIconColor", "inputChipColors-kwJvTHA", "(JJJJJJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material3/SelectableChipColors;", "inputChipElevation", "Landroidx/compose/material3/SelectableChipElevation;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "inputChipElevation-aqJV_2Y", "(FFFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SelectableChipElevation;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InputChipDefaults {
    private static final float ColorUtils;
    public static final InputChipDefaults ColorUtilsCompanion = new InputChipDefaults();
    private static final float IsEnabledMessage;
    private static final float IsEnabledMessageCompanion;

    private InputChipDefaults() {
    }

    static {
        InputChipTokens inputChipTokens = InputChipTokens.INSTANCE;
        ColorUtils = InputChipTokens.IsEnabledMessage();
        InputChipTokens inputChipTokens2 = InputChipTokens.INSTANCE;
        IsEnabledMessage = InputChipTokens.WakelockPlusApiCompanionExternalSyntheticLambda0();
        InputChipTokens inputChipTokens3 = InputChipTokens.INSTANCE;
        IsEnabledMessageCompanion = InputChipTokens.ColorUtilsCompanion();
    }

    public static SelectableChipElevation FlutterError(Composer composer) {
        composer.IsEnabledMessage(1745270109);
        InputChipTokens inputChipTokens = InputChipTokens.INSTANCE;
        float fIsEnabledMessageCompanion = InputChipTokens.IsEnabledMessageCompanion();
        InputChipTokens inputChipTokens2 = InputChipTokens.INSTANCE;
        SelectableChipElevation selectableChipElevation = new SelectableChipElevation(fIsEnabledMessageCompanion, fIsEnabledMessageCompanion, fIsEnabledMessageCompanion, fIsEnabledMessageCompanion, InputChipTokens.WakelockPlusApiCompanioncodec2(), fIsEnabledMessageCompanion, (byte) 0);
        composer.Messages_gKt();
        return selectableChipElevation;
    }

    public static BorderStroke IsEnabledMessageCompanion(boolean z, boolean z2, Composer composer) {
        composer.IsEnabledMessage(2050575347);
        InputChipTokens inputChipTokens = InputChipTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(InputChipTokens.ICustomTabsService(), composer);
        Color.Companion companion = Color.INSTANCE;
        long jIsEnabledMessage = Color.Companion.IsEnabledMessage();
        InputChipTokens inputChipTokens2 = InputChipTokens.INSTANCE;
        long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(InputChipTokens.WakelockPlusApiCompanion(), composer), 0.12f);
        Color.Companion companion2 = Color.INSTANCE;
        long jIsEnabledMessage2 = Color.Companion.IsEnabledMessage();
        InputChipTokens inputChipTokens3 = InputChipTokens.INSTANCE;
        float fICustomTabsCallback_Parcel = InputChipTokens.ICustomTabsCallback_Parcel();
        InputChipTokens inputChipTokens4 = InputChipTokens.INSTANCE;
        float fICustomTabsCallbackDefault = InputChipTokens.ICustomTabsCallbackDefault();
        if (!z) {
            jColorUtilsCompanion = z2 ? jIsEnabledMessage2 : jFlutterError;
        } else if (z2) {
            jColorUtilsCompanion = jIsEnabledMessage;
        }
        if (z2) {
            fICustomTabsCallback_Parcel = fICustomTabsCallbackDefault;
        }
        BorderStroke borderStrokeIsEnabledMessageCompanion = BorderStrokeKt.IsEnabledMessageCompanion(fICustomTabsCallback_Parcel, jColorUtilsCompanion);
        composer.Messages_gKt();
        return borderStrokeIsEnabledMessageCompanion;
    }

    public static Shape ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(1052444143);
        InputChipTokens inputChipTokens = InputChipTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(InputChipTokens.FlutterError(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static SelectableChipColors IsEnabledMessage(ColorScheme colorScheme) {
        SelectableChipColors selectableChipColors = colorScheme._CREATION;
        if (selectableChipColors != null) {
            return selectableChipColors;
        }
        Color.Companion companion = Color.INSTANCE;
        long jIsEnabledMessage = Color.Companion.IsEnabledMessage();
        InputChipTokens inputChipTokens = InputChipTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorScheme, InputChipTokens._BOUNDARY());
        InputChipTokens inputChipTokens2 = InputChipTokens.INSTANCE;
        long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, InputChipTokens._CREATION());
        InputChipTokens inputChipTokens3 = InputChipTokens.INSTANCE;
        long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, InputChipTokens.ICustomTabsServiceDefault());
        Color.Companion companion2 = Color.INSTANCE;
        long jIsEnabledMessage2 = Color.Companion.IsEnabledMessage();
        InputChipTokens inputChipTokens4 = InputChipTokens.INSTANCE;
        long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, InputChipTokens.Messages_gKt()), 0.38f);
        InputChipTokens inputChipTokens5 = InputChipTokens.INSTANCE;
        long jFlutterError2 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, InputChipTokens.WakelockPlusApi()), 0.38f);
        InputChipTokens inputChipTokens6 = InputChipTokens.INSTANCE;
        long jFlutterError3 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, InputChipTokens.ToggleMessageCompanion()), 0.38f);
        InputChipTokens inputChipTokens7 = InputChipTokens.INSTANCE;
        long jColorUtilsCompanion4 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, InputChipTokens.ArtificialStackFrames());
        InputChipTokens inputChipTokens8 = InputChipTokens.INSTANCE;
        long jFlutterError4 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, InputChipTokens.ToggleMessage()), 0.12f);
        InputChipTokens inputChipTokens9 = InputChipTokens.INSTANCE;
        long jColorUtilsCompanion5 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, InputChipTokens.WakelockPlusApiCompanionExternalSyntheticLambda1());
        InputChipTokens inputChipTokens10 = InputChipTokens.INSTANCE;
        long jColorUtilsCompanion6 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, InputChipTokens.CoroutineDebuggingKt());
        InputChipTokens inputChipTokens11 = InputChipTokens.INSTANCE;
        SelectableChipColors selectableChipColors2 = new SelectableChipColors(jIsEnabledMessage, jColorUtilsCompanion, jColorUtilsCompanion2, jColorUtilsCompanion3, jIsEnabledMessage2, jFlutterError, jFlutterError2, jFlutterError3, jColorUtilsCompanion4, jFlutterError4, jColorUtilsCompanion5, jColorUtilsCompanion6, ColorSchemeKt.ColorUtilsCompanion(colorScheme, InputChipTokens.ICustomTabsCallback()), null);
        colorScheme._CREATION = selectableChipColors2;
        return selectableChipColors2;
    }

    public static float ColorUtils() {
        return ColorUtils;
    }
}
