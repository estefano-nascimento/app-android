package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0018\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001c\u0010\u0005\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\t\" \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0015\u0010\u0002\u001a\u00020\u0000*\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/graphics/Color;", "p0", "IsEnabledMessage", "(JLandroidx/compose/runtime/Composer;)J", "Landroidx/compose/material/Colors;", "ColorUtils", "(Landroidx/compose/material/Colors;J)J", "", "ColorUtilsCompanion", "(Landroidx/compose/material/Colors;Landroidx/compose/material/Colors;)V", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "FlutterError", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "(Landroidx/compose/material/Colors;)J"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ColorsKt {
    private static final ProvidableCompositionLocal<Colors> IsEnabledMessageCompanion = CompositionLocalKt.IsEnabledMessage(new Function0<Colors>() { // from class: androidx.compose.material.ColorsKt$LocalColors$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final Colors invoke() {
            return ColorsKt.IsEnabledMessage();
        }
    });

    public static /* synthetic */ Colors IsEnabledMessage() {
        long jIsEnabledMessageCompanion = ColorKt.IsEnabledMessageCompanion(4284612846L);
        long jIsEnabledMessageCompanion2 = ColorKt.IsEnabledMessageCompanion(4281794739L);
        long jIsEnabledMessageCompanion3 = ColorKt.IsEnabledMessageCompanion(4278442694L);
        long jIsEnabledMessageCompanion4 = ColorKt.IsEnabledMessageCompanion(4278290310L);
        Color.Companion companion = Color.INSTANCE;
        long jMessages_gKt = Color.Companion.Messages_gKt();
        Color.Companion companion2 = Color.INSTANCE;
        long jMessages_gKt2 = Color.Companion.Messages_gKt();
        long jIsEnabledMessageCompanion5 = ColorKt.IsEnabledMessageCompanion(4289724448L);
        Color.Companion companion3 = Color.INSTANCE;
        long jMessages_gKt3 = Color.Companion.Messages_gKt();
        Color.Companion companion4 = Color.INSTANCE;
        long jIsEnabledMessageCompanion6 = Color.Companion.IsEnabledMessageCompanion();
        Color.Companion companion5 = Color.INSTANCE;
        long jIsEnabledMessageCompanion7 = Color.Companion.IsEnabledMessageCompanion();
        Color.Companion companion6 = Color.INSTANCE;
        long jIsEnabledMessageCompanion8 = Color.Companion.IsEnabledMessageCompanion();
        Color.Companion companion7 = Color.INSTANCE;
        return new Colors(jIsEnabledMessageCompanion, jIsEnabledMessageCompanion2, jIsEnabledMessageCompanion3, jIsEnabledMessageCompanion4, jMessages_gKt, jMessages_gKt2, jIsEnabledMessageCompanion5, jMessages_gKt3, jIsEnabledMessageCompanion6, jIsEnabledMessageCompanion7, jIsEnabledMessageCompanion8, Color.Companion.Messages_gKt(), true, null);
    }

    public static final long FlutterError(Colors colors) {
        return colors.ArtificialStackFrames() ? colors.ToggleMessageCompanion() : colors.WakelockPlusApiCodec();
    }

    public static final long ColorUtils(Colors colors, long j) {
        if (!Color.ColorUtils(j, colors.ToggleMessageCompanion()) && !Color.ColorUtils(j, colors.Messages_gKt())) {
            if (!Color.ColorUtils(j, colors.WakelockPlusApiCompanion()) && !Color.ColorUtils(j, colors.WakelockPlusApiCompanionExternalSyntheticLambda0())) {
                if (Color.ColorUtils(j, colors.ColorUtilsCompanion())) {
                    return colors.FlutterError();
                }
                if (Color.ColorUtils(j, colors.WakelockPlusApiCodec())) {
                    return colors.WakelockPlusApi();
                }
                if (Color.ColorUtils(j, colors.IsEnabledMessage())) {
                    return colors.ColorUtils();
                }
                Color.Companion companion = Color.INSTANCE;
                return Color.Companion.FlutterError();
            }
            return colors.ToggleMessage();
        }
        return colors.IsEnabledMessageCompanion();
    }

    public static final void ColorUtilsCompanion(Colors colors, Colors colors2) {
        colors.WakelockPlusApi(colors2.ToggleMessageCompanion());
        colors.WakelockPlusApiCompanion(colors2.Messages_gKt());
        colors.Messages_gKt(colors2.WakelockPlusApiCompanion());
        colors.WakelockPlusApiCompanioncodec2(colors2.WakelockPlusApiCompanionExternalSyntheticLambda0());
        colors.ColorUtilsCompanion(colors2.ColorUtilsCompanion());
        colors.WakelockPlusApiCompanionExternalSyntheticLambda1(colors2.WakelockPlusApiCodec());
        colors.IsEnabledMessageCompanion(colors2.IsEnabledMessage());
        colors.ColorUtils(colors2.IsEnabledMessageCompanion());
        colors.ToggleMessage(colors2.ToggleMessage());
        colors.IsEnabledMessage(colors2.FlutterError());
        colors.ToggleMessageCompanion(colors2.WakelockPlusApi());
        colors.FlutterError(colors2.ColorUtils());
        colors.ColorUtils(colors2.ArtificialStackFrames());
    }

    public static final long IsEnabledMessage(long j, Composer composer) {
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        long jColorUtils = ColorUtils(MaterialTheme.FlutterError(composer), j);
        Color.Companion companion = Color.INSTANCE;
        return jColorUtils == Color.Companion.FlutterError() ? ((Color) composer.IsEnabledMessage((CompositionLocal) ContentColorKt.ColorUtils())).Messages_gKt : jColorUtils;
    }

    public static final ProvidableCompositionLocal<Colors> FlutterError() {
        return IsEnabledMessageCompanion;
    }
}
