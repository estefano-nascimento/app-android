package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.text.TextDragObserver;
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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SelectionGestures.kt", FlutterError = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {99}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SelectionGesturesKt$selectionGestureInput$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MouseSelectionObserver ColorUtils;
    final /* synthetic */ TextDragObserver ColorUtilsCompanion;
    int FlutterError;
    private /* synthetic */ Object IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.FlutterError;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.IsEnabledMessage;
            ClicksCounter clicksCounter = new ClicksCounter(pointerInputScope.IsEnabledMessageCompanion());
            this.FlutterError = 1;
            if (ForEachGestureKt.IsEnabledMessageCompanion(pointerInputScope, new AnonymousClass1(this.ColorUtils, clicksCounter, this.ColorUtilsCompanion, null), this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SelectionGestures.kt", FlutterError = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {100, 106, 108}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$awaitEachGesture"})
    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MouseSelectionObserver ColorUtils;
        final /* synthetic */ TextDragObserver ColorUtilsCompanion;
        int FlutterError;
        private /* synthetic */ Object IsEnabledMessage;
        final /* synthetic */ ClicksCounter IsEnabledMessageCompanion;

        /* JADX WARN: Removed duplicated region for block: B:35:0x008f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.FlutterError
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L27
                if (r1 == r4) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                goto L1a
            L12:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L1a:
                kotlin.ResultKt.throwOnFailure(r13)
                goto L9f
            L1f:
                java.lang.Object r1 = r12.IsEnabledMessage
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                kotlin.ResultKt.throwOnFailure(r13)
                goto L3d
            L27:
                kotlin.ResultKt.throwOnFailure(r13)
                java.lang.Object r13 = r12.IsEnabledMessage
                r1 = r13
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                r13 = r12
                kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
                r12.IsEnabledMessage = r1
                r12.FlutterError = r4
                java.lang.Object r13 = androidx.compose.foundation.text.selection.SelectionGesturesKt.IsEnabledMessageCompanion(r1, r13)
                if (r13 != r0) goto L3d
                return r0
            L3d:
                androidx.compose.ui.input.pointer.PointerEvent r13 = (androidx.compose.ui.input.pointer.PointerEvent) r13
                boolean r5 = androidx.compose.foundation.text.selection.SelectionGesturesKt.IsEnabledMessageCompanion(r13)
                r6 = 0
                if (r5 == 0) goto L89
                int r5 = r13.getFlutterError()
                boolean r5 = androidx.compose.ui.input.pointer.PointerEvent_androidKt.ColorUtilsCompanion(r5)
                if (r5 == 0) goto L89
                java.util.List r5 = r13.ColorUtils()
                int r7 = r5.size()
                r8 = 0
                r9 = r8
            L5a:
                if (r9 >= r7) goto L77
                java.lang.Object r10 = r5.get(r9)
                androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10
                androidx.compose.ui.input.pointer.ConsumedData r11 = r10.ColorUtilsCompanion
                boolean r11 = r11.ColorUtils
                if (r11 != 0) goto L70
                androidx.compose.ui.input.pointer.ConsumedData r10 = r10.ColorUtilsCompanion
                boolean r10 = r10.IsEnabledMessageCompanion
                if (r10 != 0) goto L70
                r10 = r8
                goto L71
            L70:
                r10 = r4
            L71:
                r10 = r10 ^ r4
                if (r10 == 0) goto L89
                int r9 = r9 + 1
                goto L5a
            L77:
                androidx.compose.foundation.text.selection.MouseSelectionObserver r2 = r12.ColorUtils
                androidx.compose.foundation.text.selection.ClicksCounter r4 = r12.IsEnabledMessageCompanion
                r5 = r12
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r12.IsEnabledMessage = r6
                r12.FlutterError = r3
                java.lang.Object r13 = androidx.compose.foundation.text.selection.SelectionGesturesKt.IsEnabledMessageCompanion(r1, r2, r4, r13, r5)
                if (r13 != r0) goto L9f
                return r0
            L89:
                boolean r3 = androidx.compose.foundation.text.selection.SelectionGesturesKt.IsEnabledMessageCompanion(r13)
                if (r3 != 0) goto L9f
                androidx.compose.foundation.text.TextDragObserver r3 = r12.ColorUtilsCompanion
                r4 = r12
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r12.IsEnabledMessage = r6
                r12.FlutterError = r2
                java.lang.Object r13 = androidx.compose.foundation.text.selection.SelectionGesturesKt.ColorUtilsCompanion(r1, r3, r13, r4)
                if (r13 != r0) goto L9f
                return r0
            L9f:
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.ColorUtils, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, continuation);
            anonymousClass1.IsEnabledMessage = obj;
            return anonymousClass1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MouseSelectionObserver mouseSelectionObserver, ClicksCounter clicksCounter, TextDragObserver textDragObserver, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.ColorUtils = mouseSelectionObserver;
            this.IsEnabledMessageCompanion = clicksCounter;
            this.ColorUtilsCompanion = textDragObserver;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((SelectionGesturesKt$selectionGestureInput$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SelectionGesturesKt$selectionGestureInput$1 selectionGesturesKt$selectionGestureInput$1 = new SelectionGesturesKt$selectionGestureInput$1(this.ColorUtils, this.ColorUtilsCompanion, continuation);
        selectionGesturesKt$selectionGestureInput$1.IsEnabledMessage = obj;
        return selectionGesturesKt$selectionGestureInput$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SelectionGesturesKt$selectionGestureInput$1(MouseSelectionObserver mouseSelectionObserver, TextDragObserver textDragObserver, Continuation<? super SelectionGesturesKt$selectionGestureInput$1> continuation) {
        super(2, continuation);
        this.ColorUtils = mouseSelectionObserver;
        this.ColorUtilsCompanion = textDragObserver;
    }
}
