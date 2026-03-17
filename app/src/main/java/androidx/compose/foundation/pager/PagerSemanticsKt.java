package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.runtime.Composer;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/foundation/pager/PagerState;", "p0", "", "p1", "p2", "Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/pager/PagerState;ZZLandroidx/compose/runtime/Composer;)Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PagerSemanticsKt {
    public static final LazyLayoutSemanticState IsEnabledMessageCompanion(PagerState pagerState, boolean z, boolean z2, Composer composer) {
        composer.IsEnabledMessage(352210115);
        composer.IsEnabledMessage(1618982084);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(pagerState);
        boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(Boolean.valueOf(z));
        boolean zIsEnabledMessageCompanion3 = composer.IsEnabledMessageCompanion(Boolean.valueOf(z2));
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessageCompanion2 | zIsEnabledMessageCompanion | zIsEnabledMessageCompanion3) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = LazyLayoutSemanticStateKt.IsEnabledMessage(pagerState, z2);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        LazyLayoutSemanticState lazyLayoutSemanticState = (LazyLayoutSemanticState) objICustomTabsCallback_Parcel;
        composer.Messages_gKt();
        return lazyLayoutSemanticState;
    }
}
