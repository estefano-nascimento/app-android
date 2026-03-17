package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputChange;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "DragGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5", IsEnabledMessage = {0, 1, 2}, IsEnabledMessageCompanion = {234, 235, PsExtractor.VIDEO_STREAM_MASK}, ToggleMessage = {"L$0", "L$0", "L$0"}, ToggleMessageCompanion = {"$this$awaitEachGesture", "$this$awaitEachGesture", "$this$awaitEachGesture"})
final class DragGestureDetectorKt$detectDragGesturesAfterLongPress$5 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> ColorUtils;
    final /* synthetic */ Function2<PointerInputChange, Offset, Unit> ColorUtilsCompanion;
    final /* synthetic */ Function1<Offset, Unit> FlutterError;
    final /* synthetic */ Function0<Unit> IsEnabledMessage;
    int IsEnabledMessageCompanion;
    private /* synthetic */ Object WakelockPlusApiCompanion;

    /* JADX WARN: Removed duplicated region for block: B:27:0x0061 A[Catch: CancellationException -> 0x00c5, TryCatch #0 {CancellationException -> 0x00c5, blocks: (B:8:0x0016, B:31:0x008a, B:33:0x0092, B:35:0x00a0, B:37:0x00ac, B:38:0x00b4, B:39:0x00b7, B:40:0x00bd, B:13:0x0026, B:25:0x005d, B:27:0x0061, B:16:0x002e, B:22:0x0049, B:19:0x003a), top: B:46:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0092 A[Catch: CancellationException -> 0x00c5, TryCatch #0 {CancellationException -> 0x00c5, blocks: (B:8:0x0016, B:31:0x008a, B:33:0x0092, B:35:0x00a0, B:37:0x00ac, B:38:0x00b4, B:39:0x00b7, B:40:0x00bd, B:13:0x0026, B:25:0x005d, B:27:0x0061, B:16:0x002e, B:22:0x0049, B:19:0x003a), top: B:46:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bd A[Catch: CancellationException -> 0x00c5, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x00c5, blocks: (B:8:0x0016, B:31:0x008a, B:33:0x0092, B:35:0x00a0, B:37:0x00ac, B:38:0x00b4, B:39:0x00b7, B:40:0x00bd, B:13:0x0026, B:25:0x005d, B:27:0x0061, B:16:0x002e, B:22:0x0049, B:19:0x003a), top: B:46:0x000a }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
        return ((DragGestureDetectorKt$detectDragGesturesAfterLongPress$5) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DragGestureDetectorKt$detectDragGesturesAfterLongPress$5 dragGestureDetectorKt$detectDragGesturesAfterLongPress$5 = new DragGestureDetectorKt$detectDragGesturesAfterLongPress$5(this.FlutterError, this.IsEnabledMessage, this.ColorUtils, this.ColorUtilsCompanion, continuation);
        dragGestureDetectorKt$detectDragGesturesAfterLongPress$5.WakelockPlusApiCompanion = obj;
        return dragGestureDetectorKt$detectDragGesturesAfterLongPress$5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DragGestureDetectorKt$detectDragGesturesAfterLongPress$5(Function1<? super Offset, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, Function2<? super PointerInputChange, ? super Offset, Unit> function2, Continuation<? super DragGestureDetectorKt$detectDragGesturesAfterLongPress$5> continuation) {
        super(2, continuation);
        this.FlutterError = function1;
        this.IsEnabledMessage = function0;
        this.ColorUtils = function02;
        this.ColorUtilsCompanion = function2;
    }
}
