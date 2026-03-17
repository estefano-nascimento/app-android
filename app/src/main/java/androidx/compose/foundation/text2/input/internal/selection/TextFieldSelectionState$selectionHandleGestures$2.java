package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.selection.SelectionHandlesKt;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/Job;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TextFieldSelectionState.kt", FlutterError = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
public final class TextFieldSelectionState$selectionHandleGestures$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {
    final /* synthetic */ PointerInputScope ColorUtils;
    final /* synthetic */ boolean ColorUtilsCompanion;
    final /* synthetic */ TextFieldSelectionState FlutterError;
    int IsEnabledMessage;
    private /* synthetic */ Object IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TextFieldSelectionState.kt", FlutterError = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {361}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ColorUtils;
        final /* synthetic */ PointerInputScope FlutterError;
        final /* synthetic */ TextFieldSelectionState IsEnabledMessage;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ColorUtils;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.ColorUtils = 1;
                if (TextFieldSelectionState.ColorUtilsCompanion(this.IsEnabledMessage, this.FlutterError, this) == coroutine_suspended) {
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
            return new AnonymousClass1(this.IsEnabledMessage, this.FlutterError, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.IsEnabledMessage = textFieldSelectionState;
            this.FlutterError = pointerInputScope;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.IsEnabledMessage == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.IsEnabledMessageCompanion;
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new AnonymousClass1(this.FlutterError, this.ColorUtils, null), 1, null);
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new AnonymousClass2(this.ColorUtils, this.FlutterError, this.ColorUtilsCompanion, null), 1, null);
            return BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new AnonymousClass3(this.FlutterError, this.ColorUtils, this.ColorUtilsCompanion, null), 1, null);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TextFieldSelectionState.kt", FlutterError = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {364}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TextFieldSelectionState ColorUtils;
        final /* synthetic */ boolean ColorUtilsCompanion;
        int FlutterError;
        final /* synthetic */ PointerInputScope IsEnabledMessage;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.FlutterError;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PointerInputScope pointerInputScope = this.IsEnabledMessage;
                final TextFieldSelectionState textFieldSelectionState = this.ColorUtils;
                final boolean z = this.ColorUtilsCompanion;
                TapOnPosition tapOnPosition = new TapOnPosition() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.selectionHandleGestures.2.2.1
                    @Override // androidx.compose.foundation.text2.input.internal.selection.TapOnPosition
                    /* JADX INFO: renamed from: onEvent-k-4lQ0M */
                    public final void mo2onEventk4lQ0M(long j) {
                        Handle handle;
                        TextFieldSelectionState.ArtificialStackFrames(textFieldSelectionState);
                        TextFieldSelectionState textFieldSelectionState2 = textFieldSelectionState;
                        if (z) {
                            handle = Handle.SelectionStart;
                        } else {
                            handle = Handle.SelectionEnd;
                        }
                        TextFieldSelectionState.IsEnabledMessageCompanion(textFieldSelectionState2, handle, SelectionHandlesKt.IsEnabledMessage(textFieldSelectionState.ColorUtilsCompanion(z)));
                    }
                };
                final TextFieldSelectionState textFieldSelectionState2 = this.ColorUtils;
                this.FlutterError = 1;
                if (PressDownGestureKt.IsEnabledMessageCompanion(pointerInputScope, tapOnPosition, new Function0<Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.selectionHandleGestures.2.2.2
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        IsEnabledMessage();
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessage() {
                        TextFieldSelectionState.IsEnabledMessageCompanion(textFieldSelectionState2);
                    }

                    {
                        super(0);
                    }
                }, this) == coroutine_suspended) {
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
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.IsEnabledMessage, this.ColorUtils, this.ColorUtilsCompanion, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(PointerInputScope pointerInputScope, TextFieldSelectionState textFieldSelectionState, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.IsEnabledMessage = pointerInputScope;
            this.ColorUtils = textFieldSelectionState;
            this.ColorUtilsCompanion = z;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TextFieldSelectionState.kt", FlutterError = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$3", IsEnabledMessage = {}, IsEnabledMessageCompanion = {382}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean ColorUtils;
        final /* synthetic */ TextFieldSelectionState FlutterError;
        int IsEnabledMessage;
        final /* synthetic */ PointerInputScope IsEnabledMessageCompanion;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.IsEnabledMessage;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.IsEnabledMessage = 1;
                if (this.FlutterError.IsEnabledMessage(this.IsEnabledMessageCompanion, this.ColorUtils, this) == coroutine_suspended) {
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
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.FlutterError, this.IsEnabledMessageCompanion, this.ColorUtils, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, boolean z, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.FlutterError = textFieldSelectionState;
            this.IsEnabledMessageCompanion = pointerInputScope;
            this.ColorUtils = z;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Job> continuation) {
        return ((TextFieldSelectionState$selectionHandleGestures$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TextFieldSelectionState$selectionHandleGestures$2 textFieldSelectionState$selectionHandleGestures$2 = new TextFieldSelectionState$selectionHandleGestures$2(this.FlutterError, this.ColorUtils, this.ColorUtilsCompanion, continuation);
        textFieldSelectionState$selectionHandleGestures$2.IsEnabledMessageCompanion = obj;
        return textFieldSelectionState$selectionHandleGestures$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldSelectionState$selectionHandleGestures$2(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, boolean z, Continuation<? super TextFieldSelectionState$selectionHandleGestures$2> continuation) {
        super(2, continuation);
        this.FlutterError = textFieldSelectionState;
        this.ColorUtils = pointerInputScope;
        this.ColorUtilsCompanion = z;
    }
}
