package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JN\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u00192\b\b\u0002\u0010\u001e\u001a\u00020\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 Jl\u0010!\u001a\u00020\"2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010#\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u00192\b\b\u0002\u0010$\u001a\u00020\u00192\b\b\u0002\u0010%\u001a\u00020\u00192\b\b\u0002\u0010&\u001a\u00020\u00192\b\b\u0002\u0010'\u001a\u00020\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b(\u0010)JN\u0010*\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u00192\b\b\u0002\u0010\u001e\u001a\u00020\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010 Jl\u0010,\u001a\u00020\"2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010#\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u00192\b\b\u0002\u0010$\u001a\u00020\u00192\b\b\u0002\u0010%\u001a\u00020\u00192\b\b\u0002\u0010&\u001a\u00020\u00192\b\b\u0002\u0010'\u001a\u00020\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b-\u0010)R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010\u0006\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0019\u0010\u000b\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\tR\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010\u000e\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000f\u0010\tR\u0019\u0010\u0010\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u00138G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006."}, d2 = {"Landroidx/compose/material/ChipDefaults;", "", "()V", "ContentOpacity", "", "LeadingIconOpacity", "LeadingIconSize", "Landroidx/compose/ui/unit/Dp;", "getLeadingIconSize-D9Ej5fM", "()F", CoreConstants.Wrapper.Type.FLUTTER, "MinHeight", "getMinHeight-D9Ej5fM", "OutlinedBorderOpacity", "OutlinedBorderSize", "getOutlinedBorderSize-D9Ej5fM", "SelectedIconSize", "getSelectedIconSize-D9Ej5fM", "outlinedBorder", "Landroidx/compose/foundation/BorderStroke;", "getOutlinedBorder", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/BorderStroke;", "chipColors", "Landroidx/compose/material/ChipColors;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Landroidx/compose/ui/graphics/Color;", "contentColor", "leadingIconContentColor", "disabledBackgroundColor", "disabledContentColor", "disabledLeadingIconContentColor", "chipColors-5tl4gsc", "(JJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/ChipColors;", "filterChipColors", "Landroidx/compose/material/SelectableChipColors;", "leadingIconColor", "disabledLeadingIconColor", "selectedBackgroundColor", "selectedContentColor", "selectedLeadingIconColor", "filterChipColors-J08w3-E", "(JJJJJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/SelectableChipColors;", "outlinedChipColors", "outlinedChipColors-5tl4gsc", "outlinedFilterChipColors", "outlinedFilterChipColors-J08w3-E", "material_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ChipDefaults {
    public static final ChipDefaults IsEnabledMessage = new ChipDefaults();
    private static final float IsEnabledMessageCompanion = Dp.FlutterError(32.0f);
    private static final float ColorUtils = Dp.FlutterError(1.0f);
    private static final float FlutterError = Dp.FlutterError(20.0f);
    private static final float ColorUtilsCompanion = Dp.FlutterError(18.0f);

    private ChipDefaults() {
    }

    public static ChipColors IsEnabledMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(1838505436);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        long jFlutterError = Color.FlutterError(MaterialTheme.FlutterError(composer).WakelockPlusApi(), 0.12f);
        MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
        long jFlutterError2 = ColorKt.FlutterError(jFlutterError, MaterialTheme.FlutterError(composer).WakelockPlusApiCodec());
        MaterialTheme materialTheme3 = MaterialTheme.INSTANCE;
        long jFlutterError3 = Color.FlutterError(MaterialTheme.FlutterError(composer).WakelockPlusApi(), 0.87f);
        long jFlutterError4 = Color.FlutterError(jFlutterError3, 0.54f);
        MaterialTheme materialTheme4 = MaterialTheme.INSTANCE;
        long jWakelockPlusApi = MaterialTheme.FlutterError(composer).WakelockPlusApi();
        ContentAlpha contentAlpha = ContentAlpha.INSTANCE;
        long jFlutterError5 = Color.FlutterError(jWakelockPlusApi, ContentAlpha.FlutterError(composer) * 0.12f);
        MaterialTheme materialTheme5 = MaterialTheme.INSTANCE;
        long jFlutterError6 = ColorKt.FlutterError(jFlutterError5, MaterialTheme.FlutterError(composer).WakelockPlusApiCodec());
        ContentAlpha contentAlpha2 = ContentAlpha.INSTANCE;
        long jFlutterError7 = Color.FlutterError(jFlutterError3, ContentAlpha.FlutterError(composer) * 0.87f);
        ContentAlpha contentAlpha3 = ContentAlpha.INSTANCE;
        DefaultChipColors defaultChipColors = new DefaultChipColors(jFlutterError2, jFlutterError3, jFlutterError4, jFlutterError6, jFlutterError7, Color.FlutterError(jFlutterError4, ContentAlpha.FlutterError(composer) * 0.54f), null);
        composer.Messages_gKt();
        return defaultChipColors;
    }

    public static SelectableChipColors ColorUtils(Composer composer) {
        composer.IsEnabledMessage(830140629);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        long jFlutterError = Color.FlutterError(MaterialTheme.FlutterError(composer).WakelockPlusApi(), 0.12f);
        MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
        long jFlutterError2 = ColorKt.FlutterError(jFlutterError, MaterialTheme.FlutterError(composer).WakelockPlusApiCodec());
        MaterialTheme materialTheme3 = MaterialTheme.INSTANCE;
        long jFlutterError3 = Color.FlutterError(MaterialTheme.FlutterError(composer).WakelockPlusApi(), 0.87f);
        long jFlutterError4 = Color.FlutterError(jFlutterError3, 0.54f);
        MaterialTheme materialTheme4 = MaterialTheme.INSTANCE;
        long jWakelockPlusApi = MaterialTheme.FlutterError(composer).WakelockPlusApi();
        ContentAlpha contentAlpha = ContentAlpha.INSTANCE;
        long jFlutterError5 = Color.FlutterError(jWakelockPlusApi, ContentAlpha.FlutterError(composer) * 0.12f);
        MaterialTheme materialTheme5 = MaterialTheme.INSTANCE;
        long jFlutterError6 = ColorKt.FlutterError(jFlutterError5, MaterialTheme.FlutterError(composer).WakelockPlusApiCodec());
        ContentAlpha contentAlpha2 = ContentAlpha.INSTANCE;
        long jFlutterError7 = Color.FlutterError(jFlutterError3, ContentAlpha.FlutterError(composer) * 0.87f);
        ContentAlpha contentAlpha3 = ContentAlpha.INSTANCE;
        long jFlutterError8 = Color.FlutterError(jFlutterError4, ContentAlpha.FlutterError(composer) * 0.54f);
        MaterialTheme materialTheme6 = MaterialTheme.INSTANCE;
        long jFlutterError9 = ColorKt.FlutterError(Color.FlutterError(MaterialTheme.FlutterError(composer).WakelockPlusApi(), 0.12f), jFlutterError2);
        MaterialTheme materialTheme7 = MaterialTheme.INSTANCE;
        long jFlutterError10 = ColorKt.FlutterError(Color.FlutterError(MaterialTheme.FlutterError(composer).WakelockPlusApi(), 0.16f), jFlutterError3);
        MaterialTheme materialTheme8 = MaterialTheme.INSTANCE;
        DefaultSelectableChipColors defaultSelectableChipColors = new DefaultSelectableChipColors(jFlutterError2, jFlutterError3, jFlutterError4, jFlutterError6, jFlutterError7, jFlutterError8, jFlutterError9, jFlutterError10, ColorKt.FlutterError(Color.FlutterError(MaterialTheme.FlutterError(composer).WakelockPlusApi(), 0.16f), jFlutterError4), null);
        composer.Messages_gKt();
        return defaultSelectableChipColors;
    }

    public static float IsEnabledMessage() {
        return IsEnabledMessageCompanion;
    }
}
