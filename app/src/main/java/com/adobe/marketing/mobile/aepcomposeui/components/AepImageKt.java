package com.adobe.marketing.mobile.aepcomposeui.components;

import androidx.compose.foundation.ImageKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import com.adobe.marketing.mobile.aepcomposeui.style.AepImageStyle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"AepImage", "", "content", "Landroidx/compose/ui/graphics/painter/Painter;", "imageStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "(Landroidx/compose/ui/graphics/painter/Painter;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;Landroidx/compose/runtime/Composer;II)V", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class AepImageKt {
    public static final void AepImage(final Painter painter, AepImageStyle aepImageStyle, Composer composer, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(painter, "");
        Composer composerFlutterError = composer.FlutterError(622291675);
        final AepImageStyle aepImageStyle2 = (i2 & 2) != 0 ? new AepImageStyle(null, null, null, null, null, null, 63, null) : aepImageStyle;
        String contentDescription = aepImageStyle2.getContentDescription();
        if (contentDescription == null) {
            contentDescription = "";
        }
        Modifier.Companion modifier = aepImageStyle2.getModifier();
        if (modifier == null) {
            modifier = Modifier.INSTANCE;
        }
        Modifier modifier2 = modifier;
        Alignment alignment = aepImageStyle2.getAlignment();
        if (alignment == null) {
            Alignment.Companion companion = Alignment.INSTANCE;
            alignment = Alignment.Companion.IsEnabledMessageCompanion();
        }
        Alignment alignment2 = alignment;
        ContentScale contentScale = aepImageStyle2.getContentScale();
        if (contentScale == null) {
            ContentScale.Companion companion2 = ContentScale.INSTANCE;
            contentScale = ContentScale.Companion.ColorUtilsCompanion();
        }
        ContentScale contentScale2 = contentScale;
        Float alpha = aepImageStyle2.getAlpha();
        ImageKt.IsEnabledMessage(painter, contentDescription, modifier2, alignment2, contentScale2, alpha != null ? alpha.floatValue() : 1.0f, aepImageStyle2.getColorFilter(), composerFlutterError, 8, 0);
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepImageKt.AepImage.1
                public final void invoke(Composer composer2, int i3) {
                    AepImageKt.AepImage(painter, aepImageStyle2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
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
