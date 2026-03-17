package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, d2 = {"Landroidx/compose/material/RadioButtonDefaults;", "", "()V", "colors", "Landroidx/compose/material/RadioButtonColors;", "selectedColor", "Landroidx/compose/ui/graphics/Color;", "unselectedColor", "disabledColor", "colors-RGew2ao", "(JJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/RadioButtonColors;", "material_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RadioButtonDefaults {
    public static final RadioButtonDefaults ColorUtils = new RadioButtonDefaults();

    private RadioButtonDefaults() {
    }

    public static RadioButtonColors IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(1370708026);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        long jWakelockPlusApiCompanion = MaterialTheme.FlutterError(composer).WakelockPlusApiCompanion();
        MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
        long jFlutterError = Color.FlutterError(MaterialTheme.FlutterError(composer).WakelockPlusApi(), 0.6f);
        MaterialTheme materialTheme3 = MaterialTheme.INSTANCE;
        long jWakelockPlusApi = MaterialTheme.FlutterError(composer).WakelockPlusApi();
        ContentAlpha contentAlpha = ContentAlpha.INSTANCE;
        long jFlutterError2 = Color.FlutterError(jWakelockPlusApi, ContentAlpha.FlutterError(composer));
        Color colorColorUtilsCompanion = Color.ColorUtilsCompanion(jWakelockPlusApiCompanion);
        Color colorColorUtilsCompanion2 = Color.ColorUtilsCompanion(jFlutterError);
        Color colorColorUtilsCompanion3 = Color.ColorUtilsCompanion(jFlutterError2);
        composer.IsEnabledMessage(1618982084);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(colorColorUtilsCompanion);
        boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(colorColorUtilsCompanion2);
        boolean zIsEnabledMessageCompanion3 = composer.IsEnabledMessageCompanion(colorColorUtilsCompanion3);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2 | zIsEnabledMessageCompanion3) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = new DefaultRadioButtonColors(jWakelockPlusApiCompanion, jFlutterError, jFlutterError2, null);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        composer.Messages_gKt();
        return (DefaultRadioButtonColors) objICustomTabsCallback_Parcel;
    }
}
