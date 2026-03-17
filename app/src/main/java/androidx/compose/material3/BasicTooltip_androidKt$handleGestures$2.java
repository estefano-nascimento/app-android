package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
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

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BasicTooltip.android.kt", FlutterError = "androidx.compose.material3.BasicTooltip_androidKt$handleGestures$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {184}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class BasicTooltip_androidKt$handleGestures$2 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    int ColorUtilsCompanion;
    private /* synthetic */ Object FlutterError;
    final /* synthetic */ BasicTooltipState IsEnabledMessage;

    /* JADX INFO: renamed from: androidx.compose.material3.BasicTooltip_androidKt$handleGestures$2$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BasicTooltip.android.kt", FlutterError = "androidx.compose.material3.BasicTooltip_androidKt$handleGestures$2$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {185}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ColorUtils;
        final /* synthetic */ PointerInputScope ColorUtilsCompanion;
        final /* synthetic */ BasicTooltipState IsEnabledMessage;
        private /* synthetic */ Object IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: androidx.compose.material3.BasicTooltip_androidKt$handleGestures$2$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BasicTooltip.android.kt", FlutterError = "androidx.compose.material3.BasicTooltip_androidKt$handleGestures$2$1$1", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {PsExtractor.PRIVATE_STREAM_1}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"$this$awaitPointerEventScope", StateEvent.ActionValue.STAGE_PASS})
        static final class C00611 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ CoroutineScope ColorUtils;
            private /* synthetic */ Object ColorUtilsCompanion;
            int FlutterError;
            Object IsEnabledMessage;
            final /* synthetic */ BasicTooltipState IsEnabledMessageCompanion;

            /* JADX WARN: Removed duplicated region for block: B:11:0x0038 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0036 -> B:12:0x0039). Please report as a decompilation issue!!! */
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
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r11.FlutterError
                    r2 = 1
                    if (r1 == 0) goto L1f
                    if (r1 != r2) goto L17
                    java.lang.Object r1 = r11.IsEnabledMessage
                    androidx.compose.ui.input.pointer.PointerEventPass r1 = (androidx.compose.ui.input.pointer.PointerEventPass) r1
                    java.lang.Object r3 = r11.ColorUtilsCompanion
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r3 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r3
                    kotlin.ResultKt.throwOnFailure(r12)
                    goto L39
                L17:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r0)
                    throw r12
                L1f:
                    kotlin.ResultKt.throwOnFailure(r12)
                    java.lang.Object r12 = r11.ColorUtilsCompanion
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r12 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r12
                    androidx.compose.ui.input.pointer.PointerEventPass r1 = androidx.compose.ui.input.pointer.PointerEventPass.Main
                    r3 = r12
                L29:
                    r12 = r11
                    kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12
                    r11.ColorUtilsCompanion = r3
                    r11.IsEnabledMessage = r1
                    r11.FlutterError = r2
                    java.lang.Object r12 = r3.ColorUtils(r1, r12)
                    if (r12 != r0) goto L39
                    return r0
                L39:
                    androidx.compose.ui.input.pointer.PointerEvent r12 = (androidx.compose.ui.input.pointer.PointerEvent) r12
                    java.util.List r4 = r12.ColorUtils()
                    r5 = 0
                    java.lang.Object r4 = r4.get(r5)
                    androidx.compose.ui.input.pointer.PointerInputChange r4 = (androidx.compose.ui.input.pointer.PointerInputChange) r4
                    int r4 = r4.getWakelockPlusApiCompanionExternalSyntheticLambda0()
                    androidx.compose.ui.input.pointer.PointerType$Companion r5 = androidx.compose.ui.input.pointer.PointerType.INSTANCE
                    int r5 = androidx.compose.ui.input.pointer.PointerType.Companion.ColorUtils()
                    boolean r4 = androidx.compose.ui.input.pointer.PointerType.ColorUtils(r4, r5)
                    if (r4 == 0) goto L29
                    int r12 = r12.ColorUtils
                    androidx.compose.ui.input.pointer.PointerEventType$Companion r4 = androidx.compose.ui.input.pointer.PointerEventType.INSTANCE
                    int r4 = androidx.compose.ui.input.pointer.PointerEventType.Companion.ColorUtilsCompanion()
                    boolean r4 = androidx.compose.ui.input.pointer.PointerEventType.ColorUtils(r12, r4)
                    if (r4 == 0) goto L79
                    kotlinx.coroutines.CoroutineScope r5 = r11.ColorUtils
                    r6 = 0
                    r7 = 0
                    androidx.compose.material3.BasicTooltip_androidKt$handleGestures$2$1$1$1 r12 = new androidx.compose.material3.BasicTooltip_androidKt$handleGestures$2$1$1$1
                    androidx.compose.material3.BasicTooltipState r4 = r11.IsEnabledMessageCompanion
                    r8 = 0
                    r12.<init>(r4, r8)
                    r8 = r12
                    kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
                    r9 = 3
                    r10 = 0
                    kotlinx.coroutines.BuildersKt.ColorUtilsCompanion$default(r5, r6, r7, r8, r9, r10)
                    goto L29
                L79:
                    androidx.compose.ui.input.pointer.PointerEventType$Companion r4 = androidx.compose.ui.input.pointer.PointerEventType.INSTANCE
                    int r4 = androidx.compose.ui.input.pointer.PointerEventType.Companion.IsEnabledMessage()
                    boolean r12 = androidx.compose.ui.input.pointer.PointerEventType.ColorUtils(r12, r4)
                    if (r12 == 0) goto L29
                    androidx.compose.material3.BasicTooltipState r12 = r11.IsEnabledMessageCompanion
                    r12.IsEnabledMessage()
                    goto L29
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.BasicTooltip_androidKt$handleGestures$2.AnonymousClass1.C00611.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            /* JADX INFO: renamed from: androidx.compose.material3.BasicTooltip_androidKt$handleGestures$2$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BasicTooltip.android.kt", FlutterError = "androidx.compose.material3.BasicTooltip_androidKt$handleGestures$2$1$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {194}, ToggleMessage = {}, ToggleMessageCompanion = {})
            static final class C00621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int IsEnabledMessage;
                final /* synthetic */ BasicTooltipState IsEnabledMessageCompanion;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.IsEnabledMessage;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.IsEnabledMessage = 1;
                        if (this.IsEnabledMessageCompanion.IsEnabledMessage(MutatePriority.UserInput, this) == coroutine_suspended) {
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

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C00621) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00621(this.IsEnabledMessageCompanion, continuation);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00621(BasicTooltipState basicTooltipState, Continuation<? super C00621> continuation) {
                    super(2, continuation);
                    this.IsEnabledMessageCompanion = basicTooltipState;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                return ((C00611) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00611 c00611 = new C00611(this.ColorUtils, this.IsEnabledMessageCompanion, continuation);
                c00611.ColorUtilsCompanion = obj;
                return c00611;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00611(CoroutineScope coroutineScope, BasicTooltipState basicTooltipState, Continuation<? super C00611> continuation) {
                super(2, continuation);
                this.ColorUtils = coroutineScope;
                this.IsEnabledMessageCompanion = basicTooltipState;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ColorUtils;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.IsEnabledMessageCompanion;
                this.ColorUtils = 1;
                if (this.ColorUtilsCompanion.FlutterError(new C00611(coroutineScope, this.IsEnabledMessage, null), this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.ColorUtilsCompanion, this.IsEnabledMessage, continuation);
            anonymousClass1.IsEnabledMessageCompanion = obj;
            return anonymousClass1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(PointerInputScope pointerInputScope, BasicTooltipState basicTooltipState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.ColorUtilsCompanion = pointerInputScope;
            this.IsEnabledMessage = basicTooltipState;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtilsCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.ColorUtilsCompanion = 1;
            if (CoroutineScopeKt.IsEnabledMessageCompanion(new AnonymousClass1((PointerInputScope) this.FlutterError, this.IsEnabledMessage, null), this) == coroutine_suspended) {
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

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((BasicTooltip_androidKt$handleGestures$2) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BasicTooltip_androidKt$handleGestures$2 basicTooltip_androidKt$handleGestures$2 = new BasicTooltip_androidKt$handleGestures$2(this.IsEnabledMessage, continuation);
        basicTooltip_androidKt$handleGestures$2.FlutterError = obj;
        return basicTooltip_androidKt$handleGestures$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BasicTooltip_androidKt$handleGestures$2(BasicTooltipState basicTooltipState, Continuation<? super BasicTooltip_androidKt$handleGestures$2> continuation) {
        super(2, continuation);
        this.IsEnabledMessage = basicTooltipState;
    }
}
