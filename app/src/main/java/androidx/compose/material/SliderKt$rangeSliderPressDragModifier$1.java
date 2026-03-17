package androidx.compose.material;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.State;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Slider.kt", FlutterError = "androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {987}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SliderKt$rangeSliderPressDragModifier$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean ColorUtils;
    final /* synthetic */ State<Function2<Boolean, Float, Unit>> ColorUtilsCompanion;
    final /* synthetic */ State<Function1<Boolean, Unit>> FlutterError;
    final /* synthetic */ float IsEnabledMessage;
    final /* synthetic */ MutableInteractionSource IsEnabledMessageCompanion;
    final /* synthetic */ State<Float> Messages_gKt;
    final /* synthetic */ MutableInteractionSource ToggleMessage;
    final /* synthetic */ State<Float> ToggleMessageCompanion;
    private /* synthetic */ Object WakelockPlusApi;
    int WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.WakelockPlusApiCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.WakelockPlusApi;
            RangeSliderLogic rangeSliderLogic = new RangeSliderLogic(this.ToggleMessage, this.IsEnabledMessageCompanion, this.ToggleMessageCompanion, this.Messages_gKt, this.ColorUtilsCompanion);
            this.WakelockPlusApiCompanion = 1;
            if (CoroutineScopeKt.IsEnabledMessageCompanion(new AnonymousClass1(pointerInputScope, this.ColorUtils, this.IsEnabledMessage, rangeSliderLogic, this.ToggleMessageCompanion, this.FlutterError, this.Messages_gKt, this.ColorUtilsCompanion, null), this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Slider.kt", FlutterError = "androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {988}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ float ColorUtils;
        final /* synthetic */ State<Function1<Boolean, Unit>> ColorUtilsCompanion;
        final /* synthetic */ PointerInputScope FlutterError;
        final /* synthetic */ boolean IsEnabledMessage;
        final /* synthetic */ State<Function2<Boolean, Float, Unit>> IsEnabledMessageCompanion;
        final /* synthetic */ State<Float> Messages_gKt;
        final /* synthetic */ RangeSliderLogic ToggleMessage;
        private /* synthetic */ Object ToggleMessageCompanion;
        final /* synthetic */ State<Float> WakelockPlusApi;
        int WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Slider.kt", FlutterError = "androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1$1", IsEnabledMessage = {0, 1, 1, 1, 1, 1, 2, 2}, IsEnabledMessageCompanion = {989, 999, 1018}, ToggleMessage = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1"}, ToggleMessageCompanion = {"$this$awaitEachGesture", "$this$awaitEachGesture", "event", "interaction", "posX", "draggingStart", "interaction", "draggingStart"})
        static final class C00501 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
            Object ArtificialStackFrames;
            final /* synthetic */ State<Function2<Boolean, Float, Unit>> ColorUtils;
            final /* synthetic */ boolean ColorUtilsCompanion;
            final /* synthetic */ CoroutineScope FlutterError;
            final /* synthetic */ State<Function1<Boolean, Unit>> IsEnabledMessage;
            final /* synthetic */ float IsEnabledMessageCompanion;
            final /* synthetic */ State<Float> Messages_gKt;
            final /* synthetic */ RangeSliderLogic ToggleMessage;
            Object ToggleMessageCompanion;
            final /* synthetic */ State<Float> WakelockPlusApi;
            Object WakelockPlusApiCodec;
            Object WakelockPlusApiCompanion;
            int WakelockPlusApiCompanionExternalSyntheticLambda0;
            private /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1;

            /* JADX WARN: Removed duplicated region for block: B:35:0x0104  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x0183  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0186  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x01d3 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:57:0x01d4  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x01de A[Catch: CancellationException -> 0x01ee, TryCatch #1 {CancellationException -> 0x01ee, blocks: (B:8:0x001d, B:58:0x01d6, B:60:0x01de, B:61:0x01e6), top: B:70:0x001d }] */
            /* JADX WARN: Removed duplicated region for block: B:61:0x01e6 A[Catch: CancellationException -> 0x01ee, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x01ee, blocks: (B:8:0x001d, B:58:0x01d6, B:60:0x01de, B:61:0x01e6), top: B:70:0x001d }] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                /*
                    Method dump skipped, instruction units count: 544
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1.AnonymousClass1.C00501.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            /* JADX INFO: renamed from: androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Slider.kt", FlutterError = "androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1$1$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {1035}, ToggleMessage = {}, ToggleMessageCompanion = {})
            static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ DragInteraction ColorUtils;
                final /* synthetic */ Ref.BooleanRef ColorUtilsCompanion;
                int FlutterError;
                final /* synthetic */ RangeSliderLogic IsEnabledMessageCompanion;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.FlutterError;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        RangeSliderLogic rangeSliderLogic = this.IsEnabledMessageCompanion;
                        MutableInteractionSource mutableInteractionSource = this.ColorUtilsCompanion.element ? rangeSliderLogic.FlutterError : rangeSliderLogic.IsEnabledMessageCompanion;
                        this.FlutterError = 1;
                        if (mutableInteractionSource.IsEnabledMessage(this.ColorUtils, this) == coroutine_suspended) {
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
                    return new AnonymousClass2(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.ColorUtils, continuation);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(RangeSliderLogic rangeSliderLogic, Ref.BooleanRef booleanRef, DragInteraction dragInteraction, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.IsEnabledMessageCompanion = rangeSliderLogic;
                    this.ColorUtilsCompanion = booleanRef;
                    this.ColorUtils = dragInteraction;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                return ((C00501) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00501 c00501 = new C00501(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.ToggleMessage, this.Messages_gKt, this.FlutterError, this.IsEnabledMessage, this.WakelockPlusApi, this.ColorUtils, continuation);
                c00501.WakelockPlusApiCompanionExternalSyntheticLambda1 = obj;
                return c00501;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C00501(boolean z, float f, RangeSliderLogic rangeSliderLogic, State<Float> state, CoroutineScope coroutineScope, State<? extends Function1<? super Boolean, Unit>> state2, State<Float> state3, State<? extends Function2<? super Boolean, ? super Float, Unit>> state4, Continuation<? super C00501> continuation) {
                super(2, continuation);
                this.ColorUtilsCompanion = z;
                this.IsEnabledMessageCompanion = f;
                this.ToggleMessage = rangeSliderLogic;
                this.Messages_gKt = state;
                this.FlutterError = coroutineScope;
                this.IsEnabledMessage = state2;
                this.WakelockPlusApi = state3;
                this.ColorUtils = state4;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.WakelockPlusApiCompanion;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.ToggleMessageCompanion;
                this.WakelockPlusApiCompanion = 1;
                if (ForEachGestureKt.IsEnabledMessageCompanion(this.FlutterError, new C00501(this.IsEnabledMessage, this.ColorUtils, this.ToggleMessage, this.WakelockPlusApi, coroutineScope, this.ColorUtilsCompanion, this.Messages_gKt, this.IsEnabledMessageCompanion, null), this) == coroutine_suspended) {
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.FlutterError, this.IsEnabledMessage, this.ColorUtils, this.ToggleMessage, this.WakelockPlusApi, this.ColorUtilsCompanion, this.Messages_gKt, this.IsEnabledMessageCompanion, continuation);
            anonymousClass1.ToggleMessageCompanion = obj;
            return anonymousClass1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(PointerInputScope pointerInputScope, boolean z, float f, RangeSliderLogic rangeSliderLogic, State<Float> state, State<? extends Function1<? super Boolean, Unit>> state2, State<Float> state3, State<? extends Function2<? super Boolean, ? super Float, Unit>> state4, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.FlutterError = pointerInputScope;
            this.IsEnabledMessage = z;
            this.ColorUtils = f;
            this.ToggleMessage = rangeSliderLogic;
            this.WakelockPlusApi = state;
            this.ColorUtilsCompanion = state2;
            this.Messages_gKt = state3;
            this.IsEnabledMessageCompanion = state4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((SliderKt$rangeSliderPressDragModifier$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SliderKt$rangeSliderPressDragModifier$1 sliderKt$rangeSliderPressDragModifier$1 = new SliderKt$rangeSliderPressDragModifier$1(this.ToggleMessage, this.IsEnabledMessageCompanion, this.ToggleMessageCompanion, this.Messages_gKt, this.ColorUtilsCompanion, this.ColorUtils, this.IsEnabledMessage, this.FlutterError, continuation);
        sliderKt$rangeSliderPressDragModifier$1.WakelockPlusApi = obj;
        return sliderKt$rangeSliderPressDragModifier$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SliderKt$rangeSliderPressDragModifier$1(MutableInteractionSource mutableInteractionSource, MutableInteractionSource mutableInteractionSource2, State<Float> state, State<Float> state2, State<? extends Function2<? super Boolean, ? super Float, Unit>> state3, boolean z, float f, State<? extends Function1<? super Boolean, Unit>> state4, Continuation<? super SliderKt$rangeSliderPressDragModifier$1> continuation) {
        super(2, continuation);
        this.ToggleMessage = mutableInteractionSource;
        this.IsEnabledMessageCompanion = mutableInteractionSource2;
        this.ToggleMessageCompanion = state;
        this.Messages_gKt = state2;
        this.ColorUtilsCompanion = state3;
        this.ColorUtils = z;
        this.IsEnabledMessage = f;
        this.FlutterError = state4;
    }
}
