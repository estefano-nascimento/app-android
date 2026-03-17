package androidx.compose.material;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.DragScope;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.foundation.gestures.GestureCancellationException;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/layout/BoxWithConstraintsScope;", "", "ColorUtilsCompanion", "(Landroidx/compose/foundation/layout/BoxWithConstraintsScope;Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class SliderKt$Slider$3 extends Lambda implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
    final /* synthetic */ SliderColors $ColorUtils;
    final /* synthetic */ State<Function1<Float, Unit>> $ColorUtilsCompanion;
    final /* synthetic */ boolean $FlutterError;
    final /* synthetic */ MutableInteractionSource $IsEnabledMessage;
    final /* synthetic */ Function0<Unit> $IsEnabledMessageCompanion;
    final /* synthetic */ List<Float> $Messages_gKt;
    final /* synthetic */ float $ToggleMessageCompanion;
    final /* synthetic */ ClosedFloatingPointRange<Float> $WakelockPlusApi;

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
        ColorUtilsCompanion(boxWithConstraintsScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void ColorUtilsCompanion(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, int i) {
        int i2;
        if ((i & 14) == 0) {
            i2 = i | (composer.IsEnabledMessageCompanion(boxWithConstraintsScope) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 91) != 18 || !composer.ICustomTabsServiceDefault()) {
            boolean z = composer.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.WakelockPlusApi()) == LayoutDirection.Rtl;
            float fWakelockPlusApiCompanion = Constraints.WakelockPlusApiCompanion(boxWithConstraintsScope.getFlutterError());
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            Density density = (Density) composer.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage());
            floatRef.element = Math.max(fWakelockPlusApiCompanion - density.IsEnabledMessageCompanion(SliderKt.ColorUtils()), 0.0f);
            floatRef2.element = Math.min(density.IsEnabledMessageCompanion(SliderKt.ColorUtils()), floatRef.element);
            composer.IsEnabledMessage(773894976);
            composer.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.ColorUtilsCompanion(EmptyCoroutineContext.INSTANCE, composer));
                composer.FlutterError(compositionScopedCoroutineScopeCanceller);
                objICustomTabsCallback_Parcel = compositionScopedCoroutineScopeCanceller;
            }
            composer.Messages_gKt();
            final CoroutineScope colorUtilsCompanion = ((CompositionScopedCoroutineScopeCanceller) objICustomTabsCallback_Parcel).getColorUtilsCompanion();
            composer.Messages_gKt();
            float f = this.$ToggleMessageCompanion;
            ClosedFloatingPointRange<Float> closedFloatingPointRange = this.$WakelockPlusApi;
            composer.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel2 = PrimitiveSnapshotStateKt.ColorUtils(IsEnabledMessageCompanion(closedFloatingPointRange, floatRef2, floatRef, f));
                composer.FlutterError(objICustomTabsCallback_Parcel2);
            }
            composer.Messages_gKt();
            final MutableFloatState mutableFloatState = (MutableFloatState) objICustomTabsCallback_Parcel2;
            composer.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel3 = composer.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel3 = PrimitiveSnapshotStateKt.ColorUtils(0.0f);
                composer.FlutterError(objICustomTabsCallback_Parcel3);
            }
            composer.Messages_gKt();
            final MutableFloatState mutableFloatState2 = (MutableFloatState) objICustomTabsCallback_Parcel3;
            float f2 = floatRef2.element;
            float f3 = floatRef.element;
            final ClosedFloatingPointRange<Float> closedFloatingPointRange2 = this.$WakelockPlusApi;
            final State<Function1<Float, Unit>> state = this.$ColorUtilsCompanion;
            composer.IsEnabledMessage(1618982084);
            boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(Float.valueOf(f2));
            boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(Float.valueOf(f3));
            boolean zIsEnabledMessageCompanion3 = composer.IsEnabledMessageCompanion(closedFloatingPointRange2);
            Object objICustomTabsCallback_Parcel4 = composer.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2 | zIsEnabledMessageCompanion3) || objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
                Object sliderDraggableState = new SliderDraggableState(new Function1<Float, Unit>() { // from class: androidx.compose.material.SliderKt$Slider$3$draggableState$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Float f4) {
                        IsEnabledMessageCompanion(f4.floatValue());
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessageCompanion(float f4) {
                        MutableFloatState mutableFloatState3 = mutableFloatState;
                        mutableFloatState3.IsEnabledMessage(mutableFloatState3.IsEnabledMessageCompanion() + f4 + mutableFloatState2.IsEnabledMessageCompanion());
                        mutableFloatState2.IsEnabledMessage(0.0f);
                        float fCoerceIn = RangesKt.coerceIn(mutableFloatState.IsEnabledMessageCompanion(), floatRef2.element, floatRef.element);
                        Function1<Float, Unit> isEnabledMessage = state.getIsEnabledMessage();
                        Ref.FloatRef floatRef3 = floatRef2;
                        Ref.FloatRef floatRef4 = floatRef;
                        ClosedFloatingPointRange<Float> closedFloatingPointRange3 = closedFloatingPointRange2;
                        isEnabledMessage.invoke(Float.valueOf(SliderKt.ColorUtilsCompanion(floatRef3.element, floatRef4.element, fCoerceIn, ((Number) closedFloatingPointRange3.getStart()).floatValue(), ((Number) closedFloatingPointRange3.getEndInclusive()).floatValue())));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }
                });
                composer.FlutterError(sliderDraggableState);
                objICustomTabsCallback_Parcel4 = sliderDraggableState;
            }
            composer.Messages_gKt();
            final SliderDraggableState sliderDraggableState2 = (SliderDraggableState) objICustomTabsCallback_Parcel4;
            SliderKt.IsEnabledMessageCompanion(new AnonymousClass2(this.$WakelockPlusApi, floatRef2, floatRef), this.$WakelockPlusApi, RangesKt.rangeTo(floatRef2.element, floatRef.element), mutableFloatState, this.$ToggleMessageCompanion, composer, 3072);
            final List<Float> list = this.$Messages_gKt;
            final Function0<Unit> function0 = this.$IsEnabledMessageCompanion;
            State stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(new Function1<Float, Unit>() { // from class: androidx.compose.material.SliderKt$Slider$3$gestureEndAction$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Float f4) {
                    IsEnabledMessageCompanion(f4.floatValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(float f4) {
                    Function0<Unit> function02;
                    float fIsEnabledMessageCompanion = mutableFloatState.IsEnabledMessageCompanion();
                    float fIsEnabledMessage = SliderKt.IsEnabledMessage(fIsEnabledMessageCompanion, list, floatRef2.element, floatRef.element);
                    if (fIsEnabledMessageCompanion != fIsEnabledMessage) {
                        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(colorUtilsCompanion, null, null, new AnonymousClass1(sliderDraggableState2, fIsEnabledMessageCompanion, fIsEnabledMessage, f4, function0, null), 3, null);
                    } else {
                        if (sliderDraggableState2.ColorUtilsCompanion() || (function02 = function0) == null) {
                            return;
                        }
                        function02.invoke();
                    }
                }

                /* JADX INFO: renamed from: androidx.compose.material.SliderKt$Slider$3$gestureEndAction$1$1, reason: invalid class name */
                @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Slider.kt", FlutterError = "androidx.compose.material.SliderKt$Slider$3$gestureEndAction$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {216}, ToggleMessage = {}, ToggleMessageCompanion = {})
                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ SliderDraggableState ColorUtils;
                    final /* synthetic */ float ColorUtilsCompanion;
                    final /* synthetic */ Function0<Unit> FlutterError;
                    final /* synthetic */ float IsEnabledMessage;
                    final /* synthetic */ float IsEnabledMessageCompanion;
                    int Messages_gKt;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.Messages_gKt;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            this.Messages_gKt = 1;
                            if (SliderKt.ColorUtils(this.ColorUtils, this.ColorUtilsCompanion, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        Function0<Unit> function0 = this.FlutterError;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.ColorUtils, this.ColorUtilsCompanion, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.FlutterError, continuation);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(SliderDraggableState sliderDraggableState, float f, float f2, float f3, Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.ColorUtils = sliderDraggableState;
                        this.ColorUtilsCompanion = f;
                        this.IsEnabledMessage = f2;
                        this.IsEnabledMessageCompanion = f3;
                        this.FlutterError = function0;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            }, composer, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            SliderDraggableState sliderDraggableState3 = sliderDraggableState2;
            MutableInteractionSource mutableInteractionSource = this.$IsEnabledMessage;
            MutableFloatState mutableFloatState3 = mutableFloatState;
            MutableFloatState mutableFloatState4 = mutableFloatState2;
            boolean z2 = this.$FlutterError;
            boolean z3 = z;
            Modifier modifierColorUtilsCompanion = ComposedModifierKt.ColorUtilsCompanion(companion, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.material.SliderKt$sliderTapModifier$$inlined$debugInspectorInfo$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                    ColorUtils(inspectorInfo);
                    return Unit.INSTANCE;
                }

                public final void ColorUtils(InspectorInfo inspectorInfo) {
                    inspectorInfo.ColorUtilsCompanion = "sliderTapModifier";
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("draggableState", sliderDraggableState3));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("interactionSource", mutableInteractionSource));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("maxPx", Float.valueOf(fWakelockPlusApiCompanion)));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("isRtl", Boolean.valueOf(z3)));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("rawOffset", mutableFloatState3));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("gestureEndAction", stateIsEnabledMessageCompanion));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("pressOffset", mutableFloatState4));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("enabled", Boolean.valueOf(z2)));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            } : InspectableValueKt.IsEnabledMessageCompanion(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.material.SliderKt$sliderTapModifier$2
                @Override // kotlin.jvm.functions.Function3
                public final /* synthetic */ Modifier invoke(Modifier modifier, Composer composer2, Integer num) {
                    return ColorUtilsCompanion(modifier, composer2, num.intValue());
                }

                public final Modifier ColorUtilsCompanion(Modifier modifier, Composer composer2, int i3) {
                    composer2.IsEnabledMessage(1945228890);
                    if (z2) {
                        composer2.IsEnabledMessage(773894976);
                        composer2.IsEnabledMessage(-492369756);
                        Object objICustomTabsCallback_Parcel5 = composer2.ICustomTabsCallback_Parcel();
                        if (objICustomTabsCallback_Parcel5 == Composer.Companion.ColorUtils) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.ColorUtilsCompanion(EmptyCoroutineContext.INSTANCE, composer2));
                            composer2.FlutterError(compositionScopedCoroutineScopeCanceller2);
                            objICustomTabsCallback_Parcel5 = compositionScopedCoroutineScopeCanceller2;
                        }
                        composer2.Messages_gKt();
                        CoroutineScope colorUtilsCompanion2 = ((CompositionScopedCoroutineScopeCanceller) objICustomTabsCallback_Parcel5).getColorUtilsCompanion();
                        composer2.Messages_gKt();
                        modifier = SuspendingPointerInputFilterKt.FlutterError(modifier, new Object[]{sliderDraggableState3, mutableInteractionSource, Float.valueOf(fWakelockPlusApiCompanion), Boolean.valueOf(z3)}, new AnonymousClass1(z3, fWakelockPlusApiCompanion, mutableFloatState4, mutableFloatState3, colorUtilsCompanion2, sliderDraggableState3, stateIsEnabledMessageCompanion, null));
                    }
                    composer2.Messages_gKt();
                    return modifier;
                }

                /* JADX INFO: renamed from: androidx.compose.material.SliderKt$sliderTapModifier$2$1, reason: invalid class name */
                @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Slider.kt", FlutterError = "androidx.compose.material.SliderKt$sliderTapModifier$2$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {914}, ToggleMessage = {}, ToggleMessageCompanion = {})
                static final class AnonymousClass1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ State<Function1<Float, Unit>> ColorUtils;
                    final /* synthetic */ DraggableState ColorUtilsCompanion;
                    final /* synthetic */ MutableState<Float> FlutterError;
                    final /* synthetic */ boolean IsEnabledMessage;
                    final /* synthetic */ float IsEnabledMessageCompanion;
                    private /* synthetic */ Object ToggleMessage;
                    int ToggleMessageCompanion;
                    final /* synthetic */ CoroutineScope WakelockPlusApi;
                    final /* synthetic */ State<Float> WakelockPlusApiCompanion;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.ToggleMessageCompanion;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            PointerInputScope pointerInputScope = (PointerInputScope) this.ToggleMessage;
                            C00511 c00511 = new C00511(this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.FlutterError, this.WakelockPlusApiCompanion, null);
                            final CoroutineScope coroutineScope = this.WakelockPlusApi;
                            final DraggableState draggableState = this.ColorUtilsCompanion;
                            final State<Function1<Float, Unit>> state = this.ColorUtils;
                            this.ToggleMessageCompanion = 1;
                            if (TapGestureDetectorKt.IsEnabledMessageCompanion(pointerInputScope, c00511, new Function1<Offset, Unit>() { // from class: androidx.compose.material.SliderKt.sliderTapModifier.2.1.2
                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Unit invoke(Offset offset) {
                                    IsEnabledMessage(offset.ColorUtils);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: androidx.compose.material.SliderKt$sliderTapModifier$2$1$2$1, reason: invalid class name and collision with other inner class name */
                                @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                                @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Slider.kt", FlutterError = "androidx.compose.material.SliderKt$sliderTapModifier$2$1$2$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {926}, ToggleMessage = {}, ToggleMessageCompanion = {})
                                static final class C00521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                    int ColorUtilsCompanion;
                                    final /* synthetic */ DraggableState FlutterError;
                                    final /* synthetic */ State<Function1<Float, Unit>> IsEnabledMessageCompanion;

                                    /* JADX INFO: renamed from: androidx.compose.material.SliderKt$sliderTapModifier$2$1$2$1$1, reason: invalid class name and collision with other inner class name */
                                    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/foundation/gestures/DragScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                                    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Slider.kt", FlutterError = "androidx.compose.material.SliderKt$sliderTapModifier$2$1$2$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
                                    static final class C00531 extends SuspendLambda implements Function2<DragScope, Continuation<? super Unit>, Object> {
                                        private /* synthetic */ Object FlutterError;
                                        int IsEnabledMessage;

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                            if (this.IsEnabledMessage == 0) {
                                                ResultKt.throwOnFailure(obj);
                                                ((DragScope) this.FlutterError).ColorUtils(0.0f);
                                                return Unit.INSTANCE;
                                            }
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final /* synthetic */ Object invoke(DragScope dragScope, Continuation<? super Unit> continuation) {
                                            return ((C00531) create(dragScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                            C00531 c00531 = new C00531(continuation);
                                            c00531.FlutterError = obj;
                                            return c00531;
                                        }

                                        C00531(Continuation<? super C00531> continuation) {
                                            super(2, continuation);
                                        }
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int i = this.ColorUtilsCompanion;
                                        if (i == 0) {
                                            ResultKt.throwOnFailure(obj);
                                            this.ColorUtilsCompanion = 1;
                                            if (this.FlutterError.ColorUtilsCompanion(MutatePriority.UserInput, new C00531(null), this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        } else {
                                            if (i != 1) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            ResultKt.throwOnFailure(obj);
                                        }
                                        this.IsEnabledMessageCompanion.getIsEnabledMessage().invoke(Boxing.boxFloat(0.0f));
                                        return Unit.INSTANCE;
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                        return ((C00521) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                        return new C00521(this.FlutterError, this.IsEnabledMessageCompanion, continuation);
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    C00521(DraggableState draggableState, State<? extends Function1<? super Float, Unit>> state, Continuation<? super C00521> continuation) {
                                        super(2, continuation);
                                        this.FlutterError = draggableState;
                                        this.IsEnabledMessageCompanion = state;
                                    }
                                }

                                public final void IsEnabledMessage(long j) {
                                    BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, null, new C00521(draggableState, state, null), 3, null);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }
                            }, this, 3) == coroutine_suspended) {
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

                    /* JADX INFO: renamed from: androidx.compose.material.SliderKt$sliderTapModifier$2$1$1, reason: invalid class name and collision with other inner class name */
                    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, d2 = {"Landroidx/compose/foundation/gestures/PressGestureScope;", "Landroidx/compose/ui/geometry/Offset;", "pos", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Slider.kt", FlutterError = "androidx.compose.material.SliderKt$sliderTapModifier$2$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {919}, ToggleMessage = {}, ToggleMessageCompanion = {})
                    static final class C00511 extends SuspendLambda implements Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> {
                        final /* synthetic */ MutableState<Float> ColorUtils;
                        final /* synthetic */ boolean ColorUtilsCompanion;
                        final /* synthetic */ float FlutterError;
                        final /* synthetic */ State<Float> IsEnabledMessage;
                        /* synthetic */ long IsEnabledMessageCompanion;
                        int Messages_gKt;
                        private /* synthetic */ Object ToggleMessage;

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.Messages_gKt;
                            try {
                                if (i == 0) {
                                    ResultKt.throwOnFailure(obj);
                                    PressGestureScope pressGestureScope = (PressGestureScope) this.ToggleMessage;
                                    long j = this.IsEnabledMessageCompanion;
                                    this.ColorUtils.IsEnabledMessage(Boxing.boxFloat((this.ColorUtilsCompanion ? this.FlutterError - Offset.ToggleMessage(j) : Offset.ToggleMessage(j)) - this.IsEnabledMessage.getIsEnabledMessage().floatValue()));
                                    this.Messages_gKt = 1;
                                    if (pressGestureScope.IsEnabledMessageCompanion(this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                } else {
                                    if (i != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.throwOnFailure(obj);
                                }
                            } catch (GestureCancellationException unused) {
                                this.ColorUtils.IsEnabledMessage(Boxing.boxFloat(0.0f));
                            }
                            return Unit.INSTANCE;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public final /* synthetic */ Object invoke(PressGestureScope pressGestureScope, Offset offset, Continuation<? super Unit> continuation) {
                            long j = offset.ColorUtils;
                            C00511 c00511 = new C00511(this.ColorUtilsCompanion, this.FlutterError, this.ColorUtils, this.IsEnabledMessage, continuation);
                            c00511.ToggleMessage = pressGestureScope;
                            c00511.IsEnabledMessageCompanion = j;
                            return c00511.invokeSuspend(Unit.INSTANCE);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C00511(boolean z, float f, MutableState<Float> mutableState, State<Float> state, Continuation<? super C00511> continuation) {
                            super(3, continuation);
                            this.ColorUtilsCompanion = z;
                            this.FlutterError = f;
                            this.ColorUtils = mutableState;
                            this.IsEnabledMessage = state;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.FlutterError, this.WakelockPlusApiCompanion, this.WakelockPlusApi, this.ColorUtilsCompanion, this.ColorUtils, continuation);
                        anonymousClass1.ToggleMessage = obj;
                        return anonymousClass1;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(boolean z, float f, MutableState<Float> mutableState, State<Float> state, CoroutineScope coroutineScope, DraggableState draggableState, State<? extends Function1<? super Float, Unit>> state2, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.IsEnabledMessage = z;
                        this.IsEnabledMessageCompanion = f;
                        this.FlutterError = mutableState;
                        this.WakelockPlusApiCompanion = state;
                        this.WakelockPlusApi = coroutineScope;
                        this.ColorUtilsCompanion = draggableState;
                        this.ColorUtils = state2;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(3);
                }
            });
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Orientation orientation = Orientation.Horizontal;
            boolean zColorUtilsCompanion = sliderDraggableState2.ColorUtilsCompanion();
            Modifier.Companion companion3 = companion2;
            boolean z4 = this.$FlutterError;
            MutableInteractionSource mutableInteractionSource2 = this.$IsEnabledMessage;
            composer.IsEnabledMessage(1457364243);
            boolean zIsEnabledMessageCompanion4 = composer.IsEnabledMessageCompanion(stateIsEnabledMessageCompanion);
            Object objICustomTabsCallback_Parcel5 = composer.ICustomTabsCallback_Parcel();
            if (zIsEnabledMessageCompanion4 || objICustomTabsCallback_Parcel5 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel5 = (Function3) new SliderKt$Slider$3$drag$1$1(stateIsEnabledMessageCompanion, null);
                composer.FlutterError(objICustomTabsCallback_Parcel5);
            }
            composer.Messages_gKt();
            SliderKt.ColorUtils(this.$FlutterError, SliderKt.ColorUtils(this.$WakelockPlusApi.getStart().floatValue(), this.$WakelockPlusApi.getEndInclusive().floatValue(), RangesKt.coerceIn(this.$ToggleMessageCompanion, this.$WakelockPlusApi.getStart().floatValue(), this.$WakelockPlusApi.getEndInclusive().floatValue())), this.$Messages_gKt, this.$ColorUtils, floatRef.element - floatRef2.element, this.$IsEnabledMessage, modifierColorUtilsCompanion.FlutterError(DraggableKt.IsEnabledMessageCompanion(companion3, sliderDraggableState3, orientation, z4, mutableInteractionSource2, zColorUtilsCompanion, null, (Function3) objICustomTabsCallback_Parcel5, z, 32)), composer, 512);
            return;
        }
        composer.ICustomTabsCallbackStub();
    }

    /* JADX INFO: renamed from: androidx.compose.material.SliderKt$Slider$3$2, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Float, Float> {
        final /* synthetic */ ClosedFloatingPointRange<Float> ColorUtils;
        final /* synthetic */ Ref.FloatRef FlutterError;
        final /* synthetic */ Ref.FloatRef IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Float invoke(Float f) {
            return Float.valueOf(SliderKt$Slider$3.IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessageCompanion, this.FlutterError, f.floatValue()));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ClosedFloatingPointRange<Float> closedFloatingPointRange, Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
            super(1, Intrinsics.Kotlin.class, "scaleToOffset", "invoke$scaleToOffset(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;F)F", 0);
            this.ColorUtils = closedFloatingPointRange;
            this.IsEnabledMessageCompanion = floatRef;
            this.FlutterError = floatRef2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ float IsEnabledMessageCompanion(ClosedFloatingPointRange closedFloatingPointRange, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, float f) {
        return SliderKt.ColorUtilsCompanion(((Number) closedFloatingPointRange.getStart()).floatValue(), ((Number) closedFloatingPointRange.getEndInclusive()).floatValue(), f, floatRef.element, floatRef2.element);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SliderKt$Slider$3(ClosedFloatingPointRange<Float> closedFloatingPointRange, float f, MutableInteractionSource mutableInteractionSource, boolean z, List<Float> list, SliderColors sliderColors, State<? extends Function1<? super Float, Unit>> state, Function0<Unit> function0) {
        super(3);
        this.$WakelockPlusApi = closedFloatingPointRange;
        this.$ToggleMessageCompanion = f;
        this.$IsEnabledMessage = mutableInteractionSource;
        this.$FlutterError = z;
        this.$Messages_gKt = list;
        this.$ColorUtils = sliderColors;
        this.$ColorUtilsCompanion = state;
        this.$IsEnabledMessageCompanion = function0;
    }
}
