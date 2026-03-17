package androidx.compose.foundation.text.selection;

import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.platform.ViewConfiguration;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0007\u001a\u00020\u00068\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0018\u0010\f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/foundation/text/selection/ClicksCounter;", "", "Landroidx/compose/ui/platform/ViewConfiguration;", "p0", "<init>", "(Landroidx/compose/ui/platform/ViewConfiguration;)V", "", "IsEnabledMessage", "I", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "ColorUtils", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/platform/ViewConfiguration;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ClicksCounter {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public PointerInputChange IsEnabledMessageCompanion;
    int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final ViewConfiguration ColorUtilsCompanion;

    public ClicksCounter(ViewConfiguration viewConfiguration) {
        this.ColorUtilsCompanion = viewConfiguration;
    }
}
