package androidx.compose.material3;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionTracer;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0003\u001a7\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0003¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"touchExplorationState", "Landroidx/compose/runtime/State;", "", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "ObserveState", "", "Landroidx/lifecycle/Lifecycle;", "handleEvent", "Lkotlin/Function1;", "Landroidx/lifecycle/Lifecycle$Event;", "onDispose", "Lkotlin/Function0;", "(Landroidx/lifecycle/Lifecycle;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TouchExplorationStateProvider_androidKt {
    public static final State<Boolean> IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(-906157724);
        Context context = (Context) composer.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.IsEnabledMessageCompanion());
        composer.IsEnabledMessage(-1014858715);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            Object systemService = context.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "");
            objICustomTabsCallback_Parcel = (AccessibilityManager) systemService;
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        final AccessibilityManager accessibilityManager = (AccessibilityManager) objICustomTabsCallback_Parcel;
        composer.Messages_gKt();
        composer.IsEnabledMessage(-1014858590);
        Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel2 = new Listener();
            composer.FlutterError(objICustomTabsCallback_Parcel2);
        }
        final Listener listener = (Listener) objICustomTabsCallback_Parcel2;
        composer.Messages_gKt();
        Lifecycle lifecycle = ((LifecycleOwner) composer.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.IsEnabledMessage())).getLifecycle();
        composer.IsEnabledMessage(-1014858487);
        boolean zIsEnabledMessage = composer.IsEnabledMessage(accessibilityManager);
        Object objICustomTabsCallback_Parcel3 = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessage || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel3 = (Function1) new Function1<Lifecycle.Event, Unit>() { // from class: androidx.compose.material3.TouchExplorationStateProvider_androidKt$touchExplorationState$1$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Lifecycle.Event event) {
                    FlutterError(event);
                    return Unit.INSTANCE;
                }

                public final void FlutterError(Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_RESUME) {
                        Listener listener2 = listener;
                        AccessibilityManager accessibilityManager2 = accessibilityManager;
                        listener2.IsEnabledMessage(accessibilityManager2.isEnabled());
                        listener2.ColorUtilsCompanion(accessibilityManager2.isTouchExplorationEnabled());
                        accessibilityManager2.addTouchExplorationStateChangeListener(listener2);
                        accessibilityManager2.addAccessibilityStateChangeListener(listener2);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            };
            composer.FlutterError(objICustomTabsCallback_Parcel3);
        }
        Function1 function1 = (Function1) objICustomTabsCallback_Parcel3;
        composer.Messages_gKt();
        composer.IsEnabledMessage(-1014858321);
        boolean zIsEnabledMessage2 = composer.IsEnabledMessage(accessibilityManager);
        Object objICustomTabsCallback_Parcel4 = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessage2 || objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel4 = (Function0) new Function0<Unit>() { // from class: androidx.compose.material3.TouchExplorationStateProvider_androidKt$touchExplorationState$2$1
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    FlutterError();
                    return Unit.INSTANCE;
                }

                public final void FlutterError() {
                    Listener listener2 = listener;
                    AccessibilityManager accessibilityManager2 = accessibilityManager;
                    accessibilityManager2.removeTouchExplorationStateChangeListener(listener2);
                    accessibilityManager2.removeAccessibilityStateChangeListener(listener2);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            };
            composer.FlutterError(objICustomTabsCallback_Parcel4);
        }
        composer.Messages_gKt();
        FlutterError(lifecycle, function1, (Function0) objICustomTabsCallback_Parcel4, composer, 0, 0);
        composer.Messages_gKt();
        return listener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FlutterError(final Lifecycle lifecycle, Function1<? super Lifecycle.Event, Unit> function1, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Composer composerFlutterError = composer.FlutterError(-1703772404);
        if ((Integer.MIN_VALUE & i2) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerFlutterError.IsEnabledMessage(lifecycle) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function1) ? 32 : 16;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage((Object) function0) ? 256 : 128;
        }
        if ((i3 & 147) != 146 || !composerFlutterError.ICustomTabsServiceDefault()) {
            if (i4 != 0) {
                function1 = new Function1<Lifecycle.Event, Unit>() { // from class: androidx.compose.material3.TouchExplorationStateProvider_androidKt$ObserveState$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* bridge */ /* synthetic */ Unit invoke(Lifecycle.Event event) {
                        return Unit.INSTANCE;
                    }
                };
            }
            if (i5 != 0) {
                function0 = new Function0<Unit>() { // from class: androidx.compose.material3.TouchExplorationStateProvider_androidKt$ObserveState$2
                    @Override // kotlin.jvm.functions.Function0
                    public final /* bridge */ /* synthetic */ Unit invoke() {
                        return Unit.INSTANCE;
                    }
                };
            }
            composerFlutterError.IsEnabledMessage(-1018043936);
            boolean z = (i3 & 112) == 32;
            boolean zIsEnabledMessage = composerFlutterError.IsEnabledMessage(lifecycle);
            boolean z2 = (i3 & 896) == 256;
            TouchExplorationStateProvider_androidKt$ObserveState$3$1 touchExplorationStateProvider_androidKt$ObserveState$3$1ICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((z | zIsEnabledMessage | z2) || touchExplorationStateProvider_androidKt$ObserveState$3$1ICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                touchExplorationStateProvider_androidKt$ObserveState$3$1ICustomTabsCallback_Parcel = new TouchExplorationStateProvider_androidKt$ObserveState$3$1(lifecycle, function1, function0);
                composerFlutterError.FlutterError(touchExplorationStateProvider_androidKt$ObserveState$3$1ICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            EffectsKt.IsEnabledMessageCompanion(lifecycle, (Function1) touchExplorationStateProvider_androidKt$ObserveState$3$1ICustomTabsCallback_Parcel, composerFlutterError);
            CompositionTracer compositionTracer = ComposerKt.FlutterError;
            if (compositionTracer != null) {
                compositionTracer.ColorUtilsCompanion();
            }
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        final Function1<? super Lifecycle.Event, Unit> function12 = function1;
        final Function0<Unit> function02 = function0;
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TouchExplorationStateProvider_androidKt$ObserveState$4
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    TouchExplorationStateProvider_androidKt.FlutterError(lifecycle, function12, function02, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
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
