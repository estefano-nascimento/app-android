package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.layout.PinnableContainer;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0019\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR/\u0010\u000f\u001a\u0004\u0018\u00010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00018C@CX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R+\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00158W@WX\u0097\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018\"\u0004\b\u0013\u0010\u0019R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001b\u001a\u0004\b\u000f\u0010\u001cR/\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00028C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u0016\u0010\u001dR\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR+\u0010\r\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00158C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u000f\u0010\u0019"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItem;", "Landroidx/compose/ui/layout/PinnableContainer;", "Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList$PinnedItem;", "", "p0", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "p1", "<init>", "(Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;)V", "WakelockPlusApiCompanion", "()Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", "", "WakelockPlusApi", "()V", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/MutableState;", "ColorUtils", "()Landroidx/compose/ui/layout/PinnableContainer;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/PinnableContainer;)V", "", "ColorUtilsCompanion", "Landroidx/compose/runtime/MutableIntState;", "()I", "(I)V", "FlutterError", "Ljava/lang/Object;", "()Ljava/lang/Object;", "(Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;)V", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class LazyLayoutPinnableItem implements PinnableContainer, PinnableContainer.PinnedHandle, LazyLayoutPinnedItemList.PinnedItem {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final LazyLayoutPinnedItemList ColorUtilsCompanion;
    private final Object IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableIntState FlutterError = SnapshotIntStateKt.ColorUtils(-1);

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableIntState WakelockPlusApi = SnapshotIntStateKt.ColorUtils(0);

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableState ColorUtils = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
    private final MutableState IsEnabledMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);

    public LazyLayoutPinnableItem(Object obj, LazyLayoutPinnedItemList lazyLayoutPinnedItemList) {
        this.IsEnabledMessage = obj;
        this.ColorUtilsCompanion = lazyLayoutPinnedItemList;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem
    public final int IsEnabledMessage() {
        return this.FlutterError.IsEnabledMessageCompanion();
    }

    final int ColorUtilsCompanion() {
        return this.WakelockPlusApi.IsEnabledMessageCompanion();
    }

    final PinnableContainer.PinnedHandle FlutterError() {
        return (PinnableContainer.PinnedHandle) this.ColorUtils.IsEnabledMessage();
    }

    final PinnableContainer ColorUtils() {
        return (PinnableContainer) this.IsEnabledMessageCompanion.IsEnabledMessage();
    }

    @Override // androidx.compose.ui.layout.PinnableContainer
    public final PinnableContainer.PinnedHandle WakelockPlusApiCompanion() {
        if (ColorUtilsCompanion() == 0) {
            this.ColorUtilsCompanion.ColorUtilsCompanion.add(this);
            PinnableContainer pinnableContainerColorUtils = ColorUtils();
            ColorUtilsCompanion(pinnableContainerColorUtils != null ? pinnableContainerColorUtils.WakelockPlusApiCompanion() : null);
        }
        IsEnabledMessageCompanion(ColorUtilsCompanion() + 1);
        return this;
    }

    @Override // androidx.compose.ui.layout.PinnableContainer.PinnedHandle
    public final void WakelockPlusApi() {
        if (ColorUtilsCompanion() <= 0) {
            throw new IllegalStateException("Release should only be called once".toString());
        }
        IsEnabledMessageCompanion(ColorUtilsCompanion() - 1);
        if (ColorUtilsCompanion() == 0) {
            this.ColorUtilsCompanion.ColorUtilsCompanion.remove(this);
            PinnableContainer.PinnedHandle pinnedHandleFlutterError = FlutterError();
            if (pinnedHandleFlutterError != null) {
                pinnedHandleFlutterError.WakelockPlusApi();
            }
            ColorUtilsCompanion(null);
        }
    }

    public final void IsEnabledMessage(int i) {
        this.FlutterError.IsEnabledMessageCompanion(i);
    }

    private final void IsEnabledMessageCompanion(int i) {
        this.WakelockPlusApi.IsEnabledMessageCompanion(i);
    }

    final void ColorUtilsCompanion(PinnableContainer.PinnedHandle pinnedHandle) {
        this.ColorUtils.IsEnabledMessage(pinnedHandle);
    }

    final void IsEnabledMessage(PinnableContainer pinnableContainer) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(pinnableContainer);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final Object getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
