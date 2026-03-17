package androidx.compose.ui.hapticfeedback;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0006\u0088\u0001\t\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/hapticfeedback/HapticFeedbackType;", "", "", "p0", "ColorUtils", "(I)I", "I", "ColorUtilsCompanion", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class HapticFeedbackType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    public static int ColorUtils(int i) {
        return i;
    }

    public static final boolean IsEnabledMessageCompanion(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0005\u001a\u00020\u00048Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/hapticfeedback/HapticFeedbackType$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/hapticfeedback/HapticFeedbackType;", "ColorUtilsCompanion", "()I", "FlutterError", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int ColorUtilsCompanion() {
            PlatformHapticFeedbackType platformHapticFeedbackType = PlatformHapticFeedbackType.INSTANCE;
            return PlatformHapticFeedbackType.ColorUtils();
        }

        public static int ColorUtils() {
            PlatformHapticFeedbackType platformHapticFeedbackType = PlatformHapticFeedbackType.INSTANCE;
            return PlatformHapticFeedbackType.IsEnabledMessage();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof HapticFeedbackType) && this.ColorUtilsCompanion == ((HapticFeedbackType) obj).ColorUtilsCompanion;
    }

    public final String toString() {
        int i = this.ColorUtilsCompanion;
        return i == Companion.ColorUtilsCompanion() ? "LongPress" : i == Companion.ColorUtils() ? "TextHandleMove" : "Invalid";
    }
}
