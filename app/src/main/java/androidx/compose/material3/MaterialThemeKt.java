package androidx.compose.material3;

import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material.ripple.RippleAlpha;
import androidx.compose.material.ripple.RippleKt;
import androidx.compose.material.ripple.RippleThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a>\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00050\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0002\u0010\u000f\u001a\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010\u0012\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"DefaultRippleAlpha", "Landroidx/compose/material/ripple/RippleAlpha;", "TextSelectionBackgroundOpacity", "", "MaterialTheme", "", "colorScheme", "Landroidx/compose/material3/ColorScheme;", "shapes", "Landroidx/compose/material3/Shapes;", "typography", "Landroidx/compose/material3/Typography;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/material3/Shapes;Landroidx/compose/material3/Typography;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "rememberTextSelectionColors", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/text/selection/TextSelectionColors;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MaterialThemeKt {
    private static final RippleAlpha IsEnabledMessageCompanion = new RippleAlpha(0.16f, 0.12f, 0.08f, 0.12f);

    public static final void ColorUtilsCompanion(ColorScheme colorScheme, Shapes shapes, Typography typography, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        final ColorScheme colorSchemeFlutterError;
        int i3;
        Shapes shapes2;
        Typography typography2;
        Shapes shapesColorUtils;
        Shapes shapes3;
        Typography typographyIsEnabledMessageCompanion;
        final Typography typography3;
        final Shapes shapes4;
        final Typography typography4;
        int i4;
        Composer composerFlutterError = composer.FlutterError(-2127166334);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                colorSchemeFlutterError = colorScheme;
                if (composerFlutterError.IsEnabledMessageCompanion(colorSchemeFlutterError)) {
                    i4 = 4;
                }
                i3 = i4 | i;
            } else {
                colorSchemeFlutterError = colorScheme;
            }
            i4 = 2;
            i3 = i4 | i;
        } else {
            colorSchemeFlutterError = colorScheme;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                shapes2 = shapes;
                int i5 = composerFlutterError.IsEnabledMessageCompanion(shapes2) ? 32 : 16;
                i3 |= i5;
            } else {
                shapes2 = shapes;
            }
            i3 |= i5;
        } else {
            shapes2 = shapes;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                typography2 = typography;
                int i6 = composerFlutterError.IsEnabledMessageCompanion(typography2) ? 256 : 128;
                i3 |= i6;
            } else {
                typography2 = typography;
            }
            i3 |= i6;
        } else {
            typography2 = typography;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function2) ? 2048 : 1024;
        }
        if ((i3 & 1171) != 1170 || !composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStubProxy();
            if ((i & 1) == 0 || composerFlutterError._CREATION()) {
                if ((i2 & 1) != 0) {
                    MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                    colorSchemeFlutterError = MaterialTheme.FlutterError(composerFlutterError);
                }
                if ((i2 & 2) != 0) {
                    MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
                    shapesColorUtils = MaterialTheme.ColorUtils(composerFlutterError);
                } else {
                    shapesColorUtils = shapes2;
                }
                if ((i2 & 4) != 0) {
                    MaterialTheme materialTheme3 = MaterialTheme.INSTANCE;
                    typographyIsEnabledMessageCompanion = MaterialTheme.IsEnabledMessageCompanion(composerFlutterError);
                    shapes3 = shapesColorUtils;
                    typography3 = typographyIsEnabledMessageCompanion;
                } else {
                    shapes3 = shapesColorUtils;
                    typography3 = typography2;
                }
            } else {
                composerFlutterError.ICustomTabsCallbackStub();
                if ((i2 & 4) != 0) {
                    shapesColorUtils = shapes2;
                    typographyIsEnabledMessageCompanion = typography2;
                    shapes3 = shapesColorUtils;
                    typography3 = typographyIsEnabledMessageCompanion;
                } else {
                    shapes3 = shapes2;
                    typography3 = typography2;
                }
            }
            composerFlutterError.ColorUtilsCompanion();
            Indication indicationIsEnabledMessageCompanion = RippleKt.IsEnabledMessageCompanion(false, 0.0f, 0L, composerFlutterError, 0, 7);
            composerFlutterError.IsEnabledMessage(1866455512);
            long iNotificationSideChannel_Parcel = colorSchemeFlutterError.getINotificationSideChannel_Parcel();
            composerFlutterError.IsEnabledMessage(-314518050);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(iNotificationSideChannel_Parcel);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = new TextSelectionColors(iNotificationSideChannel_Parcel, Color.FlutterError(iNotificationSideChannel_Parcel, 0.4f), null);
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
            CompositionLocalKt.IsEnabledMessageCompanion((ProvidedValue<?>[]) new ProvidedValue[]{new ProvidedValue(ColorSchemeKt.IsEnabledMessageCompanion(), colorSchemeFlutterError, true), new ProvidedValue(IndicationKt.IsEnabledMessageCompanion(), indicationIsEnabledMessageCompanion, true), new ProvidedValue(RippleThemeKt.IsEnabledMessageCompanion(), MaterialRippleTheme.INSTANCE, true), new ProvidedValue(ShapesKt.IsEnabledMessage(), shapes3, true), new ProvidedValue(TextSelectionColorsKt.ColorUtils(), (TextSelectionColors) objICustomTabsCallback_Parcel, true), new ProvidedValue(TypographyKt.ColorUtilsCompanion(), typography3, true)}, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -1066563262, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.MaterialThemeKt$MaterialTheme$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    ColorUtils(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtils(Composer composer2, int i7) {
                    if ((i7 & 3) == 2 && composer2.ICustomTabsServiceDefault()) {
                        composer2.ICustomTabsCallbackStub();
                    } else {
                        TextKt.IsEnabledMessageCompanion(typography3.getIsEnabledMessage(), function2, composer2, 0);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            }), composerFlutterError, 48);
            shapes4 = shapes3;
            typography4 = typography3;
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
            shapes4 = shapes2;
            typography4 = typography2;
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.MaterialThemeKt$MaterialTheme$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    MaterialThemeKt.ColorUtilsCompanion(colorSchemeFlutterError, shapes4, typography4, function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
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
