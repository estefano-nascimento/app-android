package androidx.compose.material3;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material3.tokens.OutlinedTextFieldTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b)\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JP\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00132\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u001f\u001a\u00020\u00042\b\b\u0002\u0010 \u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u009c\u0002\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020%2\u0011\u0010&\u001a\r\u0012\u0004\u0012\u00020\u00180'¢\u0006\u0002\b(2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+2\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\u0015\b\u0002\u0010,\u001a\u000f\u0012\u0004\u0012\u00020\u0018\u0018\u00010'¢\u0006\u0002\b(2\u0015\b\u0002\u0010-\u001a\u000f\u0012\u0004\u0012\u00020\u0018\u0018\u00010'¢\u0006\u0002\b(2\u0015\b\u0002\u0010.\u001a\u000f\u0012\u0004\u0012\u00020\u0018\u0018\u00010'¢\u0006\u0002\b(2\u0015\b\u0002\u0010/\u001a\u000f\u0012\u0004\u0012\u00020\u0018\u0018\u00010'¢\u0006\u0002\b(2\u0015\b\u0002\u00100\u001a\u000f\u0012\u0004\u0012\u00020\u0018\u0018\u00010'¢\u0006\u0002\b(2\u0015\b\u0002\u00101\u001a\u000f\u0012\u0004\u0012\u00020\u0018\u0018\u00010'¢\u0006\u0002\b(2\u0015\b\u0002\u00102\u001a\u000f\u0012\u0004\u0012\u00020\u0018\u0018\u00010'¢\u0006\u0002\b(2\b\b\u0002\u0010\u001e\u001a\u00020\u00132\b\b\u0002\u00103\u001a\u0002042\u0013\b\u0002\u00105\u001a\r\u0012\u0004\u0012\u00020\u00180'¢\u0006\u0002\b(H\u0007¢\u0006\u0002\u00106J\r\u0010\u001e\u001a\u00020\u0013H\u0007¢\u0006\u0002\u00107JÂ\u0003\u0010\u001e\u001a\u00020\u00132\b\b\u0002\u00108\u001a\u0002092\b\b\u0002\u0010:\u001a\u0002092\b\b\u0002\u0010;\u001a\u0002092\b\b\u0002\u0010<\u001a\u0002092\b\b\u0002\u0010=\u001a\u0002092\b\b\u0002\u0010>\u001a\u0002092\b\b\u0002\u0010?\u001a\u0002092\b\b\u0002\u0010@\u001a\u0002092\b\b\u0002\u0010A\u001a\u0002092\b\b\u0002\u0010B\u001a\u0002092\n\b\u0002\u0010C\u001a\u0004\u0018\u00010D2\b\b\u0002\u0010E\u001a\u0002092\b\b\u0002\u0010F\u001a\u0002092\b\b\u0002\u0010G\u001a\u0002092\b\b\u0002\u0010H\u001a\u0002092\b\b\u0002\u0010I\u001a\u0002092\b\b\u0002\u0010J\u001a\u0002092\b\b\u0002\u0010K\u001a\u0002092\b\b\u0002\u0010L\u001a\u0002092\b\b\u0002\u0010M\u001a\u0002092\b\b\u0002\u0010N\u001a\u0002092\b\b\u0002\u0010O\u001a\u0002092\b\b\u0002\u0010P\u001a\u0002092\b\b\u0002\u0010Q\u001a\u0002092\b\b\u0002\u0010R\u001a\u0002092\b\b\u0002\u0010S\u001a\u0002092\b\b\u0002\u0010T\u001a\u0002092\b\b\u0002\u0010U\u001a\u0002092\b\b\u0002\u0010V\u001a\u0002092\b\b\u0002\u0010W\u001a\u0002092\b\b\u0002\u0010X\u001a\u0002092\b\b\u0002\u0010Y\u001a\u0002092\b\b\u0002\u0010Z\u001a\u0002092\b\b\u0002\u0010[\u001a\u0002092\b\b\u0002\u0010\\\u001a\u0002092\b\b\u0002\u0010]\u001a\u0002092\b\b\u0002\u0010^\u001a\u0002092\b\b\u0002\u0010_\u001a\u0002092\b\b\u0002\u0010`\u001a\u0002092\b\b\u0002\u0010a\u001a\u0002092\b\b\u0002\u0010b\u001a\u0002092\b\b\u0002\u0010c\u001a\u0002092\b\b\u0002\u0010d\u001a\u000209H\u0007ø\u0001\u0000¢\u0006\u0004\be\u0010fJ8\u00103\u001a\u0002042\b\b\u0002\u0010g\u001a\u00020\u00042\b\b\u0002\u0010h\u001a\u00020\u00042\b\b\u0002\u0010i\u001a\u00020\u00042\b\b\u0002\u0010j\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\bk\u0010lR\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u0011\u0010\u000e\u001a\u00020\u000f8G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\u00020\u0013*\u00020\u00148AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006m"}, d2 = {"Landroidx/compose/material3/OutlinedTextFieldDefaults;", "", "()V", "FocusedBorderThickness", "Landroidx/compose/ui/unit/Dp;", "getFocusedBorderThickness-D9Ej5fM", "()F", CoreConstants.Wrapper.Type.FLUTTER, "MinHeight", "getMinHeight-D9Ej5fM", "MinWidth", "getMinWidth-D9Ej5fM", "UnfocusedBorderThickness", "getUnfocusedBorderThickness-D9Ej5fM", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "defaultOutlinedTextFieldColors", "Landroidx/compose/material3/TextFieldColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultOutlinedTextFieldColors", "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TextFieldColors;", "ContainerBox", "", "enabled", "", "isError", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "colors", "focusedBorderThickness", "unfocusedBorderThickness", "ContainerBox-nbWgWpA", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/ui/graphics/Shape;FFLandroidx/compose/runtime/Composer;II)V", "DecorationBox", "value", "", "innerTextField", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "singleLine", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "label", "placeholder", "leadingIcon", "trailingIcon", "prefix", DynamicLink.Builder.KEY_SUFFIX, "supportingText", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", TtmlNode.RUBY_CONTAINER, "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TextFieldColors;", "focusedTextColor", "Landroidx/compose/ui/graphics/Color;", "unfocusedTextColor", "disabledTextColor", "errorTextColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "errorContainerColor", "cursorColor", "errorCursorColor", "selectionColors", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "focusedBorderColor", "unfocusedBorderColor", "disabledBorderColor", "errorBorderColor", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "errorPlaceholderColor", "focusedSupportingTextColor", "unfocusedSupportingTextColor", "disabledSupportingTextColor", "errorSupportingTextColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "errorPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "errorSuffixColor", "colors-0hiis_0", "(JJJJJJJJJJLandroidx/compose/foundation/text/selection/TextSelectionColors;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/Composer;IIIIIII)Landroidx/compose/material3/TextFieldColors;", "start", "top", TtmlNode.END, "bottom", "contentPadding-a9UjIt4", "(FFFF)Landroidx/compose/foundation/layout/PaddingValues;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OutlinedTextFieldDefaults {
    public static final OutlinedTextFieldDefaults FlutterError = new OutlinedTextFieldDefaults();
    private static final float IsEnabledMessage = Dp.FlutterError(56.0f);
    private static final float ColorUtils = Dp.FlutterError(280.0f);
    private static final float IsEnabledMessageCompanion = Dp.FlutterError(1.0f);
    private static final float ColorUtilsCompanion = Dp.FlutterError(2.0f);

    private OutlinedTextFieldDefaults() {
    }

    public static Shape ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(-1066756961);
        OutlinedTextFieldTokens outlinedTextFieldTokens = OutlinedTextFieldTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(OutlinedTextFieldTokens.ColorUtilsCompanion(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public final void IsEnabledMessage(final boolean z, final boolean z2, final InteractionSource interactionSource, final TextFieldColors textFieldColors, Shape shape, float f, float f2, Composer composer, final int i, final int i2) {
        int i3;
        Shape shapeColorUtilsCompanion;
        float f3;
        float f4;
        final Shape shape2;
        final float f5;
        final float f6;
        int i4;
        Composer composerFlutterError = composer.FlutterError(1461761386);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerFlutterError.FlutterError(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerFlutterError.FlutterError(z2) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerFlutterError.IsEnabledMessageCompanion(interactionSource) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerFlutterError.IsEnabledMessageCompanion(textFieldColors) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                shapeColorUtilsCompanion = shape;
                int i5 = composerFlutterError.IsEnabledMessageCompanion(shapeColorUtilsCompanion) ? 16384 : 8192;
                i3 |= i5;
            } else {
                shapeColorUtilsCompanion = shape;
            }
            i3 |= i5;
        } else {
            shapeColorUtilsCompanion = shape;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                f3 = f;
                if (composerFlutterError.FlutterError(f3)) {
                    i4 = 131072;
                }
                i3 |= i4;
            } else {
                f3 = f;
            }
            i4 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
            i3 |= i4;
        } else {
            f3 = f;
        }
        if ((1572864 & i) == 0) {
            if ((i2 & 64) == 0) {
                f4 = f2;
                int i6 = composerFlutterError.FlutterError(f4) ? 1048576 : 524288;
                i3 |= i6;
            } else {
                f4 = f2;
            }
            i3 |= i6;
        } else {
            f4 = f2;
        }
        if ((i2 & 128) != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            i3 |= composerFlutterError.IsEnabledMessageCompanion(this) ? 8388608 : ErrorCode.YT_SDK_VERIFY_ERROR;
        }
        if ((4793491 & i3) != 4793490 || !composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStubProxy();
            if ((i & 1) == 0 || composerFlutterError._CREATION()) {
                if ((i2 & 16) != 0) {
                    OutlinedTextFieldTokens outlinedTextFieldTokens = OutlinedTextFieldTokens.INSTANCE;
                    shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(OutlinedTextFieldTokens.ColorUtilsCompanion(), composerFlutterError);
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    f3 = ColorUtilsCompanion;
                    i3 &= -458753;
                }
                if ((i2 & 64) != 0) {
                    f4 = IsEnabledMessageCompanion;
                    i3 &= -3670017;
                }
                Shape shape3 = shapeColorUtilsCompanion;
                float f7 = f3;
                float f8 = f4;
                composerFlutterError.ColorUtilsCompanion();
                int i7 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                int i8 = i3 >> 3;
                BoxKt.ColorUtilsCompanion(BackgroundKt.IsEnabledMessage(BorderKt.ColorUtilsCompanion(Modifier.INSTANCE, (BorderStroke) TextFieldDefaultsKt.IsEnabledMessage(z, z2, interactionSource, textFieldColors, f7, f8, composerFlutterError, (57344 & i8) | i7 | (i8 & 458752)).getIsEnabledMessage(), shape3), textFieldColors.IsEnabledMessageCompanion(z, z2, interactionSource, composerFlutterError, i7).getIsEnabledMessage().Messages_gKt, shape3), composerFlutterError, 0);
                shape2 = shape3;
                f5 = f7;
                f6 = f8;
            } else {
                composerFlutterError.ICustomTabsCallbackStub();
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                }
                if ((i2 & 64) != 0) {
                    i3 &= -3670017;
                }
                Shape shape32 = shapeColorUtilsCompanion;
                float f72 = f3;
                float f82 = f4;
                composerFlutterError.ColorUtilsCompanion();
                int i72 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                int i82 = i3 >> 3;
                BoxKt.ColorUtilsCompanion(BackgroundKt.IsEnabledMessage(BorderKt.ColorUtilsCompanion(Modifier.INSTANCE, (BorderStroke) TextFieldDefaultsKt.IsEnabledMessage(z, z2, interactionSource, textFieldColors, f72, f82, composerFlutterError, (57344 & i82) | i72 | (i82 & 458752)).getIsEnabledMessage(), shape32), textFieldColors.IsEnabledMessageCompanion(z, z2, interactionSource, composerFlutterError, i72).getIsEnabledMessage().Messages_gKt, shape32), composerFlutterError, 0);
                shape2 = shape32;
                f5 = f72;
                f6 = f82;
            }
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
            shape2 = shapeColorUtilsCompanion;
            f5 = f3;
            f6 = f4;
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$ContainerBox$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    this.Messages_gKt.IsEnabledMessage(z, z2, interactionSource, textFieldColors, shape2, f5, f6, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    public static /* synthetic */ PaddingValues ColorUtils() {
        return PaddingKt.IsEnabledMessageCompanion(TextFieldImplKt.WakelockPlusApiCompanion(), TextFieldImplKt.WakelockPlusApiCompanion(), TextFieldImplKt.WakelockPlusApiCompanion(), TextFieldImplKt.WakelockPlusApiCompanion());
    }

    public static TextFieldColors ColorUtils(Composer composer, int i) {
        composer.IsEnabledMessage(-471651810);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        TextFieldColors textFieldColorsColorUtilsCompanion = ColorUtilsCompanion(MaterialTheme.FlutterError(composer), composer);
        composer.Messages_gKt();
        return textFieldColorsColorUtilsCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:248:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(final java.lang.String r36, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r37, final boolean r38, final boolean r39, final androidx.compose.ui.text.input.VisualTransformation r40, final androidx.compose.foundation.interaction.InteractionSource r41, boolean r42, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r43, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r44, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r45, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r46, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r47, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r48, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r49, androidx.compose.material3.TextFieldColors r50, androidx.compose.foundation.layout.PaddingValues r51, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r52, androidx.compose.runtime.Composer r53, final int r54, final int r55, final int r56) {
        /*
            Method dump skipped, instruction units count: 990
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.OutlinedTextFieldDefaults.IsEnabledMessageCompanion(java.lang.String, kotlin.jvm.functions.Function2, boolean, boolean, androidx.compose.ui.text.input.VisualTransformation, androidx.compose.foundation.interaction.InteractionSource, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.material3.TextFieldColors, androidx.compose.foundation.layout.PaddingValues, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int, int):void");
    }

    public static TextFieldColors ColorUtilsCompanion(ColorScheme colorScheme, Composer composer) {
        composer.IsEnabledMessage(-292363577);
        TextFieldColors textFieldColors = colorScheme.ICustomTabsCallbackStubProxy;
        if (textFieldColors == null) {
            OutlinedTextFieldTokens outlinedTextFieldTokens = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens._CREATION());
            OutlinedTextFieldTokens outlinedTextFieldTokens2 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ICustomTabsService());
            OutlinedTextFieldTokens outlinedTextFieldTokens3 = OutlinedTextFieldTokens.INSTANCE;
            long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.IsEnabledMessageCompanion()), 0.38f);
            OutlinedTextFieldTokens outlinedTextFieldTokens4 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ToggleMessage());
            Color.Companion companion = Color.INSTANCE;
            long jIsEnabledMessage = Color.Companion.IsEnabledMessage();
            Color.Companion companion2 = Color.INSTANCE;
            long jIsEnabledMessage2 = Color.Companion.IsEnabledMessage();
            Color.Companion companion3 = Color.INSTANCE;
            long jIsEnabledMessage3 = Color.Companion.IsEnabledMessage();
            Color.Companion companion4 = Color.INSTANCE;
            long jIsEnabledMessage4 = Color.Companion.IsEnabledMessage();
            OutlinedTextFieldTokens outlinedTextFieldTokens5 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion4 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ColorUtils());
            OutlinedTextFieldTokens outlinedTextFieldTokens6 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion5 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ToggleMessageCompanion());
            TextSelectionColors textSelectionColors = (TextSelectionColors) composer.IsEnabledMessage((CompositionLocal) TextSelectionColorsKt.ColorUtils());
            OutlinedTextFieldTokens outlinedTextFieldTokens7 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion6 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens._BOUNDARY());
            OutlinedTextFieldTokens outlinedTextFieldTokens8 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion7 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ICustomTabsServiceStubProxy());
            OutlinedTextFieldTokens outlinedTextFieldTokens9 = OutlinedTextFieldTokens.INSTANCE;
            long jFlutterError2 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.Messages_gKt()), 0.12f);
            OutlinedTextFieldTokens outlinedTextFieldTokens10 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion8 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.WakelockPlusApiCompanioncodec2());
            OutlinedTextFieldTokens outlinedTextFieldTokens11 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion9 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.CoroutineDebuggingKt());
            OutlinedTextFieldTokens outlinedTextFieldTokens12 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion10 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ICustomTabsServiceStub());
            OutlinedTextFieldTokens outlinedTextFieldTokens13 = OutlinedTextFieldTokens.INSTANCE;
            long jFlutterError3 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.FlutterError()), 0.38f);
            OutlinedTextFieldTokens outlinedTextFieldTokens14 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion11 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.WakelockPlusApiCompanionExternalSyntheticLambda0());
            OutlinedTextFieldTokens outlinedTextFieldTokens15 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion12 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ICustomTabsCallbackStub());
            OutlinedTextFieldTokens outlinedTextFieldTokens16 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion13 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ICustomTabsService_Parcel());
            OutlinedTextFieldTokens outlinedTextFieldTokens17 = OutlinedTextFieldTokens.INSTANCE;
            long jFlutterError4 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.WakelockPlusApi()), 0.38f);
            OutlinedTextFieldTokens outlinedTextFieldTokens18 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion14 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.WakelockPlusApiCodec());
            OutlinedTextFieldTokens outlinedTextFieldTokens19 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion15 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ICustomTabsCallback());
            OutlinedTextFieldTokens outlinedTextFieldTokens20 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion16 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.IEngagementSignalsCallbackDefault());
            OutlinedTextFieldTokens outlinedTextFieldTokens21 = OutlinedTextFieldTokens.INSTANCE;
            long jFlutterError5 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.IsEnabledMessage()), 0.38f);
            OutlinedTextFieldTokens outlinedTextFieldTokens22 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion17 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.WakelockPlusApiCompanionExternalSyntheticLambda1());
            OutlinedTextFieldTokens outlinedTextFieldTokens23 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion18 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ICustomTabsCallbackStubProxy());
            OutlinedTextFieldTokens outlinedTextFieldTokens24 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion19 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ICustomTabsCallbackStubProxy());
            OutlinedTextFieldTokens outlinedTextFieldTokens25 = OutlinedTextFieldTokens.INSTANCE;
            long jFlutterError6 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.IsEnabledMessageCompanion()), 0.38f);
            OutlinedTextFieldTokens outlinedTextFieldTokens26 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion20 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ICustomTabsCallbackStubProxy());
            OutlinedTextFieldTokens outlinedTextFieldTokens27 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion21 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ICustomTabsCallbackDefault());
            OutlinedTextFieldTokens outlinedTextFieldTokens28 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion22 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.IEngagementSignalsCallback());
            OutlinedTextFieldTokens outlinedTextFieldTokens29 = OutlinedTextFieldTokens.INSTANCE;
            long jFlutterError7 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(OutlinedTextFieldTokens.WakelockPlusApiCompanion(), composer), 0.38f);
            OutlinedTextFieldTokens outlinedTextFieldTokens30 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion23 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ArtificialStackFrames());
            OutlinedTextFieldTokens outlinedTextFieldTokens31 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion24 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ICustomTabsServiceDefault());
            OutlinedTextFieldTokens outlinedTextFieldTokens32 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion25 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ICustomTabsServiceDefault());
            OutlinedTextFieldTokens outlinedTextFieldTokens33 = OutlinedTextFieldTokens.INSTANCE;
            long jFlutterError8 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ICustomTabsServiceDefault()), 0.38f);
            OutlinedTextFieldTokens outlinedTextFieldTokens34 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion26 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ICustomTabsServiceDefault());
            OutlinedTextFieldTokens outlinedTextFieldTokens35 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion27 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ICustomTabsCallback_Parcel());
            OutlinedTextFieldTokens outlinedTextFieldTokens36 = OutlinedTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion28 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ICustomTabsCallback_Parcel());
            OutlinedTextFieldTokens outlinedTextFieldTokens37 = OutlinedTextFieldTokens.INSTANCE;
            long jFlutterError9 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ICustomTabsCallback_Parcel()), 0.38f);
            OutlinedTextFieldTokens outlinedTextFieldTokens38 = OutlinedTextFieldTokens.INSTANCE;
            textFieldColors = new TextFieldColors(jColorUtilsCompanion, jColorUtilsCompanion2, jFlutterError, jColorUtilsCompanion3, jIsEnabledMessage, jIsEnabledMessage2, jIsEnabledMessage3, jIsEnabledMessage4, jColorUtilsCompanion4, jColorUtilsCompanion5, textSelectionColors, jColorUtilsCompanion6, jColorUtilsCompanion7, jFlutterError2, jColorUtilsCompanion8, jColorUtilsCompanion9, jColorUtilsCompanion10, jFlutterError3, jColorUtilsCompanion11, jColorUtilsCompanion12, jColorUtilsCompanion13, jFlutterError4, jColorUtilsCompanion14, jColorUtilsCompanion15, jColorUtilsCompanion16, jFlutterError5, jColorUtilsCompanion17, jColorUtilsCompanion18, jColorUtilsCompanion19, jFlutterError6, jColorUtilsCompanion20, jColorUtilsCompanion21, jColorUtilsCompanion22, jFlutterError7, jColorUtilsCompanion23, jColorUtilsCompanion24, jColorUtilsCompanion25, jFlutterError8, jColorUtilsCompanion26, jColorUtilsCompanion27, jColorUtilsCompanion28, jFlutterError9, ColorSchemeKt.ColorUtilsCompanion(colorScheme, OutlinedTextFieldTokens.ICustomTabsCallback_Parcel()), null);
            colorScheme.ICustomTabsCallbackStubProxy = textFieldColors;
        }
        composer.Messages_gKt();
        return textFieldColors;
    }

    public static float IsEnabledMessageCompanion() {
        return IsEnabledMessageCompanion;
    }

    public static float IsEnabledMessage() {
        return ColorUtils;
    }

    public static float FlutterError() {
        return IsEnabledMessage;
    }

    public static float ColorUtilsCompanion() {
        return ColorUtilsCompanion;
    }
}
