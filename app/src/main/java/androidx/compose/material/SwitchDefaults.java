package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Jv\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, d2 = {"Landroidx/compose/material/SwitchDefaults;", "", "()V", "colors", "Landroidx/compose/material/SwitchColors;", "checkedThumbColor", "Landroidx/compose/ui/graphics/Color;", "checkedTrackColor", "checkedTrackAlpha", "", "uncheckedThumbColor", "uncheckedTrackColor", "uncheckedTrackAlpha", "disabledCheckedThumbColor", "disabledCheckedTrackColor", "disabledUncheckedThumbColor", "disabledUncheckedTrackColor", "colors-SQMK_m0", "(JJFJJFJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material/SwitchColors;", "material_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SwitchDefaults {
    public static final SwitchDefaults FlutterError = new SwitchDefaults();

    private SwitchDefaults() {
    }

    public static SwitchColors FlutterError(Composer composer) {
        composer.IsEnabledMessage(-1032127534);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        long jWakelockPlusApiCompanionExternalSyntheticLambda0 = MaterialTheme.FlutterError(composer).WakelockPlusApiCompanionExternalSyntheticLambda0();
        MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
        long jWakelockPlusApiCodec = MaterialTheme.FlutterError(composer).WakelockPlusApiCodec();
        MaterialTheme materialTheme3 = MaterialTheme.INSTANCE;
        long jWakelockPlusApi = MaterialTheme.FlutterError(composer).WakelockPlusApi();
        ContentAlpha contentAlpha = ContentAlpha.INSTANCE;
        long jFlutterError = Color.FlutterError(jWakelockPlusApiCompanionExternalSyntheticLambda0, ContentAlpha.FlutterError(composer));
        MaterialTheme materialTheme4 = MaterialTheme.INSTANCE;
        long jFlutterError2 = ColorKt.FlutterError(jFlutterError, MaterialTheme.FlutterError(composer).WakelockPlusApiCodec());
        ContentAlpha contentAlpha2 = ContentAlpha.INSTANCE;
        long jFlutterError3 = Color.FlutterError(jWakelockPlusApiCompanionExternalSyntheticLambda0, ContentAlpha.FlutterError(composer));
        MaterialTheme materialTheme5 = MaterialTheme.INSTANCE;
        long jFlutterError4 = ColorKt.FlutterError(jFlutterError3, MaterialTheme.FlutterError(composer).WakelockPlusApiCodec());
        ContentAlpha contentAlpha3 = ContentAlpha.INSTANCE;
        long jFlutterError5 = Color.FlutterError(jWakelockPlusApiCodec, ContentAlpha.FlutterError(composer));
        MaterialTheme materialTheme6 = MaterialTheme.INSTANCE;
        long jFlutterError6 = ColorKt.FlutterError(jFlutterError5, MaterialTheme.FlutterError(composer).WakelockPlusApiCodec());
        ContentAlpha contentAlpha4 = ContentAlpha.INSTANCE;
        long jFlutterError7 = Color.FlutterError(jWakelockPlusApi, ContentAlpha.FlutterError(composer));
        MaterialTheme materialTheme7 = MaterialTheme.INSTANCE;
        DefaultSwitchColors defaultSwitchColors = new DefaultSwitchColors(jWakelockPlusApiCompanionExternalSyntheticLambda0, Color.FlutterError(jWakelockPlusApiCompanionExternalSyntheticLambda0, 0.54f), jWakelockPlusApiCodec, Color.FlutterError(jWakelockPlusApi, 0.38f), jFlutterError2, Color.FlutterError(jFlutterError4, 0.54f), jFlutterError6, Color.FlutterError(ColorKt.FlutterError(jFlutterError7, MaterialTheme.FlutterError(composer).WakelockPlusApiCodec()), 0.38f), null);
        composer.Messages_gKt();
        return defaultSwitchColors;
    }
}
