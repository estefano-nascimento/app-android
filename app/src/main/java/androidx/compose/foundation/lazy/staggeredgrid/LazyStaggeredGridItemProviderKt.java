package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.reflect.KProperty0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a6\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0000¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "p0", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;", "", "Lkotlin/ExtensionFunctionType;", "p1", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "FlutterError", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function0;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridItemProviderKt {
    public static final Function0<LazyStaggeredGridItemProvider> FlutterError(final LazyStaggeredGridState lazyStaggeredGridState, Function1<? super LazyStaggeredGridScope, Unit> function1, Composer composer, int i) {
        composer.IsEnabledMessage(690901732);
        final State stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(function1, composer, (i >> 3) & 14);
        composer.IsEnabledMessage(1157296644);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(lazyStaggeredGridState);
        PropertyReference0Impl propertyReference0ImplICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || propertyReference0ImplICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            final State stateIsEnabledMessageCompanion2 = SnapshotStateKt.IsEnabledMessageCompanion(SnapshotStateKt.ColorUtils(), new Function0<LazyStaggeredGridIntervalContent>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderKt$rememberStaggeredGridItemProviderLambda$1$intervalContentState$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final LazyStaggeredGridIntervalContent invoke() {
                    return new LazyStaggeredGridIntervalContent(stateIsEnabledMessageCompanion.getIsEnabledMessage());
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }
            });
            final State stateIsEnabledMessageCompanion3 = SnapshotStateKt.IsEnabledMessageCompanion(SnapshotStateKt.ColorUtils(), new Function0<LazyStaggeredGridItemProviderImpl>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderKt$rememberStaggeredGridItemProviderLambda$1$itemProviderState$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                public final LazyStaggeredGridItemProviderImpl invoke() {
                    LazyStaggeredGridIntervalContent isEnabledMessage = stateIsEnabledMessageCompanion2.getIsEnabledMessage();
                    return new LazyStaggeredGridItemProviderImpl(lazyStaggeredGridState, isEnabledMessage, new NearestRangeKeyIndexMap(lazyStaggeredGridState.WakelockPlusApi.getMessages_gKt().getIsEnabledMessage(), isEnabledMessage));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            });
            propertyReference0ImplICustomTabsCallback_Parcel = new PropertyReference0Impl(stateIsEnabledMessageCompanion3) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderKt$rememberStaggeredGridItemProviderLambda$1$1
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public final Object get() {
                    return ((State) this.receiver).getIsEnabledMessage();
                }
            };
            composer.FlutterError(propertyReference0ImplICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        composer.Messages_gKt();
        return (KProperty0) propertyReference0ImplICustomTabsCallback_Parcel;
    }
}
