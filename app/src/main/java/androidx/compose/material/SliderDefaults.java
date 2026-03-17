package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Jv\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, d2 = {"Landroidx/compose/material/SliderDefaults;", "", "()V", "DisabledActiveTrackAlpha", "", "DisabledInactiveTrackAlpha", "DisabledTickAlpha", "InactiveTrackAlpha", "TickAlpha", "colors", "Landroidx/compose/material/SliderColors;", "thumbColor", "Landroidx/compose/ui/graphics/Color;", "disabledThumbColor", "activeTrackColor", "inactiveTrackColor", "disabledActiveTrackColor", "disabledInactiveTrackColor", "activeTickColor", "inactiveTickColor", "disabledActiveTickColor", "disabledInactiveTickColor", "colors-q0g_0yA", "(JJJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material/SliderColors;", "material_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SliderDefaults {
    public static final SliderDefaults ColorUtils = new SliderDefaults();

    private SliderDefaults() {
    }

    public static SliderColors ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(436017687);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        long jToggleMessageCompanion = MaterialTheme.FlutterError(composer).ToggleMessageCompanion();
        MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
        long jWakelockPlusApi = MaterialTheme.FlutterError(composer).WakelockPlusApi();
        ContentAlpha contentAlpha = ContentAlpha.INSTANCE;
        long jFlutterError = Color.FlutterError(jWakelockPlusApi, ContentAlpha.FlutterError(composer));
        MaterialTheme materialTheme3 = MaterialTheme.INSTANCE;
        long jFlutterError2 = ColorKt.FlutterError(jFlutterError, MaterialTheme.FlutterError(composer).WakelockPlusApiCodec());
        MaterialTheme materialTheme4 = MaterialTheme.INSTANCE;
        long jToggleMessageCompanion2 = MaterialTheme.FlutterError(composer).ToggleMessageCompanion();
        long jFlutterError3 = Color.FlutterError(jToggleMessageCompanion2, 0.24f);
        MaterialTheme materialTheme5 = MaterialTheme.INSTANCE;
        long jFlutterError4 = Color.FlutterError(MaterialTheme.FlutterError(composer).WakelockPlusApi(), 0.32f);
        long jFlutterError5 = Color.FlutterError(jFlutterError4, 0.12f);
        long jFlutterError6 = Color.FlutterError(ColorsKt.IsEnabledMessage(jToggleMessageCompanion2, composer), 0.54f);
        DefaultSliderColors defaultSliderColors = new DefaultSliderColors(jToggleMessageCompanion, jFlutterError2, jToggleMessageCompanion2, jFlutterError3, jFlutterError4, jFlutterError5, jFlutterError6, Color.FlutterError(jToggleMessageCompanion2, 0.54f), Color.FlutterError(jFlutterError6, 0.12f), Color.FlutterError(jFlutterError5, 0.12f), null);
        composer.Messages_gKt();
        return defaultSliderColors;
    }
}
