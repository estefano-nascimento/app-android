package androidx.compose.ui.node;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NodeCoordinatorKt {
    public static final /* synthetic */ Modifier.Node ColorUtilsCompanion(DelegatableNode delegatableNode, int i, int i2) {
        Modifier.Node isEnabledMessageCompanion = delegatableNode.getWakelockPlusApiCompanion().getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion == null || (isEnabledMessageCompanion.getColorUtils() & i) == 0) {
            return null;
        }
        while (isEnabledMessageCompanion != null) {
            int toggleMessageCompanion = isEnabledMessageCompanion.getToggleMessageCompanion();
            if ((toggleMessageCompanion & i2) != 0) {
                return null;
            }
            if ((toggleMessageCompanion & i) != 0) {
                return isEnabledMessageCompanion;
            }
            isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion();
        }
        return null;
    }
}
