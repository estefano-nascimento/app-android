package androidx.compose.material;

import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u000b8Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0005\u0010\fR\u0011\u0010\u000f\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000e\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material/BackdropScaffoldDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "()F", "ColorUtilsCompanion", "FlutterError", "Landroidx/compose/ui/graphics/Color;", "(Landroidx/compose/runtime/Composer;)J", "Landroidx/compose/ui/graphics/Shape;", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/ui/graphics/Shape;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BackdropScaffoldDefaults {
    public static final BackdropScaffoldDefaults INSTANCE = new BackdropScaffoldDefaults();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private static final float IsEnabledMessageCompanion = Dp.FlutterError(56.0f);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final float IsEnabledMessage = Dp.FlutterError(48.0f);

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final float ColorUtilsCompanion = Dp.FlutterError(1.0f);

    private BackdropScaffoldDefaults() {
    }

    public static Shape FlutterError(Composer composer) {
        composer.IsEnabledMessage(1580588700);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        CornerBasedShape cornerBasedShapeIsEnabledMessage = CornerBasedShape.IsEnabledMessage(MaterialTheme.IsEnabledMessage(composer).getIsEnabledMessageCompanion(), CornerSizeKt.IsEnabledMessageCompanion(Dp.FlutterError(16.0f)), CornerSizeKt.IsEnabledMessageCompanion(Dp.FlutterError(16.0f)), null, null, 12);
        composer.Messages_gKt();
        return cornerBasedShapeIsEnabledMessage;
    }

    public static long IsEnabledMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(1806270648);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        long jFlutterError = Color.FlutterError(MaterialTheme.FlutterError(composer).WakelockPlusApiCodec(), 0.6f);
        composer.Messages_gKt();
        return jFlutterError;
    }

    public static float ColorUtilsCompanion() {
        return IsEnabledMessageCompanion;
    }

    public static float FlutterError() {
        return IsEnabledMessage;
    }

    public static float IsEnabledMessage() {
        return ColorUtilsCompanion;
    }
}
