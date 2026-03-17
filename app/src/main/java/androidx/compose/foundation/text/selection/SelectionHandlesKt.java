package androidx.compose.foundation.text.selection;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u001a\u0010\b\u001a\u00020\u00048\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u001a\u0010\u0002\u001a\u00020\u00048\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\n\u0010\u0007\" \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0002\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/geometry/Offset;", "p0", "IsEnabledMessage", "(J)J", "Landroidx/compose/ui/unit/Dp;", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtils", "()F", "IsEnabledMessageCompanion", "FlutterError", "ColorUtilsCompanion", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "Landroidx/compose/foundation/text/selection/SelectionHandleInfo;", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "()Landroidx/compose/ui/semantics/SemanticsPropertyKey;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SelectionHandlesKt {
    private static final float FlutterError = Dp.FlutterError(25.0f);
    private static final float IsEnabledMessage = Dp.FlutterError(25.0f);
    private static final SemanticsPropertyKey<SelectionHandleInfo> IsEnabledMessageCompanion = new SemanticsPropertyKey<>("SelectionHandleInfo", null, 2, null);

    public static final long IsEnabledMessage(long j) {
        return OffsetKt.ColorUtils(Offset.ToggleMessage(j), Offset.Messages_gKt(j) - 1.0f);
    }

    public static final SemanticsPropertyKey<SelectionHandleInfo> IsEnabledMessage() {
        return IsEnabledMessageCompanion;
    }

    public static final float ColorUtilsCompanion() {
        return FlutterError;
    }

    public static final float ColorUtils() {
        return IsEnabledMessage;
    }
}
