package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatingNode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\r\u001a\u0004\u0018\u00010\n8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/compose/foundation/gestures/MouseWheelScrollNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/foundation/gestures/ScrollingLogic;", "p0", "<init>", "(Landroidx/compose/foundation/gestures/ScrollingLogic;)V", "", "n_", "()V", "Landroidx/compose/foundation/gestures/ScrollConfig;", "FlutterError", "Landroidx/compose/foundation/gestures/ScrollConfig;", "IsEnabledMessage", "ColorUtilsCompanion", "Landroidx/compose/foundation/gestures/ScrollingLogic;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class MouseWheelScrollNode extends DelegatingNode implements CompositionLocalConsumerModifierNode {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ScrollingLogic IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    ScrollConfig IsEnabledMessage;

    public MouseWheelScrollNode(ScrollingLogic scrollingLogic) {
        this.IsEnabledMessageCompanion = scrollingLogic;
        ColorUtils(SuspendingPointerInputFilterKt.IsEnabledMessage(new AnonymousClass1(null)));
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void n_() {
        this.IsEnabledMessage = AndroidScrollable_androidKt.IsEnabledMessageCompanion();
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.MouseWheelScrollNode$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Scrollable.kt", FlutterError = "androidx.compose.foundation.gestures.MouseWheelScrollNode$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {669}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
        int ColorUtils;
        private /* synthetic */ Object IsEnabledMessage;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Scrollable.kt", FlutterError = "androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {671}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$awaitPointerEventScope"})
        static final class C00141 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ MouseWheelScrollNode ColorUtils;
            int ColorUtilsCompanion;
            private /* synthetic */ Object IsEnabledMessage;

            /* JADX WARN: Removed duplicated region for block: B:11:0x0030 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x005b A[EDGE_INSN: B:28:0x005b->B:24:0x005b BREAK  A[LOOP:0: B:13:0x003d->B:23:0x0058], SYNTHETIC] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002e -> B:12:0x0031). Please report as a decompilation issue!!! */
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
            public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                /*
                    r14 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r14.ColorUtilsCompanion
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r1 = r14.IsEnabledMessage
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                    kotlin.ResultKt.throwOnFailure(r15)
                    goto L31
                L13:
                    java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r15.<init>(r0)
                    throw r15
                L1b:
                    kotlin.ResultKt.throwOnFailure(r15)
                    java.lang.Object r15 = r14.IsEnabledMessage
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r15 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r15
                    r1 = r15
                L23:
                    r15 = r14
                    kotlin.coroutines.Continuation r15 = (kotlin.coroutines.Continuation) r15
                    r14.IsEnabledMessage = r1
                    r14.ColorUtilsCompanion = r2
                    java.lang.Object r15 = androidx.compose.foundation.gestures.ScrollableKt.ColorUtils(r1, r15)
                    if (r15 != r0) goto L31
                    return r0
                L31:
                    androidx.compose.ui.input.pointer.PointerEvent r15 = (androidx.compose.ui.input.pointer.PointerEvent) r15
                    java.util.List r3 = r15.ColorUtils()
                    int r4 = r3.size()
                    r5 = 0
                    r6 = r5
                L3d:
                    if (r6 >= r4) goto L5b
                    java.lang.Object r7 = r3.get(r6)
                    androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
                    androidx.compose.ui.input.pointer.ConsumedData r8 = r7.ColorUtilsCompanion
                    boolean r8 = r8.ColorUtils
                    if (r8 != 0) goto L53
                    androidx.compose.ui.input.pointer.ConsumedData r7 = r7.ColorUtilsCompanion
                    boolean r7 = r7.IsEnabledMessageCompanion
                    if (r7 != 0) goto L53
                    r7 = r5
                    goto L54
                L53:
                    r7 = r2
                L54:
                    r7 = r7 ^ r2
                    if (r7 != 0) goto L58
                    goto L23
                L58:
                    int r6 = r6 + 1
                    goto L3d
                L5b:
                    androidx.compose.foundation.gestures.MouseWheelScrollNode r3 = r14.ColorUtils
                    androidx.compose.foundation.gestures.ScrollConfig r3 = r3.IsEnabledMessage
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                    androidx.compose.foundation.gestures.MouseWheelScrollNode r4 = r14.ColorUtils
                    r6 = r1
                    androidx.compose.ui.unit.Density r6 = (androidx.compose.ui.unit.Density) r6
                    r1.IsEnabledMessage()
                    long r6 = r3.ColorUtilsCompanion(r6, r15)
                    androidx.compose.foundation.gestures.ScrollingLogic r3 = androidx.compose.foundation.gestures.MouseWheelScrollNode.ColorUtilsCompanion(r4)
                    kotlinx.coroutines.CoroutineScope r8 = r4.CoroutineDebuggingKt()
                    r9 = 0
                    r10 = 0
                    androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1$2$1$1 r4 = new androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1$2$1$1
                    r11 = 0
                    r4.<init>(r3, r6, r11)
                    r11 = r4
                    kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
                    r12 = 3
                    r13 = 0
                    kotlinx.coroutines.BuildersKt.ColorUtilsCompanion$default(r8, r9, r10, r11, r12, r13)
                    java.util.List r15 = r15.ColorUtils()
                    int r3 = r15.size()
                L8e:
                    if (r5 >= r3) goto L23
                    java.lang.Object r4 = r15.get(r5)
                    androidx.compose.ui.input.pointer.PointerInputChange r4 = (androidx.compose.ui.input.pointer.PointerInputChange) r4
                    androidx.compose.ui.input.pointer.ConsumedData r6 = r4.ColorUtilsCompanion
                    r6.ColorUtils = r2
                    androidx.compose.ui.input.pointer.ConsumedData r4 = r4.ColorUtilsCompanion
                    r4.IsEnabledMessageCompanion = r2
                    int r5 = r5 + 1
                    goto L8e
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.MouseWheelScrollNode.AnonymousClass1.C00141.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                return ((C00141) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00141 c00141 = new C00141(this.ColorUtils, continuation);
                c00141.IsEnabledMessage = obj;
                return c00141;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00141(MouseWheelScrollNode mouseWheelScrollNode, Continuation<? super C00141> continuation) {
                super(2, continuation);
                this.ColorUtils = mouseWheelScrollNode;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ColorUtils;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.ColorUtils = 1;
                if (((PointerInputScope) this.IsEnabledMessage).FlutterError(new C00141(MouseWheelScrollNode.this, null), this) == coroutine_suspended) {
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
            return ((AnonymousClass1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = MouseWheelScrollNode.this.new AnonymousClass1(continuation);
            anonymousClass1.IsEnabledMessage = obj;
            return anonymousClass1;
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }
    }
}
