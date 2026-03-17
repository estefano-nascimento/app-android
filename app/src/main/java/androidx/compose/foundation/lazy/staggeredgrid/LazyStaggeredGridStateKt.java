package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a!\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"rememberLazyStaggeredGridState", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "initialFirstVisibleItemIndex", "", "initialFirstVisibleItemScrollOffset", "(IILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridStateKt {
    public static final LazyStaggeredGridState IsEnabledMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(161145796);
        final int i = 0;
        Object[] objArr = new Object[0];
        LazyStaggeredGridState.Companion companion = LazyStaggeredGridState.IsEnabledMessageCompanion;
        Saver<LazyStaggeredGridState, Object> saverIsEnabledMessageCompanion = LazyStaggeredGridState.Companion.IsEnabledMessageCompanion();
        composer.IsEnabledMessage(2122269970);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(0);
        boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(0);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = (Function0) new Function0<LazyStaggeredGridState>(i, i) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt$rememberLazyStaggeredGridState$1$1
                final /* synthetic */ int $IsEnabledMessage = 0;
                final /* synthetic */ int $IsEnabledMessageCompanion = 0;

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final LazyStaggeredGridState invoke() {
                    return new LazyStaggeredGridState(this.$IsEnabledMessage, this.$IsEnabledMessageCompanion);
                }

                {
                    super(0);
                }
            };
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        LazyStaggeredGridState lazyStaggeredGridState = (LazyStaggeredGridState) RememberSaveableKt.ColorUtilsCompanion(objArr, saverIsEnabledMessageCompanion, null, (Function0) objICustomTabsCallback_Parcel, composer, 4);
        composer.Messages_gKt();
        return lazyStaggeredGridState;
    }
}
