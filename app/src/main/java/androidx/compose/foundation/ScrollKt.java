package androidx.compose.foundation;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.gestures.ScrollableDefaults;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a2\u0010\u0005\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\t\u001a6\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002\u001a2\u0010\u0010\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\t¨\u0006\u0011"}, d2 = {"rememberScrollState", "Landroidx/compose/foundation/ScrollState;", "initial", "", "(ILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/ScrollState;", "horizontalScroll", "Landroidx/compose/ui/Modifier;", "state", "enabled", "", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "reverseScrolling", "scroll", "isScrollable", "isVertical", "verticalScroll", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ScrollKt {
    public static final ScrollState ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(-1464256199);
        final int i = 0;
        Object[] objArr = new Object[0];
        ScrollState.Companion companion = ScrollState.INSTANCE;
        Saver<ScrollState, ?> saverIsEnabledMessageCompanion = ScrollState.Companion.IsEnabledMessageCompanion();
        composer.IsEnabledMessage(546516376);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(0);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = (Function0) new Function0<ScrollState>(i) { // from class: androidx.compose.foundation.ScrollKt$rememberScrollState$1$1
                final /* synthetic */ int $IsEnabledMessage = 0;

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                public final ScrollState invoke() {
                    return new ScrollState(this.$IsEnabledMessage);
                }

                {
                    super(0);
                }
            };
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        ScrollState scrollState = (ScrollState) RememberSaveableKt.ColorUtilsCompanion(objArr, saverIsEnabledMessageCompanion, null, (Function0) objICustomTabsCallback_Parcel, composer, 4);
        composer.Messages_gKt();
        return scrollState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier IsEnabledMessage(Modifier modifier, final ScrollState scrollState, boolean z, FlingBehavior flingBehavior, boolean z2, final boolean z3) {
        Function1<InspectorInfo, Unit> function1IsEnabledMessageCompanion;
        if (InspectableValueKt.ColorUtils()) {
            final boolean z4 = false;
            final FlingBehavior flingBehavior2 = null;
            final boolean z5 = true;
            function1IsEnabledMessageCompanion = new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.ScrollKt$scroll$$inlined$debugInspectorInfo$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                    ColorUtils(inspectorInfo);
                    return Unit.INSTANCE;
                }

                public final void ColorUtils(InspectorInfo inspectorInfo) {
                    inspectorInfo.ColorUtilsCompanion = "scroll";
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("state", scrollState));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("reverseScrolling", Boolean.valueOf(z4)));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("flingBehavior", flingBehavior2));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("isScrollable", Boolean.valueOf(z5)));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("isVertical", Boolean.valueOf(z3)));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            };
        } else {
            function1IsEnabledMessageCompanion = InspectableValueKt.IsEnabledMessageCompanion();
        }
        final boolean z6 = false;
        final boolean z7 = true;
        final FlingBehavior flingBehavior3 = null;
        return ComposedModifierKt.ColorUtilsCompanion(modifier, function1IsEnabledMessageCompanion, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.ScrollKt$scroll$2
            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ Modifier invoke(Modifier modifier2, Composer composer, Integer num) {
                return ColorUtils(modifier2, composer, num.intValue());
            }

            public final Modifier ColorUtils(Modifier modifier2, Composer composer, int i) {
                composer.IsEnabledMessage(1478351300);
                ScrollableDefaults scrollableDefaults = ScrollableDefaults.INSTANCE;
                OverscrollEffect overscrollEffectColorUtils = ScrollableDefaults.ColorUtils(composer);
                composer.IsEnabledMessage(773894976);
                composer.IsEnabledMessage(-492369756);
                Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
                if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.ColorUtilsCompanion(EmptyCoroutineContext.INSTANCE, composer));
                    composer.FlutterError(compositionScopedCoroutineScopeCanceller);
                    objICustomTabsCallback_Parcel = compositionScopedCoroutineScopeCanceller;
                }
                composer.Messages_gKt();
                final CoroutineScope colorUtilsCompanion = ((CompositionScopedCoroutineScopeCanceller) objICustomTabsCallback_Parcel).getColorUtilsCompanion();
                composer.Messages_gKt();
                Modifier.Companion companion = Modifier.INSTANCE;
                final boolean z8 = z6;
                final boolean z9 = z3;
                final boolean z10 = z7;
                final ScrollState scrollState2 = scrollState;
                Modifier modifierFlutterError = companion.FlutterError(new AppendedSemanticsElement(false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        IsEnabledMessage(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessage(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.ToggleMessageCompanion(semanticsPropertyReceiver);
                        final ScrollState scrollState3 = scrollState2;
                        Function0<Float> function0 = new Function0<Float>() { // from class: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1$accessibilityScrollState$1
                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(scrollState3.ColorUtilsCompanion());
                            }

                            {
                                super(0);
                            }
                        };
                        final ScrollState scrollState4 = scrollState2;
                        ScrollAxisRange scrollAxisRange = new ScrollAxisRange(function0, new Function0<Float>() { // from class: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1$accessibilityScrollState$2
                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(scrollState4.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
                            }

                            {
                                super(0);
                            }
                        }, z8);
                        if (z9) {
                            SemanticsPropertiesKt.IsEnabledMessageCompanion(semanticsPropertyReceiver, scrollAxisRange);
                        } else {
                            SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, scrollAxisRange);
                        }
                        if (z10) {
                            final CoroutineScope coroutineScope = colorUtilsCompanion;
                            final boolean z11 = z9;
                            final ScrollState scrollState5 = scrollState2;
                            SemanticsPropertiesKt.IsEnabledMessageCompanion(semanticsPropertyReceiver, new Function2<Float, Float, Boolean>() { // from class: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1.1
                                @Override // kotlin.jvm.functions.Function2
                                public final /* synthetic */ Boolean invoke(Float f, Float f2) {
                                    return ColorUtils(f.floatValue(), f2.floatValue());
                                }

                                /* JADX INFO: renamed from: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1$1$1, reason: invalid class name and collision with other inner class name */
                                @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                                @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Scroll.kt", FlutterError = "androidx.compose.foundation.ScrollKt$scroll$2$semantics$1$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {293, 295}, ToggleMessage = {}, ToggleMessageCompanion = {})
                                static final class C00101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                    final /* synthetic */ float ColorUtils;
                                    int ColorUtilsCompanion;
                                    final /* synthetic */ ScrollState FlutterError;
                                    final /* synthetic */ boolean IsEnabledMessage;
                                    final /* synthetic */ float IsEnabledMessageCompanion;

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int i = this.ColorUtilsCompanion;
                                        if (i == 0) {
                                            ResultKt.throwOnFailure(obj);
                                            if (this.IsEnabledMessage) {
                                                ScrollState scrollState = this.FlutterError;
                                                Intrinsics.checkNotNull(scrollState, "");
                                                this.ColorUtilsCompanion = 1;
                                                if (ScrollExtensionsKt.IsEnabledMessage(scrollState, this.ColorUtils, AnimationSpecKt.ColorUtils(0.0f, 0.0f, null, 7), this) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            } else {
                                                ScrollState scrollState2 = this.FlutterError;
                                                Intrinsics.checkNotNull(scrollState2, "");
                                                this.ColorUtilsCompanion = 2;
                                                if (ScrollExtensionsKt.IsEnabledMessage(scrollState2, this.IsEnabledMessageCompanion, AnimationSpecKt.ColorUtils(0.0f, 0.0f, null, 7), this) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            }
                                        } else {
                                            if (i != 1 && i != 2) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            ResultKt.throwOnFailure(obj);
                                        }
                                        return Unit.INSTANCE;
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                        return ((C00101) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                        return new C00101(this.IsEnabledMessage, this.FlutterError, this.ColorUtils, this.IsEnabledMessageCompanion, continuation);
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    C00101(boolean z, ScrollState scrollState, float f, float f2, Continuation<? super C00101> continuation) {
                                        super(2, continuation);
                                        this.IsEnabledMessage = z;
                                        this.FlutterError = scrollState;
                                        this.ColorUtils = f;
                                        this.IsEnabledMessageCompanion = f2;
                                    }
                                }

                                public final Boolean ColorUtils(float f, float f2) {
                                    BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, null, new C00101(z11, scrollState5, f2, f, null), 3, null);
                                    return Boolean.TRUE;
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }
                            });
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                }));
                Orientation orientation = z3 ? Orientation.Vertical : Orientation.Horizontal;
                Modifier.Companion companion2 = Modifier.INSTANCE;
                ScrollableDefaults scrollableDefaults2 = ScrollableDefaults.INSTANCE;
                Modifier modifierFlutterError2 = OverscrollKt.ColorUtilsCompanion(ClipScrollableContainerKt.ColorUtilsCompanion(modifierFlutterError, orientation), overscrollEffectColorUtils).FlutterError(ScrollableKt.ColorUtils(companion2, scrollState, orientation, overscrollEffectColorUtils, z7, ScrollableDefaults.IsEnabledMessageCompanion((LayoutDirection) composer.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.WakelockPlusApi()), orientation, z6), flingBehavior3, scrollState.getIsEnabledMessage())).FlutterError(new ScrollingLayoutElement(scrollState, z6, z3));
                composer.Messages_gKt();
                return modifierFlutterError2;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        });
    }
}
