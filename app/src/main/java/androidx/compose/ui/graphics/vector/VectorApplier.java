package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.AbstractApplier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\f"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorApplier;", "Landroidx/compose/runtime/AbstractApplier;", "Landroidx/compose/ui/graphics/vector/VNode;", "", "p0", "p1", "p2", "", "IsEnabledMessage", "(III)V", "FlutterError", "()V", "(II)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VectorApplier extends AbstractApplier<VNode> {
    @Override // androidx.compose.runtime.Applier
    public final /* synthetic */ void ColorUtils(int i, Object obj) {
        VNode vNode = (VNode) obj;
        VNode vNodeIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (vNodeIsEnabledMessageCompanion instanceof GroupComponent) {
            ((GroupComponent) vNodeIsEnabledMessageCompanion).ColorUtilsCompanion(i, vNode);
            return;
        }
        throw new IllegalStateException("Cannot only insert VNode into Group".toString());
    }

    @Override // androidx.compose.runtime.Applier
    public final void IsEnabledMessage(int p0, int p1) {
        VNode vNodeIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (vNodeIsEnabledMessageCompanion instanceof GroupComponent) {
            ((GroupComponent) vNodeIsEnabledMessageCompanion).IsEnabledMessage(p0, p1);
            return;
        }
        throw new IllegalStateException("Cannot only insert VNode into Group".toString());
    }

    @Override // androidx.compose.runtime.AbstractApplier
    public final void FlutterError() {
        VNode vNodeIsEnabledMessage = IsEnabledMessage();
        if (vNodeIsEnabledMessage instanceof GroupComponent) {
            GroupComponent groupComponent = (GroupComponent) vNodeIsEnabledMessage;
            groupComponent.IsEnabledMessage(0, groupComponent.ColorUtilsCompanion.size());
            return;
        }
        throw new IllegalStateException("Cannot only insert VNode into Group".toString());
    }

    @Override // androidx.compose.runtime.Applier
    public final void IsEnabledMessage(int p0, int p1, int p2) {
        VNode vNodeIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (!(vNodeIsEnabledMessageCompanion instanceof GroupComponent)) {
            throw new IllegalStateException("Cannot only insert VNode into Group".toString());
        }
        GroupComponent groupComponent = (GroupComponent) vNodeIsEnabledMessageCompanion;
        int i = 0;
        if (p0 > p1) {
            while (i < p2) {
                VNode vNode = groupComponent.ColorUtilsCompanion.get(p0);
                groupComponent.ColorUtilsCompanion.remove(p0);
                groupComponent.ColorUtilsCompanion.add(p1, vNode);
                p1++;
                i++;
            }
        } else {
            while (i < p2) {
                VNode vNode2 = groupComponent.ColorUtilsCompanion.get(p0);
                groupComponent.ColorUtilsCompanion.remove(p0);
                groupComponent.ColorUtilsCompanion.add(p1 - 1, vNode2);
                i++;
            }
        }
        Function1<VNode, Unit> function1ColorUtilsCompanion = groupComponent.ColorUtilsCompanion();
        if (function1ColorUtilsCompanion != null) {
            function1ColorUtilsCompanion.invoke(groupComponent);
        }
    }
}
