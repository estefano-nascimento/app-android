package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.TransformEvent;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputScope;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Transformable.kt", FlutterError = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {155}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class TransformableNode$pointerInputNode$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object ColorUtils;
    final /* synthetic */ TransformableNode IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessageCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.ColorUtils;
            if (!this.IsEnabledMessage.FlutterError) {
                return Unit.INSTANCE;
            }
            this.IsEnabledMessageCompanion = 1;
            if (CoroutineScopeKt.IsEnabledMessageCompanion(new AnonymousClass1(pointerInputScope, this.IsEnabledMessage, null), this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Transformable.kt", FlutterError = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {174}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ColorUtils;
        final /* synthetic */ TransformableNode ColorUtilsCompanion;
        final /* synthetic */ PointerInputScope IsEnabledMessage;
        private /* synthetic */ Object IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Transformable.kt", FlutterError = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1", IsEnabledMessage = {0, 0, 1}, IsEnabledMessageCompanion = {158, 161}, ToggleMessage = {"L$0", "L$1", "L$0"}, ToggleMessageCompanion = {"$this$launch", "event", "$this$launch"})
        static final class C00181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            Object ColorUtils;
            Object ColorUtilsCompanion;
            private /* synthetic */ Object FlutterError;
            final /* synthetic */ TransformableNode IsEnabledMessage;
            int IsEnabledMessageCompanion;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0087  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0061 -> B:14:0x0037). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0084 -> B:14:0x0037). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:28:0x0037
                	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
                	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
                	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
                	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r9.IsEnabledMessageCompanion
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L2e
                    if (r1 == r3) goto L1e
                    if (r1 != r2) goto L16
                    java.lang.Object r1 = r9.FlutterError
                    kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                    kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.util.concurrent.CancellationException -> L36
                    goto L36
                L16:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r0)
                    throw r10
                L1e:
                    java.lang.Object r1 = r9.ColorUtils
                    kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                    java.lang.Object r4 = r9.ColorUtilsCompanion
                    kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
                    java.lang.Object r5 = r9.FlutterError
                    kotlinx.coroutines.CoroutineScope r5 = (kotlinx.coroutines.CoroutineScope) r5
                    kotlin.ResultKt.throwOnFailure(r10)
                    goto L5b
                L2e:
                    kotlin.ResultKt.throwOnFailure(r10)
                    java.lang.Object r10 = r9.FlutterError
                    r1 = r10
                    kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                L36:
                    r5 = r1
                L37:
                    boolean r10 = kotlinx.coroutines.CoroutineScopeKt.FlutterError(r5)
                    if (r10 == 0) goto L87
                    kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                    r1.<init>()
                    androidx.compose.foundation.gestures.TransformableNode r10 = r9.IsEnabledMessage
                    kotlinx.coroutines.channels.Channel r10 = androidx.compose.foundation.gestures.TransformableNode.IsEnabledMessageCompanion(r10)
                    r4 = r9
                    kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                    r9.FlutterError = r5
                    r9.ColorUtilsCompanion = r1
                    r9.ColorUtils = r1
                    r9.IsEnabledMessageCompanion = r3
                    java.lang.Object r10 = r10.FlutterError(r4)
                    if (r10 != r0) goto L5a
                    return r0
                L5a:
                    r4 = r1
                L5b:
                    r1.element = r10
                    T r10 = r4.element
                    boolean r10 = r10 instanceof androidx.compose.foundation.gestures.TransformEvent.TransformStarted
                    if (r10 == 0) goto L37
                    androidx.compose.foundation.gestures.TransformableNode r10 = r9.IsEnabledMessage     // Catch: java.util.concurrent.CancellationException -> L37
                    androidx.compose.foundation.gestures.TransformableState r10 = androidx.compose.foundation.gestures.TransformableNode.IsEnabledMessage(r10)     // Catch: java.util.concurrent.CancellationException -> L37
                    androidx.compose.foundation.MutatePriority r1 = androidx.compose.foundation.MutatePriority.UserInput     // Catch: java.util.concurrent.CancellationException -> L37
                    androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1$1 r6 = new androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1$1     // Catch: java.util.concurrent.CancellationException -> L37
                    androidx.compose.foundation.gestures.TransformableNode r7 = r9.IsEnabledMessage     // Catch: java.util.concurrent.CancellationException -> L37
                    r8 = 0
                    r6.<init>(r4, r7, r8)     // Catch: java.util.concurrent.CancellationException -> L37
                    kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6     // Catch: java.util.concurrent.CancellationException -> L37
                    r4 = r9
                    kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.util.concurrent.CancellationException -> L37
                    r9.FlutterError = r5     // Catch: java.util.concurrent.CancellationException -> L37
                    r9.ColorUtilsCompanion = r8     // Catch: java.util.concurrent.CancellationException -> L37
                    r9.ColorUtils = r8     // Catch: java.util.concurrent.CancellationException -> L37
                    r9.IsEnabledMessageCompanion = r2     // Catch: java.util.concurrent.CancellationException -> L37
                    java.lang.Object r10 = r10.ColorUtils(r1, r6, r4)     // Catch: java.util.concurrent.CancellationException -> L37
                    if (r10 != r0) goto L37
                    return r0
                L87:
                    kotlin.Unit r10 = kotlin.Unit.INSTANCE
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1.AnonymousClass1.C00181.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/foundation/gestures/TransformScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Transformable.kt", FlutterError = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {166}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$transform"})
            static final class C00191 extends SuspendLambda implements Function2<TransformScope, Continuation<? super Unit>, Object> {
                int ColorUtils;
                final /* synthetic */ Ref.ObjectRef<TransformEvent> ColorUtilsCompanion;
                Object FlutterError;
                private /* synthetic */ Object IsEnabledMessage;
                final /* synthetic */ TransformableNode IsEnabledMessageCompanion;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0061 -> B:20:0x0064). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                    /*
                        r6 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r1 = r6.ColorUtils
                        r2 = 1
                        if (r1 == 0) goto L1f
                        if (r1 != r2) goto L17
                        java.lang.Object r1 = r6.FlutterError
                        kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                        java.lang.Object r3 = r6.IsEnabledMessage
                        androidx.compose.foundation.gestures.TransformScope r3 = (androidx.compose.foundation.gestures.TransformScope) r3
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L64
                    L17:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r0)
                        throw r7
                    L1f:
                        kotlin.ResultKt.throwOnFailure(r7)
                        java.lang.Object r7 = r6.IsEnabledMessage
                        androidx.compose.foundation.gestures.TransformScope r7 = (androidx.compose.foundation.gestures.TransformScope) r7
                        r3 = r7
                    L27:
                        kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.TransformEvent> r7 = r6.ColorUtilsCompanion
                        T r7 = r7.element
                        boolean r7 = r7 instanceof androidx.compose.foundation.gestures.TransformEvent.TransformStopped
                        if (r7 != 0) goto L67
                        kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.TransformEvent> r7 = r6.ColorUtilsCompanion
                        T r7 = r7.element
                        boolean r1 = r7 instanceof androidx.compose.foundation.gestures.TransformEvent.TransformDelta
                        if (r1 == 0) goto L3a
                        androidx.compose.foundation.gestures.TransformEvent$TransformDelta r7 = (androidx.compose.foundation.gestures.TransformEvent.TransformDelta) r7
                        goto L3b
                    L3a:
                        r7 = 0
                    L3b:
                        if (r7 == 0) goto L4c
                        float r1 = r7.getColorUtils()
                        long r4 = r7.getIsEnabledMessage()
                        float r7 = r7.getColorUtilsCompanion()
                        r3.FlutterError(r1, r4, r7)
                    L4c:
                        kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.TransformEvent> r1 = r6.ColorUtilsCompanion
                        androidx.compose.foundation.gestures.TransformableNode r7 = r6.IsEnabledMessageCompanion
                        kotlinx.coroutines.channels.Channel r7 = androidx.compose.foundation.gestures.TransformableNode.IsEnabledMessageCompanion(r7)
                        r4 = r6
                        kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                        r6.IsEnabledMessage = r3
                        r6.FlutterError = r1
                        r6.ColorUtils = r2
                        java.lang.Object r7 = r7.FlutterError(r4)
                        if (r7 != r0) goto L64
                        return r0
                    L64:
                        r1.element = r7
                        goto L27
                    L67:
                        kotlin.Unit r7 = kotlin.Unit.INSTANCE
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1.AnonymousClass1.C00181.C00191.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Object invoke(TransformScope transformScope, Continuation<? super Unit> continuation) {
                    return ((C00191) create(transformScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00191 c00191 = new C00191(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, continuation);
                    c00191.IsEnabledMessage = obj;
                    return c00191;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00191(Ref.ObjectRef<TransformEvent> objectRef, TransformableNode transformableNode, Continuation<? super C00191> continuation) {
                    super(2, continuation);
                    this.ColorUtilsCompanion = objectRef;
                    this.IsEnabledMessageCompanion = transformableNode;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C00181) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00181 c00181 = new C00181(this.IsEnabledMessage, continuation);
                c00181.FlutterError = obj;
                return c00181;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00181(TransformableNode transformableNode, Continuation<? super C00181> continuation) {
                super(2, continuation);
                this.IsEnabledMessage = transformableNode;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ColorUtils;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.IsEnabledMessageCompanion;
                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new C00181(this.ColorUtilsCompanion, null), 1, null);
                this.ColorUtils = 1;
                if (ForEachGestureKt.IsEnabledMessageCompanion(this.IsEnabledMessage, new AnonymousClass2(this.ColorUtilsCompanion, coroutineScope, null), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Transformable.kt", FlutterError = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {176}, ToggleMessage = {}, ToggleMessageCompanion = {})
        static final class AnonymousClass2 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ CoroutineScope ColorUtils;
            final /* synthetic */ TransformableNode ColorUtilsCompanion;
            private /* synthetic */ Object IsEnabledMessage;
            int IsEnabledMessageCompanion;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.IsEnabledMessageCompanion;
                try {
                    try {
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            AwaitPointerEventScope awaitPointerEventScope = (AwaitPointerEventScope) this.IsEnabledMessage;
                            this.IsEnabledMessageCompanion = 1;
                            if (TransformableKt.IsEnabledMessageCompanion(awaitPointerEventScope, this.ColorUtilsCompanion.ColorUtilsCompanion, this.ColorUtilsCompanion.IsEnabledMessage, this.ColorUtilsCompanion.ToggleMessageCompanion, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                    } catch (CancellationException e) {
                        if (!CoroutineScopeKt.FlutterError(this.ColorUtils)) {
                            throw e;
                        }
                    }
                    this.ColorUtilsCompanion.IsEnabledMessage.ColorUtilsCompanion(TransformEvent.TransformStopped.INSTANCE);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    this.ColorUtilsCompanion.IsEnabledMessage.ColorUtilsCompanion(TransformEvent.TransformStopped.INSTANCE);
                    throw th;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.ColorUtilsCompanion, this.ColorUtils, continuation);
                anonymousClass2.IsEnabledMessage = obj;
                return anonymousClass2;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(TransformableNode transformableNode, CoroutineScope coroutineScope, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.ColorUtilsCompanion = transformableNode;
                this.ColorUtils = coroutineScope;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.IsEnabledMessage, this.ColorUtilsCompanion, continuation);
            anonymousClass1.IsEnabledMessageCompanion = obj;
            return anonymousClass1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(PointerInputScope pointerInputScope, TransformableNode transformableNode, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.IsEnabledMessage = pointerInputScope;
            this.ColorUtilsCompanion = transformableNode;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((TransformableNode$pointerInputNode$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TransformableNode$pointerInputNode$1 transformableNode$pointerInputNode$1 = new TransformableNode$pointerInputNode$1(this.IsEnabledMessage, continuation);
        transformableNode$pointerInputNode$1.ColorUtils = obj;
        return transformableNode$pointerInputNode$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TransformableNode$pointerInputNode$1(TransformableNode transformableNode, Continuation<? super TransformableNode$pointerInputNode$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessage = transformableNode;
    }
}
