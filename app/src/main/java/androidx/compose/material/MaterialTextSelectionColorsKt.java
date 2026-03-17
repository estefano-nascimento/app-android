package androidx.compose.material;

import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\u0004\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0004\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/graphics/Color;", "p0", "p1", "", "ColorUtils", "(JJ)F", "Landroidx/compose/material/Colors;", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "(Landroidx/compose/material/Colors;Landroidx/compose/runtime/Composer;)Landroidx/compose/foundation/text/selection/TextSelectionColors;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MaterialTextSelectionColorsKt {
    public static final TextSelectionColors ColorUtils(Colors colors, Composer composer) {
        composer.IsEnabledMessage(-721696685);
        long jToggleMessageCompanion = colors.ToggleMessageCompanion();
        long jColorUtilsCompanion = colors.ColorUtilsCompanion();
        composer.IsEnabledMessage(35572910);
        long jColorUtils = ColorsKt.ColorUtils(colors, jColorUtilsCompanion);
        Color.Companion companion = Color.INSTANCE;
        if (jColorUtils == Color.Companion.FlutterError()) {
            jColorUtils = ((Color) composer.IsEnabledMessage((CompositionLocal) ContentColorKt.ColorUtils())).Messages_gKt;
        }
        composer.Messages_gKt();
        ContentAlpha contentAlpha = ContentAlpha.INSTANCE;
        long jFlutterError = Color.FlutterError(jColorUtils, ContentAlpha.ColorUtilsCompanion(composer));
        Color colorColorUtilsCompanion = Color.ColorUtilsCompanion(jToggleMessageCompanion);
        Color colorColorUtilsCompanion2 = Color.ColorUtilsCompanion(jColorUtilsCompanion);
        Color colorColorUtilsCompanion3 = Color.ColorUtilsCompanion(jFlutterError);
        composer.IsEnabledMessage(1618982084);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(colorColorUtilsCompanion);
        boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(colorColorUtilsCompanion2);
        boolean zIsEnabledMessageCompanion3 = composer.IsEnabledMessageCompanion(colorColorUtilsCompanion3);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2 | zIsEnabledMessageCompanion3) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            long jToggleMessageCompanion2 = colors.ToggleMessageCompanion();
            float f = 0.4f;
            long jFlutterError2 = ColorKt.FlutterError(Color.FlutterError(jToggleMessageCompanion, 0.4f), jColorUtilsCompanion);
            float fColorUtils = ColorUtils(ColorKt.FlutterError(jFlutterError, jFlutterError2), jFlutterError2);
            long jFlutterError3 = ColorKt.FlutterError(Color.FlutterError(jToggleMessageCompanion, 0.2f), jColorUtilsCompanion);
            float fColorUtils2 = ColorUtils(ColorKt.FlutterError(jFlutterError, jFlutterError3), jFlutterError3);
            if (fColorUtils < 4.5f) {
                if (fColorUtils2 >= 4.5f) {
                    float f2 = 0.2f;
                    int i = 0;
                    float f3 = 0.4f;
                    while (i < 7) {
                        long jFlutterError4 = ColorKt.FlutterError(Color.FlutterError(jToggleMessageCompanion, f), jColorUtilsCompanion);
                        long j = jColorUtilsCompanion;
                        float fColorUtils3 = (ColorUtils(ColorKt.FlutterError(jFlutterError, jFlutterError4), jFlutterError4) / 4.5f) - 1.0f;
                        if (0.0f <= fColorUtils3 && fColorUtils3 <= 0.01f) {
                            break;
                        }
                        if (fColorUtils3 < 0.0f) {
                            f3 = f;
                        } else {
                            f2 = f;
                        }
                        f = (f3 + f2) / 2.0f;
                        i++;
                        jColorUtilsCompanion = j;
                    }
                } else {
                    f = 0.2f;
                }
            }
            objICustomTabsCallback_Parcel = new TextSelectionColors(jToggleMessageCompanion2, Color.FlutterError(jToggleMessageCompanion, f), null);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        TextSelectionColors textSelectionColors = (TextSelectionColors) objICustomTabsCallback_Parcel;
        composer.Messages_gKt();
        return textSelectionColors;
    }

    private static float ColorUtils(long j, long j2) {
        float fColorUtils = ColorKt.ColorUtils(j) + 0.05f;
        float fColorUtils2 = ColorKt.ColorUtils(j2) + 0.05f;
        return Math.max(fColorUtils, fColorUtils2) / Math.min(fColorUtils, fColorUtils2);
    }
}
