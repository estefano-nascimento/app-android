package androidx.compose.foundation.gestures;

import br.com.topaz.heartbeat.FaceAuthorization;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Draggable.kt", FlutterError = "androidx.compose.foundation.gestures.AbstractDraggableNode$startListeningForEvents$1", IsEnabledMessage = {0, 0, 1, 1, 2, 2, 3, 4, 5}, IsEnabledMessageCompanion = {431, 433, 435, FaceAuthorization.STATUS_UNKNOWN_SENDIMAGE_ERROR, 444, 447}, ToggleMessage = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$0", "L$0"}, ToggleMessageCompanion = {"$this$launch", "event", "$this$launch", "event", "$this$launch", "event", "$this$launch", "$this$launch", "$this$launch"})
final class AbstractDraggableNode$startListeningForEvents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int ColorUtils;
    private /* synthetic */ Object ColorUtilsCompanion;
    Object FlutterError;
    final /* synthetic */ AbstractDraggableNode IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00be A[Catch: CancellationException -> 0x00f6, TryCatch #1 {CancellationException -> 0x00f6, blocks: (B:29:0x009c, B:32:0x00b8, B:34:0x00be, B:37:0x00da, B:39:0x00e0, B:11:0x002a), top: B:52:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00da A[Catch: CancellationException -> 0x00f6, TryCatch #1 {CancellationException -> 0x00f6, blocks: (B:29:0x009c, B:32:0x00b8, B:34:0x00be, B:37:0x00da, B:39:0x00e0, B:11:0x002a), top: B:52:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0109 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x007f -> B:17:0x0054). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00f3 -> B:17:0x0054). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0107 -> B:16:0x0053). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractDraggableNode$startListeningForEvents$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AbstractDraggableNode$startListeningForEvents$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/foundation/gestures/AbstractDragScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Draggable.kt", FlutterError = "androidx.compose.foundation.gestures.AbstractDraggableNode$startListeningForEvents$1$1", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {437, 438}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"$this$drag", "$this$drag"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<AbstractDragScope, Continuation<? super Unit>, Object> {
        int ColorUtils;
        final /* synthetic */ AbstractDraggableNode ColorUtilsCompanion;
        private /* synthetic */ Object FlutterError;
        Object IsEnabledMessage;
        final /* synthetic */ Ref.ObjectRef<DragEvent> IsEnabledMessageCompanion;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0083 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0081 -> B:27:0x0084). Please report as a decompilation issue!!! */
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
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2b
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r7.IsEnabledMessage
                kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                java.lang.Object r4 = r7.FlutterError
                androidx.compose.foundation.gestures.AbstractDragScope r4 = (androidx.compose.foundation.gestures.AbstractDragScope) r4
                kotlin.ResultKt.throwOnFailure(r8)
                goto L84
            L1a:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L22:
                java.lang.Object r1 = r7.FlutterError
                androidx.compose.foundation.gestures.AbstractDragScope r1 = (androidx.compose.foundation.gestures.AbstractDragScope) r1
                kotlin.ResultKt.throwOnFailure(r8)
                r4 = r1
                goto L6c
            L2b:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.FlutterError
                androidx.compose.foundation.gestures.AbstractDragScope r8 = (androidx.compose.foundation.gestures.AbstractDragScope) r8
            L32:
                kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.DragEvent> r1 = r7.IsEnabledMessageCompanion
                T r1 = r1.element
                boolean r1 = r1 instanceof androidx.compose.foundation.gestures.DragEvent.DragStopped
                if (r1 != 0) goto L88
                kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.DragEvent> r1 = r7.IsEnabledMessageCompanion
                T r1 = r1.element
                boolean r1 = r1 instanceof androidx.compose.foundation.gestures.DragEvent.DragCancelled
                if (r1 != 0) goto L88
                kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.DragEvent> r1 = r7.IsEnabledMessageCompanion
                T r1 = r1.element
                boolean r4 = r1 instanceof androidx.compose.foundation.gestures.DragEvent.DragDelta
                r5 = 0
                if (r4 == 0) goto L4e
                androidx.compose.foundation.gestures.DragEvent$DragDelta r1 = (androidx.compose.foundation.gestures.DragEvent.DragDelta) r1
                goto L4f
            L4e:
                r1 = r5
            L4f:
                if (r1 == 0) goto L6b
                androidx.compose.foundation.gestures.AbstractDraggableNode r1 = r7.ColorUtilsCompanion
                kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.DragEvent> r4 = r7.IsEnabledMessageCompanion
                T r4 = r4.element
                java.lang.String r6 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r6)
                androidx.compose.foundation.gestures.DragEvent$DragDelta r4 = (androidx.compose.foundation.gestures.DragEvent.DragDelta) r4
                r7.FlutterError = r8
                r7.IsEnabledMessage = r5
                r7.ColorUtils = r3
                java.lang.Object r1 = r1.FlutterError(r8, r4)
                if (r1 != r0) goto L6b
                return r0
            L6b:
                r4 = r8
            L6c:
                kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.DragEvent> r1 = r7.IsEnabledMessageCompanion
                androidx.compose.foundation.gestures.AbstractDraggableNode r8 = r7.ColorUtilsCompanion
                kotlinx.coroutines.channels.Channel r8 = androidx.compose.foundation.gestures.AbstractDraggableNode.IsEnabledMessage(r8)
                r5 = r7
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r7.FlutterError = r4
                r7.IsEnabledMessage = r1
                r7.ColorUtils = r2
                java.lang.Object r8 = r8.FlutterError(r5)
                if (r8 != r0) goto L84
                return r0
            L84:
                r1.element = r8
                r8 = r4
                goto L32
            L88:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractDraggableNode$startListeningForEvents$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(AbstractDragScope abstractDragScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(abstractDragScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, continuation);
            anonymousClass1.FlutterError = obj;
            return anonymousClass1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Ref.ObjectRef<DragEvent> objectRef, AbstractDraggableNode abstractDraggableNode, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.IsEnabledMessageCompanion = objectRef;
            this.ColorUtilsCompanion = abstractDraggableNode;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AbstractDraggableNode$startListeningForEvents$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AbstractDraggableNode$startListeningForEvents$1 abstractDraggableNode$startListeningForEvents$1 = new AbstractDraggableNode$startListeningForEvents$1(this.IsEnabledMessage, continuation);
        abstractDraggableNode$startListeningForEvents$1.ColorUtilsCompanion = obj;
        return abstractDraggableNode$startListeningForEvents$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AbstractDraggableNode$startListeningForEvents$1(AbstractDraggableNode abstractDraggableNode, Continuation<? super AbstractDraggableNode$startListeningForEvents$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessage = abstractDraggableNode;
    }
}
