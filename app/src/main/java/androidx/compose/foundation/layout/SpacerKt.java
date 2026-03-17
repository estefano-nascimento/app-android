package androidx.compose.foundation.layout;

import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/Modifier;", "p0", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SpacerKt {
    public static final void IsEnabledMessageCompanion(Modifier modifier, Composer composer) {
        composer.IsEnabledMessage(-72882467);
        SpacerMeasurePolicy spacerMeasurePolicy = SpacerMeasurePolicy.INSTANCE;
        composer.IsEnabledMessage(544976794);
        int iFlutterError = ComposablesKt.FlutterError(composer);
        Modifier modifierIsEnabledMessage = ComposedModifierKt.IsEnabledMessage(composer, modifier);
        CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composer.CoroutineDebuggingKt();
        ComposeUiNode.Companion companion = ComposeUiNode.IsEnabledMessage;
        final Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
        composer.IsEnabledMessage(1405779621);
        if (!(composer.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
            ComposablesKt.IsEnabledMessageCompanion();
        }
        composer.ICustomTabsServiceStubProxy();
        if (composer.getICustomTabsCallbackStub()) {
            composer.IsEnabledMessage((Function0) new Function0<ComposeUiNode>() { // from class: androidx.compose.foundation.layout.SpacerKt$Spacer$$inlined$Layout$1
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
            composer.IEngagementSignalsCallback();
        }
        Composer composerColorUtils = Updater.ColorUtils(composer);
        ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
        Updater.ColorUtilsCompanion(composerColorUtils, spacerMeasurePolicy, ComposeUiNode.Companion.ColorUtilsCompanion());
        ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
        Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
        ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
        Updater.ColorUtilsCompanion(composerColorUtils, modifierIsEnabledMessage, ComposeUiNode.Companion.WakelockPlusApi());
        ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
        Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
        if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
            composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
            composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
        }
        composer.ToggleMessageCompanion();
        composer.Messages_gKt();
        composer.Messages_gKt();
        composer.Messages_gKt();
    }
}
