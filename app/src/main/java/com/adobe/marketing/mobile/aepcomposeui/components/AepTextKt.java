package com.adobe.marketing.mobile.aepcomposeui.components;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepText;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"AepText", "", "model", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;", "textStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "(Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;Landroidx/compose/runtime/Composer;II)V", "AepTextComposablePreview", "(Landroidx/compose/runtime/Composer;I)V", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class AepTextKt {
    /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void AepText(final com.adobe.marketing.mobile.aepcomposeui.uimodels.AepText r39, com.adobe.marketing.mobile.aepcomposeui.style.AepTextStyle r40, androidx.compose.runtime.Composer r41, final int r42, final int r43) {
        /*
            Method dump skipped, instruction units count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.aepcomposeui.components.AepTextKt.AepText(com.adobe.marketing.mobile.aepcomposeui.uimodels.AepText, com.adobe.marketing.mobile.aepcomposeui.style.AepTextStyle, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void AepTextComposablePreview(Composer composer, final int i) {
        Composer composerFlutterError = composer.FlutterError(1609124717);
        if (i != 0 || !composerFlutterError.ICustomTabsServiceDefault()) {
            Modifier modifierIsEnabledMessage = PaddingKt.IsEnabledMessage(ScrollKt.IsEnabledMessage(Modifier.INSTANCE, ScrollKt.ColorUtilsCompanion(composerFlutterError), false, null, true, true), Dp.FlutterError(16.0f));
            composerFlutterError.IsEnabledMessage(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical verticalWakelockPlusApi = Arrangement.WakelockPlusApi();
            Alignment.Companion companion = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColorUtilsCompanion = ColumnKt.ColorUtilsCompanion(verticalWakelockPlusApi, Alignment.Companion.ArtificialStackFrames(), composerFlutterError);
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierIsEnabledMessage);
            if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                ComposablesKt.IsEnabledMessageCompanion();
            }
            composerFlutterError.ICustomTabsServiceStubProxy();
            if (composerFlutterError.getICustomTabsCallbackStub()) {
                composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
            } else {
                composerFlutterError.IEngagementSignalsCallback();
            }
            Composer composerColorUtils = Updater.ColorUtils(composerFlutterError);
            ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
            }
            function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            composerFlutterError.IsEnabledMessage(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            AepText(new AepText("Basic Text"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Red Text"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Green Text"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Blue Text"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Invalid Color"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Left Aligned"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Center Aligned"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Right Aligned"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Invalid Alignment"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Large Text"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Small Text"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Bold Text"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Italic Text"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Bold Italic Text"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Complex Styling"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Empty String"), null, composerFlutterError, 0, 2);
            AepText(new AepText(StringsKt.repeat("Very Long Text ", 20)), null, composerFlutterError, 0, 2);
            AepText(new AepText("Special Characters: !@#$%^&*()_+{}[]|\\:;\"'<>,.?/"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Multi\nLine\nText"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Null Color"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Null Alignment"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Null Font"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Tiny Text"), null, composerFlutterError, 0, 2);
            AepText(new AepText("Huge Text"), null, composerFlutterError, 0, 2);
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepTextKt.AepTextComposablePreview.2
                public final void invoke(Composer composer2, int i2) {
                    AepTextKt.AepTextComposablePreview(composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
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
