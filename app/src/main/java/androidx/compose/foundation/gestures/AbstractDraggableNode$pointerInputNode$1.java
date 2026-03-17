package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Draggable.kt", FlutterError = "androidx.compose.foundation.gestures.AbstractDraggableNode$pointerInputNode$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {456}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class AbstractDraggableNode$pointerInputNode$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object ColorUtils;
    int ColorUtilsCompanion;
    final /* synthetic */ AbstractDraggableNode IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtilsCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.ColorUtils;
            if (!this.IsEnabledMessageCompanion.WakelockPlusApiCompanion) {
                return Unit.INSTANCE;
            }
            this.ColorUtilsCompanion = 1;
            if (CoroutineScopeKt.IsEnabledMessageCompanion(new AnonymousClass1(pointerInputScope, this.IsEnabledMessageCompanion, null), this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AbstractDraggableNode$pointerInputNode$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Draggable.kt", FlutterError = "androidx.compose.foundation.gestures.AbstractDraggableNode$pointerInputNode$1$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {458}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$coroutineScope"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AbstractDraggableNode ColorUtils;
        private /* synthetic */ Object FlutterError;
        int IsEnabledMessage;
        final /* synthetic */ PointerInputScope IsEnabledMessageCompanion;

        /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.IsEnabledMessage
                r2 = 1
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                java.lang.Object r0 = r7.FlutterError
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.util.concurrent.CancellationException -> L13
                goto L48
            L13:
                r8 = move-exception
                goto L42
            L15:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1d:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.FlutterError
                kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
                androidx.compose.ui.input.pointer.PointerInputScope r1 = r7.IsEnabledMessageCompanion     // Catch: java.util.concurrent.CancellationException -> L3e
                androidx.compose.foundation.gestures.AbstractDraggableNode$pointerInputNode$1$1$1 r3 = new androidx.compose.foundation.gestures.AbstractDraggableNode$pointerInputNode$1$1$1     // Catch: java.util.concurrent.CancellationException -> L3e
                androidx.compose.foundation.gestures.AbstractDraggableNode r4 = r7.ColorUtils     // Catch: java.util.concurrent.CancellationException -> L3e
                r5 = 0
                r3.<init>(r8, r4, r5)     // Catch: java.util.concurrent.CancellationException -> L3e
                kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3     // Catch: java.util.concurrent.CancellationException -> L3e
                r4 = r7
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.util.concurrent.CancellationException -> L3e
                r7.FlutterError = r8     // Catch: java.util.concurrent.CancellationException -> L3e
                r7.IsEnabledMessage = r2     // Catch: java.util.concurrent.CancellationException -> L3e
                java.lang.Object r8 = r1.FlutterError(r3, r4)     // Catch: java.util.concurrent.CancellationException -> L3e
                if (r8 != r0) goto L48
                return r0
            L3e:
                r0 = move-exception
                r6 = r0
                r0 = r8
                r8 = r6
            L42:
                boolean r0 = kotlinx.coroutines.CoroutineScopeKt.FlutterError(r0)
                if (r0 == 0) goto L4b
            L48:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L4b:
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractDraggableNode$pointerInputNode$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AbstractDraggableNode$pointerInputNode$1$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Draggable.kt", FlutterError = "androidx.compose.foundation.gestures.AbstractDraggableNode$pointerInputNode$1$1$1", IsEnabledMessage = {0, 1, 1}, IsEnabledMessageCompanion = {460, 475}, ToggleMessage = {"L$0", "L$0", "I$0"}, ToggleMessageCompanion = {"$this$awaitPointerEventScope", "$this$awaitPointerEventScope", "isDragSuccessful"})
        static final class C00121 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ CoroutineScope ColorUtils;
            Object ColorUtilsCompanion;
            int FlutterError;
            Object IsEnabledMessage;
            int IsEnabledMessageCompanion;
            final /* synthetic */ AbstractDraggableNode WakelockPlusApi;
            private /* synthetic */ Object WakelockPlusApiCompanion;

            /* JADX WARN: Can't wrap try/catch for region: R(11:25|(1:27)|91|89|29|85|30|31|95|32|(1:34)(8:35|97|36|37|(0)(0)|68|18|(2:83|84)(0))) */
            /* JADX WARN: Can't wrap try/catch for region: R(12:25|(1:27)|91|28|89|29|85|30|31|95|32|(1:34)(8:35|97|36|37|(0)(0)|68|18|(2:83|84)(0))) */
            /* JADX WARN: Can't wrap try/catch for region: R(9:6|(3:93|7|8)|97|36|37|(3:39|(1:41)(1:42)|43)(1:67)|68|18|(5:20|(1:22)|16|23|(12:25|(1:27)|91|28|89|29|85|30|31|95|32|(1:34)(8:35|97|36|37|(0)(0)|68|18|(2:83|84)(0)))(3:82|18|(0)(0)))(0)) */
            /* JADX WARN: Code restructure failed: missing block: B:44:0x0156, code lost:
            
                r0 = th;
             */
            /* JADX WARN: Code restructure failed: missing block: B:46:0x0159, code lost:
            
                r0 = e;
             */
            /* JADX WARN: Code restructure failed: missing block: B:48:0x015b, code lost:
            
                r0 = th;
             */
            /* JADX WARN: Code restructure failed: missing block: B:50:0x015d, code lost:
            
                r0 = e;
             */
            /* JADX WARN: Code restructure failed: missing block: B:52:0x015f, code lost:
            
                r0 = e;
             */
            /* JADX WARN: Code restructure failed: missing block: B:53:0x0160, code lost:
            
                r22 = r3;
                r23 = r4;
                r20 = r5;
                r12 = r6;
                r19 = r9;
                r13 = null;
                r18 = 1;
             */
            /* JADX WARN: Code restructure failed: missing block: B:56:0x0173, code lost:
            
                r0 = e;
             */
            /* JADX WARN: Code restructure failed: missing block: B:57:0x0174, code lost:
            
                r22 = r3;
                r23 = r4;
                r20 = r5;
                r12 = r6;
                r18 = r8;
                r19 = r9;
                r13 = null;
             */
            /* JADX WARN: Code restructure failed: missing block: B:58:0x0181, code lost:
            
                r0 = th;
             */
            /* JADX WARN: Code restructure failed: missing block: B:59:0x0182, code lost:
            
                r22 = r3;
                r12 = r6;
                r13 = r7;
             */
            /* JADX WARN: Code restructure failed: missing block: B:60:0x0186, code lost:
            
                r6 = r12;
                r3 = r22;
             */
            /* JADX WARN: Code restructure failed: missing block: B:61:0x018a, code lost:
            
                r0 = e;
             */
            /* JADX WARN: Code restructure failed: missing block: B:62:0x018b, code lost:
            
                r22 = r3;
                r23 = r4;
                r20 = r5;
                r12 = r6;
                r13 = r7;
                r18 = r8;
                r19 = r9;
             */
            /* JADX WARN: Code restructure failed: missing block: B:63:0x0197, code lost:
            
                r4 = r20;
                r3 = r22;
                r2 = r23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:99:0x01ba, code lost:
            
                r5 = androidx.compose.foundation.gestures.DragEvent.DragCancelled.INSTANCE;
             */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0095  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x010e  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x01a3  */
            /* JADX WARN: Removed duplicated region for block: B:67:0x01b5  */
            /* JADX WARN: Removed duplicated region for block: B:69:0x01ca A[Catch: all -> 0x01cb, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x01cb, blocks: (B:64:0x019d, B:69:0x01ca), top: B:87:0x019d }] */
            /* JADX WARN: Removed duplicated region for block: B:74:0x01e2  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x0229  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x0236  */
            /* JADX WARN: Removed duplicated region for block: B:83:0x023c  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00ec -> B:97:0x00f3). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0236 -> B:18:0x005c). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r27) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 575
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractDraggableNode$pointerInputNode$1.AnonymousClass1.C00121.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                return ((C00121) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00121 c00121 = new C00121(this.ColorUtils, this.WakelockPlusApi, continuation);
                c00121.WakelockPlusApiCompanion = obj;
                return c00121;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00121(CoroutineScope coroutineScope, AbstractDraggableNode abstractDraggableNode, Continuation<? super C00121> continuation) {
                super(2, continuation);
                this.ColorUtils = coroutineScope;
                this.WakelockPlusApi = abstractDraggableNode;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.IsEnabledMessageCompanion, this.ColorUtils, continuation);
            anonymousClass1.FlutterError = obj;
            return anonymousClass1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(PointerInputScope pointerInputScope, AbstractDraggableNode abstractDraggableNode, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.IsEnabledMessageCompanion = pointerInputScope;
            this.ColorUtils = abstractDraggableNode;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((AbstractDraggableNode$pointerInputNode$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AbstractDraggableNode$pointerInputNode$1 abstractDraggableNode$pointerInputNode$1 = new AbstractDraggableNode$pointerInputNode$1(this.IsEnabledMessageCompanion, continuation);
        abstractDraggableNode$pointerInputNode$1.ColorUtils = obj;
        return abstractDraggableNode$pointerInputNode$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AbstractDraggableNode$pointerInputNode$1(AbstractDraggableNode abstractDraggableNode, Continuation<? super AbstractDraggableNode$pointerInputNode$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = abstractDraggableNode;
    }
}
