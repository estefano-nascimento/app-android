package androidx.compose.material;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.CompositionLocalsKt;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/layout/BoxWithConstraintsScope;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/layout/BoxWithConstraintsScope;Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class SliderKt$RangeSlider$2 extends Lambda implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
    final /* synthetic */ boolean $ColorUtils;
    final /* synthetic */ Function0<Unit> $ColorUtilsCompanion;
    final /* synthetic */ SliderColors $FlutterError;
    final /* synthetic */ State<Function1<ClosedFloatingPointRange<Float>, Unit>> $IsEnabledMessage;
    final /* synthetic */ MutableInteractionSource $IsEnabledMessageCompanion;
    final /* synthetic */ ClosedFloatingPointRange<Float> $Messages_gKt;
    final /* synthetic */ List<Float> $ToggleMessage;
    final /* synthetic */ ClosedFloatingPointRange<Float> $ToggleMessageCompanion;
    final /* synthetic */ int $WakelockPlusApi;
    final /* synthetic */ MutableInteractionSource $WakelockPlusApiCompanion;

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
        IsEnabledMessageCompanion(boxWithConstraintsScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessageCompanion(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, int i) {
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
            floatRef.element = fWakelockPlusApiCompanion - density.IsEnabledMessageCompanion(SliderKt.ColorUtils());
            floatRef2.element = density.IsEnabledMessageCompanion(SliderKt.ColorUtils());
            ClosedFloatingPointRange<Float> closedFloatingPointRange = this.$ToggleMessageCompanion;
            ClosedFloatingPointRange<Float> closedFloatingPointRange2 = this.$Messages_gKt;
            composer.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = PrimitiveSnapshotStateKt.ColorUtils(IsEnabledMessage(closedFloatingPointRange2, floatRef2, floatRef, closedFloatingPointRange.getStart().floatValue()));
                composer.FlutterError(objICustomTabsCallback_Parcel);
            }
            composer.Messages_gKt();
            final MutableFloatState mutableFloatState = (MutableFloatState) objICustomTabsCallback_Parcel;
            ClosedFloatingPointRange<Float> closedFloatingPointRange3 = this.$ToggleMessageCompanion;
            ClosedFloatingPointRange<Float> closedFloatingPointRange4 = this.$Messages_gKt;
            composer.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel2 = PrimitiveSnapshotStateKt.ColorUtils(IsEnabledMessage(closedFloatingPointRange4, floatRef2, floatRef, closedFloatingPointRange3.getEndInclusive().floatValue()));
                composer.FlutterError(objICustomTabsCallback_Parcel2);
            }
            composer.Messages_gKt();
            final MutableFloatState mutableFloatState2 = (MutableFloatState) objICustomTabsCallback_Parcel2;
            SliderKt.IsEnabledMessageCompanion(new AnonymousClass2(this.$Messages_gKt, floatRef2, floatRef), this.$Messages_gKt, RangesKt.rangeTo(floatRef2.element, floatRef.element), mutableFloatState, this.$ToggleMessageCompanion.getStart().floatValue(), composer, 3072);
            SliderKt.IsEnabledMessageCompanion(new AnonymousClass3(this.$Messages_gKt, floatRef2, floatRef), this.$Messages_gKt, RangesKt.rangeTo(floatRef2.element, floatRef.element), mutableFloatState2, this.$ToggleMessageCompanion.getEndInclusive().floatValue(), composer, 3072);
            composer.IsEnabledMessage(773894976);
            composer.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel3 = composer.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
                Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.ColorUtilsCompanion(EmptyCoroutineContext.INSTANCE, composer));
                composer.FlutterError(compositionScopedCoroutineScopeCanceller);
                objICustomTabsCallback_Parcel3 = compositionScopedCoroutineScopeCanceller;
            }
            composer.Messages_gKt();
            final CoroutineScope colorUtilsCompanion = ((CompositionScopedCoroutineScopeCanceller) objICustomTabsCallback_Parcel3).getColorUtilsCompanion();
            composer.Messages_gKt();
            final List<Float> list = this.$ToggleMessage;
            final Function0<Unit> function0 = this.$ColorUtilsCompanion;
            final State<Function1<ClosedFloatingPointRange<Float>, Unit>> state = this.$IsEnabledMessage;
            final ClosedFloatingPointRange<Float> closedFloatingPointRange5 = this.$Messages_gKt;
            State stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(new Function1<Boolean, Unit>() { // from class: androidx.compose.material.SliderKt$RangeSlider$2$gestureEndAction$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Boolean bool) {
                    IsEnabledMessageCompanion(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(boolean z2) {
                    float fIsEnabledMessageCompanion = (z2 ? mutableFloatState : mutableFloatState2).IsEnabledMessageCompanion();
                    float fIsEnabledMessage = SliderKt.IsEnabledMessage(fIsEnabledMessageCompanion, list, floatRef2.element, floatRef.element);
                    if (fIsEnabledMessageCompanion != fIsEnabledMessage) {
                        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(colorUtilsCompanion, null, null, new AnonymousClass1(fIsEnabledMessageCompanion, fIsEnabledMessage, function0, z2, mutableFloatState, mutableFloatState2, state, floatRef2, floatRef, closedFloatingPointRange5, null), 3, null);
                        return;
                    }
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }

                /* JADX INFO: renamed from: androidx.compose.material.SliderKt$RangeSlider$2$gestureEndAction$1$1, reason: invalid class name */
                @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Slider.kt", FlutterError = "androidx.compose.material.SliderKt$RangeSlider$2$gestureEndAction$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {364}, ToggleMessage = {}, ToggleMessageCompanion = {})
                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ Function0<Unit> ColorUtils;
                    final /* synthetic */ float ColorUtilsCompanion;
                    final /* synthetic */ Ref.FloatRef FlutterError;
                    final /* synthetic */ boolean IsEnabledMessage;
                    final /* synthetic */ Ref.FloatRef IsEnabledMessageCompanion;
                    final /* synthetic */ float Messages_gKt;
                    final /* synthetic */ MutableFloatState ToggleMessage;
                    final /* synthetic */ ClosedFloatingPointRange<Float> ToggleMessageCompanion;
                    final /* synthetic */ MutableFloatState WakelockPlusApi;
                    final /* synthetic */ State<Function1<ClosedFloatingPointRange<Float>, Unit>> WakelockPlusApiCompanion;
                    int WakelockPlusApiCompanionExternalSyntheticLambda0;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Animatable animatableFlutterError = AnimatableKt.FlutterError(this.ColorUtilsCompanion);
                            Float fBoxFloat = Boxing.boxFloat(this.Messages_gKt);
                            TweenSpec tweenSpec = SliderKt.IsEnabledMessage;
                            Float fBoxFloat2 = Boxing.boxFloat(0.0f);
                            final boolean z = this.IsEnabledMessage;
                            final MutableFloatState mutableFloatState = this.WakelockPlusApi;
                            final MutableFloatState mutableFloatState2 = this.ToggleMessage;
                            final State<Function1<ClosedFloatingPointRange<Float>, Unit>> state = this.WakelockPlusApiCompanion;
                            final Ref.FloatRef floatRef = this.IsEnabledMessageCompanion;
                            final Ref.FloatRef floatRef2 = this.FlutterError;
                            final ClosedFloatingPointRange<Float> closedFloatingPointRange = this.ToggleMessageCompanion;
                            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
                            if (animatableFlutterError.ColorUtils(fBoxFloat, tweenSpec, fBoxFloat2, new Function1<Animatable<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.material.SliderKt.RangeSlider.2.gestureEndAction.1.1.1
                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Unit invoke(Animatable<Float, AnimationVector1D> animatable) {
                                    ColorUtils(animatable);
                                    return Unit.INSTANCE;
                                }

                                public final void ColorUtils(Animatable<Float, AnimationVector1D> animatable) {
                                    (z ? mutableFloatState : mutableFloatState2).IsEnabledMessage(((Number) animatable.ColorUtils.getIsEnabledMessage()).floatValue());
                                    Function1<ClosedFloatingPointRange<Float>, Unit> isEnabledMessage = state.getIsEnabledMessage();
                                    Ref.FloatRef floatRef3 = floatRef;
                                    Ref.FloatRef floatRef4 = floatRef2;
                                    ClosedFloatingPointRange<Float> closedFloatingPointRange2 = closedFloatingPointRange;
                                    isEnabledMessage.invoke(SliderKt.IsEnabledMessage(floatRef3.element, floatRef4.element, RangesKt.rangeTo(mutableFloatState.IsEnabledMessageCompanion(), mutableFloatState2.IsEnabledMessageCompanion()), ((Number) closedFloatingPointRange2.getStart()).floatValue(), ((Number) closedFloatingPointRange2.getEndInclusive()).floatValue()));
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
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
                        Function0<Unit> function0 = this.ColorUtils;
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
                        return new AnonymousClass1(this.ColorUtilsCompanion, this.Messages_gKt, this.ColorUtils, this.IsEnabledMessage, this.WakelockPlusApi, this.ToggleMessage, this.WakelockPlusApiCompanion, this.IsEnabledMessageCompanion, this.FlutterError, this.ToggleMessageCompanion, continuation);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(float f, float f2, Function0<Unit> function0, boolean z, MutableFloatState mutableFloatState, MutableFloatState mutableFloatState2, State<? extends Function1<? super ClosedFloatingPointRange<Float>, Unit>> state, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, ClosedFloatingPointRange<Float> closedFloatingPointRange, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.ColorUtilsCompanion = f;
                        this.Messages_gKt = f2;
                        this.ColorUtils = function0;
                        this.IsEnabledMessage = z;
                        this.WakelockPlusApi = mutableFloatState;
                        this.ToggleMessage = mutableFloatState2;
                        this.WakelockPlusApiCompanion = state;
                        this.IsEnabledMessageCompanion = floatRef;
                        this.FlutterError = floatRef2;
                        this.ToggleMessageCompanion = closedFloatingPointRange;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }
            }, composer, 0);
            composer.IsEnabledMessage(1457369988);
            boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(mutableFloatState);
            boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(mutableFloatState2);
            boolean zIsEnabledMessageCompanion3 = composer.IsEnabledMessageCompanion(this.$Messages_gKt);
            boolean zFlutterError = composer.FlutterError(floatRef2.element);
            boolean zFlutterError2 = composer.FlutterError(floatRef.element);
            boolean zIsEnabledMessageCompanion4 = composer.IsEnabledMessageCompanion(this.$ToggleMessageCompanion);
            boolean zIsEnabledMessageCompanion5 = composer.IsEnabledMessageCompanion(this.$IsEnabledMessage);
            final ClosedFloatingPointRange<Float> closedFloatingPointRange6 = this.$ToggleMessageCompanion;
            final State<Function1<ClosedFloatingPointRange<Float>, Unit>> state2 = this.$IsEnabledMessage;
            final ClosedFloatingPointRange<Float> closedFloatingPointRange7 = this.$Messages_gKt;
            Object objICustomTabsCallback_Parcel4 = composer.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2 | zIsEnabledMessageCompanion3 | zFlutterError | zFlutterError2 | zIsEnabledMessageCompanion4 | zIsEnabledMessageCompanion5) || objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel4 = (Function2) new Function2<Boolean, Float, Unit>() { // from class: androidx.compose.material.SliderKt$RangeSlider$2$onDrag$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Unit invoke(Boolean bool, Float f) {
                        IsEnabledMessage(bool.booleanValue(), f.floatValue());
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessage(boolean z2, float f) {
                        ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo;
                        if (z2) {
                            MutableFloatState mutableFloatState3 = mutableFloatState;
                            mutableFloatState3.IsEnabledMessage(mutableFloatState3.IsEnabledMessageCompanion() + f);
                            mutableFloatState2.IsEnabledMessage(SliderKt$RangeSlider$2.IsEnabledMessage(closedFloatingPointRange7, floatRef2, floatRef, closedFloatingPointRange6.getEndInclusive().floatValue()));
                            float fIsEnabledMessageCompanion = mutableFloatState2.IsEnabledMessageCompanion();
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(RangesKt.coerceIn(mutableFloatState.IsEnabledMessageCompanion(), floatRef2.element, fIsEnabledMessageCompanion), fIsEnabledMessageCompanion);
                        } else {
                            MutableFloatState mutableFloatState4 = mutableFloatState2;
                            mutableFloatState4.IsEnabledMessage(mutableFloatState4.IsEnabledMessageCompanion() + f);
                            mutableFloatState.IsEnabledMessage(SliderKt$RangeSlider$2.IsEnabledMessage(closedFloatingPointRange7, floatRef2, floatRef, closedFloatingPointRange6.getStart().floatValue()));
                            float fIsEnabledMessageCompanion2 = mutableFloatState.IsEnabledMessageCompanion();
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(fIsEnabledMessageCompanion2, RangesKt.coerceIn(mutableFloatState2.IsEnabledMessageCompanion(), fIsEnabledMessageCompanion2, floatRef.element));
                        }
                        Function1<ClosedFloatingPointRange<Float>, Unit> isEnabledMessage = state2.getIsEnabledMessage();
                        Ref.FloatRef floatRef3 = floatRef2;
                        Ref.FloatRef floatRef4 = floatRef;
                        ClosedFloatingPointRange<Float> closedFloatingPointRange8 = closedFloatingPointRange7;
                        isEnabledMessage.invoke(SliderKt.IsEnabledMessage(floatRef3.element, floatRef4.element, closedFloatingPointRangeRangeTo, ((Number) closedFloatingPointRange8.getStart()).floatValue(), ((Number) closedFloatingPointRange8.getEndInclusive()).floatValue()));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }
                };
                composer.FlutterError(objICustomTabsCallback_Parcel4);
            }
            composer.Messages_gKt();
            Modifier modifierIsEnabledMessageCompanion = SliderKt.IsEnabledMessageCompanion(Modifier.INSTANCE, this.$WakelockPlusApiCompanion, this.$IsEnabledMessageCompanion, mutableFloatState, mutableFloatState2, this.$ColorUtils, z, fWakelockPlusApiCompanion, this.$Messages_gKt, stateIsEnabledMessageCompanion, SnapshotStateKt.IsEnabledMessageCompanion((Function2) objICustomTabsCallback_Parcel4, composer, 0));
            final float fCoerceIn = RangesKt.coerceIn(this.$ToggleMessageCompanion.getStart().floatValue(), this.$Messages_gKt.getStart().floatValue(), this.$ToggleMessageCompanion.getEndInclusive().floatValue());
            final float fCoerceIn2 = RangesKt.coerceIn(this.$ToggleMessageCompanion.getEndInclusive().floatValue(), this.$ToggleMessageCompanion.getStart().floatValue(), this.$Messages_gKt.getEndInclusive().floatValue());
            float fColorUtils = SliderKt.ColorUtils(this.$Messages_gKt.getStart().floatValue(), this.$Messages_gKt.getEndInclusive().floatValue(), fCoerceIn);
            float fColorUtils2 = SliderKt.ColorUtils(this.$Messages_gKt.getStart().floatValue(), this.$Messages_gKt.getEndInclusive().floatValue(), fCoerceIn2);
            int iFloor = (int) Math.floor(this.$WakelockPlusApi * fColorUtils2);
            int iFloor2 = (int) Math.floor(this.$WakelockPlusApi * (1.0f - fColorUtils));
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean z2 = this.$ColorUtils;
            composer.IsEnabledMessage(1457371864);
            boolean zIsEnabledMessageCompanion6 = composer.IsEnabledMessageCompanion(this.$IsEnabledMessage);
            boolean zFlutterError3 = composer.FlutterError(fCoerceIn2);
            final State<Function1<ClosedFloatingPointRange<Float>, Unit>> state3 = this.$IsEnabledMessage;
            Object objICustomTabsCallback_Parcel5 = composer.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessageCompanion6 | zFlutterError3) || objICustomTabsCallback_Parcel5 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel5 = (Function1) new Function1<Float, Unit>() { // from class: androidx.compose.material.SliderKt$RangeSlider$2$startThumbSemantics$1$1
                    public final void IsEnabledMessageCompanion(float f) {
                        state3.getIsEnabledMessage().invoke(RangesKt.rangeTo(f, fCoerceIn2));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Float f) {
                        IsEnabledMessageCompanion(f.floatValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }
                };
                composer.FlutterError(objICustomTabsCallback_Parcel5);
            }
            composer.Messages_gKt();
            Modifier modifierColorUtilsCompanion = SliderKt.ColorUtilsCompanion(companion, fCoerceIn, z2, (Function1) objICustomTabsCallback_Parcel5, this.$ColorUtilsCompanion, RangesKt.rangeTo(this.$Messages_gKt.getStart().floatValue(), fCoerceIn2), iFloor);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            boolean z3 = this.$ColorUtils;
            composer.IsEnabledMessage(1457372154);
            boolean zIsEnabledMessageCompanion7 = composer.IsEnabledMessageCompanion(this.$IsEnabledMessage);
            boolean zFlutterError4 = composer.FlutterError(fCoerceIn);
            final State<Function1<ClosedFloatingPointRange<Float>, Unit>> state4 = this.$IsEnabledMessage;
            Object objICustomTabsCallback_Parcel6 = composer.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessageCompanion7 | zFlutterError4) || objICustomTabsCallback_Parcel6 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel6 = (Function1) new Function1<Float, Unit>() { // from class: androidx.compose.material.SliderKt$RangeSlider$2$endThumbSemantics$1$1
                    public final void ColorUtils(float f) {
                        state4.getIsEnabledMessage().invoke(RangesKt.rangeTo(fCoerceIn, f));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Float f) {
                        ColorUtils(f.floatValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }
                };
                composer.FlutterError(objICustomTabsCallback_Parcel6);
            }
            composer.Messages_gKt();
            SliderKt.ColorUtils(this.$ColorUtils, fColorUtils, fColorUtils2, this.$ToggleMessage, this.$FlutterError, floatRef.element - floatRef2.element, this.$WakelockPlusApiCompanion, this.$IsEnabledMessageCompanion, modifierIsEnabledMessageCompanion, modifierColorUtilsCompanion, SliderKt.ColorUtilsCompanion(companion2, fCoerceIn2, z3, (Function1) objICustomTabsCallback_Parcel6, this.$ColorUtilsCompanion, RangesKt.rangeTo(fCoerceIn, this.$Messages_gKt.getEndInclusive().floatValue()), iFloor2), composer, 14159872, 0);
            return;
        }
        composer.ICustomTabsCallbackStub();
    }

    /* JADX INFO: renamed from: androidx.compose.material.SliderKt$RangeSlider$2$2, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Float, Float> {
        final /* synthetic */ ClosedFloatingPointRange<Float> ColorUtilsCompanion;
        final /* synthetic */ Ref.FloatRef IsEnabledMessage;
        final /* synthetic */ Ref.FloatRef IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Float invoke(Float f) {
            return Float.valueOf(SliderKt$RangeSlider$2.IsEnabledMessage(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.IsEnabledMessage, f.floatValue()));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ClosedFloatingPointRange<Float> closedFloatingPointRange, Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
            super(1, Intrinsics.Kotlin.class, "scaleToOffset", "invoke$scaleToOffset(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;F)F", 0);
            this.ColorUtilsCompanion = closedFloatingPointRange;
            this.IsEnabledMessageCompanion = floatRef;
            this.IsEnabledMessage = floatRef2;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material.SliderKt$RangeSlider$2$3, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<Float, Float> {
        final /* synthetic */ ClosedFloatingPointRange<Float> ColorUtilsCompanion;
        final /* synthetic */ Ref.FloatRef FlutterError;
        final /* synthetic */ Ref.FloatRef IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Float invoke(Float f) {
            return Float.valueOf(SliderKt$RangeSlider$2.IsEnabledMessage(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.FlutterError, f.floatValue()));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(ClosedFloatingPointRange<Float> closedFloatingPointRange, Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
            super(1, Intrinsics.Kotlin.class, "scaleToOffset", "invoke$scaleToOffset(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;F)F", 0);
            this.ColorUtilsCompanion = closedFloatingPointRange;
            this.IsEnabledMessageCompanion = floatRef;
            this.FlutterError = floatRef2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ float IsEnabledMessage(ClosedFloatingPointRange closedFloatingPointRange, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, float f) {
        return SliderKt.ColorUtilsCompanion(((Number) closedFloatingPointRange.getStart()).floatValue(), ((Number) closedFloatingPointRange.getEndInclusive()).floatValue(), f, floatRef.element, floatRef2.element);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SliderKt$RangeSlider$2(ClosedFloatingPointRange<Float> closedFloatingPointRange, ClosedFloatingPointRange<Float> closedFloatingPointRange2, State<? extends Function1<? super ClosedFloatingPointRange<Float>, Unit>> state, MutableInteractionSource mutableInteractionSource, MutableInteractionSource mutableInteractionSource2, boolean z, int i, Function0<Unit> function0, List<Float> list, SliderColors sliderColors) {
        super(3);
        this.$Messages_gKt = closedFloatingPointRange;
        this.$ToggleMessageCompanion = closedFloatingPointRange2;
        this.$IsEnabledMessage = state;
        this.$WakelockPlusApiCompanion = mutableInteractionSource;
        this.$IsEnabledMessageCompanion = mutableInteractionSource2;
        this.$ColorUtils = z;
        this.$WakelockPlusApi = i;
        this.$ColorUtilsCompanion = function0;
        this.$ToggleMessage = list;
        this.$FlutterError = sliderColors;
    }
}
