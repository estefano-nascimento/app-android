package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.material3.tokens.ElevatedCardTokens;
import androidx.compose.material3.tokens.FilledCardTokens;
import androidx.compose.material3.tokens.OutlinedCardTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0014\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\u0015J:\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJN\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020 2\b\b\u0002\u0010$\u001a\u00020 2\b\b\u0002\u0010%\u001a\u00020 H\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\u0015J:\u0010(\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b)\u0010\u001cJN\u0010*\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020 2\b\b\u0002\u0010$\u001a\u00020 2\b\b\u0002\u0010%\u001a\u00020 H\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010'J\u0017\u0010,\u001a\u00020-2\b\b\u0002\u0010.\u001a\u00020/H\u0007¢\u0006\u0002\u00100J\r\u00101\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\u0015J:\u00101\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b2\u0010\u001cJN\u00103\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020 2\b\b\u0002\u0010$\u001a\u00020 2\b\b\u0002\u0010%\u001a\u00020 H\u0007ø\u0001\u0000¢\u0006\u0004\b4\u0010'R\u0011\u0010\u0003\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0018\u0010\u000b\u001a\u00020\f*\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u00020\f*\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0018\u0010\u0012\u001a\u00020\f*\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00065"}, d2 = {"Landroidx/compose/material3/CardDefaults;", "", "()V", "elevatedShape", "Landroidx/compose/ui/graphics/Shape;", "getElevatedShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "outlinedShape", "getOutlinedShape", "shape", "getShape", "defaultCardColors", "Landroidx/compose/material3/CardColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultCardColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/CardColors;", "defaultElevatedCardColors", "getDefaultElevatedCardColors$material3_release", "defaultOutlinedCardColors", "getDefaultOutlinedCardColors$material3_release", "cardColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/CardColors;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "disabledContainerColor", "disabledContentColor", "cardColors-ro_MJ88", "(JJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/CardColors;", "cardElevation", "Landroidx/compose/material3/CardElevation;", "defaultElevation", "Landroidx/compose/ui/unit/Dp;", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "cardElevation-aqJV_2Y", "(FFFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/CardElevation;", "elevatedCardColors", "elevatedCardColors-ro_MJ88", "elevatedCardElevation", "elevatedCardElevation-aqJV_2Y", "outlinedCardBorder", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "(ZLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "outlinedCardColors", "outlinedCardColors-ro_MJ88", "outlinedCardElevation", "outlinedCardElevation-aqJV_2Y", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CardDefaults {
    public static final CardDefaults ColorUtils = new CardDefaults();
    public static final int IsEnabledMessageCompanion = 0;

    private CardDefaults() {
    }

    public static Shape WakelockPlusApi(Composer composer) {
        composer.IsEnabledMessage(1266660211);
        FilledCardTokens filledCardTokens = FilledCardTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(FilledCardTokens.IsEnabledMessageCompanion(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static Shape IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(-133496185);
        ElevatedCardTokens elevatedCardTokens = ElevatedCardTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(ElevatedCardTokens.FlutterError(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static Shape Messages_gKt(Composer composer) {
        composer.IsEnabledMessage(1095404023);
        OutlinedCardTokens outlinedCardTokens = OutlinedCardTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(OutlinedCardTokens.ColorUtilsCompanion(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static CardElevation IsEnabledMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(-574898487);
        FilledCardTokens filledCardTokens = FilledCardTokens.INSTANCE;
        float fColorUtils = FilledCardTokens.ColorUtils();
        FilledCardTokens filledCardTokens2 = FilledCardTokens.INSTANCE;
        float fWakelockPlusApi = FilledCardTokens.WakelockPlusApi();
        FilledCardTokens filledCardTokens3 = FilledCardTokens.INSTANCE;
        float fMessages_gKt = FilledCardTokens.Messages_gKt();
        FilledCardTokens filledCardTokens4 = FilledCardTokens.INSTANCE;
        float fToggleMessageCompanion = FilledCardTokens.ToggleMessageCompanion();
        FilledCardTokens filledCardTokens5 = FilledCardTokens.INSTANCE;
        float fWakelockPlusApiCompanion = FilledCardTokens.WakelockPlusApiCompanion();
        FilledCardTokens filledCardTokens6 = FilledCardTokens.INSTANCE;
        CardElevation cardElevation = new CardElevation(fColorUtils, fWakelockPlusApi, fMessages_gKt, fToggleMessageCompanion, fWakelockPlusApiCompanion, FilledCardTokens.FlutterError(), null);
        composer.Messages_gKt();
        return cardElevation;
    }

    public static CardElevation ColorUtils(Composer composer) {
        composer.IsEnabledMessage(1154241939);
        ElevatedCardTokens elevatedCardTokens = ElevatedCardTokens.INSTANCE;
        float fColorUtils = ElevatedCardTokens.ColorUtils();
        ElevatedCardTokens elevatedCardTokens2 = ElevatedCardTokens.INSTANCE;
        float fWakelockPlusApiCompanion = ElevatedCardTokens.WakelockPlusApiCompanion();
        ElevatedCardTokens elevatedCardTokens3 = ElevatedCardTokens.INSTANCE;
        float fToggleMessage = ElevatedCardTokens.ToggleMessage();
        ElevatedCardTokens elevatedCardTokens4 = ElevatedCardTokens.INSTANCE;
        float fWakelockPlusApi = ElevatedCardTokens.WakelockPlusApi();
        ElevatedCardTokens elevatedCardTokens5 = ElevatedCardTokens.INSTANCE;
        float fToggleMessageCompanion = ElevatedCardTokens.ToggleMessageCompanion();
        ElevatedCardTokens elevatedCardTokens6 = ElevatedCardTokens.INSTANCE;
        CardElevation cardElevation = new CardElevation(fColorUtils, fWakelockPlusApiCompanion, fToggleMessage, fWakelockPlusApi, fToggleMessageCompanion, ElevatedCardTokens.IsEnabledMessage(), null);
        composer.Messages_gKt();
        return cardElevation;
    }

    public static CardElevation ToggleMessage(Composer composer) {
        composer.IsEnabledMessage(-97678773);
        OutlinedCardTokens outlinedCardTokens = OutlinedCardTokens.INSTANCE;
        float fIsEnabledMessageCompanion = OutlinedCardTokens.IsEnabledMessageCompanion();
        OutlinedCardTokens outlinedCardTokens2 = OutlinedCardTokens.INSTANCE;
        float fToggleMessageCompanion = OutlinedCardTokens.ToggleMessageCompanion();
        OutlinedCardTokens outlinedCardTokens3 = OutlinedCardTokens.INSTANCE;
        CardElevation cardElevation = new CardElevation(fIsEnabledMessageCompanion, fIsEnabledMessageCompanion, fIsEnabledMessageCompanion, fIsEnabledMessageCompanion, fToggleMessageCompanion, OutlinedCardTokens.FlutterError(), null);
        composer.Messages_gKt();
        return cardElevation;
    }

    public static CardColors ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(-1876034303);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        ColorScheme colorSchemeFlutterError = MaterialTheme.FlutterError(composer);
        CardColors cardColors = colorSchemeFlutterError.ColorUtilsCompanion;
        if (cardColors == null) {
            FilledCardTokens filledCardTokens = FilledCardTokens.INSTANCE;
            long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, FilledCardTokens.IsEnabledMessage());
            FilledCardTokens filledCardTokens2 = FilledCardTokens.INSTANCE;
            long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, FilledCardTokens.IsEnabledMessage()));
            FilledCardTokens filledCardTokens3 = FilledCardTokens.INSTANCE;
            long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, FilledCardTokens.ColorUtilsCompanion()), 0.38f);
            FilledCardTokens filledCardTokens4 = FilledCardTokens.INSTANCE;
            long jFlutterError2 = ColorKt.FlutterError(jFlutterError, ColorSchemeKt.IsEnabledMessage(colorSchemeFlutterError, FilledCardTokens.FlutterError()));
            FilledCardTokens filledCardTokens5 = FilledCardTokens.INSTANCE;
            cardColors = new CardColors(jColorUtilsCompanion, jColorUtilsCompanion2, jFlutterError2, Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, FilledCardTokens.IsEnabledMessage())), 0.38f), null);
            colorSchemeFlutterError.ColorUtilsCompanion = cardColors;
        }
        composer.Messages_gKt();
        return cardColors;
    }

    public static CardColors FlutterError(Composer composer) {
        composer.IsEnabledMessage(1610137975);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        ColorScheme colorSchemeFlutterError = MaterialTheme.FlutterError(composer);
        CardColors cardColors = colorSchemeFlutterError.WakelockPlusApiCompanion;
        if (cardColors == null) {
            ElevatedCardTokens elevatedCardTokens = ElevatedCardTokens.INSTANCE;
            long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, ElevatedCardTokens.ColorUtilsCompanion());
            ElevatedCardTokens elevatedCardTokens2 = ElevatedCardTokens.INSTANCE;
            long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, ElevatedCardTokens.ColorUtilsCompanion()));
            ElevatedCardTokens elevatedCardTokens3 = ElevatedCardTokens.INSTANCE;
            long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, ElevatedCardTokens.IsEnabledMessageCompanion()), 0.38f);
            ElevatedCardTokens elevatedCardTokens4 = ElevatedCardTokens.INSTANCE;
            long jFlutterError2 = ColorKt.FlutterError(jFlutterError, ColorSchemeKt.IsEnabledMessage(colorSchemeFlutterError, ElevatedCardTokens.IsEnabledMessage()));
            ElevatedCardTokens elevatedCardTokens5 = ElevatedCardTokens.INSTANCE;
            cardColors = new CardColors(jColorUtilsCompanion, jColorUtilsCompanion2, jFlutterError2, Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, ElevatedCardTokens.ColorUtilsCompanion())), 0.38f), null);
            colorSchemeFlutterError.WakelockPlusApiCompanion = cardColors;
        }
        composer.Messages_gKt();
        return cardColors;
    }

    public static CardColors ToggleMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(-1204388929);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        ColorScheme colorSchemeFlutterError = MaterialTheme.FlutterError(composer);
        CardColors cardColors = colorSchemeFlutterError.ICustomTabsServiceDefault;
        if (cardColors == null) {
            OutlinedCardTokens outlinedCardTokens = OutlinedCardTokens.INSTANCE;
            long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, OutlinedCardTokens.ColorUtils());
            OutlinedCardTokens outlinedCardTokens2 = OutlinedCardTokens.INSTANCE;
            long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, OutlinedCardTokens.ColorUtils()));
            OutlinedCardTokens outlinedCardTokens3 = OutlinedCardTokens.INSTANCE;
            long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, OutlinedCardTokens.ColorUtils());
            OutlinedCardTokens outlinedCardTokens4 = OutlinedCardTokens.INSTANCE;
            cardColors = new CardColors(jColorUtilsCompanion, jColorUtilsCompanion2, jColorUtilsCompanion3, Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, OutlinedCardTokens.ColorUtils())), 0.38f), null);
            colorSchemeFlutterError.ICustomTabsServiceDefault = cardColors;
        }
        composer.Messages_gKt();
        return cardColors;
    }

    public static BorderStroke IsEnabledMessage(boolean z, Composer composer, int i) {
        long jColorUtilsCompanion;
        composer.IsEnabledMessage(-392936593);
        if ((i & 1) != 0 || z) {
            composer.IsEnabledMessage(-31426386);
            OutlinedCardTokens outlinedCardTokens = OutlinedCardTokens.INSTANCE;
            jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(OutlinedCardTokens.Messages_gKt(), composer);
            composer.Messages_gKt();
        } else {
            composer.IsEnabledMessage(-31426319);
            OutlinedCardTokens outlinedCardTokens2 = OutlinedCardTokens.INSTANCE;
            long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(OutlinedCardTokens.IsEnabledMessage(), composer), 0.12f);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            ColorScheme colorSchemeFlutterError = MaterialTheme.FlutterError(composer);
            OutlinedCardTokens outlinedCardTokens3 = OutlinedCardTokens.INSTANCE;
            jColorUtilsCompanion = ColorKt.FlutterError(jFlutterError, ColorSchemeKt.IsEnabledMessage(colorSchemeFlutterError, OutlinedCardTokens.FlutterError()));
            composer.Messages_gKt();
        }
        composer.IsEnabledMessage(-31425948);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(jColorUtilsCompanion);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            OutlinedCardTokens outlinedCardTokens4 = OutlinedCardTokens.INSTANCE;
            objICustomTabsCallback_Parcel = BorderStrokeKt.IsEnabledMessageCompanion(OutlinedCardTokens.WakelockPlusApi(), jColorUtilsCompanion);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        BorderStroke borderStroke = (BorderStroke) objICustomTabsCallback_Parcel;
        composer.Messages_gKt();
        composer.Messages_gKt();
        return borderStroke;
    }
}
