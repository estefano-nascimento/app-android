package androidx.compose.ui.layout;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0005J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/PinnableContainer;", "", "Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", "WakelockPlusApiCompanion", "()Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", "PinnedHandle"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface PinnableContainer {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", "", "", "WakelockPlusApi", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface PinnedHandle {
        void WakelockPlusApi();
    }

    PinnedHandle WakelockPlusApiCompanion();
}
