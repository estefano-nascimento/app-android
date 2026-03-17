package androidx.compose.foundation.lazy.layout;

import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "p0", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory;", "p1", "Landroidx/compose/ui/layout/SubcomposeLayoutState;", "p2", "", "ColorUtils", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory;Landroidx/compose/ui/layout/SubcomposeLayoutState;Landroidx/compose/runtime/Composer;I)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyLayoutPrefetcher_androidKt {
    public static final void ColorUtils(final LazyLayoutPrefetchState lazyLayoutPrefetchState, final LazyLayoutItemContentFactory lazyLayoutItemContentFactory, final SubcomposeLayoutState subcomposeLayoutState, Composer composer, final int i) {
        Composer composerFlutterError = composer.FlutterError(1113453182);
        View view = (View) composerFlutterError.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.ToggleMessage());
        int i2 = SubcomposeLayoutState.ColorUtilsCompanion;
        composerFlutterError.IsEnabledMessage(1618982084);
        boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(subcomposeLayoutState);
        boolean zIsEnabledMessageCompanion2 = composerFlutterError.IsEnabledMessageCompanion(lazyLayoutPrefetchState);
        boolean zIsEnabledMessageCompanion3 = composerFlutterError.IsEnabledMessageCompanion(view);
        Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2 | zIsEnabledMessageCompanion3) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            composerFlutterError.FlutterError(new LazyLayoutPrefetcher(lazyLayoutPrefetchState, subcomposeLayoutState, lazyLayoutItemContentFactory, view));
        }
        composerFlutterError.Messages_gKt();
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutPrefetcher_androidKt$LazyLayoutPrefetcher$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    LazyLayoutPrefetcher_androidKt.ColorUtils(lazyLayoutPrefetchState, lazyLayoutItemContentFactory, subcomposeLayoutState, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }
}
