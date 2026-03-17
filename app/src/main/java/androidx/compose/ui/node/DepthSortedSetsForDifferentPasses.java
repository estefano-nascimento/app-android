package androidx.compose.ui.node;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0014\u0010\t\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012"}, d2 = {"Landroidx/compose/ui/node/DepthSortedSetsForDifferentPasses;", "", "", "p0", "<init>", "(Z)V", "Landroidx/compose/ui/node/LayoutNode;", "p1", "", "ColorUtils", "(Landroidx/compose/ui/node/LayoutNode;Z)V", "IsEnabledMessage", "(Landroidx/compose/ui/node/LayoutNode;Z)Z", "FlutterError", "()Z", "ColorUtilsCompanion", "(Landroidx/compose/ui/node/LayoutNode;)Z", "Landroidx/compose/ui/node/DepthSortedSet;", "Landroidx/compose/ui/node/DepthSortedSet;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DepthSortedSetsForDifferentPasses {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final DepthSortedSet IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final DepthSortedSet ColorUtils;

    public DepthSortedSetsForDifferentPasses(boolean z) {
        this.IsEnabledMessageCompanion = new DepthSortedSet(z);
        this.ColorUtils = new DepthSortedSet(z);
    }

    public final boolean IsEnabledMessage(LayoutNode p0, boolean p1) {
        boolean zIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
        return p1 ? zIsEnabledMessage : zIsEnabledMessage || this.ColorUtils.IsEnabledMessage(p0);
    }

    public final void ColorUtils(LayoutNode p0, boolean p1) {
        if (p1) {
            this.IsEnabledMessageCompanion.FlutterError(p0);
        } else {
            if (this.IsEnabledMessageCompanion.IsEnabledMessage(p0)) {
                return;
            }
            this.ColorUtils.FlutterError(p0);
        }
    }

    public final boolean ColorUtilsCompanion(LayoutNode p0) {
        return this.ColorUtils.ColorUtilsCompanion(p0) || this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0);
    }

    public final boolean FlutterError() {
        return !(this.ColorUtils.FlutterError.isEmpty() && this.IsEnabledMessageCompanion.FlutterError.isEmpty());
    }
}
