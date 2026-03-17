package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TapAndDoubleTapGesture.kt", FlutterError = "androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$awaitSecondDown$2", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {97}, ToggleMessage = {"L$0", "J$0"}, ToggleMessageCompanion = {"$this$withTimeoutOrNull", "minUptime"})
final class TapAndDoubleTapGestureKt$awaitSecondDown$2 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super PointerInputChange>, Object> {
    long ColorUtils;
    private /* synthetic */ Object FlutterError;
    final /* synthetic */ PointerInputChange IsEnabledMessage;
    int IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0041 -> B:12:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.IsEnabledMessageCompanion
            r2 = 1
            if (r1 == 0) goto L1d
            if (r1 != r2) goto L15
            long r3 = r8.ColorUtils
            java.lang.Object r1 = r8.FlutterError
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L44
        L15:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1d:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.FlutterError
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r9 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r9
            androidx.compose.ui.input.pointer.PointerInputChange r1 = r8.IsEnabledMessage
            long r3 = r1.getWakelockPlusApiCompanionExternalSyntheticLambda1()
            r9.ToggleMessage()
            r5 = 40
            long r3 = r3 + r5
            r1 = r9
        L31:
            r9 = r8
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r8.FlutterError = r1
            r8.ColorUtils = r3
            r8.IsEnabledMessageCompanion = r2
            r5 = 0
            r6 = 3
            r7 = 0
            java.lang.Object r9 = androidx.compose.foundation.gestures.TapGestureDetectorKt.IsEnabledMessage(r1, r7, r5, r9, r6)
            if (r9 != r0) goto L44
            return r0
        L44:
            androidx.compose.ui.input.pointer.PointerInputChange r9 = (androidx.compose.ui.input.pointer.PointerInputChange) r9
            long r5 = r9.getWakelockPlusApiCompanionExternalSyntheticLambda1()
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L31
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$awaitSecondDown$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super PointerInputChange> continuation) {
        return ((TapAndDoubleTapGestureKt$awaitSecondDown$2) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TapAndDoubleTapGestureKt$awaitSecondDown$2 tapAndDoubleTapGestureKt$awaitSecondDown$2 = new TapAndDoubleTapGestureKt$awaitSecondDown$2(this.IsEnabledMessage, continuation);
        tapAndDoubleTapGestureKt$awaitSecondDown$2.FlutterError = obj;
        return tapAndDoubleTapGestureKt$awaitSecondDown$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TapAndDoubleTapGestureKt$awaitSecondDown$2(PointerInputChange pointerInputChange, Continuation<? super TapAndDoubleTapGestureKt$awaitSecondDown$2> continuation) {
        super(2, continuation);
        this.IsEnabledMessage = pointerInputChange;
    }
}
