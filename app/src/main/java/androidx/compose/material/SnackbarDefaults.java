package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material/SnackbarDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "ColorUtilsCompanion", "(Landroidx/compose/runtime/Composer;)J", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SnackbarDefaults {
    public static final SnackbarDefaults INSTANCE = new SnackbarDefaults();

    private SnackbarDefaults() {
    }

    public static long ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(1630911716);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        long jFlutterError = Color.FlutterError(MaterialTheme.FlutterError(composer).WakelockPlusApi(), 0.8f);
        MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
        long jFlutterError2 = ColorKt.FlutterError(jFlutterError, MaterialTheme.FlutterError(composer).WakelockPlusApiCodec());
        composer.Messages_gKt();
        return jFlutterError2;
    }

    public static long IsEnabledMessageCompanion(Composer composer) {
        long jMessages_gKt;
        composer.IsEnabledMessage(-810329402);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        Colors colorsFlutterError = MaterialTheme.FlutterError(composer);
        if (colorsFlutterError.ArtificialStackFrames()) {
            jMessages_gKt = ColorKt.FlutterError(Color.FlutterError(colorsFlutterError.WakelockPlusApiCodec(), 0.6f), colorsFlutterError.ToggleMessageCompanion());
        } else {
            jMessages_gKt = colorsFlutterError.Messages_gKt();
        }
        composer.Messages_gKt();
        return jMessages_gKt;
    }
}
