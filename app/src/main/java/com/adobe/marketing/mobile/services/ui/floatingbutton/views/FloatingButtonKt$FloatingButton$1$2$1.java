package com.adobe.marketing.mobile.services.ui.floatingbutton.views;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "FloatingButton.kt", FlutterError = "com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonKt$FloatingButton$1$2$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {109}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class FloatingButtonKt$FloatingButton$1$2$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $fbHeightDp;
    final /* synthetic */ float $fbWidthDp;
    final /* synthetic */ MutableState<Dp> $heightDp;
    final /* synthetic */ MutableState<Offset> $offsetState;
    final /* synthetic */ Function1<Offset, Unit> $onDragFinished;
    final /* synthetic */ MutableState<Dp> $widthDp;
    private /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((FloatingButtonKt$FloatingButton$1$2$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FloatingButtonKt$FloatingButton$1$2$1 floatingButtonKt$FloatingButton$1$2$1 = new FloatingButtonKt$FloatingButton$1$2$1(this.$onDragFinished, this.$offsetState, this.$widthDp, this.$fbWidthDp, this.$heightDp, this.$fbHeightDp, continuation);
        floatingButtonKt$FloatingButton$1$2$1.L$0 = obj;
        return floatingButtonKt$FloatingButton$1$2$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FloatingButtonKt$FloatingButton$1$2$1(Function1<? super Offset, Unit> function1, MutableState<Offset> mutableState, MutableState<Dp> mutableState2, float f, MutableState<Dp> mutableState3, float f2, Continuation<? super FloatingButtonKt$FloatingButton$1$2$1> continuation) {
        super(2, continuation);
        this.$onDragFinished = function1;
        this.$offsetState = mutableState;
        this.$widthDp = mutableState2;
        this.$fbWidthDp = f;
        this.$heightDp = mutableState3;
        this.$fbHeightDp = f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
            final Function1<Offset, Unit> function1 = this.$onDragFinished;
            final MutableState<Offset> mutableState = this.$offsetState;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonKt$FloatingButton$1$2$1.1
                @Override // kotlin.jvm.functions.Function0
                public final /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    function1.invoke(mutableState.getIsEnabledMessage());
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }
            };
            final MutableState<Offset> mutableState2 = this.$offsetState;
            final MutableState<Dp> mutableState3 = this.$widthDp;
            final float f = this.$fbWidthDp;
            final MutableState<Dp> mutableState4 = this.$heightDp;
            final float f2 = this.$fbHeightDp;
            this.label = 1;
            if (DragGestureDetectorKt.IsEnabledMessageCompanion(pointerInputScope, new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$2
                public final void ColorUtils(long j) {
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Offset offset) {
                    ColorUtils(offset.ColorUtils);
                    return Unit.INSTANCE;
                }
            }, function0, new Function0<Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$4
                public final void FlutterError() {
                }

                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    FlutterError();
                    return Unit.INSTANCE;
                }
            }, new Function2<PointerInputChange, Offset, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonKt$FloatingButton$1$2$1.2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(PointerInputChange pointerInputChange, Offset offset) {
                    m527invokeUv8p0NA(pointerInputChange, offset.ColorUtils);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
                public final void m527invokeUv8p0NA(PointerInputChange pointerInputChange, long j) {
                    Intrinsics.checkNotNullParameter(pointerInputChange, "");
                    PointerEventKt.IsEnabledMessageCompanion(pointerInputChange);
                    mutableState2.IsEnabledMessage(Offset.ColorUtilsCompanion(OffsetKt.ColorUtils(RangesKt.coerceIn(Offset.ToggleMessage(mutableState2.getIsEnabledMessage().ColorUtils) + Offset.ToggleMessage(j), 0.0f, pointerInputScope.IsEnabledMessageCompanion(Dp.FlutterError(mutableState3.getIsEnabledMessage().FlutterError - f))), RangesKt.coerceIn(Offset.Messages_gKt(mutableState2.getIsEnabledMessage().ColorUtils) + Offset.Messages_gKt(j), 0.0f, pointerInputScope.IsEnabledMessageCompanion(Dp.FlutterError(mutableState4.getIsEnabledMessage().FlutterError - f2))))));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
