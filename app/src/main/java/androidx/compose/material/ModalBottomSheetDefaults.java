package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material/ModalBottomSheetDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "()F", "IsEnabledMessage", "Landroidx/compose/ui/graphics/Color;", "ColorUtilsCompanion", "(Landroidx/compose/runtime/Composer;)J", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ModalBottomSheetDefaults {
    public static final ModalBottomSheetDefaults INSTANCE = new ModalBottomSheetDefaults();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final float IsEnabledMessage = Dp.FlutterError(16.0f);

    private ModalBottomSheetDefaults() {
    }

    public static long ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(-112572414);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        long jFlutterError = Color.FlutterError(MaterialTheme.FlutterError(composer).WakelockPlusApi(), 0.32f);
        composer.Messages_gKt();
        return jFlutterError;
    }

    public static float IsEnabledMessageCompanion() {
        return IsEnabledMessage;
    }
}
