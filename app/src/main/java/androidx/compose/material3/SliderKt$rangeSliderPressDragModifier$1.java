package androidx.compose.material3;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Slider.kt", FlutterError = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {1495}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SliderKt$rangeSliderPressDragModifier$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RangeSliderState ColorUtils;
    private /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ MutableInteractionSource FlutterError;
    final /* synthetic */ MutableInteractionSource IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessageCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.ColorUtilsCompanion;
            RangeSliderLogic rangeSliderLogic = new RangeSliderLogic(this.ColorUtils, this.FlutterError, this.IsEnabledMessage);
            this.IsEnabledMessageCompanion = 1;
            if (CoroutineScopeKt.IsEnabledMessageCompanion(new AnonymousClass1(pointerInputScope, this.ColorUtils, rangeSliderLogic, null), this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Slider.kt", FlutterError = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {1496}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ RangeSliderState ColorUtils;
        int ColorUtilsCompanion;
        final /* synthetic */ RangeSliderLogic FlutterError;
        private /* synthetic */ Object IsEnabledMessage;
        final /* synthetic */ PointerInputScope IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Slider.kt", FlutterError = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1", IsEnabledMessage = {0, 1, 1, 1, 1, 1, 2, 2}, IsEnabledMessageCompanion = {1497, 1508, 1527}, ToggleMessage = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1"}, ToggleMessageCompanion = {"$this$awaitEachGesture", "$this$awaitEachGesture", "event", "interaction", "posX", "draggingStart", "interaction", "draggingStart"})
        static final class C00721 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ RangeSliderLogic ColorUtils;
            Object ColorUtilsCompanion;
            final /* synthetic */ RangeSliderState FlutterError;
            Object IsEnabledMessage;
            final /* synthetic */ CoroutineScope IsEnabledMessageCompanion;
            Object Messages_gKt;
            Object ToggleMessage;
            private /* synthetic */ Object ToggleMessageCompanion;
            int WakelockPlusApiCompanion;

            /* JADX WARN: Removed duplicated region for block: B:35:0x00fb  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x0166  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x016b  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x01a6 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:56:0x01a7  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x01b1 A[Catch: CancellationException -> 0x01c1, TryCatch #0 {CancellationException -> 0x01c1, blocks: (B:8:0x001d, B:57:0x01a9, B:59:0x01b1, B:60:0x01b9), top: B:67:0x001d }] */
            /* JADX WARN: Removed duplicated region for block: B:60:0x01b9 A[Catch: CancellationException -> 0x01c1, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x01c1, blocks: (B:8:0x001d, B:57:0x01a9, B:59:0x01b1, B:60:0x01b9), top: B:67:0x001d }] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                /*
                    Method dump skipped, instruction units count: 497
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1.AnonymousClass1.C00721.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            /* JADX INFO: renamed from: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Slider.kt", FlutterError = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {1544}, ToggleMessage = {}, ToggleMessageCompanion = {})
            static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ RangeSliderLogic ColorUtils;
                final /* synthetic */ Ref.BooleanRef ColorUtilsCompanion;
                int FlutterError;
                final /* synthetic */ DragInteraction IsEnabledMessageCompanion;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.FlutterError;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        RangeSliderLogic rangeSliderLogic = this.ColorUtils;
                        MutableInteractionSource mutableInteractionSource = this.ColorUtilsCompanion.element ? rangeSliderLogic.ColorUtils : rangeSliderLogic.FlutterError;
                        this.FlutterError = 1;
                        if (mutableInteractionSource.IsEnabledMessage(this.IsEnabledMessageCompanion, this) == coroutine_suspended) {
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
                    return new AnonymousClass2(this.ColorUtils, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, continuation);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(RangeSliderLogic rangeSliderLogic, Ref.BooleanRef booleanRef, DragInteraction dragInteraction, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.ColorUtils = rangeSliderLogic;
                    this.ColorUtilsCompanion = booleanRef;
                    this.IsEnabledMessageCompanion = dragInteraction;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                return ((C00721) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00721 c00721 = new C00721(this.FlutterError, this.ColorUtils, this.IsEnabledMessageCompanion, continuation);
                c00721.ToggleMessageCompanion = obj;
                return c00721;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00721(RangeSliderState rangeSliderState, RangeSliderLogic rangeSliderLogic, CoroutineScope coroutineScope, Continuation<? super C00721> continuation) {
                super(2, continuation);
                this.FlutterError = rangeSliderState;
                this.ColorUtils = rangeSliderLogic;
                this.IsEnabledMessageCompanion = coroutineScope;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ColorUtilsCompanion;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.IsEnabledMessage;
                this.ColorUtilsCompanion = 1;
                if (ForEachGestureKt.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, new C00721(this.ColorUtils, this.FlutterError, coroutineScope, null), this) == coroutine_suspended) {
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.IsEnabledMessageCompanion, this.ColorUtils, this.FlutterError, continuation);
            anonymousClass1.IsEnabledMessage = obj;
            return anonymousClass1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(PointerInputScope pointerInputScope, RangeSliderState rangeSliderState, RangeSliderLogic rangeSliderLogic, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.IsEnabledMessageCompanion = pointerInputScope;
            this.ColorUtils = rangeSliderState;
            this.FlutterError = rangeSliderLogic;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((SliderKt$rangeSliderPressDragModifier$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SliderKt$rangeSliderPressDragModifier$1 sliderKt$rangeSliderPressDragModifier$1 = new SliderKt$rangeSliderPressDragModifier$1(this.ColorUtils, this.FlutterError, this.IsEnabledMessage, continuation);
        sliderKt$rangeSliderPressDragModifier$1.ColorUtilsCompanion = obj;
        return sliderKt$rangeSliderPressDragModifier$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SliderKt$rangeSliderPressDragModifier$1(RangeSliderState rangeSliderState, MutableInteractionSource mutableInteractionSource, MutableInteractionSource mutableInteractionSource2, Continuation<? super SliderKt$rangeSliderPressDragModifier$1> continuation) {
        super(2, continuation);
        this.ColorUtils = rangeSliderState;
        this.FlutterError = mutableInteractionSource;
        this.IsEnabledMessage = mutableInteractionSource2;
    }
}
