package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.tokens.ElevatedButtonTokens;
import androidx.compose.material3.tokens.FilledButtonTokens;
import androidx.compose.material3.tokens.FilledTonalButtonTokens;
import androidx.compose.material3.tokens.OutlinedButtonTokens;
import androidx.compose.material3.tokens.TextButtonTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010:\u001a\u00020.H\u0007¢\u0006\u0002\u0010;J:\u0010:\u001a\u00020.2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020=2\b\b\u0002\u0010?\u001a\u00020=2\b\b\u0002\u0010@\u001a\u00020=H\u0007ø\u0001\u0000¢\u0006\u0004\bA\u0010BJD\u0010C\u001a\u00020D2\b\b\u0002\u0010E\u001a\u00020\u00042\b\b\u0002\u0010F\u001a\u00020\u00042\b\b\u0002\u0010G\u001a\u00020\u00042\b\b\u0002\u0010H\u001a\u00020\u00042\b\b\u0002\u0010I\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020.H\u0007¢\u0006\u0002\u0010;J:\u0010L\u001a\u00020.2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020=2\b\b\u0002\u0010?\u001a\u00020=2\b\b\u0002\u0010@\u001a\u00020=H\u0007ø\u0001\u0000¢\u0006\u0004\bM\u0010BJD\u0010N\u001a\u00020D2\b\b\u0002\u0010E\u001a\u00020\u00042\b\b\u0002\u0010F\u001a\u00020\u00042\b\b\u0002\u0010G\u001a\u00020\u00042\b\b\u0002\u0010H\u001a\u00020\u00042\b\b\u0002\u0010I\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\bO\u0010KJ\r\u0010P\u001a\u00020.H\u0007¢\u0006\u0002\u0010;J:\u0010P\u001a\u00020.2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020=2\b\b\u0002\u0010?\u001a\u00020=2\b\b\u0002\u0010@\u001a\u00020=H\u0007ø\u0001\u0000¢\u0006\u0004\bQ\u0010BJD\u0010R\u001a\u00020D2\b\b\u0002\u0010E\u001a\u00020\u00042\b\b\u0002\u0010F\u001a\u00020\u00042\b\b\u0002\u0010G\u001a\u00020\u00042\b\b\u0002\u0010H\u001a\u00020\u00042\b\b\u0002\u0010I\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\bS\u0010KJ\r\u0010T\u001a\u00020.H\u0007¢\u0006\u0002\u0010;J:\u0010T\u001a\u00020.2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020=2\b\b\u0002\u0010?\u001a\u00020=2\b\b\u0002\u0010@\u001a\u00020=H\u0007ø\u0001\u0000¢\u0006\u0004\bU\u0010BJ\r\u0010V\u001a\u00020.H\u0007¢\u0006\u0002\u0010;J:\u0010V\u001a\u00020.2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020=2\b\b\u0002\u0010?\u001a\u00020=2\b\b\u0002\u0010@\u001a\u00020=H\u0007ø\u0001\u0000¢\u0006\u0004\bW\u0010BR\u0016\u0010\u0003\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005R\u0016\u0010\u0006\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0019\u0010\u000e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0013\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u0014\u0010\u0010R\u0019\u0010\u0015\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\u0017\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\nR\u0016\u0010\u0019\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005R\u0011\u0010\u001a\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\nR\u0016\u0010\u001c\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005R\u0011\u0010\u001d\u001a\u00020\u001e8G¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\u001e8G¢\u0006\u0006\u001a\u0004\b\"\u0010 R\u0011\u0010#\u001a\u00020$8G¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020\u001e8G¢\u0006\u0006\u001a\u0004\b(\u0010 R\u0011\u0010)\u001a\u00020\u001e8G¢\u0006\u0006\u001a\u0004\b*\u0010 R\u0011\u0010+\u001a\u00020\u001e8G¢\u0006\u0006\u001a\u0004\b,\u0010 R\u0018\u0010-\u001a\u00020.*\u00020/8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0018\u00102\u001a\u00020.*\u00020/8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u00101R\u0018\u00104\u001a\u00020.*\u00020/8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b5\u00101R\u0018\u00106\u001a\u00020.*\u00020/8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b7\u00101R\u0018\u00108\u001a\u00020.*\u00020/8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u00101\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006X"}, d2 = {"Landroidx/compose/material3/ButtonDefaults;", "", "()V", "ButtonHorizontalPadding", "Landroidx/compose/ui/unit/Dp;", CoreConstants.Wrapper.Type.FLUTTER, "ButtonVerticalPadding", "ButtonWithIconContentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "getButtonWithIconContentPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "ButtonWithIconHorizontalStartPadding", "ContentPadding", "getContentPadding", "IconSize", "getIconSize-D9Ej5fM", "()F", "IconSpacing", "getIconSpacing-D9Ej5fM", "MinHeight", "getMinHeight-D9Ej5fM", "MinWidth", "getMinWidth-D9Ej5fM", "TextButtonContentPadding", "getTextButtonContentPadding", "TextButtonHorizontalPadding", "TextButtonWithIconContentPadding", "getTextButtonWithIconContentPadding", "TextButtonWithIconHorizontalEndPadding", "elevatedShape", "Landroidx/compose/ui/graphics/Shape;", "getElevatedShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "filledTonalShape", "getFilledTonalShape", "outlinedButtonBorder", "Landroidx/compose/foundation/BorderStroke;", "getOutlinedButtonBorder", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/BorderStroke;", "outlinedShape", "getOutlinedShape", "shape", "getShape", "textShape", "getTextShape", "defaultButtonColors", "Landroidx/compose/material3/ButtonColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultButtonColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/ButtonColors;", "defaultElevatedButtonColors", "getDefaultElevatedButtonColors$material3_release", "defaultFilledTonalButtonColors", "getDefaultFilledTonalButtonColors$material3_release", "defaultOutlinedButtonColors", "getDefaultOutlinedButtonColors$material3_release", "defaultTextButtonColors", "getDefaultTextButtonColors$material3_release", "buttonColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ButtonColors;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "disabledContainerColor", "disabledContentColor", "buttonColors-ro_MJ88", "(JJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ButtonColors;", "buttonElevation", "Landroidx/compose/material3/ButtonElevation;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "disabledElevation", "buttonElevation-R_JCAzs", "(FFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ButtonElevation;", "elevatedButtonColors", "elevatedButtonColors-ro_MJ88", "elevatedButtonElevation", "elevatedButtonElevation-R_JCAzs", "filledTonalButtonColors", "filledTonalButtonColors-ro_MJ88", "filledTonalButtonElevation", "filledTonalButtonElevation-R_JCAzs", "outlinedButtonColors", "outlinedButtonColors-ro_MJ88", "textButtonColors", "textButtonColors-ro_MJ88", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ButtonDefaults {
    private static final PaddingValues ArtificialStackFrames;
    private static final PaddingValues ColorUtils;
    private static final float ColorUtilsCompanion;
    public static final int FlutterError = 0;
    public static final ButtonDefaults IsEnabledMessage = new ButtonDefaults();
    private static final float IsEnabledMessageCompanion;
    private static final float Messages_gKt;
    private static final float ToggleMessage;
    private static final float ToggleMessageCompanion;
    private static final float WakelockPlusApi;
    private static final float WakelockPlusApiCodec;
    private static final PaddingValues WakelockPlusApiCompanion;
    private static final float WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static final PaddingValues WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static final float WakelockPlusApiCompanioncodec2;

    private ButtonDefaults() {
    }

    public static Shape ToggleMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(-1234923021);
        FilledButtonTokens filledButtonTokens = FilledButtonTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(FilledButtonTokens.IsEnabledMessage(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static Shape IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(2143958791);
        ElevatedButtonTokens elevatedButtonTokens = ElevatedButtonTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(ElevatedButtonTokens.ColorUtils(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static Shape WakelockPlusApiCompanion(Composer composer) {
        composer.IsEnabledMessage(-886584987);
        FilledTonalButtonTokens filledTonalButtonTokens = FilledTonalButtonTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(FilledTonalButtonTokens.FlutterError(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static Shape WakelockPlusApi(Composer composer) {
        composer.IsEnabledMessage(-2045213065);
        OutlinedButtonTokens outlinedButtonTokens = OutlinedButtonTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(OutlinedButtonTokens.FlutterError(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static Shape ToggleMessage(Composer composer) {
        composer.IsEnabledMessage(-349121587);
        TextButtonTokens textButtonTokens = TextButtonTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(TextButtonTokens.IsEnabledMessageCompanion(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static ButtonColors ColorUtils(Composer composer) {
        composer.IsEnabledMessage(1449248637);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        ColorScheme colorSchemeFlutterError = MaterialTheme.FlutterError(composer);
        ButtonColors buttonColors = colorSchemeFlutterError.ColorUtils;
        if (buttonColors == null) {
            FilledButtonTokens filledButtonTokens = FilledButtonTokens.INSTANCE;
            long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, FilledButtonTokens.ColorUtils());
            FilledButtonTokens filledButtonTokens2 = FilledButtonTokens.INSTANCE;
            long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, FilledButtonTokens.Messages_gKt());
            FilledButtonTokens filledButtonTokens3 = FilledButtonTokens.INSTANCE;
            long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, FilledButtonTokens.IsEnabledMessageCompanion()), 0.12f);
            FilledButtonTokens filledButtonTokens4 = FilledButtonTokens.INSTANCE;
            buttonColors = new ButtonColors(jColorUtilsCompanion, jColorUtilsCompanion2, jFlutterError, Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, FilledButtonTokens.ToggleMessage()), 0.38f), null);
            colorSchemeFlutterError.ColorUtils = buttonColors;
        }
        composer.Messages_gKt();
        return buttonColors;
    }

    public static ButtonColors IsEnabledMessage(long j, long j2, long j3, long j4, Composer composer, int i) {
        long jIsEnabledMessage;
        long jColorUtilsCompanion;
        long jIsEnabledMessage2;
        long jFlutterError;
        composer.IsEnabledMessage(-1402274782);
        if ((i & 1) != 0) {
            Color.Companion companion = Color.INSTANCE;
            jIsEnabledMessage = Color.Companion.IsEnabledMessage();
        } else {
            jIsEnabledMessage = j;
        }
        if ((i & 2) != 0) {
            TextButtonTokens textButtonTokens = TextButtonTokens.INSTANCE;
            jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(TextButtonTokens.FlutterError(), composer);
        } else {
            jColorUtilsCompanion = j2;
        }
        if ((i & 4) != 0) {
            Color.Companion companion2 = Color.INSTANCE;
            jIsEnabledMessage2 = Color.Companion.IsEnabledMessage();
        } else {
            jIsEnabledMessage2 = j3;
        }
        if ((i & 8) != 0) {
            TextButtonTokens textButtonTokens2 = TextButtonTokens.INSTANCE;
            jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(TextButtonTokens.ColorUtils(), composer), 0.38f);
        } else {
            jFlutterError = j4;
        }
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        ButtonColors buttonColorsColorUtils = ColorUtils(MaterialTheme.FlutterError(composer));
        Color.Companion companion3 = Color.INSTANCE;
        if (jIsEnabledMessage == Color.Companion.FlutterError()) {
            jIsEnabledMessage = buttonColorsColorUtils.IsEnabledMessageCompanion;
        }
        long j5 = jIsEnabledMessage;
        Color.Companion companion4 = Color.INSTANCE;
        if (jColorUtilsCompanion == Color.Companion.FlutterError()) {
            jColorUtilsCompanion = buttonColorsColorUtils.ColorUtils;
        }
        long j6 = jColorUtilsCompanion;
        Color.Companion companion5 = Color.INSTANCE;
        if (jIsEnabledMessage2 == Color.Companion.FlutterError()) {
            jIsEnabledMessage2 = buttonColorsColorUtils.ColorUtilsCompanion;
        }
        long j7 = jIsEnabledMessage2;
        Color.Companion companion6 = Color.INSTANCE;
        if (jFlutterError == Color.Companion.FlutterError()) {
            jFlutterError = buttonColorsColorUtils.IsEnabledMessage;
        }
        ButtonColors buttonColors = new ButtonColors(j5, j6, j7, jFlutterError, null);
        composer.Messages_gKt();
        return buttonColors;
    }

    public static ButtonElevation ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(1827791191);
        FilledButtonTokens filledButtonTokens = FilledButtonTokens.INSTANCE;
        float fFlutterError = FilledButtonTokens.FlutterError();
        FilledButtonTokens filledButtonTokens2 = FilledButtonTokens.INSTANCE;
        float fWakelockPlusApiCompanionExternalSyntheticLambda1 = FilledButtonTokens.WakelockPlusApiCompanionExternalSyntheticLambda1();
        FilledButtonTokens filledButtonTokens3 = FilledButtonTokens.INSTANCE;
        float fWakelockPlusApi = FilledButtonTokens.WakelockPlusApi();
        FilledButtonTokens filledButtonTokens4 = FilledButtonTokens.INSTANCE;
        float fToggleMessageCompanion = FilledButtonTokens.ToggleMessageCompanion();
        FilledButtonTokens filledButtonTokens5 = FilledButtonTokens.INSTANCE;
        ButtonElevation buttonElevation = new ButtonElevation(fFlutterError, fWakelockPlusApiCompanionExternalSyntheticLambda1, fWakelockPlusApi, fToggleMessageCompanion, FilledButtonTokens.ColorUtilsCompanion(), null);
        composer.Messages_gKt();
        return buttonElevation;
    }

    public static ButtonElevation IsEnabledMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(1065482445);
        ElevatedButtonTokens elevatedButtonTokens = ElevatedButtonTokens.INSTANCE;
        float fIsEnabledMessage = ElevatedButtonTokens.IsEnabledMessage();
        ElevatedButtonTokens elevatedButtonTokens2 = ElevatedButtonTokens.INSTANCE;
        float fMessages_gKt = ElevatedButtonTokens.Messages_gKt();
        ElevatedButtonTokens elevatedButtonTokens3 = ElevatedButtonTokens.INSTANCE;
        float fWakelockPlusApi = ElevatedButtonTokens.WakelockPlusApi();
        ElevatedButtonTokens elevatedButtonTokens4 = ElevatedButtonTokens.INSTANCE;
        float fToggleMessage = ElevatedButtonTokens.ToggleMessage();
        ElevatedButtonTokens elevatedButtonTokens5 = ElevatedButtonTokens.INSTANCE;
        ButtonElevation buttonElevation = new ButtonElevation(fIsEnabledMessage, fMessages_gKt, fWakelockPlusApi, fToggleMessage, ElevatedButtonTokens.ColorUtilsCompanion(), null);
        composer.Messages_gKt();
        return buttonElevation;
    }

    public static ButtonElevation FlutterError(Composer composer) {
        composer.IsEnabledMessage(5982871);
        FilledTonalButtonTokens filledTonalButtonTokens = FilledTonalButtonTokens.INSTANCE;
        float fIsEnabledMessageCompanion = FilledTonalButtonTokens.IsEnabledMessageCompanion();
        FilledTonalButtonTokens filledTonalButtonTokens2 = FilledTonalButtonTokens.INSTANCE;
        float fToggleMessage = FilledTonalButtonTokens.ToggleMessage();
        FilledTonalButtonTokens filledTonalButtonTokens3 = FilledTonalButtonTokens.INSTANCE;
        float fWakelockPlusApi = FilledTonalButtonTokens.WakelockPlusApi();
        FilledTonalButtonTokens filledTonalButtonTokens4 = FilledTonalButtonTokens.INSTANCE;
        ButtonElevation buttonElevation = new ButtonElevation(fIsEnabledMessageCompanion, fToggleMessage, fWakelockPlusApi, FilledTonalButtonTokens.ToggleMessageCompanion(), Dp.FlutterError(0.0f), null);
        composer.Messages_gKt();
        return buttonElevation;
    }

    public static BorderStroke Messages_gKt(Composer composer) {
        composer.IsEnabledMessage(-563957672);
        OutlinedButtonTokens outlinedButtonTokens = OutlinedButtonTokens.INSTANCE;
        float fColorUtilsCompanion = OutlinedButtonTokens.ColorUtilsCompanion();
        OutlinedButtonTokens outlinedButtonTokens2 = OutlinedButtonTokens.INSTANCE;
        BorderStroke borderStrokeIsEnabledMessageCompanion = BorderStrokeKt.IsEnabledMessageCompanion(fColorUtilsCompanion, ColorSchemeKt.ColorUtilsCompanion(OutlinedButtonTokens.ColorUtils(), composer));
        composer.Messages_gKt();
        return borderStrokeIsEnabledMessageCompanion;
    }

    static {
        float fFlutterError = Dp.FlutterError(24.0f);
        IsEnabledMessageCompanion = fFlutterError;
        float fFlutterError2 = Dp.FlutterError(8.0f);
        ColorUtilsCompanion = fFlutterError2;
        PaddingValues paddingValuesIsEnabledMessageCompanion = PaddingKt.IsEnabledMessageCompanion(fFlutterError, fFlutterError2, fFlutterError, fFlutterError2);
        WakelockPlusApiCompanion = paddingValuesIsEnabledMessageCompanion;
        float fFlutterError3 = Dp.FlutterError(16.0f);
        WakelockPlusApi = fFlutterError3;
        ColorUtils = PaddingKt.IsEnabledMessageCompanion(fFlutterError3, fFlutterError2, fFlutterError, fFlutterError2);
        float fFlutterError4 = Dp.FlutterError(12.0f);
        WakelockPlusApiCodec = fFlutterError4;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = PaddingKt.IsEnabledMessageCompanion(fFlutterError4, paddingValuesIsEnabledMessageCompanion.getFlutterError(), fFlutterError4, paddingValuesIsEnabledMessageCompanion.getColorUtils());
        float fFlutterError5 = Dp.FlutterError(16.0f);
        WakelockPlusApiCompanioncodec2 = fFlutterError5;
        ArtificialStackFrames = PaddingKt.IsEnabledMessageCompanion(fFlutterError4, paddingValuesIsEnabledMessageCompanion.getFlutterError(), fFlutterError5, paddingValuesIsEnabledMessageCompanion.getColorUtils());
        WakelockPlusApiCompanionExternalSyntheticLambda0 = Dp.FlutterError(58.0f);
        Messages_gKt = Dp.FlutterError(40.0f);
        FilledButtonTokens filledButtonTokens = FilledButtonTokens.INSTANCE;
        ToggleMessage = FilledButtonTokens.WakelockPlusApiCompanion();
        ToggleMessageCompanion = Dp.FlutterError(8.0f);
    }

    public static ButtonColors ColorUtils(ColorScheme colorScheme) {
        ButtonColors buttonColors = colorScheme.IEngagementSignalsCallback_Parcel;
        if (buttonColors != null) {
            return buttonColors;
        }
        Color.Companion companion = Color.INSTANCE;
        long jIsEnabledMessage = Color.Companion.IsEnabledMessage();
        TextButtonTokens textButtonTokens = TextButtonTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorScheme, TextButtonTokens.FlutterError());
        Color.Companion companion2 = Color.INSTANCE;
        long jIsEnabledMessage2 = Color.Companion.IsEnabledMessage();
        TextButtonTokens textButtonTokens2 = TextButtonTokens.INSTANCE;
        ButtonColors buttonColors2 = new ButtonColors(jIsEnabledMessage, jColorUtilsCompanion, jIsEnabledMessage2, Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, TextButtonTokens.ColorUtils()), 0.38f), null);
        colorScheme.IEngagementSignalsCallback_Parcel = buttonColors2;
        return buttonColors2;
    }

    public static PaddingValues ColorUtilsCompanion() {
        return WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static float IsEnabledMessage() {
        return WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static float IsEnabledMessageCompanion() {
        return Messages_gKt;
    }

    public static float ColorUtils() {
        return ToggleMessageCompanion;
    }

    public static PaddingValues FlutterError() {
        return WakelockPlusApiCompanion;
    }
}
