package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.semantics.CollectionInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "p0", "", "p1", "Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "ColorUtils", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;ZLandroidx/compose/runtime/Composer;)Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridSemanticsKt {
    public static final LazyLayoutSemanticState ColorUtils(final LazyStaggeredGridState lazyStaggeredGridState, boolean z, Composer composer) {
        composer.IsEnabledMessage(1629354903);
        composer.IsEnabledMessage(511388516);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(lazyStaggeredGridState);
        boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(Boolean.valueOf(z));
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessageCompanion2 | zIsEnabledMessageCompanion) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSemanticsKt$rememberLazyStaggeredGridSemanticState$1$1
                @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                public final int IsEnabledMessage() {
                    return lazyStaggeredGridState.WakelockPlusApi.ColorUtils();
                }

                @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                public final int FlutterError() {
                    return lazyStaggeredGridState.WakelockPlusApi.ColorUtilsCompanion();
                }

                @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                public final boolean IsEnabledMessageCompanion() {
                    return lazyStaggeredGridState.ColorUtils();
                }

                @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                public final Object ColorUtilsCompanion(float f, Continuation<? super Unit> continuation) {
                    Object objIsEnabledMessage = ScrollExtensionsKt.IsEnabledMessage(lazyStaggeredGridState, f, AnimationSpecKt.ColorUtils(0.0f, 0.0f, null, 7), continuation);
                    return objIsEnabledMessage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessage : Unit.INSTANCE;
                }

                @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                public final Object ColorUtils(int i, Continuation<? super Unit> continuation) {
                    Object objIsEnabledMessage = LazyStaggeredGridState.IsEnabledMessage(lazyStaggeredGridState, i, continuation);
                    return objIsEnabledMessage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessage : Unit.INSTANCE;
                }

                @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                public final CollectionInfo ColorUtils() {
                    return new CollectionInfo(-1, -1);
                }

                @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                public final /* synthetic */ float Messages_gKt() {
                    return LazyLayoutSemanticState.CC.IsEnabledMessageCompanion(this);
                }

                @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                public final /* synthetic */ float ColorUtilsCompanion() {
                    return LazyLayoutSemanticState.CC.FlutterError(this);
                }
            };
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        composer.Messages_gKt();
        return (LazyStaggeredGridSemanticsKt$rememberLazyStaggeredGridSemanticState$1$1) objICustomTabsCallback_Parcel;
    }
}
