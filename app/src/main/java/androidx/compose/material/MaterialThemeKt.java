package androidx.compose.material;

import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material.ripple.RippleKt;
import androidx.compose.material.ripple.RippleThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionTracer;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.text.TextStyle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a>\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"MaterialTheme", "", "colors", "Landroidx/compose/material/Colors;", "typography", "Landroidx/compose/material/Typography;", "shapes", "Landroidx/compose/material/Shapes;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/material/Colors;Landroidx/compose/material/Typography;Landroidx/compose/material/Shapes;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "material_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MaterialThemeKt {
    public static final void ColorUtilsCompanion(Colors colors, Typography typography, Shapes shapes, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        final Colors colorsFlutterError;
        int i3;
        Typography typography2;
        Shapes shapes2;
        Typography typographyColorUtilsCompanion;
        final Typography typography3;
        Shapes shapesIsEnabledMessage;
        Shapes shapes3;
        final Typography typography4;
        final Shapes shapes4;
        int i4;
        Composer composerFlutterError = composer.FlutterError(-891417079);
        if ((i & 14) == 0) {
            if ((i2 & 1) == 0) {
                colorsFlutterError = colors;
                if (composerFlutterError.IsEnabledMessageCompanion(colorsFlutterError)) {
                    i4 = 4;
                }
                i3 = i4 | i;
            } else {
                colorsFlutterError = colors;
            }
            i4 = 2;
            i3 = i4 | i;
        } else {
            colorsFlutterError = colors;
            i3 = i;
        }
        if ((i & 112) == 0) {
            if ((i2 & 2) == 0) {
                typography2 = typography;
                int i5 = composerFlutterError.IsEnabledMessageCompanion(typography2) ? 32 : 16;
                i3 |= i5;
            } else {
                typography2 = typography;
            }
            i3 |= i5;
        } else {
            typography2 = typography;
        }
        if ((i & 896) == 0) {
            if ((i2 & 4) == 0) {
                shapes2 = shapes;
                int i6 = composerFlutterError.IsEnabledMessageCompanion(shapes2) ? 256 : 128;
                i3 |= i6;
            } else {
                shapes2 = shapes;
            }
            i3 |= i6;
        } else {
            shapes2 = shapes;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function2) ? 2048 : 1024;
        }
        if ((i3 & 5851) != 1170 || !composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStubProxy();
            if ((i & 1) == 0 || composerFlutterError._CREATION()) {
                if ((i2 & 1) != 0) {
                    MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                    colorsFlutterError = MaterialTheme.FlutterError(composerFlutterError);
                }
                if ((i2 & 2) != 0) {
                    MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
                    typographyColorUtilsCompanion = MaterialTheme.ColorUtilsCompanion(composerFlutterError);
                } else {
                    typographyColorUtilsCompanion = typography2;
                }
                if ((i2 & 4) != 0) {
                    MaterialTheme materialTheme3 = MaterialTheme.INSTANCE;
                    shapesIsEnabledMessage = MaterialTheme.IsEnabledMessage(composerFlutterError);
                    typography3 = typographyColorUtilsCompanion;
                    shapes3 = shapesIsEnabledMessage;
                } else {
                    typography3 = typographyColorUtilsCompanion;
                    shapes3 = shapes2;
                }
            } else {
                composerFlutterError.ICustomTabsCallbackStub();
                if ((i2 & 4) != 0) {
                    typographyColorUtilsCompanion = typography2;
                    shapesIsEnabledMessage = shapes2;
                    typography3 = typographyColorUtilsCompanion;
                    shapes3 = shapesIsEnabledMessage;
                } else {
                    typography3 = typography2;
                    shapes3 = shapes2;
                }
            }
            composerFlutterError.ColorUtilsCompanion();
            composerFlutterError.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = Colors.FlutterError(colorsFlutterError);
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            Colors colors2 = (Colors) objICustomTabsCallback_Parcel;
            ColorsKt.ColorUtilsCompanion(colors2, colorsFlutterError);
            Indication indicationIsEnabledMessageCompanion = RippleKt.IsEnabledMessageCompanion(false, 0.0f, 0L, composerFlutterError, 0, 7);
            TextSelectionColors textSelectionColorsColorUtils = MaterialTextSelectionColorsKt.ColorUtils(colors2, composerFlutterError);
            ProvidedValue providedValue = new ProvidedValue(ColorsKt.FlutterError(), colors2, true);
            ProvidableCompositionLocal<Float> providableCompositionLocalFlutterError = ContentAlphaKt.FlutterError();
            ContentAlpha contentAlpha = ContentAlpha.INSTANCE;
            CompositionLocalKt.IsEnabledMessageCompanion((ProvidedValue<?>[]) new ProvidedValue[]{providedValue, new ProvidedValue(providableCompositionLocalFlutterError, Float.valueOf(ContentAlpha.ColorUtils(composerFlutterError)), true), new ProvidedValue(IndicationKt.IsEnabledMessageCompanion(), indicationIsEnabledMessageCompanion, true), new ProvidedValue(RippleThemeKt.IsEnabledMessageCompanion(), MaterialRippleTheme.INSTANCE, true), new ProvidedValue(ShapesKt.FlutterError(), shapes3, true), new ProvidedValue(TextSelectionColorsKt.ColorUtils(), textSelectionColorsColorUtils, true), new ProvidedValue(TypographyKt.ColorUtils(), typography3, true)}, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -1740102967, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MaterialThemeKt$MaterialTheme$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    FlutterError(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void FlutterError(Composer composer2, int i7) {
                    if ((i7 & 11) == 2 && composer2.ICustomTabsServiceDefault()) {
                        composer2.ICustomTabsCallbackStub();
                        return;
                    }
                    TextStyle isEnabledMessageCompanion = typography3.getIsEnabledMessageCompanion();
                    final Function2<Composer, Integer, Unit> function22 = function2;
                    TextKt.IsEnabledMessageCompanion(isEnabledMessageCompanion, ComposableLambdaKt.ColorUtilsCompanion(composer2, 181426554, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MaterialThemeKt$MaterialTheme$1.1
                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            IsEnabledMessageCompanion(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void IsEnabledMessageCompanion(Composer composer3, int i8) {
                            if ((i8 & 11) == 2 && composer3.ICustomTabsServiceDefault()) {
                                composer3.ICustomTabsCallbackStub();
                            } else {
                                MaterialTheme_androidKt.IsEnabledMessage(function22, composer3, 0);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }
                    }), composer2, 48);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            }), composerFlutterError, 56);
            CompositionTracer compositionTracer = ComposerKt.FlutterError;
            if (compositionTracer != null) {
                compositionTracer.ColorUtilsCompanion();
            }
            typography4 = typography3;
            shapes4 = shapes3;
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
            typography4 = typography2;
            shapes4 = shapes2;
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MaterialThemeKt$MaterialTheme$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    MaterialThemeKt.ColorUtilsCompanion(colorsFlutterError, typography4, shapes4, function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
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
