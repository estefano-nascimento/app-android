package androidx.compose.ui.graphics.colorspace;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0007\u0010\nR\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\b\u0010\nR\u001a\u0010\u000f\u001a\u00020\u000b8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0012\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u000f\u0010\nR\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Illuminant;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/colorspace/WhitePoint;", "ColorUtils", "Landroidx/compose/ui/graphics/colorspace/WhitePoint;", "IsEnabledMessage", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "()Landroidx/compose/ui/graphics/colorspace/WhitePoint;", "", "WakelockPlusApiCompanion", "[F", "()[F", "FlutterError", "WakelockPlusApi", "ToggleMessageCompanion", "Messages_gKt", "ToggleMessage", "WakelockPlusApiCodec"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Illuminant {
    public static final Illuminant INSTANCE = new Illuminant();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final WhitePoint IsEnabledMessage = new WhitePoint(0.44757f, 0.40745f);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final WhitePoint IsEnabledMessageCompanion = new WhitePoint(0.34842f, 0.35161f);

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final WhitePoint ColorUtils = new WhitePoint(0.31006f, 0.31616f);

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final WhitePoint ColorUtilsCompanion = new WhitePoint(0.34567f, 0.3585f);
    private static final WhitePoint WakelockPlusApi = new WhitePoint(0.33242f, 0.34743f);
    private static final WhitePoint ToggleMessageCompanion = new WhitePoint(0.32168f, 0.33767f);
    private static final WhitePoint Messages_gKt = new WhitePoint(0.31271f, 0.32902f);
    private static final WhitePoint ToggleMessage = new WhitePoint(0.29902f, 0.31485f);

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private static final WhitePoint WakelockPlusApiCompanion = new WhitePoint(0.33333f, 0.33333f);

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private static final float[] FlutterError = {0.964212f, 1.0f, 0.825188f};

    private Illuminant() {
    }

    public static WhitePoint FlutterError() {
        return Messages_gKt;
    }

    public static WhitePoint IsEnabledMessageCompanion() {
        return ToggleMessageCompanion;
    }

    public static float[] ColorUtils() {
        return FlutterError;
    }

    public static WhitePoint ColorUtilsCompanion() {
        return ColorUtilsCompanion;
    }

    public static WhitePoint IsEnabledMessage() {
        return ColorUtils;
    }
}
