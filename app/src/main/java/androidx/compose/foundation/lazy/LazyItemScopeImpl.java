package androidx.compose.foundation.lazy;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000b"}, d2 = {"Landroidx/compose/foundation/lazy/LazyItemScopeImpl;", "Landroidx/compose/foundation/lazy/LazyItemScope;", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "", "p0", "IsEnabledMessage", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/MutableIntState;", "FlutterError", "Landroidx/compose/runtime/MutableIntState;", "IsEnabledMessageCompanion", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyItemScopeImpl implements LazyItemScope {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    MutableIntState FlutterError = SnapshotIntStateKt.ColorUtils(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    MutableIntState IsEnabledMessageCompanion = SnapshotIntStateKt.ColorUtils(Integer.MAX_VALUE);

    @Override // androidx.compose.foundation.lazy.LazyItemScope
    public final Modifier IsEnabledMessage(Modifier modifier, float f) {
        return modifier.FlutterError(new ParentSizeElement(1.0f, this.FlutterError, null, "fillParentMaxWidth", 4, null));
    }
}
