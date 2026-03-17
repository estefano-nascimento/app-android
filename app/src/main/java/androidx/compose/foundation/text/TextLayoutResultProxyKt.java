package androidx.compose.foundation.text;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextLayoutResultProxyKt {
    public static final /* synthetic */ long ColorUtilsCompanion(long j, Rect rect) {
        float isEnabledMessageCompanion;
        float isEnabledMessage;
        if (Offset.ToggleMessage(j) < rect.getColorUtils()) {
            isEnabledMessageCompanion = rect.getColorUtils();
        } else {
            isEnabledMessageCompanion = Offset.ToggleMessage(j) > rect.getIsEnabledMessageCompanion() ? rect.getIsEnabledMessageCompanion() : Offset.ToggleMessage(j);
        }
        if (Offset.Messages_gKt(j) < rect.getFlutterError()) {
            isEnabledMessage = rect.getFlutterError();
        } else {
            isEnabledMessage = Offset.Messages_gKt(j) > rect.getIsEnabledMessage() ? rect.getIsEnabledMessage() : Offset.Messages_gKt(j);
        }
        return OffsetKt.ColorUtils(isEnabledMessageCompanion, isEnabledMessage);
    }
}
