package androidx.compose.ui.node;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LayoutNodeDrawScopeKt {
    public static final /* synthetic */ Modifier.Node IsEnabledMessageCompanion(DelegatableNode delegatableNode) {
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(4);
        int iIsEnabledMessageCompanion2 = NodeKind.IsEnabledMessageCompanion(2);
        Modifier.Node isEnabledMessageCompanion = delegatableNode.getWakelockPlusApiCompanion().getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion == null || (isEnabledMessageCompanion.getColorUtils() & iIsEnabledMessageCompanion) == 0) {
            return null;
        }
        while (isEnabledMessageCompanion != null && (isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) == 0) {
            if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                return isEnabledMessageCompanion;
            }
            isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion();
        }
        return null;
    }
}
