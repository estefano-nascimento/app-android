package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState;
import androidx.compose.runtime.Composer;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridState;", "p0", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "IsEnabledMessage", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/runtime/Composer;)Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyGridBeyondBoundsModifierKt {
    public static final LazyLayoutBeyondBoundsState IsEnabledMessage(LazyGridState lazyGridState, Composer composer) {
        composer.IsEnabledMessage(2004349821);
        composer.IsEnabledMessage(1157296644);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(lazyGridState);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = new LazyGridBeyondBoundsState(lazyGridState);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        composer.Messages_gKt();
        return (LazyGridBeyondBoundsState) objICustomTabsCallback_Parcel;
    }
}
