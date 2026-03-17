package androidx.compose.material;

import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.google.firebase.messaging.Constants;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aP\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00112\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002\u001a$\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00152\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0002\u001aZ\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0005\"\b\b\u0000\u0010\u0004*\u00020\u00172\u0006\u0010\u0018\u001a\u0002H\u00042\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a2#\b\u0002\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020 0\u001cH\u0007¢\u0006\u0002\u0010!\u001aI\u0010\"\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0005\"\b\b\u0000\u0010\u0004*\u00020\u00172\u0006\u0010#\u001a\u0002H\u00042\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020%0\u001c2\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001aH\u0001¢\u0006\u0002\u0010&\u001a-\u0010'\u001a\u0004\u0018\u00010\u000b\"\u0004\b\u0000\u0010\u0004*\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002H\u00040(2\u0006\u0010)\u001a\u0002H\u0004H\u0002¢\u0006\u0002\u0010*\u001a¶\u0001\u0010+\u001a\u00020,\"\u0004\b\u0000\u0010\u0004*\u00020,2\f\u0010)\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002H\u00040(2\u0006\u0010-\u001a\u00020.2\b\b\u0002\u0010/\u001a\u00020 2\b\b\u0002\u00100\u001a\u00020 2\n\b\u0002\u00101\u001a\u0004\u0018\u00010228\b\u0002\u0010\u0010\u001a2\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(3\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(4\u0012\u0004\u0012\u0002050\u00112\n\b\u0002\u00106\u001a\u0004\u0018\u0001072\b\b\u0002\u0010\u0013\u001a\u000208H\u0007ø\u0001\u0000¢\u0006\u0004\b9\u0010:\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"*\u0010\u0002\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00058@X\u0081\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006;"}, d2 = {"SwipeableDeprecation", "", "PreUpPostDownNestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "T", "Landroidx/compose/material/SwipeableState;", "getPreUpPostDownNestedScrollConnection$annotations", "(Landroidx/compose/material/SwipeableState;)V", "getPreUpPostDownNestedScrollConnection", "(Landroidx/compose/material/SwipeableState;)Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "computeTarget", "", "offset", "lastValue", "anchors", "", "thresholds", "Lkotlin/Function2;", "velocity", "velocityThreshold", "findBounds", "", "rememberSwipeableState", "", "initialValue", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "confirmStateChange", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "newValue", "", "(Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/SwipeableState;", "rememberSwipeableStateFor", "value", "onValueChange", "", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/SwipeableState;", "getOffset", "", "state", "(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;", "swipeable", "Landroidx/compose/ui/Modifier;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "enabled", "reverseDirection", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", Constants.MessagePayloadKeys.FROM, "to", "Landroidx/compose/material/ThresholdConfig;", "resistance", "Landroidx/compose/material/ResistanceConfig;", "Landroidx/compose/ui/unit/Dp;", "swipeable-pPrIpRY", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/SwipeableState;Ljava/util/Map;Landroidx/compose/foundation/gestures/Orientation;ZZLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/ResistanceConfig;F)Landroidx/compose/ui/Modifier;", "material_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SwipeableKt {
    public static /* synthetic */ Modifier FlutterError(Modifier modifier, final SwipeableState swipeableState, final Map map, final Orientation orientation, boolean z, boolean z2, Function2 function2, ResistanceConfig resistanceConfig, float f, int i) {
        ResistanceConfig resistanceConfigColorUtilsCompanion;
        float fFlutterError;
        Function1<InspectorInfo, Unit> function1IsEnabledMessageCompanion;
        boolean z3 = (i & 8) != 0 ? true : z;
        boolean z4 = (i & 16) != 0 ? false : z2;
        Function2 function22 = (i & 64) != 0 ? new Function2<T, T, FixedThreshold>() { // from class: androidx.compose.material.SwipeableKt$swipeable$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final FixedThreshold invoke(T t, T t2) {
                return new FixedThreshold(Dp.FlutterError(56.0f), null);
            }
        } : function2;
        if ((i & 128) != 0) {
            SwipeableDefaults swipeableDefaults = SwipeableDefaults.INSTANCE;
            resistanceConfigColorUtilsCompanion = SwipeableDefaults.ColorUtilsCompanion(map.keySet());
        } else {
            resistanceConfigColorUtilsCompanion = resistanceConfig;
        }
        if ((i & 256) != 0) {
            SwipeableDefaults swipeableDefaults2 = SwipeableDefaults.INSTANCE;
            fFlutterError = SwipeableDefaults.FlutterError();
        } else {
            fFlutterError = f;
        }
        if (InspectableValueKt.ColorUtils()) {
            final MutableInteractionSource mutableInteractionSource = null;
            final boolean z5 = z3;
            final boolean z6 = z4;
            final Function2 function23 = function22;
            final ResistanceConfig resistanceConfig2 = resistanceConfigColorUtilsCompanion;
            final float f2 = fFlutterError;
            function1IsEnabledMessageCompanion = new Function1<InspectorInfo, Unit>(map, orientation, z5, z6, mutableInteractionSource, function23, resistanceConfig2, f2) { // from class: androidx.compose.material.SwipeableKt$swipeable-pPrIpRY$$inlined$debugInspectorInfo$1
                final /* synthetic */ Map $ColorUtils;
                final /* synthetic */ MutableInteractionSource $ColorUtilsCompanion = null;
                final /* synthetic */ boolean $FlutterError;
                final /* synthetic */ ResistanceConfig $IsEnabledMessage;
                final /* synthetic */ Orientation $IsEnabledMessageCompanion;
                final /* synthetic */ Function2 $Messages_gKt;
                final /* synthetic */ float $ToggleMessage;
                final /* synthetic */ boolean $ToggleMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                    ColorUtils(inspectorInfo);
                    return Unit.INSTANCE;
                }

                public final void ColorUtils(InspectorInfo inspectorInfo) {
                    inspectorInfo.ColorUtilsCompanion = "swipeable";
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("state", this.$WakelockPlusApiCompanion));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("anchors", this.$ColorUtils));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("orientation", this.$IsEnabledMessageCompanion));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("enabled", Boolean.valueOf(this.$FlutterError)));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("reverseDirection", Boolean.valueOf(this.$ToggleMessageCompanion)));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("interactionSource", this.$ColorUtilsCompanion));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("thresholds", this.$Messages_gKt));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("resistance", this.$IsEnabledMessage));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("velocityThreshold", Dp.IsEnabledMessageCompanion(this.$ToggleMessage)));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.$Messages_gKt = function23;
                    this.$IsEnabledMessage = resistanceConfig2;
                    this.$ToggleMessage = f2;
                }
            };
        } else {
            function1IsEnabledMessageCompanion = InspectableValueKt.IsEnabledMessageCompanion();
        }
        final MutableInteractionSource mutableInteractionSource2 = null;
        final boolean z7 = z3;
        final boolean z8 = z4;
        final ResistanceConfig resistanceConfig3 = resistanceConfigColorUtilsCompanion;
        final Function2 function24 = function22;
        final float f3 = fFlutterError;
        return ComposedModifierKt.ColorUtilsCompanion(modifier, function1IsEnabledMessageCompanion, new Function3<Modifier, Composer, Integer, Modifier>(map, swipeableState, orientation, z7, mutableInteractionSource2, z8, resistanceConfig3, function24, f3) { // from class: androidx.compose.material.SwipeableKt$swipeable$3
            final /* synthetic */ Map<Float, T> $ColorUtils;
            final /* synthetic */ ResistanceConfig $ColorUtilsCompanion;
            final /* synthetic */ MutableInteractionSource $FlutterError = null;
            final /* synthetic */ boolean $IsEnabledMessage;
            final /* synthetic */ Orientation $IsEnabledMessageCompanion;
            final /* synthetic */ SwipeableState<T> $Messages_gKt;
            final /* synthetic */ Function2<T, T, ThresholdConfig> $ToggleMessage;
            final /* synthetic */ float $WakelockPlusApi;
            final /* synthetic */ boolean $WakelockPlusApiCompanion;

            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ Modifier invoke(Modifier modifier2, Composer composer, Integer num) {
                return ColorUtilsCompanion(modifier2, composer, num.intValue());
            }

            public final Modifier ColorUtilsCompanion(Modifier modifier2, Composer composer, int i2) {
                composer.IsEnabledMessage(43594985);
                if (!(!this.$ColorUtils.isEmpty())) {
                    throw new IllegalArgumentException("You must have at least one anchor.".toString());
                }
                if (CollectionsKt.distinct(this.$ColorUtils.values()).size() != this.$ColorUtils.size()) {
                    throw new IllegalArgumentException("You cannot have two anchors mapped to the same state.".toString());
                }
                Density density = (Density) composer.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage());
                SwipeableState<T> swipeableState2 = this.$Messages_gKt;
                Map<Float, T> map2 = this.$ColorUtils;
                if (swipeableState2.IsEnabledMessage().isEmpty()) {
                    Float fColorUtils = SwipeableKt.ColorUtils(map2, swipeableState2.ToggleMessage());
                    if (fColorUtils == null) {
                        throw new IllegalArgumentException("The initial value must have an associated anchor.".toString());
                    }
                    swipeableState2.WakelockPlusApiCompanioncodec2.IsEnabledMessage(fColorUtils.floatValue());
                    swipeableState2.ColorUtilsCompanion.IsEnabledMessage(fColorUtils.floatValue());
                }
                EffectsKt.IsEnabledMessageCompanion(this.$ColorUtils, this.$Messages_gKt, new AnonymousClass3(this.$Messages_gKt, this.$ColorUtils, this.$ColorUtilsCompanion, density, this.$ToggleMessage, this.$WakelockPlusApi, null), composer);
                Modifier.Companion companion = Modifier.INSTANCE;
                boolean zWakelockPlusApiCompanioncodec2 = this.$Messages_gKt.WakelockPlusApiCompanioncodec2();
                DraggableState toggleMessageCompanion = this.$Messages_gKt.getToggleMessageCompanion();
                Modifier.Companion companion2 = companion;
                Orientation orientation2 = this.$IsEnabledMessageCompanion;
                boolean z9 = this.$IsEnabledMessage;
                MutableInteractionSource mutableInteractionSource3 = this.$FlutterError;
                composer.IsEnabledMessage(-699667755);
                boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(this.$Messages_gKt);
                SwipeableState<T> swipeableState3 = this.$Messages_gKt;
                SwipeableKt$swipeable$3$4$1 swipeableKt$swipeable$3$4$1ICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
                if (zIsEnabledMessageCompanion || swipeableKt$swipeable$3$4$1ICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                    swipeableKt$swipeable$3$4$1ICustomTabsCallback_Parcel = new SwipeableKt$swipeable$3$4$1(swipeableState3, null);
                    composer.FlutterError(swipeableKt$swipeable$3$4$1ICustomTabsCallback_Parcel);
                }
                composer.Messages_gKt();
                Modifier modifierIsEnabledMessageCompanion = DraggableKt.IsEnabledMessageCompanion(companion2, toggleMessageCompanion, orientation2, z9, mutableInteractionSource3, zWakelockPlusApiCompanioncodec2, null, (Function3) swipeableKt$swipeable$3$4$1ICustomTabsCallback_Parcel, this.$WakelockPlusApiCompanion, 32);
                composer.Messages_gKt();
                return modifierIsEnabledMessageCompanion;
            }

            /* JADX INFO: renamed from: androidx.compose.material.SwipeableKt$swipeable$3$3, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Swipeable.kt", FlutterError = "androidx.compose.material.SwipeableKt$swipeable$3$3", IsEnabledMessage = {}, IsEnabledMessageCompanion = {616}, ToggleMessage = {}, ToggleMessageCompanion = {})
            static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Density ColorUtils;
                final /* synthetic */ SwipeableState<T> ColorUtilsCompanion;
                final /* synthetic */ Map<Float, T> FlutterError;
                final /* synthetic */ Function2<T, T, ThresholdConfig> IsEnabledMessage;
                final /* synthetic */ ResistanceConfig IsEnabledMessageCompanion;
                int WakelockPlusApi;
                final /* synthetic */ float WakelockPlusApiCompanion;

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.WakelockPlusApi;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Map mapIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage();
                        this.ColorUtilsCompanion.IsEnabledMessageCompanion(this.FlutterError);
                        this.ColorUtilsCompanion.FlutterError(this.IsEnabledMessageCompanion);
                        SwipeableState<T> swipeableState = this.ColorUtilsCompanion;
                        final Map<Float, T> map = this.FlutterError;
                        final Function2<T, T, ThresholdConfig> function2 = this.IsEnabledMessage;
                        final Density density = this.ColorUtils;
                        swipeableState.ColorUtilsCompanion(new Function2<Float, Float, Float>() { // from class: androidx.compose.material.SwipeableKt.swipeable.3.3.1
                            @Override // kotlin.jvm.functions.Function2
                            public final /* synthetic */ Float invoke(Float f, Float f2) {
                                return ColorUtilsCompanion(f.floatValue(), f2.floatValue());
                            }

                            /* JADX WARN: Type inference incomplete: some casts might be missing */
                            public final Float ColorUtilsCompanion(float f, float f2) {
                                return Float.valueOf(function2.invoke((T) MapsKt.getValue(map, Float.valueOf(f)), (T) MapsKt.getValue(map, Float.valueOf(f2))).ColorUtils(density, f, f2));
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }
                        });
                        this.ColorUtilsCompanion.ColorUtils(this.ColorUtils.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion));
                        this.WakelockPlusApi = 1;
                        if (this.ColorUtilsCompanion.ColorUtils(mapIsEnabledMessage, (Map) this.FlutterError, (Continuation<? super Unit>) this) == coroutine_suspended) {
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
                    return new AnonymousClass3(this.ColorUtilsCompanion, this.FlutterError, this.IsEnabledMessageCompanion, this.ColorUtils, this.IsEnabledMessage, this.WakelockPlusApiCompanion, continuation);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                AnonymousClass3(SwipeableState<T> swipeableState, Map<Float, ? extends T> map, ResistanceConfig resistanceConfig, Density density, Function2<? super T, ? super T, ? extends ThresholdConfig> function2, float f, Continuation<? super AnonymousClass3> continuation) {
                    super(2, continuation);
                    this.ColorUtilsCompanion = swipeableState;
                    this.FlutterError = map;
                    this.IsEnabledMessageCompanion = resistanceConfig;
                    this.ColorUtils = density;
                    this.IsEnabledMessage = function2;
                    this.WakelockPlusApiCompanion = f;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
                this.$WakelockPlusApiCompanion = z8;
                this.$ColorUtilsCompanion = resistanceConfig3;
                this.$ToggleMessage = function24;
                this.$WakelockPlusApi = f3;
            }
        });
    }

    public static final <T> NestedScrollConnection FlutterError(SwipeableState<T> swipeableState) {
        return new SwipeableKt$PreUpPostDownNestedScrollConnection$1(swipeableState);
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x0128, code lost:
    
        if (r17 < ((java.lang.Number) r20.invoke(java.lang.Float.valueOf(r4), java.lang.Float.valueOf(r3))).floatValue()) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0144, code lost:
    
        if (r17 > ((java.lang.Number) r20.invoke(java.lang.Float.valueOf(r3), java.lang.Float.valueOf(r4))).floatValue()) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:?, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ float FlutterError(float r17, float r18, java.util.Set r19, kotlin.jvm.functions.Function2 r20, float r21, float r22) {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.SwipeableKt.FlutterError(float, float, java.util.Set, kotlin.jvm.functions.Function2, float, float):float");
    }

    public static final /* synthetic */ Float ColorUtils(Map map, Object obj) {
        Object next;
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((Map.Entry) next).getValue(), obj)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (Float) entry.getKey();
        }
        return null;
    }
}
