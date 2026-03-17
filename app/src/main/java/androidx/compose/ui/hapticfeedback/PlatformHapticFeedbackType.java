package androidx.compose.ui.hapticfeedback;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\b\u0010\u0006\u001a\u0004\b\b\u0010\u0007\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/hapticfeedback/PlatformHapticFeedbackType;", "", "<init>", "()V", "Landroidx/compose/ui/hapticfeedback/HapticFeedbackType;", "ColorUtils", "I", "()I", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PlatformHapticFeedbackType {
    public static final PlatformHapticFeedbackType INSTANCE = new PlatformHapticFeedbackType();
    private static final int ColorUtils = HapticFeedbackType.ColorUtils(0);

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final int ColorUtilsCompanion = HapticFeedbackType.ColorUtils(9);

    private PlatformHapticFeedbackType() {
    }

    public static int IsEnabledMessage() {
        return ColorUtilsCompanion;
    }

    public static int ColorUtils() {
        return ColorUtils;
    }
}
