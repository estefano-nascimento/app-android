package com.adobe.marketing.mobile.aepcomposeui.components;

import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionTracer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.res.PainterResources_androidKt;
import com.adobe.marketing.mobile.aepcomposeui.style.AepIconStyle;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepIcon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"AepIcon", "", "model", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;", "iconStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "(Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;Landroidx/compose/runtime/Composer;II)V", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class AepIconKt {
    public static final void AepIcon(final AepIcon aepIcon, final AepIconStyle aepIconStyle, Composer composer, final int i, final int i2) throws XmlPullParserException {
        int i3;
        long j;
        Intrinsics.checkNotNullParameter(aepIcon, "");
        Composer composerFlutterError = composer.FlutterError(-1204372467);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerFlutterError.IsEnabledMessageCompanion(aepIcon) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 16;
        }
        if (i4 != 2 || (i3 & 91) != 18 || !composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStubProxy();
            if ((i & 1) != 0 && !composerFlutterError._CREATION()) {
                composerFlutterError.ICustomTabsCallbackStub();
            } else if (i4 != 0) {
                aepIconStyle = new AepIconStyle(null, null, null, 7, null);
            }
            composerFlutterError.ColorUtilsCompanion();
            Painter painterColorUtilsCompanion = PainterResources_androidKt.ColorUtilsCompanion(aepIcon.getDrawableId(), composerFlutterError);
            String contentDescription = aepIconStyle.getContentDescription();
            Modifier.Companion modifier = aepIconStyle.getModifier();
            if (modifier == null) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            Color tint = aepIconStyle.getTint();
            composerFlutterError.IsEnabledMessage(-858423286);
            if (tint == null) {
                j = ((Color) composerFlutterError.IsEnabledMessage((CompositionLocal) ContentColorKt.ColorUtils())).Messages_gKt;
            } else {
                j = tint.Messages_gKt;
            }
            composerFlutterError.Messages_gKt();
            IconKt.IsEnabledMessageCompanion(painterColorUtilsCompanion, contentDescription, modifier2, j, composerFlutterError, 8, 0);
            CompositionTracer compositionTracer = ComposerKt.FlutterError;
            if (compositionTracer != null) {
                compositionTracer.ColorUtilsCompanion();
            }
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepIconKt.AepIcon.1
                public final void invoke(Composer composer2, int i5) throws XmlPullParserException {
                    AepIconKt.AepIcon(aepIcon, aepIconStyle, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) throws XmlPullParserException {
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
