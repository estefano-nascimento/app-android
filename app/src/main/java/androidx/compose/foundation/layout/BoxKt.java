package androidx.compose.foundation.layout;

import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007¢\u0006\u0002\u0010\u0012\u001aJ\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000f0\u0017¢\u0006\u0002\b\u0019¢\u0006\u0002\b\u001aH\u0087\b¢\u0006\u0002\u0010\u001b\u001a\u001d\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000bH\u0001¢\u0006\u0002\u0010\u001e\u001a<\u0010\u001f\u001a\u00020\u000f*\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u001d\u001a\u00020\u0014H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0002\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u0018\u0010\n\u001a\u00020\u000b*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006)"}, d2 = {"DefaultBoxMeasurePolicy", "Landroidx/compose/ui/layout/MeasurePolicy;", "EmptyBoxMeasurePolicy", "getEmptyBoxMeasurePolicy", "()Landroidx/compose/ui/layout/MeasurePolicy;", "boxChildDataNode", "Landroidx/compose/foundation/layout/BoxChildDataNode;", "Landroidx/compose/ui/layout/Measurable;", "getBoxChildDataNode", "(Landroidx/compose/ui/layout/Measurable;)Landroidx/compose/foundation/layout/BoxChildDataNode;", "matchesParentSize", "", "getMatchesParentSize", "(Landroidx/compose/ui/layout/Measurable;)Z", "Box", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "contentAlignment", "Landroidx/compose/ui/Alignment;", "propagateMinConstraints", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "rememberBoxMeasurePolicy", "alignment", "(Landroidx/compose/ui/Alignment;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;", "placeInBox", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "placeable", "Landroidx/compose/ui/layout/Placeable;", "measurable", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "boxWidth", "", "boxHeight", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BoxKt {
    private static final MeasurePolicy ColorUtils;
    private static final MeasurePolicy FlutterError;

    public static final MeasurePolicy ColorUtilsCompanion(Alignment alignment, boolean z, Composer composer) {
        MeasurePolicy measurePolicy;
        composer.IsEnabledMessage(56522820);
        Alignment.Companion companion = Alignment.INSTANCE;
        if (!Intrinsics.areEqual(alignment, Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0()) || z) {
            composer.IsEnabledMessage(511388516);
            boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(alignment);
            boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(Boolean.valueOf(z));
            Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = new BoxMeasurePolicy(alignment, z);
                composer.FlutterError(objICustomTabsCallback_Parcel);
            }
            composer.Messages_gKt();
            measurePolicy = (MeasurePolicy) objICustomTabsCallback_Parcel;
        } else {
            measurePolicy = FlutterError;
        }
        composer.Messages_gKt();
        return measurePolicy;
    }

    static {
        Alignment.Companion companion = Alignment.INSTANCE;
        FlutterError = new BoxMeasurePolicy(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false);
        ColorUtils = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.BoxKt$EmptyBoxMeasurePolicy$1
            @Override // androidx.compose.ui.layout.MeasurePolicy
            public final MeasureResult IsEnabledMessage(MeasureScope measureScope, List<? extends Measurable> list, long j) {
                return measureScope.IsEnabledMessage(Constraints.WakelockPlusApi(j), Constraints.ToggleMessage(j), MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.BoxKt$EmptyBoxMeasurePolicy$1.1
                    public final void IsEnabledMessage(Placeable.PlacementScope placementScope) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                        IsEnabledMessage(placementScope);
                        return Unit.INSTANCE;
                    }
                });
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            public final /* synthetic */ int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
                return MeasurePolicy.CC.FlutterError(this, intrinsicMeasureScope, list, i);
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            public final /* synthetic */ int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
                return MeasurePolicy.CC.IsEnabledMessageCompanion(this, intrinsicMeasureScope, list, i);
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            public final /* synthetic */ int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
                return MeasurePolicy.CC.ColorUtilsCompanion(this, intrinsicMeasureScope, list, i);
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            public final /* synthetic */ int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
                return MeasurePolicy.CC.IsEnabledMessage(this, intrinsicMeasureScope, list, i);
            }
        };
    }

    public static final void ColorUtilsCompanion(final Modifier modifier, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(-211209833);
        if ((i & 14) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) != 2 || !composerFlutterError.ICustomTabsServiceDefault()) {
            MeasurePolicy measurePolicy = ColorUtils;
            composerFlutterError.IsEnabledMessage(544976794);
            int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
            Modifier modifierIsEnabledMessage = ComposedModifierKt.IsEnabledMessage(composerFlutterError, modifier);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion = ComposeUiNode.IsEnabledMessage;
            final Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            composerFlutterError.IsEnabledMessage(1405779621);
            if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                ComposablesKt.IsEnabledMessageCompanion();
            }
            composerFlutterError.ICustomTabsServiceStubProxy();
            if (composerFlutterError.ICustomTabsCallbackDefault()) {
                composerFlutterError.IsEnabledMessage((Function0) new Function0<ComposeUiNode>() { // from class: androidx.compose.foundation.layout.BoxKt$Box$$inlined$Layout$1
                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.ComposeUiNode, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function0
                    public final ComposeUiNode invoke() {
                        return function0IsEnabledMessageCompanion.invoke();
                    }

                    {
                        super(0);
                    }
                });
            } else {
                composerFlutterError.IEngagementSignalsCallback();
            }
            Composer composerColorUtils = Updater.ColorUtils(composerFlutterError);
            ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicy, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, modifierIsEnabledMessage, ComposeUiNode.Companion.WakelockPlusApi());
            ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils.ICustomTabsCallbackDefault() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
            }
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.BoxKt$Box$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    BoxKt.ColorUtilsCompanion(modifier, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    public static final /* synthetic */ boolean FlutterError(Measurable measurable) {
        Object objFlutterError = measurable.getICustomTabsServiceDefault();
        BoxChildDataNode boxChildDataNode = objFlutterError instanceof BoxChildDataNode ? (BoxChildDataNode) objFlutterError : null;
        if (boxChildDataNode != null) {
            return boxChildDataNode.FlutterError;
        }
        return false;
    }

    public static final /* synthetic */ void FlutterError(Placeable.PlacementScope placementScope, Placeable placeable, Measurable measurable, LayoutDirection layoutDirection, int i, int i2, Alignment alignment) {
        Alignment alignment2;
        Object objFlutterError = measurable.getICustomTabsServiceDefault();
        BoxChildDataNode boxChildDataNode = objFlutterError instanceof BoxChildDataNode ? (BoxChildDataNode) objFlutterError : null;
        Placeable.PlacementScope.IsEnabledMessage(placeable, ((boxChildDataNode == null || (alignment2 = boxChildDataNode.IsEnabledMessage) == null) ? alignment : alignment2).FlutterError(IntSizeKt.FlutterError(placeable.Messages_gKt, placeable.IsEnabledMessage), IntSizeKt.FlutterError(i, i2), layoutDirection), 0.0f);
    }
}
