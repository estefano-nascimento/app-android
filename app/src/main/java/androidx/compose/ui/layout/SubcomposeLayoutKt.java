package androidx.compose.ui.layout;

import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionTracer;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.Constraints;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000A\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0001\u001a6\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u001d\u0010\u0007\u001a\u0019\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0002\b\fH\u0007¢\u0006\u0002\u0010\r\u001a>\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u001d\u0010\u0007\u001a\u0019\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0002\b\fH\u0007¢\u0006\u0002\u0010\u0010\u001a\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006\u0015"}, d2 = {"ReusedSlotId", "androidx/compose/ui/layout/SubcomposeLayoutKt$ReusedSlotId$1", "Landroidx/compose/ui/layout/SubcomposeLayoutKt$ReusedSlotId$1;", "SubcomposeLayout", "", "modifier", "Landroidx/compose/ui/Modifier;", "measurePolicy", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "state", "Landroidx/compose/ui/layout/SubcomposeLayoutState;", "(Landroidx/compose/ui/layout/SubcomposeLayoutState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "SubcomposeSlotReusePolicy", "Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;", "maxSlotsToRetainForReuse", "", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SubcomposeLayoutKt {
    private static final SubcomposeLayoutKt$ReusedSlotId$1 FlutterError = new Object() { // from class: androidx.compose.ui.layout.SubcomposeLayoutKt$ReusedSlotId$1
        public final String toString() {
            return "ReusedSlotId";
        }
    };

    public static final void IsEnabledMessage(final Modifier modifier, final Function2<? super SubcomposeMeasureScope, ? super Constraints, ? extends MeasureResult> function2, Composer composer, final int i, final int i2) {
        int i3;
        Composer composerFlutterError = composer.FlutterError(-1298353104);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function2) ? 32 : 16;
        }
        if ((i3 & 91) != 18 || !composerFlutterError.ICustomTabsServiceDefault()) {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            composerFlutterError.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = new SubcomposeLayoutState();
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            int i5 = i3 << 3;
            FlutterError((SubcomposeLayoutState) objICustomTabsCallback_Parcel, modifier, function2, composerFlutterError, (i5 & 112) | 8 | (i5 & 896), 0);
            CompositionTracer compositionTracer = ComposerKt.FlutterError;
            if (compositionTracer != null) {
                compositionTracer.ColorUtilsCompanion();
            }
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    SubcomposeLayoutKt.IsEnabledMessage(modifier, function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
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

    public static final void FlutterError(final SubcomposeLayoutState subcomposeLayoutState, Modifier modifier, final Function2<? super SubcomposeMeasureScope, ? super Constraints, ? extends MeasureResult> function2, Composer composer, final int i, final int i2) {
        Composer composerFlutterError = composer.FlutterError(-511989831);
        if ((i2 & 2) != 0) {
            modifier = Modifier.INSTANCE;
        }
        final Modifier modifier2 = modifier;
        int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
        CompositionContext compositionContextColorUtils = ComposablesKt.ColorUtils(composerFlutterError);
        Modifier modifierIsEnabledMessage = ComposedModifierKt.IsEnabledMessage(composerFlutterError, modifier2);
        CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
        LayoutNode.Companion companion = LayoutNode.ColorUtils;
        final Function0<LayoutNode> function0ColorUtils = LayoutNode.Companion.ColorUtils();
        composerFlutterError.IsEnabledMessage(1405779621);
        if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
            ComposablesKt.IsEnabledMessageCompanion();
        }
        composerFlutterError.ICustomTabsServiceStubProxy();
        if (composerFlutterError.getICustomTabsCallbackStub()) {
            composerFlutterError.IsEnabledMessage((Function0) new Function0<LayoutNode>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$$inlined$ReusableComposeNode$1
                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function0
                public final LayoutNode invoke() {
                    return function0ColorUtils.invoke();
                }

                {
                    super(0);
                }
            });
        } else {
            composerFlutterError.IEngagementSignalsCallback();
        }
        Composer composerColorUtils = Updater.ColorUtils(composerFlutterError);
        Updater.ColorUtilsCompanion(composerColorUtils, subcomposeLayoutState, subcomposeLayoutState.ColorUtilsCompanion());
        Updater.ColorUtilsCompanion(composerColorUtils, compositionContextColorUtils, subcomposeLayoutState.ColorUtils());
        Updater.ColorUtilsCompanion(composerColorUtils, function2, subcomposeLayoutState.IsEnabledMessage());
        ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
        Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
        ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
        Updater.ColorUtilsCompanion(composerColorUtils, modifierIsEnabledMessage, ComposeUiNode.Companion.WakelockPlusApi());
        ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
        Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
        if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
            composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
            composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
        }
        composerFlutterError.ToggleMessageCompanion();
        composerFlutterError.Messages_gKt();
        if (!composerFlutterError.ICustomTabsServiceDefault()) {
            EffectsKt.ColorUtils(new Function0<Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$4
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    IsEnabledMessageCompanion();
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion() {
                    LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = subcomposeLayoutState.ColorUtilsCompanion;
                    if (layoutNodeSubcompositionsState == null) {
                        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout".toString());
                    }
                    MutableVector<LayoutNode> mutableVector = layoutNodeSubcompositionsState.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion.FlutterError;
                    MutableVector.MutableVectorList mutableVectorList = mutableVector.ColorUtilsCompanion;
                    if (mutableVectorList == null) {
                        mutableVectorList = new MutableVector.MutableVectorList(mutableVector);
                        mutableVector.ColorUtilsCompanion = mutableVectorList;
                    }
                    if (layoutNodeSubcompositionsState.WakelockPlusApiCompanionExternalSyntheticLambda0 != mutableVectorList.size()) {
                        Iterator<Map.Entry<LayoutNode, LayoutNodeSubcompositionsState.NodeState>> it = layoutNodeSubcompositionsState.IsEnabledMessageCompanion.entrySet().iterator();
                        while (it.hasNext()) {
                            it.next().getValue().IsEnabledMessage = true;
                        }
                        if (layoutNodeSubcompositionsState.WakelockPlusApiCompanioncodec2.ICustomTabsCallback.ArtificialStackFrames) {
                            return;
                        }
                        LayoutNode.IsEnabledMessage(layoutNodeSubcompositionsState.WakelockPlusApiCompanioncodec2, false, false, 3);
                    }
                }

                {
                    super(0);
                }
            }, composerFlutterError);
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$5
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    SubcomposeLayoutKt.FlutterError(subcomposeLayoutState, modifier2, function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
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
