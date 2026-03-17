package androidx.compose.material3;

import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.material3.tokens.ShapeTokens;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\t\u0010\bR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u0005\u0010\b"}, d2 = {"Landroidx/compose/material3/ShapeDefaults;", "", "<init>", "()V", "Landroidx/compose/foundation/shape/CornerBasedShape;", "IsEnabledMessage", "Landroidx/compose/foundation/shape/CornerBasedShape;", "ColorUtilsCompanion", "()Landroidx/compose/foundation/shape/CornerBasedShape;", "ColorUtils", "FlutterError", "IsEnabledMessageCompanion", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ShapeDefaults {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final CornerBasedShape ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final CornerBasedShape FlutterError;
    public static final ShapeDefaults INSTANCE = new ShapeDefaults();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final CornerBasedShape ColorUtils;
    private static final CornerBasedShape IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private static final CornerBasedShape IsEnabledMessage;

    private ShapeDefaults() {
    }

    static {
        ShapeTokens shapeTokens = ShapeTokens.INSTANCE;
        FlutterError = ShapeTokens.ColorUtils();
        ShapeTokens shapeTokens2 = ShapeTokens.INSTANCE;
        IsEnabledMessage = ShapeTokens.ColorUtilsCompanion();
        ShapeTokens shapeTokens3 = ShapeTokens.INSTANCE;
        IsEnabledMessageCompanion = ShapeTokens.FlutterError();
        ShapeTokens shapeTokens4 = ShapeTokens.INSTANCE;
        ColorUtilsCompanion = ShapeTokens.IsEnabledMessage();
        ShapeTokens shapeTokens5 = ShapeTokens.INSTANCE;
        ColorUtils = ShapeTokens.IsEnabledMessageCompanion();
    }

    public static CornerBasedShape IsEnabledMessage() {
        return IsEnabledMessage;
    }

    public static CornerBasedShape FlutterError() {
        return IsEnabledMessageCompanion;
    }

    public static CornerBasedShape IsEnabledMessageCompanion() {
        return ColorUtilsCompanion;
    }

    public static CornerBasedShape ColorUtils() {
        return FlutterError;
    }

    public static CornerBasedShape ColorUtilsCompanion() {
        return ColorUtils;
    }
}
