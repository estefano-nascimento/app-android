package androidx.compose.animation.core;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\".\u0010\u0001\u001a\u0016\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0015\u0010\f\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0015\u0010\u0011\u001a\u00020\u0000*\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0015\u0010\u0014\u001a\u00020\u0013*\u00020\u00128G¢\u0006\u0006\u001a\u0004\b\u0003\u0010\r\"\u0015\u0010\u0018\u001a\u00020\u0016*\u00020\u00158G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0017\"\u0015\u0010\b\u001a\u00020\u001a*\u00020\u00198G¢\u0006\u0006\u001a\u0004\b\u0001\u0010\r\"\u0015\u0010\u001e\u001a\u00020\u001c*\u00020\u001b8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010\r\"\u0015\u0010\u001d\u001a\u00020 *\u00020\u001f8G¢\u0006\u0006\u001a\u0004\b\u0014\u0010!"}, d2 = {"Landroidx/compose/ui/geometry/Rect;", "FlutterError", "Landroidx/compose/ui/geometry/Rect;", "IsEnabledMessageCompanion", "", "Landroidx/compose/animation/core/TwoWayConverter;", "", "Ljava/util/Map;", "WakelockPlusApi", "()Ljava/util/Map;", "Landroidx/compose/ui/geometry/Offset$Companion;", "Landroidx/compose/ui/geometry/Offset;", "ColorUtilsCompanion", "()J", "Landroidx/compose/ui/geometry/Rect$Companion;", "Messages_gKt", "()Landroidx/compose/ui/geometry/Rect;", "ColorUtils", "Landroidx/compose/ui/geometry/Size$Companion;", "Landroidx/compose/ui/geometry/Size;", "IsEnabledMessage", "Landroidx/compose/ui/unit/Dp$Companion;", "Landroidx/compose/ui/unit/Dp;", "()F", "ToggleMessageCompanion", "Landroidx/compose/ui/unit/IntOffset$Companion;", "Landroidx/compose/ui/unit/IntOffset;", "Landroidx/compose/ui/unit/IntSize$Companion;", "Landroidx/compose/ui/unit/IntSize;", "ToggleMessage", "WakelockPlusApiCompanion", "Lkotlin/Int$Companion;", "", "()I"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VisibilityThresholdsKt {
    private static final Rect FlutterError;
    private static final Map<TwoWayConverter<?, ?>, Float> IsEnabledMessageCompanion;

    public static final int IsEnabledMessage() {
        return 1;
    }

    public static final long FlutterError() {
        return IntOffsetKt.ColorUtilsCompanion(1, 1);
    }

    public static final long ColorUtilsCompanion() {
        return OffsetKt.ColorUtils(0.5f, 0.5f);
    }

    public static final long IsEnabledMessageCompanion() {
        return SizeKt.ColorUtils(0.5f, 0.5f);
    }

    public static final long ToggleMessage() {
        return IntSizeKt.FlutterError(1, 1);
    }

    static {
        Float fValueOf = Float.valueOf(0.5f);
        FlutterError = new Rect(0.5f, 0.5f, 0.5f, 0.5f);
        IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
        TwoWayConverter<Integer, AnimationVector1D> twoWayConverterMessages_gKt = VectorConvertersKt.Messages_gKt();
        Float fValueOf2 = Float.valueOf(1.0f);
        Pair pair = TuplesKt.to(twoWayConverterMessages_gKt, fValueOf2);
        IntSize.Companion companion = IntSize.INSTANCE;
        Pair pair2 = TuplesKt.to(VectorConvertersKt.WakelockPlusApiCompanion(), fValueOf2);
        IntOffset.Companion companion2 = IntOffset.INSTANCE;
        Pair pair3 = TuplesKt.to(VectorConvertersKt.ToggleMessage(), fValueOf2);
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        Pair pair4 = TuplesKt.to(VectorConvertersKt.ToggleMessageCompanion(), Float.valueOf(0.01f));
        Rect.Companion companion3 = Rect.INSTANCE;
        Pair pair5 = TuplesKt.to(VectorConvertersKt.ColorUtilsCompanion(), fValueOf);
        Size.Companion companion4 = Size.INSTANCE;
        Pair pair6 = TuplesKt.to(VectorConvertersKt.FlutterError(), fValueOf);
        Offset.Companion companion5 = Offset.ColorUtilsCompanion;
        Pair pair7 = TuplesKt.to(VectorConvertersKt.IsEnabledMessageCompanion(), fValueOf);
        Dp.Companion companion6 = Dp.INSTANCE;
        TwoWayConverter<Dp, AnimationVector1D> twoWayConverterColorUtils = VectorConvertersKt.ColorUtils();
        Float fValueOf3 = Float.valueOf(0.1f);
        Pair pair8 = TuplesKt.to(twoWayConverterColorUtils, fValueOf3);
        DpOffset.Companion companion7 = DpOffset.INSTANCE;
        IsEnabledMessageCompanion = MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, TuplesKt.to(VectorConvertersKt.IsEnabledMessage(), fValueOf3));
    }

    public static final float ColorUtils() {
        return Dp.FlutterError(0.1f);
    }

    public static final Map<TwoWayConverter<?, ?>, Float> WakelockPlusApi() {
        return IsEnabledMessageCompanion;
    }

    public static final Rect Messages_gKt() {
        return FlutterError;
    }
}
