package androidx.compose.foundation.text;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PointerMoveDetector.kt", FlutterError = "androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {41}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PointerMoveDetectorKt$detectMoves$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Offset, Unit> ColorUtilsCompanion;
    final /* synthetic */ PointerInputScope FlutterError;
    final /* synthetic */ PointerEventPass IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessageCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineContext colorUtilsCompanion = getColorUtilsCompanion();
            this.IsEnabledMessageCompanion = 1;
            if (this.FlutterError.FlutterError(new AnonymousClass1(colorUtilsCompanion, this.IsEnabledMessage, this.ColorUtilsCompanion, null), this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PointerMoveDetector.kt", FlutterError = "androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2$1", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {44}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"$this$awaitPointerEventScope", "previousPosition"})
    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        int ColorUtils;
        Object ColorUtilsCompanion;
        final /* synthetic */ Function1<Offset, Unit> FlutterError;
        final /* synthetic */ CoroutineContext IsEnabledMessage;
        final /* synthetic */ PointerEventPass IsEnabledMessageCompanion;
        private /* synthetic */ Object ToggleMessage;

        /* JADX WARN: Path cross not found for [B:16:0x0056, B:20:0x006e], limit reached: 27 */
        /* JADX WARN: Path cross not found for [B:18:0x0062, B:20:0x006e], limit reached: 27 */
        /* JADX WARN: Path cross not found for [B:20:0x006e, B:16:0x0056], limit reached: 27 */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x009f  */
        /* JADX WARN: Type inference failed for: r8v15, types: [T, androidx.compose.ui.geometry.Offset] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0043 -> B:14:0x0046). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.ColorUtils
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r7.ColorUtilsCompanion
                kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                java.lang.Object r3 = r7.ToggleMessage
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r3 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r3
                kotlin.ResultKt.throwOnFailure(r8)
                goto L46
            L17:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1f:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.ToggleMessage
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r8 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r8
                kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                r1.<init>()
                r3 = r8
            L2c:
                kotlin.coroutines.CoroutineContext r8 = r7.IsEnabledMessage
                boolean r8 = kotlinx.coroutines.JobKt.IsEnabledMessage(r8)
                if (r8 == 0) goto L9f
                androidx.compose.ui.input.pointer.PointerEventPass r8 = r7.IsEnabledMessageCompanion
                r4 = r7
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r7.ToggleMessage = r3
                r7.ColorUtilsCompanion = r1
                r7.ColorUtils = r2
                java.lang.Object r8 = r3.ColorUtils(r8, r4)
                if (r8 != r0) goto L46
                return r0
            L46:
                androidx.compose.ui.input.pointer.PointerEvent r8 = (androidx.compose.ui.input.pointer.PointerEvent) r8
                int r4 = r8.ColorUtils
                androidx.compose.ui.input.pointer.PointerEventType$Companion r5 = androidx.compose.ui.input.pointer.PointerEventType.INSTANCE
                int r5 = androidx.compose.ui.input.pointer.PointerEventType.Companion.FlutterError()
                boolean r5 = androidx.compose.ui.input.pointer.PointerEventType.ColorUtils(r4, r5)
                if (r5 != 0) goto L6e
                androidx.compose.ui.input.pointer.PointerEventType$Companion r5 = androidx.compose.ui.input.pointer.PointerEventType.INSTANCE
                int r5 = androidx.compose.ui.input.pointer.PointerEventType.Companion.ColorUtilsCompanion()
                boolean r5 = androidx.compose.ui.input.pointer.PointerEventType.ColorUtils(r4, r5)
                if (r5 != 0) goto L6e
                androidx.compose.ui.input.pointer.PointerEventType$Companion r5 = androidx.compose.ui.input.pointer.PointerEventType.INSTANCE
                int r5 = androidx.compose.ui.input.pointer.PointerEventType.Companion.IsEnabledMessage()
                boolean r4 = androidx.compose.ui.input.pointer.PointerEventType.ColorUtils(r4, r5)
                if (r4 == 0) goto L2c
            L6e:
                java.util.List r8 = r8.ColorUtils()
                java.lang.Object r8 = kotlin.collections.CollectionsKt.first(r8)
                androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
                long r4 = r8.getIsEnabledMessage()
                androidx.compose.ui.geometry.Offset r8 = androidx.compose.ui.geometry.Offset.ColorUtilsCompanion(r4)
                long r4 = r8.ColorUtils
                T r6 = r1.element
                boolean r4 = androidx.compose.ui.geometry.Offset.FlutterError(r4, r6)
                if (r4 == 0) goto L8b
                r8 = 0
            L8b:
                if (r8 == 0) goto L2c
                kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r4 = r7.FlutterError
                long r5 = r8.ColorUtils
                androidx.compose.ui.geometry.Offset r8 = androidx.compose.ui.geometry.Offset.ColorUtilsCompanion(r5)
                r1.element = r8
                androidx.compose.ui.geometry.Offset r8 = androidx.compose.ui.geometry.Offset.ColorUtilsCompanion(r5)
                r4.invoke(r8)
                goto L2c
            L9f:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.FlutterError, continuation);
            anonymousClass1.ToggleMessage = obj;
            return anonymousClass1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(CoroutineContext coroutineContext, PointerEventPass pointerEventPass, Function1<? super Offset, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.IsEnabledMessage = coroutineContext;
            this.IsEnabledMessageCompanion = pointerEventPass;
            this.FlutterError = function1;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PointerMoveDetectorKt$detectMoves$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PointerMoveDetectorKt$detectMoves$2(this.FlutterError, this.IsEnabledMessage, this.ColorUtilsCompanion, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    PointerMoveDetectorKt$detectMoves$2(PointerInputScope pointerInputScope, PointerEventPass pointerEventPass, Function1<? super Offset, Unit> function1, Continuation<? super PointerMoveDetectorKt$detectMoves$2> continuation) {
        super(2, continuation);
        this.FlutterError = pointerInputScope;
        this.IsEnabledMessage = pointerEventPass;
        this.ColorUtilsCompanion = function1;
    }
}
