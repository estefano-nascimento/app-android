package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PressDownGesture.kt", FlutterError = "androidx.compose.foundation.text2.input.internal.selection.PressDownGestureKt$detectPressDownGesture$2", IsEnabledMessage = {0, 1, 1}, IsEnabledMessageCompanion = {32, 38}, ToggleMessage = {"L$0", "L$0", "L$1"}, ToggleMessageCompanion = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down"})
final class PressDownGestureKt$detectPressDownGesture$2 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> ColorUtils;
    int ColorUtilsCompanion;
    Object FlutterError;
    private /* synthetic */ Object IsEnabledMessage;
    final /* synthetic */ TapOnPosition IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0060 -> B:19:0x0063). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.ColorUtilsCompanion
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2b
            if (r1 == r4) goto L23
            if (r1 != r3) goto L1b
            java.lang.Object r1 = r12.FlutterError
            androidx.compose.ui.input.pointer.PointerInputChange r1 = (androidx.compose.ui.input.pointer.PointerInputChange) r1
            java.lang.Object r4 = r12.IsEnabledMessage
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r4 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r4
            kotlin.ResultKt.throwOnFailure(r13)
            goto L63
        L1b:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L23:
            java.lang.Object r1 = r12.IsEnabledMessage
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
            kotlin.ResultKt.throwOnFailure(r13)
            goto L42
        L2b:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.IsEnabledMessage
            r1 = r13
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
            r13 = r12
            kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
            r12.IsEnabledMessage = r1
            r12.ColorUtilsCompanion = r4
            r4 = 0
            java.lang.Object r13 = androidx.compose.foundation.gestures.TapGestureDetectorKt.IsEnabledMessage(r1, r2, r4, r13, r3)
            if (r13 != r0) goto L42
            return r0
        L42:
            androidx.compose.ui.input.pointer.PointerInputChange r13 = (androidx.compose.ui.input.pointer.PointerInputChange) r13
            androidx.compose.foundation.text2.input.internal.selection.TapOnPosition r4 = r12.IsEnabledMessageCompanion
            long r5 = r13.getIsEnabledMessage()
            r4.mo2onEventk4lQ0M(r5)
            kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r12.ColorUtils
            if (r4 == 0) goto L93
            r4 = r1
            r1 = r13
        L53:
            r13 = r12
            kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
            r12.IsEnabledMessage = r4
            r12.FlutterError = r1
            r12.ColorUtilsCompanion = r3
            java.lang.Object r13 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.CC.ColorUtilsCompanion(r4, r13)
            if (r13 != r0) goto L63
            return r0
        L63:
            androidx.compose.ui.input.pointer.PointerEvent r13 = (androidx.compose.ui.input.pointer.PointerEvent) r13
            java.util.List r13 = r13.ColorUtils()
            int r5 = r13.size()
            r6 = r2
        L6e:
            if (r6 >= r5) goto L8e
            java.lang.Object r7 = r13.get(r6)
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            long r8 = r7.getColorUtils()
            long r10 = r1.getColorUtils()
            boolean r8 = androidx.compose.ui.input.pointer.PointerId.ColorUtils(r8, r10)
            if (r8 == 0) goto L8b
            boolean r7 = r7.getToggleMessageCompanion()
            if (r7 == 0) goto L8b
            goto L53
        L8b:
            int r6 = r6 + 1
            goto L6e
        L8e:
            kotlin.jvm.functions.Function0<kotlin.Unit> r13 = r12.ColorUtils
            r13.invoke()
        L93:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.selection.PressDownGestureKt$detectPressDownGesture$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
        return ((PressDownGestureKt$detectPressDownGesture$2) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PressDownGestureKt$detectPressDownGesture$2 pressDownGestureKt$detectPressDownGesture$2 = new PressDownGestureKt$detectPressDownGesture$2(this.IsEnabledMessageCompanion, this.ColorUtils, continuation);
        pressDownGestureKt$detectPressDownGesture$2.IsEnabledMessage = obj;
        return pressDownGestureKt$detectPressDownGesture$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PressDownGestureKt$detectPressDownGesture$2(TapOnPosition tapOnPosition, Function0<Unit> function0, Continuation<? super PressDownGestureKt$detectPressDownGesture$2> continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = tapOnPosition;
        this.ColorUtils = function0;
    }
}
