package com.adobe.marketing.mobile.aepcomposeui.components;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepButton;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepText;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010\b\u001a\r\u0010\t\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"AepButton", "", "model", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepButton;", "onClick", "Lkotlin/Function0;", "buttonStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "(Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepButton;Lkotlin/jvm/functions/Function0;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;Landroidx/compose/runtime/Composer;II)V", "AepButtonComposablePreview", "(Landroidx/compose/runtime/Composer;I)V", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class AepButtonKt {
    /* JADX WARN: Removed duplicated region for block: B:44:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void AepButton(final com.adobe.marketing.mobile.aepcomposeui.uimodels.AepButton r18, final kotlin.jvm.functions.Function0<kotlin.Unit> r19, com.adobe.marketing.mobile.aepcomposeui.style.AepButtonStyle r20, androidx.compose.runtime.Composer r21, final int r22, final int r23) {
        /*
            Method dump skipped, instruction units count: 359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.aepcomposeui.components.AepButtonKt.AepButton(com.adobe.marketing.mobile.aepcomposeui.uimodels.AepButton, kotlin.jvm.functions.Function0, com.adobe.marketing.mobile.aepcomposeui.style.AepButtonStyle, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void AepButtonComposablePreview(Composer composer, final int i) {
        Composer composerFlutterError = composer.FlutterError(955666701);
        if (i != 0 || !composerFlutterError.ICustomTabsServiceDefault()) {
            AepButton(new AepButton("button1", "https://www.adobe.com", new AepText("Click Me")), new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepButtonKt.AepButtonComposablePreview.1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public final /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            }, null, composerFlutterError, 48, 4);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepButtonKt.AepButtonComposablePreview.2
                public final void invoke(Composer composer2, int i2) {
                    AepButtonKt.AepButtonComposablePreview(composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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
