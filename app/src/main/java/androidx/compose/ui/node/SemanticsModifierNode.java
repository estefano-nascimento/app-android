package androidx.compose.ui.node;

import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/node/DelegatableNode;", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", "", "o_", "()Z", "ColorUtilsCompanion", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface SemanticsModifierNode extends DelegatableNode {

    /* JADX INFO: renamed from: androidx.compose.ui.node.SemanticsModifierNode$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean ColorUtilsCompanion() {
            return false;
        }

        public static boolean IsEnabledMessageCompanion() {
            return false;
        }
    }

    void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver);

    boolean IsEnabledMessageCompanion();

    boolean o_();
}
