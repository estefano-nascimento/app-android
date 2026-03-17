package androidx.compose.ui.node;

import androidx.compose.runtime.AbstractApplier;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000f"}, d2 = {"Landroidx/compose/ui/node/UiApplier;", "Landroidx/compose/runtime/AbstractApplier;", "Landroidx/compose/ui/node/LayoutNode;", "p0", "<init>", "(Landroidx/compose/ui/node/LayoutNode;)V", "", "p1", "p2", "", "IsEnabledMessage", "(III)V", "FlutterError", "()V", "WakelockPlusApiCompanion", "(II)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UiApplier extends AbstractApplier<LayoutNode> {
    @Override // androidx.compose.runtime.Applier
    public final /* synthetic */ void ColorUtils(int i, Object obj) {
        IsEnabledMessageCompanion().ColorUtils(i, (LayoutNode) obj);
    }

    public UiApplier(LayoutNode layoutNode) {
        super(layoutNode);
    }

    @Override // androidx.compose.runtime.Applier
    public final void IsEnabledMessage(int p0, int p1) {
        IsEnabledMessageCompanion().IsEnabledMessageCompanion(p0, p1);
    }

    @Override // androidx.compose.runtime.Applier
    public final void IsEnabledMessage(int p0, int p1, int p2) {
        IsEnabledMessageCompanion().ColorUtilsCompanion(p0, p1, p2);
    }

    @Override // androidx.compose.runtime.AbstractApplier
    public final void FlutterError() {
        IsEnabledMessage().ICustomTabsServiceStub();
    }

    @Override // androidx.compose.runtime.AbstractApplier, androidx.compose.runtime.Applier
    public final void WakelockPlusApiCompanion() {
        super.WakelockPlusApiCompanion();
        Owner owner = IsEnabledMessage().IEngagementSignalsCallback;
        if (owner != null) {
            owner.ICustomTabsCallback_Parcel();
        }
    }
}
