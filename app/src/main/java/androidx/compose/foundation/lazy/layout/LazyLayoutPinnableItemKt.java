package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.layout.PinnableContainer;
import androidx.compose.ui.layout.PinnableContainerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a:\u0010\n\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"", "p0", "", "p1", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "p2", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "p3", "IsEnabledMessage", "(Ljava/lang/Object;ILandroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyLayoutPinnableItemKt {
    public static final void IsEnabledMessage(final Object obj, final int i, final LazyLayoutPinnedItemList lazyLayoutPinnedItemList, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i2) {
        Composer composerFlutterError = composer.FlutterError(-2079116560);
        composerFlutterError.IsEnabledMessage(511388516);
        boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(obj);
        boolean zIsEnabledMessageCompanion2 = composerFlutterError.IsEnabledMessageCompanion(lazyLayoutPinnedItemList);
        Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = new LazyLayoutPinnableItem(obj, lazyLayoutPinnedItemList);
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
        }
        composerFlutterError.Messages_gKt();
        final LazyLayoutPinnableItem lazyLayoutPinnableItem = (LazyLayoutPinnableItem) objICustomTabsCallback_Parcel;
        lazyLayoutPinnableItem.IsEnabledMessage(i);
        PinnableContainer pinnableContainer = (PinnableContainer) composerFlutterError.IsEnabledMessage((CompositionLocal) PinnableContainerKt.IsEnabledMessage());
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotFlutterError = Snapshot.Companion.FlutterError();
        try {
            Snapshot snapshot_CREATION = snapshotFlutterError._CREATION();
            try {
                if (pinnableContainer != lazyLayoutPinnableItem.ColorUtils()) {
                    lazyLayoutPinnableItem.IsEnabledMessage(pinnableContainer);
                    if (lazyLayoutPinnableItem.ColorUtilsCompanion() > 0) {
                        PinnableContainer.PinnedHandle pinnedHandleFlutterError = lazyLayoutPinnableItem.FlutterError();
                        if (pinnedHandleFlutterError != null) {
                            pinnedHandleFlutterError.WakelockPlusApi();
                        }
                        lazyLayoutPinnableItem.ColorUtilsCompanion(pinnableContainer != null ? pinnableContainer.WakelockPlusApiCompanion() : null);
                    }
                }
                Unit unit = Unit.INSTANCE;
                snapshotFlutterError.ColorUtilsCompanion();
                composerFlutterError.IsEnabledMessage(1161125085);
                boolean zIsEnabledMessageCompanion3 = composerFlutterError.IsEnabledMessageCompanion(lazyLayoutPinnableItem);
                Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
                if (zIsEnabledMessageCompanion3 || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel2 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt$LazyLayoutPinnableItem$1$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final LazyLayoutPinnableItem lazyLayoutPinnableItem2 = lazyLayoutPinnableItem;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt$LazyLayoutPinnableItem$1$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public final void dispose() {
                                    LazyLayoutPinnableItem lazyLayoutPinnableItem3 = lazyLayoutPinnableItem2;
                                    int iColorUtilsCompanion = lazyLayoutPinnableItem3.ColorUtilsCompanion();
                                    for (int i3 = 0; i3 < iColorUtilsCompanion; i3++) {
                                        lazyLayoutPinnableItem3.WakelockPlusApi();
                                    }
                                }
                            };
                        }

                        {
                            super(1);
                        }
                    };
                    composerFlutterError.FlutterError(objICustomTabsCallback_Parcel2);
                }
                composerFlutterError.Messages_gKt();
                EffectsKt.IsEnabledMessageCompanion(lazyLayoutPinnableItem, (Function1) objICustomTabsCallback_Parcel2, composerFlutterError);
                CompositionLocalKt.ColorUtilsCompanion(new ProvidedValue(PinnableContainerKt.IsEnabledMessage(), lazyLayoutPinnableItem, true), function2, composerFlutterError, ProvidedValue.ColorUtils | ((i2 >> 6) & 112));
                ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
                if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                    scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt$LazyLayoutPinnableItem$2
                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            LazyLayoutPinnableItemKt.IsEnabledMessage(obj, i, lazyLayoutPinnedItemList, function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i2 | 1));
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }
                    });
                }
            } finally {
                Snapshot.ColorUtilsCompanion(snapshot_CREATION);
            }
        } catch (Throwable th) {
            snapshotFlutterError.ColorUtilsCompanion();
            throw th;
        }
    }
}
