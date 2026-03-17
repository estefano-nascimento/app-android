package androidx.compose.ui.input.pointer;

import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInteropFilter;
import androidx.compose.ui.layout.LayoutCoordinates;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInteropFilter$pointerInputFilter$1;", "Landroidx/compose/ui/input/pointer/PointerInputFilter;", "Landroidx/compose/ui/input/pointer/PointerEvent;", "p0", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/input/pointer/PointerEvent;)V", "FlutterError", "()V", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "p1", "Landroidx/compose/ui/unit/IntSize;", "p2", "IsEnabledMessage", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;)V", "", "()Z", "Landroidx/compose/ui/input/pointer/PointerInteropFilter$DispatchToViewState;", "ColorUtils", "Landroidx/compose/ui/input/pointer/PointerInteropFilter$DispatchToViewState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PointerInteropFilter$pointerInputFilter$1 extends PointerInputFilter {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private PointerInteropFilter.DispatchToViewState FlutterError = PointerInteropFilter.DispatchToViewState.Unknown;
    final /* synthetic */ PointerInteropFilter IsEnabledMessageCompanion;

    @Override // androidx.compose.ui.input.pointer.PointerInputFilter
    public final boolean IsEnabledMessage() {
        return true;
    }

    PointerInteropFilter$pointerInputFilter$1(PointerInteropFilter pointerInteropFilter) {
        this.IsEnabledMessageCompanion = pointerInteropFilter;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputFilter
    public final void IsEnabledMessage(PointerEvent pointerEvent, PointerEventPass pointerEventPass) {
        boolean z;
        List<PointerInputChange> listColorUtils = pointerEvent.ColorUtils();
        if (this.IsEnabledMessageCompanion.ColorUtilsCompanion) {
            z = true;
            break;
        }
        int size = listColorUtils.size();
        for (int i = 0; i < size; i++) {
            PointerInputChange pointerInputChange = listColorUtils.get(i);
            if (PointerEventKt.FlutterError(pointerInputChange) || PointerEventKt.IsEnabledMessage(pointerInputChange)) {
                z = true;
                break;
            }
        }
        z = false;
        if (this.FlutterError != PointerInteropFilter.DispatchToViewState.NotDispatching) {
            if (pointerEventPass == PointerEventPass.Initial && z) {
                ColorUtilsCompanion(pointerEvent);
            }
            if (pointerEventPass == PointerEventPass.Final && !z) {
                ColorUtilsCompanion(pointerEvent);
            }
        }
        if (pointerEventPass == PointerEventPass.Final) {
            int size2 = listColorUtils.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (!PointerEventKt.IsEnabledMessage(listColorUtils.get(i2))) {
                    return;
                }
            }
            this.FlutterError = PointerInteropFilter.DispatchToViewState.Unknown;
            this.IsEnabledMessageCompanion.ColorUtilsCompanion = false;
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputFilter
    public final void FlutterError() {
        if (this.FlutterError == PointerInteropFilter.DispatchToViewState.Dispatching) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            final PointerInteropFilter pointerInteropFilter = this.IsEnabledMessageCompanion;
            PointerInteropUtils_androidKt.ColorUtils(jUptimeMillis, new Function1<MotionEvent, Unit>() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$onCancel$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(MotionEvent motionEvent) {
                    ColorUtilsCompanion(motionEvent);
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(MotionEvent motionEvent) {
                    Function1<? super MotionEvent, Boolean> function1 = pointerInteropFilter.ColorUtils;
                    if (function1 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        function1 = null;
                    }
                    function1.invoke(motionEvent);
                }

                {
                    super(1);
                }
            });
            this.FlutterError = PointerInteropFilter.DispatchToViewState.Unknown;
            this.IsEnabledMessageCompanion.ColorUtilsCompanion = false;
        }
    }

    private final void ColorUtilsCompanion(PointerEvent p0) {
        List<PointerInputChange> listColorUtils = p0.ColorUtils();
        int size = listColorUtils.size();
        for (int i = 0; i < size; i++) {
            PointerInputChange pointerInputChange = listColorUtils.get(i);
            if (pointerInputChange.ColorUtilsCompanion.ColorUtils || pointerInputChange.ColorUtilsCompanion.IsEnabledMessageCompanion) {
                if (this.FlutterError == PointerInteropFilter.DispatchToViewState.Dispatching) {
                    LayoutCoordinates layoutCoordinates = this.ColorUtils;
                    if (layoutCoordinates != null) {
                        Offset.Companion companion = Offset.ColorUtilsCompanion;
                        long jIsEnabledMessage = layoutCoordinates.IsEnabledMessage(Offset.Companion.IsEnabledMessageCompanion());
                        final PointerInteropFilter pointerInteropFilter = this.IsEnabledMessageCompanion;
                        PointerInteropUtils_androidKt.IsEnabledMessageCompanion(p0, jIsEnabledMessage, new Function1<MotionEvent, Unit>() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$dispatchToView$2
                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(MotionEvent motionEvent) {
                                IsEnabledMessageCompanion(motionEvent);
                                return Unit.INSTANCE;
                            }

                            public final void IsEnabledMessageCompanion(MotionEvent motionEvent) {
                                Function1<? super MotionEvent, Boolean> function1 = pointerInteropFilter.ColorUtils;
                                if (function1 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("");
                                    function1 = null;
                                }
                                function1.invoke(motionEvent);
                            }

                            {
                                super(1);
                            }
                        });
                    } else {
                        throw new IllegalStateException("layoutCoordinates not set".toString());
                    }
                }
                this.FlutterError = PointerInteropFilter.DispatchToViewState.NotDispatching;
                return;
            }
        }
        LayoutCoordinates layoutCoordinates2 = this.ColorUtils;
        if (layoutCoordinates2 != null) {
            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
            long jIsEnabledMessage2 = layoutCoordinates2.IsEnabledMessage(Offset.Companion.IsEnabledMessageCompanion());
            final PointerInteropFilter pointerInteropFilter2 = this.IsEnabledMessageCompanion;
            PointerInteropUtils_androidKt.FlutterError(p0, jIsEnabledMessage2, new Function1<MotionEvent, Unit>() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$dispatchToView$3
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(MotionEvent motionEvent) {
                    IsEnabledMessage(motionEvent);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(MotionEvent motionEvent) {
                    PointerInteropFilter.DispatchToViewState dispatchToViewState;
                    Function1<? super MotionEvent, Boolean> function1 = null;
                    if (motionEvent.getActionMasked() == 0) {
                        PointerInteropFilter$pointerInputFilter$1 pointerInteropFilter$pointerInputFilter$1 = this.IsEnabledMessage;
                        Function1<? super MotionEvent, Boolean> function12 = pointerInteropFilter2.ColorUtils;
                        if (function12 != null) {
                            function1 = function12;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("");
                        }
                        if (function1.invoke(motionEvent).booleanValue()) {
                            dispatchToViewState = PointerInteropFilter.DispatchToViewState.Dispatching;
                        } else {
                            dispatchToViewState = PointerInteropFilter.DispatchToViewState.NotDispatching;
                        }
                        pointerInteropFilter$pointerInputFilter$1.FlutterError = dispatchToViewState;
                        return;
                    }
                    Function1<? super MotionEvent, Boolean> function13 = pointerInteropFilter2.ColorUtils;
                    if (function13 != null) {
                        function1 = function13;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                    }
                    function1.invoke(motionEvent);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            });
            if (this.FlutterError == PointerInteropFilter.DispatchToViewState.Dispatching) {
                int size2 = listColorUtils.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    PointerInputChange pointerInputChange2 = listColorUtils.get(i2);
                    pointerInputChange2.ColorUtilsCompanion.ColorUtils = true;
                    pointerInputChange2.ColorUtilsCompanion.IsEnabledMessageCompanion = true;
                }
                InternalPointerEvent colorUtilsCompanion = p0.getColorUtilsCompanion();
                if (colorUtilsCompanion != null) {
                    colorUtilsCompanion.ColorUtilsCompanion = !this.IsEnabledMessageCompanion.ColorUtilsCompanion;
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("layoutCoordinates not set".toString());
    }
}
