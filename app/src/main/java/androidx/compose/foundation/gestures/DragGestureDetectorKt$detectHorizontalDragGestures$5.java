package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "DragGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5", IsEnabledMessage = {0, 1, 1}, IsEnabledMessageCompanion = {538, 540, 551}, ToggleMessage = {"L$0", "L$0", "L$1"}, ToggleMessageCompanion = {"$this$awaitEachGesture", "$this$awaitEachGesture", "overSlop"})
final class DragGestureDetectorKt$detectHorizontalDragGestures$5 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
    Object ColorUtils;
    final /* synthetic */ Function0<Unit> ColorUtilsCompanion;
    final /* synthetic */ Function0<Unit> FlutterError;
    final /* synthetic */ Function1<Offset, Unit> IsEnabledMessage;
    final /* synthetic */ Function2<PointerInputChange, Float, Unit> IsEnabledMessageCompanion;
    int Messages_gKt;
    private /* synthetic */ Object WakelockPlusApi;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bb  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.Messages_gKt
            r2 = 3
            r3 = 1
            r4 = 2
            r5 = 0
            if (r1 == 0) goto L34
            if (r1 == r3) goto L2b
            if (r1 == r4) goto L1f
            if (r1 != r2) goto L17
            kotlin.ResultKt.throwOnFailure(r13)
            goto Lad
        L17:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1f:
            java.lang.Object r1 = r12.ColorUtils
            kotlin.jvm.internal.Ref$FloatRef r1 = (kotlin.jvm.internal.Ref.FloatRef) r1
            java.lang.Object r3 = r12.WakelockPlusApi
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r3 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r3
            kotlin.ResultKt.throwOnFailure(r13)
            goto L74
        L2b:
            java.lang.Object r1 = r12.WakelockPlusApi
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
            kotlin.ResultKt.throwOnFailure(r13)
            r3 = r1
            goto L4c
        L34:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.WakelockPlusApi
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r13 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r13
            r1 = r12
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r12.WakelockPlusApi = r13
            r12.Messages_gKt = r3
            r3 = 0
            java.lang.Object r1 = androidx.compose.foundation.gestures.TapGestureDetectorKt.IsEnabledMessage(r13, r3, r5, r1, r4)
            if (r1 != r0) goto L4a
            return r0
        L4a:
            r3 = r13
            r13 = r1
        L4c:
            androidx.compose.ui.input.pointer.PointerInputChange r13 = (androidx.compose.ui.input.pointer.PointerInputChange) r13
            kotlin.jvm.internal.Ref$FloatRef r1 = new kotlin.jvm.internal.Ref$FloatRef
            r1.<init>()
            long r7 = r13.getColorUtils()
            int r9 = r13.getWakelockPlusApiCompanionExternalSyntheticLambda0()
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5$drag$1 r13 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5$drag$1
            r13.<init>()
            r10 = r13
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r11 = r12
            kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
            r12.WakelockPlusApi = r3
            r12.ColorUtils = r1
            r12.Messages_gKt = r4
            r6 = r3
            java.lang.Object r13 = androidx.compose.foundation.gestures.DragGestureDetectorKt.IsEnabledMessage(r6, r7, r9, r10, r11)
            if (r13 != r0) goto L74
            return r0
        L74:
            androidx.compose.ui.input.pointer.PointerInputChange r13 = (androidx.compose.ui.input.pointer.PointerInputChange) r13
            if (r13 == 0) goto Lc0
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r4 = r12.IsEnabledMessage
            long r6 = r13.getIsEnabledMessage()
            androidx.compose.ui.geometry.Offset r6 = androidx.compose.ui.geometry.Offset.ColorUtilsCompanion(r6)
            r4.invoke(r6)
            kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Float, kotlin.Unit> r4 = r12.IsEnabledMessageCompanion
            float r1 = r1.element
            java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
            r4.invoke(r13, r1)
            long r6 = r13.getColorUtils()
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5$1 r13 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5$1
            kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Float, kotlin.Unit> r1 = r12.IsEnabledMessageCompanion
            r13.<init>()
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            r1 = r12
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r12.WakelockPlusApi = r5
            r12.ColorUtils = r5
            r12.Messages_gKt = r2
            java.lang.Object r13 = androidx.compose.foundation.gestures.DragGestureDetectorKt.IsEnabledMessage(r3, r6, r13, r1)
            if (r13 != r0) goto Lad
            return r0
        Lad:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto Lbb
            kotlin.jvm.functions.Function0<kotlin.Unit> r13 = r12.ColorUtilsCompanion
            r13.invoke()
            goto Lc0
        Lbb:
            kotlin.jvm.functions.Function0<kotlin.Unit> r13 = r12.FlutterError
            r13.invoke()
        Lc0:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
        return ((DragGestureDetectorKt$detectHorizontalDragGestures$5) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DragGestureDetectorKt$detectHorizontalDragGestures$5 dragGestureDetectorKt$detectHorizontalDragGestures$5 = new DragGestureDetectorKt$detectHorizontalDragGestures$5(this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.FlutterError, continuation);
        dragGestureDetectorKt$detectHorizontalDragGestures$5.WakelockPlusApi = obj;
        return dragGestureDetectorKt$detectHorizontalDragGestures$5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    private DragGestureDetectorKt$detectHorizontalDragGestures$5(Function1<? super Offset, Unit> function1, Function2<? super PointerInputChange, ? super Float, Unit> function2, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super DragGestureDetectorKt$detectHorizontalDragGestures$5> continuation) {
        super(2, continuation);
        this.IsEnabledMessage = function1;
        this.IsEnabledMessageCompanion = function2;
        this.ColorUtilsCompanion = function0;
        this.FlutterError = function02;
    }
}
