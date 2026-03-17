package androidx.compose.animation.core;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aQ\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\" \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\" \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010\" \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00130\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010\" \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010\" \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010\" \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00130\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010\" \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000e0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0010\" \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0010\" \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u000e0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0010\"!\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000e0\u0006*\u00020!8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\"\"!\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u0006*\u00020#8G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\"\"!\u0010&\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u000e0\u0006*\u00020%8G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\"\"!\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0006*\u00020'8G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\"\"!\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0006*\u00020)8G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\"\"!\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e0\u0006*\u00020+8G¢\u0006\u0006\u001a\u0004\b\u0019\u0010\"\"!\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u0006*\u00020-8G¢\u0006\u0006\u001a\u0004\b\u001b\u0010\"\"!\u00100\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00130\u0006*\u00020/8G¢\u0006\u0006\u001a\u0004\b\u001f\u0010\"\"!\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00130\u0006*\u0002018G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\""}, d2 = {"T", "Landroidx/compose/animation/core/AnimationVector;", "V", "Lkotlin/Function1;", "p0", "p1", "Landroidx/compose/animation/core/TwoWayConverter;", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/core/TwoWayConverter;", "", "p2", "IsEnabledMessage", "(FFF)F", "Landroidx/compose/ui/unit/DpOffset;", "Landroidx/compose/animation/core/AnimationVector2D;", "IsEnabledMessageCompanion", "Landroidx/compose/animation/core/TwoWayConverter;", "FlutterError", "Landroidx/compose/ui/unit/Dp;", "Landroidx/compose/animation/core/AnimationVector1D;", "ColorUtils", "Landroidx/compose/ui/unit/IntOffset;", "Landroidx/compose/ui/unit/IntSize;", "", "Messages_gKt", "ToggleMessage", "Landroidx/compose/ui/geometry/Offset;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/animation/core/AnimationVector4D;", "WakelockPlusApi", "ToggleMessageCompanion", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/ui/geometry/Offset$Companion;", "()Landroidx/compose/animation/core/TwoWayConverter;", "Landroidx/compose/ui/geometry/Rect$Companion;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/geometry/Size$Companion;", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/unit/Dp$Companion;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/ui/unit/DpOffset$Companion;", "ArtificialStackFrames", "Landroidx/compose/ui/unit/IntOffset$Companion;", "WakelockPlusApiCodec", "Landroidx/compose/ui/unit/IntSize$Companion;", "_BOUNDARY", "Lkotlin/Float$Companion;", "ICustomTabsCallbackDefault", "Lkotlin/Int$Companion;", "_CREATION"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VectorConvertersKt {
    private static final TwoWayConverter<Float, AnimationVector1D> ColorUtils = new TwoWayConverterImpl(new Function1<Float, AnimationVector1D>() { // from class: androidx.compose.animation.core.VectorConvertersKt$FloatToVector$1
        public final AnimationVector1D IsEnabledMessage(float f) {
            return new AnimationVector1D(f);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ AnimationVector1D invoke(Float f) {
            return IsEnabledMessage(f.floatValue());
        }
    }, new Function1<AnimationVector1D, Float>() { // from class: androidx.compose.animation.core.VectorConvertersKt$FloatToVector$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final Float invoke(AnimationVector1D animationVector1D) {
            return Float.valueOf(animationVector1D.ColorUtils);
        }
    });
    private static final TwoWayConverter<Integer, AnimationVector1D> Messages_gKt = new TwoWayConverterImpl(new Function1<Integer, AnimationVector1D>() { // from class: androidx.compose.animation.core.VectorConvertersKt$IntToVector$1
        public final AnimationVector1D IsEnabledMessageCompanion(int i) {
            return new AnimationVector1D(i);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ AnimationVector1D invoke(Integer num) {
            return IsEnabledMessageCompanion(num.intValue());
        }
    }, new Function1<AnimationVector1D, Integer>() { // from class: androidx.compose.animation.core.VectorConvertersKt$IntToVector$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(AnimationVector1D animationVector1D) {
            return Integer.valueOf((int) animationVector1D.ColorUtils);
        }
    });
    private static final TwoWayConverter<Dp, AnimationVector1D> IsEnabledMessage = new TwoWayConverterImpl(new Function1<Dp, AnimationVector1D>() { // from class: androidx.compose.animation.core.VectorConvertersKt$DpToVector$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ AnimationVector1D invoke(Dp dp) {
            return ColorUtilsCompanion(dp.FlutterError);
        }

        public final AnimationVector1D ColorUtilsCompanion(float f) {
            return new AnimationVector1D(f);
        }
    }, new Function1<AnimationVector1D, Dp>() { // from class: androidx.compose.animation.core.VectorConvertersKt$DpToVector$2
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Dp invoke(AnimationVector1D animationVector1D) {
            return Dp.IsEnabledMessageCompanion(FlutterError(animationVector1D));
        }

        public final float FlutterError(AnimationVector1D animationVector1D) {
            return Dp.FlutterError(animationVector1D.ColorUtils);
        }
    });
    private static final TwoWayConverter<DpOffset, AnimationVector2D> IsEnabledMessageCompanion = new TwoWayConverterImpl(new Function1<DpOffset, AnimationVector2D>() { // from class: androidx.compose.animation.core.VectorConvertersKt$DpOffsetToVector$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ AnimationVector2D invoke(DpOffset dpOffset) {
            return FlutterError(dpOffset.ColorUtils);
        }

        public final AnimationVector2D FlutterError(long j) {
            return new AnimationVector2D(DpOffset.FlutterError(j), DpOffset.ColorUtils(j));
        }
    }, new Function1<AnimationVector2D, DpOffset>() { // from class: androidx.compose.animation.core.VectorConvertersKt$DpOffsetToVector$2
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ DpOffset invoke(AnimationVector2D animationVector2D) {
            return DpOffset.ColorUtilsCompanion(IsEnabledMessage(animationVector2D));
        }

        public final long IsEnabledMessage(AnimationVector2D animationVector2D) {
            return DpKt.IsEnabledMessageCompanion(Dp.FlutterError(animationVector2D.IsEnabledMessageCompanion), Dp.FlutterError(animationVector2D.IsEnabledMessage));
        }
    });
    private static final TwoWayConverter<Size, AnimationVector2D> ToggleMessage = new TwoWayConverterImpl(new Function1<Size, AnimationVector2D>() { // from class: androidx.compose.animation.core.VectorConvertersKt$SizeToVector$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ AnimationVector2D invoke(Size size) {
            return IsEnabledMessage(size.ColorUtilsCompanion);
        }

        public final AnimationVector2D IsEnabledMessage(long j) {
            return new AnimationVector2D(Size.IsEnabledMessage(j), Size.FlutterError(j));
        }
    }, new Function1<AnimationVector2D, Size>() { // from class: androidx.compose.animation.core.VectorConvertersKt$SizeToVector$2
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Size invoke(AnimationVector2D animationVector2D) {
            return Size.ColorUtils(FlutterError(animationVector2D));
        }

        public final long FlutterError(AnimationVector2D animationVector2D) {
            return SizeKt.ColorUtils(animationVector2D.IsEnabledMessageCompanion, animationVector2D.IsEnabledMessage);
        }
    });
    private static final TwoWayConverter<Offset, AnimationVector2D> WakelockPlusApiCompanion = new TwoWayConverterImpl(new Function1<Offset, AnimationVector2D>() { // from class: androidx.compose.animation.core.VectorConvertersKt$OffsetToVector$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ AnimationVector2D invoke(Offset offset) {
            return IsEnabledMessage(offset.ColorUtils);
        }

        public final AnimationVector2D IsEnabledMessage(long j) {
            return new AnimationVector2D(Offset.ToggleMessage(j), Offset.Messages_gKt(j));
        }
    }, new Function1<AnimationVector2D, Offset>() { // from class: androidx.compose.animation.core.VectorConvertersKt$OffsetToVector$2
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Offset invoke(AnimationVector2D animationVector2D) {
            return Offset.ColorUtilsCompanion(IsEnabledMessageCompanion(animationVector2D));
        }

        public final long IsEnabledMessageCompanion(AnimationVector2D animationVector2D) {
            return OffsetKt.ColorUtils(animationVector2D.IsEnabledMessageCompanion, animationVector2D.IsEnabledMessage);
        }
    });
    private static final TwoWayConverter<IntOffset, AnimationVector2D> FlutterError = new TwoWayConverterImpl(new Function1<IntOffset, AnimationVector2D>() { // from class: androidx.compose.animation.core.VectorConvertersKt$IntOffsetToVector$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ AnimationVector2D invoke(IntOffset intOffset) {
            return IsEnabledMessageCompanion(intOffset.ColorUtilsCompanion);
        }

        public final AnimationVector2D IsEnabledMessageCompanion(long j) {
            return new AnimationVector2D(IntOffset.ColorUtilsCompanion(j), IntOffset.ToggleMessageCompanion(j));
        }
    }, new Function1<AnimationVector2D, IntOffset>() { // from class: androidx.compose.animation.core.VectorConvertersKt$IntOffsetToVector$2
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ IntOffset invoke(AnimationVector2D animationVector2D) {
            return IntOffset.IsEnabledMessage(FlutterError(animationVector2D));
        }

        public final long FlutterError(AnimationVector2D animationVector2D) {
            return IntOffsetKt.ColorUtilsCompanion(MathKt.roundToInt(animationVector2D.IsEnabledMessageCompanion), MathKt.roundToInt(animationVector2D.IsEnabledMessage));
        }
    });
    private static final TwoWayConverter<IntSize, AnimationVector2D> ColorUtilsCompanion = new TwoWayConverterImpl(new Function1<IntSize, AnimationVector2D>() { // from class: androidx.compose.animation.core.VectorConvertersKt$IntSizeToVector$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ AnimationVector2D invoke(IntSize intSize) {
            return IsEnabledMessageCompanion(intSize.ColorUtils);
        }

        public final AnimationVector2D IsEnabledMessageCompanion(long j) {
            return new AnimationVector2D(IntSize.ColorUtilsCompanion(j), IntSize.IsEnabledMessageCompanion(j));
        }
    }, new Function1<AnimationVector2D, IntSize>() { // from class: androidx.compose.animation.core.VectorConvertersKt$IntSizeToVector$2
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ IntSize invoke(AnimationVector2D animationVector2D) {
            return IntSize.IsEnabledMessage(ColorUtils(animationVector2D));
        }

        public final long ColorUtils(AnimationVector2D animationVector2D) {
            return IntSizeKt.FlutterError(MathKt.roundToInt(animationVector2D.IsEnabledMessageCompanion), MathKt.roundToInt(animationVector2D.IsEnabledMessage));
        }
    });
    private static final TwoWayConverter<Rect, AnimationVector4D> WakelockPlusApi = new TwoWayConverterImpl(new Function1<Rect, AnimationVector4D>() { // from class: androidx.compose.animation.core.VectorConvertersKt$RectToVector$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final AnimationVector4D invoke(Rect rect) {
            return new AnimationVector4D(rect.getColorUtils(), rect.getFlutterError(), rect.getIsEnabledMessageCompanion(), rect.getIsEnabledMessage());
        }
    }, new Function1<AnimationVector4D, Rect>() { // from class: androidx.compose.animation.core.VectorConvertersKt$RectToVector$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final Rect invoke(AnimationVector4D animationVector4D) {
            return new Rect(animationVector4D.ColorUtilsCompanion, animationVector4D.IsEnabledMessage, animationVector4D.ColorUtils, animationVector4D.IsEnabledMessageCompanion);
        }
    });

    public static final float IsEnabledMessage(float f, float f2, float f3) {
        return (f * (1.0f - f3)) + (f2 * f3);
    }

    public static final <T, V extends AnimationVector> TwoWayConverter<T, V> ColorUtilsCompanion(Function1<? super T, ? extends V> function1, Function1<? super V, ? extends T> function12) {
        return new TwoWayConverterImpl(function1, function12);
    }

    public static final TwoWayConverter<Integer, AnimationVector1D> Messages_gKt() {
        return Messages_gKt;
    }

    public static final TwoWayConverter<Float, AnimationVector1D> ToggleMessageCompanion() {
        return ColorUtils;
    }

    public static final TwoWayConverter<IntSize, AnimationVector2D> WakelockPlusApiCompanion() {
        return ColorUtilsCompanion;
    }

    public static final TwoWayConverter<IntOffset, AnimationVector2D> ToggleMessage() {
        return FlutterError;
    }

    public static final TwoWayConverter<DpOffset, AnimationVector2D> IsEnabledMessage() {
        return IsEnabledMessageCompanion;
    }

    public static final TwoWayConverter<Dp, AnimationVector1D> ColorUtils() {
        return IsEnabledMessage;
    }

    public static final TwoWayConverter<Size, AnimationVector2D> FlutterError() {
        return ToggleMessage;
    }

    public static final TwoWayConverter<Rect, AnimationVector4D> ColorUtilsCompanion() {
        return WakelockPlusApi;
    }

    public static final TwoWayConverter<Offset, AnimationVector2D> IsEnabledMessageCompanion() {
        return WakelockPlusApiCompanion;
    }
}
