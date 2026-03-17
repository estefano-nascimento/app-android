package androidx.compose.ui.hapticfeedback;

import android.view.View;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/hapticfeedback/PlatformHapticFeedback;", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "Landroid/view/View;", "p0", "<init>", "(Landroid/view/View;)V", "Landroidx/compose/ui/hapticfeedback/HapticFeedbackType;", "", "FlutterError", "(I)V", "ColorUtilsCompanion", "Landroid/view/View;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PlatformHapticFeedback implements HapticFeedback {
    private final View ColorUtilsCompanion;

    public PlatformHapticFeedback(View view) {
        this.ColorUtilsCompanion = view;
    }

    @Override // androidx.compose.ui.hapticfeedback.HapticFeedback
    public final void FlutterError(int p0) {
        HapticFeedbackType.Companion companion = HapticFeedbackType.INSTANCE;
        if (HapticFeedbackType.IsEnabledMessageCompanion(p0, HapticFeedbackType.Companion.ColorUtilsCompanion())) {
            this.ColorUtilsCompanion.performHapticFeedback(0);
            return;
        }
        HapticFeedbackType.Companion companion2 = HapticFeedbackType.INSTANCE;
        if (HapticFeedbackType.IsEnabledMessageCompanion(p0, HapticFeedbackType.Companion.ColorUtils())) {
            this.ColorUtilsCompanion.performHapticFeedback(9);
        }
    }
}
