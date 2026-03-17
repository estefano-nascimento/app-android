package androidx.compose.ui.platform;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a(\u0010\u0005\u001a\u00020\u00032\u0017\u0010\u0004\u001a\u0013\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u0002\u0012\u0004\u0012\u00020\u00030\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "", "p0", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WindowInfoKt {
    public static final void IsEnabledMessageCompanion(final Function1<? super Boolean, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(127829799);
        if ((i & 14) == 0) {
            i2 = (composerFlutterError.IsEnabledMessage(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) != 2 || !composerFlutterError.ICustomTabsServiceDefault()) {
            WindowInfo windowInfo = (WindowInfo) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.WakelockPlusApiCompanionExternalSyntheticLambda0());
            State stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(function1, composerFlutterError, i2 & 14);
            composerFlutterError.IsEnabledMessage(1439092530);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(windowInfo);
            boolean zIsEnabledMessageCompanion2 = composerFlutterError.IsEnabledMessageCompanion(stateIsEnabledMessageCompanion);
            WindowInfoKt$WindowFocusObserver$1$1 windowInfoKt$WindowFocusObserver$1$1ICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || windowInfoKt$WindowFocusObserver$1$1ICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                windowInfoKt$WindowFocusObserver$1$1ICustomTabsCallback_Parcel = new WindowInfoKt$WindowFocusObserver$1$1(windowInfo, stateIsEnabledMessageCompanion, null);
                composerFlutterError.FlutterError(windowInfoKt$WindowFocusObserver$1$1ICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            EffectsKt.FlutterError(windowInfo, (Function2) windowInfoKt$WindowFocusObserver$1$1ICustomTabsCallback_Parcel, composerFlutterError);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.platform.WindowInfoKt$WindowFocusObserver$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    WindowInfoKt.IsEnabledMessageCompanion(function1, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            });
        }
    }
}
