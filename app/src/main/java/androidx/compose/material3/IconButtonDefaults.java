package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.material3.tokens.FilledIconButtonTokens;
import androidx.compose.material3.tokens.FilledTonalIconButtonTokens;
import androidx.compose.material3.tokens.IconButtonTokens;
import androidx.compose.material3.tokens.OutlinedIconButtonTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J:\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015JN\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u00102\b\b\u0002\u0010\u0019\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ:\u0010\u001c\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0015JN\u0010\u001e\u001a\u00020\u00172\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u00102\b\b\u0002\u0010\u0019\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u001bJ\r\u0010 \u001a\u00020\nH\u0007¢\u0006\u0002\u0010!J:\u0010 \u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\"\u0010\u0015JN\u0010#\u001a\u00020\u00172\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u00102\b\b\u0002\u0010\u0019\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b$\u0010\u001bJ\u0015\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0007¢\u0006\u0002\u0010)J:\u0010*\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010\u0015J\u001f\u0010,\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020(2\u0006\u0010-\u001a\u00020(H\u0007¢\u0006\u0002\u0010.JN\u0010/\u001a\u00020\u00172\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u00102\b\b\u0002\u0010\u0019\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b0\u0010\u001bR\u0011\u0010\u0003\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0018\u0010\t\u001a\u00020\n*\u00020\u000b8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00061"}, d2 = {"Landroidx/compose/material3/IconButtonDefaults;", "", "()V", "filledShape", "Landroidx/compose/ui/graphics/Shape;", "getFilledShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "outlinedShape", "getOutlinedShape", "defaultIconButtonColors", "Landroidx/compose/material3/IconButtonColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultIconButtonColors", "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/IconButtonColors;", "filledIconButtonColors", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "disabledContainerColor", "disabledContentColor", "filledIconButtonColors-ro_MJ88", "(JJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/IconButtonColors;", "filledIconToggleButtonColors", "Landroidx/compose/material3/IconToggleButtonColors;", "checkedContainerColor", "checkedContentColor", "filledIconToggleButtonColors-5tl4gsc", "(JJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/IconToggleButtonColors;", "filledTonalIconButtonColors", "filledTonalIconButtonColors-ro_MJ88", "filledTonalIconToggleButtonColors", "filledTonalIconToggleButtonColors-5tl4gsc", "iconButtonColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/IconButtonColors;", "iconButtonColors-ro_MJ88", "iconToggleButtonColors", "iconToggleButtonColors-5tl4gsc", "outlinedIconButtonBorder", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "(ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/BorderStroke;", "outlinedIconButtonColors", "outlinedIconButtonColors-ro_MJ88", "outlinedIconToggleButtonBorder", "checked", "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/BorderStroke;", "outlinedIconToggleButtonColors", "outlinedIconToggleButtonColors-5tl4gsc", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IconButtonDefaults {
    public static final IconButtonDefaults ColorUtilsCompanion = new IconButtonDefaults();

    private IconButtonDefaults() {
    }

    public static Shape FlutterError(Composer composer) {
        composer.IsEnabledMessage(1265841879);
        FilledIconButtonTokens filledIconButtonTokens = FilledIconButtonTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(FilledIconButtonTokens.ColorUtils(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static Shape WakelockPlusApiCompanion(Composer composer) {
        composer.IsEnabledMessage(1327125527);
        OutlinedIconButtonTokens outlinedIconButtonTokens = OutlinedIconButtonTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(OutlinedIconButtonTokens.ColorUtilsCompanion(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static IconToggleButtonColors WakelockPlusApi(Composer composer) {
        composer.IsEnabledMessage(-2020719549);
        Color.Companion companion = Color.INSTANCE;
        long jIsEnabledMessage = Color.Companion.IsEnabledMessage();
        long j = ((Color) composer.IsEnabledMessage((CompositionLocal) ContentColorKt.ColorUtils())).Messages_gKt;
        Color.Companion companion2 = Color.INSTANCE;
        long jIsEnabledMessage2 = Color.Companion.IsEnabledMessage();
        long jFlutterError = Color.FlutterError(j, 0.38f);
        Color.Companion companion3 = Color.INSTANCE;
        long jIsEnabledMessage3 = Color.Companion.IsEnabledMessage();
        IconButtonTokens iconButtonTokens = IconButtonTokens.INSTANCE;
        IconToggleButtonColors iconToggleButtonColors = new IconToggleButtonColors(jIsEnabledMessage, j, jIsEnabledMessage2, jFlutterError, jIsEnabledMessage3, ColorSchemeKt.ColorUtilsCompanion(IconButtonTokens.IsEnabledMessage(), composer), null);
        composer.Messages_gKt();
        return iconToggleButtonColors;
    }

    public static IconButtonColors IsEnabledMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(-669858473);
        FilledIconButtonTokens filledIconButtonTokens = FilledIconButtonTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(FilledIconButtonTokens.IsEnabledMessage(), composer);
        long jFlutterError = ColorSchemeKt.FlutterError(jColorUtilsCompanion, composer);
        FilledIconButtonTokens filledIconButtonTokens2 = FilledIconButtonTokens.INSTANCE;
        long jFlutterError2 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(FilledIconButtonTokens.FlutterError(), composer), 0.12f);
        FilledIconButtonTokens filledIconButtonTokens3 = FilledIconButtonTokens.INSTANCE;
        IconButtonColors iconButtonColors = new IconButtonColors(jColorUtilsCompanion, jFlutterError, jFlutterError2, Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(FilledIconButtonTokens.IsEnabledMessageCompanion(), composer), 0.38f), null);
        composer.Messages_gKt();
        return iconButtonColors;
    }

    public static IconToggleButtonColors ColorUtils(Composer composer) {
        composer.IsEnabledMessage(1887173701);
        FilledIconButtonTokens filledIconButtonTokens = FilledIconButtonTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(FilledIconButtonTokens.WakelockPlusApiCompanion(), composer);
        FilledIconButtonTokens filledIconButtonTokens2 = FilledIconButtonTokens.INSTANCE;
        long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(FilledIconButtonTokens.ToggleMessageCompanion(), composer);
        FilledIconButtonTokens filledIconButtonTokens3 = FilledIconButtonTokens.INSTANCE;
        long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(FilledIconButtonTokens.FlutterError(), composer), 0.12f);
        FilledIconButtonTokens filledIconButtonTokens4 = FilledIconButtonTokens.INSTANCE;
        long jFlutterError2 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(FilledIconButtonTokens.IsEnabledMessageCompanion(), composer), 0.38f);
        FilledIconButtonTokens filledIconButtonTokens5 = FilledIconButtonTokens.INSTANCE;
        long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(FilledIconButtonTokens.WakelockPlusApi(), composer);
        IconToggleButtonColors iconToggleButtonColors = new IconToggleButtonColors(jColorUtilsCompanion, jColorUtilsCompanion2, jFlutterError, jFlutterError2, jColorUtilsCompanion3, ColorSchemeKt.FlutterError(jColorUtilsCompanion3, composer), null);
        composer.Messages_gKt();
        return iconToggleButtonColors;
    }

    public static IconButtonColors ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(-18532843);
        FilledTonalIconButtonTokens filledTonalIconButtonTokens = FilledTonalIconButtonTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(FilledTonalIconButtonTokens.IsEnabledMessage(), composer);
        long jFlutterError = ColorSchemeKt.FlutterError(jColorUtilsCompanion, composer);
        FilledTonalIconButtonTokens filledTonalIconButtonTokens2 = FilledTonalIconButtonTokens.INSTANCE;
        long jFlutterError2 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(FilledTonalIconButtonTokens.IsEnabledMessageCompanion(), composer), 0.12f);
        FilledTonalIconButtonTokens filledTonalIconButtonTokens3 = FilledTonalIconButtonTokens.INSTANCE;
        IconButtonColors iconButtonColors = new IconButtonColors(jColorUtilsCompanion, jFlutterError, jFlutterError2, Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(FilledTonalIconButtonTokens.ColorUtilsCompanion(), composer), 0.38f), null);
        composer.Messages_gKt();
        return iconButtonColors;
    }

    public static IconToggleButtonColors IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(-19426557);
        FilledTonalIconButtonTokens filledTonalIconButtonTokens = FilledTonalIconButtonTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(FilledTonalIconButtonTokens.WakelockPlusApiCompanion(), composer);
        long jFlutterError = ColorSchemeKt.FlutterError(jColorUtilsCompanion, composer);
        FilledTonalIconButtonTokens filledTonalIconButtonTokens2 = FilledTonalIconButtonTokens.INSTANCE;
        long jFlutterError2 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(FilledTonalIconButtonTokens.IsEnabledMessageCompanion(), composer), 0.12f);
        FilledTonalIconButtonTokens filledTonalIconButtonTokens3 = FilledTonalIconButtonTokens.INSTANCE;
        long jFlutterError3 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(FilledTonalIconButtonTokens.ColorUtilsCompanion(), composer), 0.38f);
        FilledTonalIconButtonTokens filledTonalIconButtonTokens4 = FilledTonalIconButtonTokens.INSTANCE;
        long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(FilledTonalIconButtonTokens.FlutterError(), composer);
        FilledTonalIconButtonTokens filledTonalIconButtonTokens5 = FilledTonalIconButtonTokens.INSTANCE;
        IconToggleButtonColors iconToggleButtonColors = new IconToggleButtonColors(jColorUtilsCompanion, jFlutterError, jFlutterError2, jFlutterError3, jColorUtilsCompanion2, ColorSchemeKt.ColorUtilsCompanion(FilledTonalIconButtonTokens.ToggleMessageCompanion(), composer), null);
        composer.Messages_gKt();
        return iconToggleButtonColors;
    }

    public static IconButtonColors Messages_gKt(Composer composer) {
        composer.IsEnabledMessage(-1030517545);
        Color.Companion companion = Color.INSTANCE;
        long jIsEnabledMessage = Color.Companion.IsEnabledMessage();
        long j = ((Color) composer.IsEnabledMessage((CompositionLocal) ContentColorKt.ColorUtils())).Messages_gKt;
        Color.Companion companion2 = Color.INSTANCE;
        IconButtonColors iconButtonColors = new IconButtonColors(jIsEnabledMessage, j, Color.Companion.IsEnabledMessage(), Color.FlutterError(j, 0.38f), null);
        composer.Messages_gKt();
        return iconButtonColors;
    }

    public static IconToggleButtonColors ToggleMessage(Composer composer) {
        composer.IsEnabledMessage(2130592709);
        Color.Companion companion = Color.INSTANCE;
        long jIsEnabledMessage = Color.Companion.IsEnabledMessage();
        long j = ((Color) composer.IsEnabledMessage((CompositionLocal) ContentColorKt.ColorUtils())).Messages_gKt;
        Color.Companion companion2 = Color.INSTANCE;
        long jIsEnabledMessage2 = Color.Companion.IsEnabledMessage();
        long jFlutterError = Color.FlutterError(j, 0.38f);
        OutlinedIconButtonTokens outlinedIconButtonTokens = OutlinedIconButtonTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(OutlinedIconButtonTokens.IsEnabledMessage(), composer);
        IconToggleButtonColors iconToggleButtonColors = new IconToggleButtonColors(jIsEnabledMessage, j, jIsEnabledMessage2, jFlutterError, jColorUtilsCompanion, ColorSchemeKt.FlutterError(jColorUtilsCompanion, composer), null);
        composer.Messages_gKt();
        return iconToggleButtonColors;
    }

    public static BorderStroke FlutterError(boolean z, Composer composer) {
        long jFlutterError;
        composer.IsEnabledMessage(-511461558);
        if (z) {
            composer.IsEnabledMessage(1252616568);
            jFlutterError = ((Color) composer.IsEnabledMessage((CompositionLocal) ContentColorKt.ColorUtils())).Messages_gKt;
            composer.Messages_gKt();
        } else {
            composer.IsEnabledMessage(1252616623);
            jFlutterError = Color.FlutterError(((Color) composer.IsEnabledMessage((CompositionLocal) ContentColorKt.ColorUtils())).Messages_gKt, 0.12f);
            composer.Messages_gKt();
        }
        composer.IsEnabledMessage(1252616777);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(jFlutterError);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            OutlinedIconButtonTokens outlinedIconButtonTokens = OutlinedIconButtonTokens.INSTANCE;
            objICustomTabsCallback_Parcel = BorderStrokeKt.IsEnabledMessageCompanion(OutlinedIconButtonTokens.ColorUtils(), jFlutterError);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        BorderStroke borderStroke = (BorderStroke) objICustomTabsCallback_Parcel;
        composer.Messages_gKt();
        composer.Messages_gKt();
        return borderStroke;
    }
}
