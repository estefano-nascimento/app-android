package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerInputChange;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u001a\u0016\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0007\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\u0002\u001a\u00020\u0001*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\t\u001a\u0011\u0010\n\u001a\u00020\u0000*\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0002\u0010\f\u001a\u0011\u0010\r\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\r\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/geometry/Offset;", "", "ColorUtils", "(J)F", "Landroidx/compose/ui/input/pointer/PointerEvent;", "", "p0", "IsEnabledMessage", "(Landroidx/compose/ui/input/pointer/PointerEvent;Z)J", "(Landroidx/compose/ui/input/pointer/PointerEvent;Z)F", "ColorUtilsCompanion", "(Landroidx/compose/ui/input/pointer/PointerEvent;)J", "(Landroidx/compose/ui/input/pointer/PointerEvent;)F", "IsEnabledMessageCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TransformGestureDetectorKt {
    public static final float ColorUtils(PointerEvent pointerEvent) {
        List<PointerInputChange> listColorUtils = pointerEvent.ColorUtils();
        int size = listColorUtils.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = 1;
            if (i >= size) {
                break;
            }
            PointerInputChange pointerInputChange = listColorUtils.get(i);
            if (!pointerInputChange.getWakelockPlusApi() || !pointerInputChange.getToggleMessageCompanion()) {
                i3 = 0;
            }
            i2 += i3;
            i++;
        }
        if (i2 < 2) {
            return 0.0f;
        }
        long jIsEnabledMessage = IsEnabledMessage(pointerEvent, true);
        long jIsEnabledMessage2 = IsEnabledMessage(pointerEvent, false);
        List<PointerInputChange> listColorUtils2 = pointerEvent.ColorUtils();
        int size2 = listColorUtils2.size();
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i4 = 0; i4 < size2; i4++) {
            PointerInputChange pointerInputChange2 = listColorUtils2.get(i4);
            if (pointerInputChange2.getToggleMessageCompanion() && pointerInputChange2.getWakelockPlusApi()) {
                long isEnabledMessage = pointerInputChange2.getIsEnabledMessage();
                long jColorUtilsCompanion = Offset.ColorUtilsCompanion(pointerInputChange2.getWakelockPlusApiCompanion(), jIsEnabledMessage2);
                long jColorUtilsCompanion2 = Offset.ColorUtilsCompanion(isEnabledMessage, jIsEnabledMessage);
                float fColorUtils = ColorUtils(jColorUtilsCompanion2) - ColorUtils(jColorUtilsCompanion);
                float fFlutterError = Offset.FlutterError(Offset.ColorUtils(jColorUtilsCompanion2, jColorUtilsCompanion)) / 2.0f;
                if (fColorUtils > 180.0f) {
                    fColorUtils -= 360.0f;
                } else if (fColorUtils < -180.0f) {
                    fColorUtils += 360.0f;
                }
                f2 += fColorUtils * fFlutterError;
                f += fFlutterError;
            }
        }
        if (f == 0.0f) {
            return 0.0f;
        }
        return f2 / f;
    }

    private static final float ColorUtils(long j) {
        if (Offset.ToggleMessage(j) == 0.0f && Offset.Messages_gKt(j) == 0.0f) {
            return 0.0f;
        }
        return ((-((float) Math.atan2(Offset.ToggleMessage(j), Offset.Messages_gKt(j)))) * 180.0f) / 3.1415927f;
    }

    public static final float IsEnabledMessageCompanion(PointerEvent pointerEvent) {
        float fColorUtils = ColorUtils(pointerEvent, true);
        float fColorUtils2 = ColorUtils(pointerEvent, false);
        if (fColorUtils == 0.0f || fColorUtils2 == 0.0f) {
            return 1.0f;
        }
        return fColorUtils / fColorUtils2;
    }

    public static final long ColorUtilsCompanion(PointerEvent pointerEvent) {
        long jIsEnabledMessage = IsEnabledMessage(pointerEvent, true);
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        if (Offset.FlutterError(jIsEnabledMessage, Offset.Companion.ColorUtilsCompanion())) {
            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
            return Offset.Companion.IsEnabledMessageCompanion();
        }
        return Offset.ColorUtilsCompanion(jIsEnabledMessage, IsEnabledMessage(pointerEvent, false));
    }

    public static final float ColorUtils(PointerEvent pointerEvent, boolean z) {
        long jIsEnabledMessage = IsEnabledMessage(pointerEvent, z);
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        float fFlutterError = 0.0f;
        if (Offset.FlutterError(jIsEnabledMessage, Offset.Companion.ColorUtilsCompanion())) {
            return 0.0f;
        }
        List<PointerInputChange> listColorUtils = pointerEvent.ColorUtils();
        int size = listColorUtils.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            PointerInputChange pointerInputChange = listColorUtils.get(i2);
            if (pointerInputChange.getToggleMessageCompanion() && pointerInputChange.getWakelockPlusApi()) {
                fFlutterError += Offset.FlutterError(Offset.ColorUtilsCompanion(z ? pointerInputChange.getIsEnabledMessage() : pointerInputChange.getWakelockPlusApiCompanion(), jIsEnabledMessage));
                i++;
            }
        }
        return fFlutterError / i;
    }

    public static final long IsEnabledMessage(PointerEvent pointerEvent, boolean z) {
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        long jIsEnabledMessageCompanion = Offset.Companion.IsEnabledMessageCompanion();
        List<PointerInputChange> listColorUtils = pointerEvent.ColorUtils();
        int size = listColorUtils.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            PointerInputChange pointerInputChange = listColorUtils.get(i2);
            if (pointerInputChange.getToggleMessageCompanion() && pointerInputChange.getWakelockPlusApi()) {
                jIsEnabledMessageCompanion = Offset.ColorUtils(jIsEnabledMessageCompanion, z ? pointerInputChange.getIsEnabledMessage() : pointerInputChange.getWakelockPlusApiCompanion());
                i++;
            }
        }
        if (i == 0) {
            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        return Offset.FlutterError(jIsEnabledMessageCompanion, i);
    }
}
