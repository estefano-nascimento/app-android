package androidx.compose.animation;

import androidx.compose.animation.core.AnimationVector4D;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\"1\u0010\b\u001a\u001f\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\"2\u0010\u0006\u001a\u001f\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0000*\u00020\t8G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "Lkotlin/ParameterName;", "Landroidx/compose/animation/core/TwoWayConverter;", "Landroidx/compose/ui/graphics/Color;", "Landroidx/compose/animation/core/AnimationVector4D;", "ColorUtils", "Lkotlin/jvm/functions/Function1;", "FlutterError", "Landroidx/compose/ui/graphics/Color$Companion;", "IsEnabledMessage", "()Lkotlin/jvm/functions/Function1;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ColorVectorConverterKt {
    private static final Function1<ColorSpace, TwoWayConverter<Color, AnimationVector4D>> ColorUtils = new Function1<ColorSpace, TwoWayConverter<Color, AnimationVector4D>>() { // from class: androidx.compose.animation.ColorVectorConverterKt$ColorToVector$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final TwoWayConverter<Color, AnimationVector4D> invoke(final ColorSpace colorSpace) {
            return VectorConvertersKt.ColorUtilsCompanion(new Function1<Color, AnimationVector4D>() { // from class: androidx.compose.animation.ColorVectorConverterKt$ColorToVector$1.1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ AnimationVector4D invoke(Color color) {
                    return FlutterError(color.Messages_gKt);
                }

                public final AnimationVector4D FlutterError(long j) {
                    ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
                    long jColorUtils = Color.ColorUtils(j, ColorSpaces._CREATION());
                    return new AnimationVector4D(Color.IsEnabledMessageCompanion(jColorUtils), Color.ColorUtils(jColorUtils), Color.IsEnabledMessage(jColorUtils), Color.FlutterError(jColorUtils));
                }
            }, new Function1<AnimationVector4D, Color>() { // from class: androidx.compose.animation.ColorVectorConverterKt$ColorToVector$1.2
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Color invoke(AnimationVector4D animationVector4D) {
                    return Color.ColorUtilsCompanion(ColorUtils(animationVector4D));
                }

                public final long ColorUtils(AnimationVector4D animationVector4D) {
                    float fCoerceIn = RangesKt.coerceIn(animationVector4D.IsEnabledMessage, 0.0f, 1.0f);
                    float fCoerceIn2 = RangesKt.coerceIn(animationVector4D.ColorUtils, -0.5f, 0.5f);
                    float fCoerceIn3 = RangesKt.coerceIn(animationVector4D.IsEnabledMessageCompanion, -0.5f, 0.5f);
                    float fCoerceIn4 = RangesKt.coerceIn(animationVector4D.ColorUtilsCompanion, 0.0f, 1.0f);
                    ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
                    return Color.ColorUtils(ColorKt.IsEnabledMessage(fCoerceIn, fCoerceIn2, fCoerceIn3, fCoerceIn4, ColorSpaces._CREATION()), colorSpace);
                }

                {
                    super(1);
                }
            });
        }
    };

    public static final Function1<ColorSpace, TwoWayConverter<Color, AnimationVector4D>> IsEnabledMessage() {
        return ColorUtils;
    }
}
