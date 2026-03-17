package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Modifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u00012\u00020\u0002J#\u0010\b\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR#\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n8\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/compose/material3/TabRowKt$TabRowImpl$1$scope$1$1;", "Landroidx/compose/material3/TabIndicatorScope;", "Landroidx/compose/material3/TabPositionsHolder;", "Landroidx/compose/ui/Modifier;", "", "p0", "", "p1", "ColorUtilsCompanion", "(Landroidx/compose/ui/Modifier;IZ)Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/MutableState;", "", "Landroidx/compose/material3/TabPosition;", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/MutableState;", "FlutterError", "()Landroidx/compose/runtime/MutableState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TabRowKt$TabRowImpl$1$scope$1$1 implements TabIndicatorScope, TabPositionsHolder {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final MutableState<List<TabPosition>> FlutterError = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(CollectionsKt.emptyList(), null, 2, null);

    TabRowKt$TabRowImpl$1$scope$1$1() {
    }

    @Override // androidx.compose.material3.TabIndicatorScope
    public final Modifier ColorUtilsCompanion(Modifier modifier, int i, boolean z) {
        return modifier.FlutterError(new TabIndicatorModifier(this.FlutterError, i, z));
    }

    public final MutableState<List<TabPosition>> FlutterError() {
        return this.FlutterError;
    }
}
