package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import androidx.compose.ui.geometry.Offset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a2\u0010\n\u001a\u00020\u0004*\u00020\b2\u0006\u0010\u0001\u001a\u00020\t2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a2\u0010\f\u001a\u00020\u0004*\u00020\b2\u0006\u0010\u0001\u001a\u00020\t2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000b\u001a:\u0010\u000f\u001a\u00020\u0004*\u00020\b2\u0006\u0010\u0001\u001a\u00020\t2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"", "p0", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "", "p1", "ColorUtils", "(JLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/input/pointer/PointerEvent;", "Landroidx/compose/ui/geometry/Offset;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/input/pointer/PointerEvent;JLkotlin/jvm/functions/Function1;)V", "FlutterError", "", "p2", "IsEnabledMessage", "(Landroidx/compose/ui/input/pointer/PointerEvent;JLkotlin/jvm/functions/Function1;Z)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PointerInteropUtils_androidKt {
    public static final void FlutterError(PointerEvent pointerEvent, long j, Function1<? super MotionEvent, Unit> function1) {
        IsEnabledMessage(pointerEvent, j, function1, false);
    }

    public static final void IsEnabledMessageCompanion(PointerEvent pointerEvent, long j, Function1<? super MotionEvent, Unit> function1) {
        IsEnabledMessage(pointerEvent, j, function1, true);
    }

    public static final void ColorUtils(long j, Function1<? super MotionEvent, Unit> function1) {
        MotionEvent motionEventObtain = MotionEvent.obtain(j, j, 3, 0.0f, 0.0f, 0);
        motionEventObtain.setSource(0);
        function1.invoke(motionEventObtain);
        motionEventObtain.recycle();
    }

    private static final void IsEnabledMessage(PointerEvent pointerEvent, long j, Function1<? super MotionEvent, Unit> function1, boolean z) {
        InternalPointerEvent internalPointerEvent = pointerEvent.ColorUtilsCompanion;
        MotionEvent colorUtilsCompanion = internalPointerEvent != null ? internalPointerEvent.ColorUtils.getColorUtilsCompanion() : null;
        if (colorUtilsCompanion == null) {
            throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.".toString());
        }
        int action = colorUtilsCompanion.getAction();
        if (z) {
            colorUtilsCompanion.setAction(3);
        }
        colorUtilsCompanion.offsetLocation(-Offset.ToggleMessage(j), -Offset.Messages_gKt(j));
        function1.invoke(colorUtilsCompanion);
        colorUtilsCompanion.offsetLocation(Offset.ToggleMessage(j), Offset.Messages_gKt(j));
        colorUtilsCompanion.setAction(action);
    }
}
