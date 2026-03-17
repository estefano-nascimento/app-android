package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.compose.ui.semantics.CollectionInfo;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aA\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "p0", "Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "p1", "Landroidx/compose/foundation/gestures/Orientation;", "p2", "", "p3", "p4", "FlutterError", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;Landroidx/compose/foundation/gestures/Orientation;ZZLandroidx/compose/runtime/Composer;)Landroidx/compose/ui/Modifier;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyLayoutSemanticsKt {
    public static final Modifier FlutterError(Modifier modifier, final Function0<? extends LazyLayoutItemProvider> function0, final LazyLayoutSemanticState lazyLayoutSemanticState, Orientation orientation, boolean z, boolean z2, Composer composer) {
        composer.IsEnabledMessage(1070136913);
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
        Object[] objArr = {function0, lazyLayoutSemanticState, orientation, Boolean.valueOf(z)};
        composer.IsEnabledMessage(-568225417);
        boolean zIsEnabledMessageCompanion = false;
        for (int i = 0; i < 4; i++) {
            zIsEnabledMessageCompanion |= composer.IsEnabledMessageCompanion(objArr[i]);
        }
        Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            final boolean z3 = orientation == Orientation.Vertical;
            final Function1<Object, Integer> function1 = new Function1<Object, Integer>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$indexForKeyMapping$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                public final Integer invoke(Object obj) {
                    LazyLayoutItemProvider lazyLayoutItemProviderInvoke = function0.invoke();
                    int iIsEnabledMessage = lazyLayoutItemProviderInvoke.IsEnabledMessage();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= iIsEnabledMessage) {
                            i2 = -1;
                            break;
                        }
                        if (Intrinsics.areEqual(lazyLayoutItemProviderInvoke.ColorUtilsCompanion(i2), obj)) {
                            break;
                        }
                        i2++;
                    }
                    return Integer.valueOf(i2);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }
            };
            final ScrollAxisRange scrollAxisRange = new ScrollAxisRange(new Function0<Float>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$accessibilityScrollState$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final Float invoke() {
                    return Float.valueOf(lazyLayoutSemanticState.Messages_gKt());
                }

                {
                    super(0);
                }
            }, new Function0<Float>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$accessibilityScrollState$2
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                public final Float invoke() {
                    return Float.valueOf(lazyLayoutSemanticState.ColorUtilsCompanion());
                }

                {
                    super(0);
                }
            }, z2);
            final Function2<Float, Float, Boolean> function2 = z ? new Function2<Float, Float, Boolean>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$scrollByAction$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Boolean invoke(Float f, Float f2) {
                    return ColorUtils(f.floatValue(), f2.floatValue());
                }

                /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$scrollByAction$1$1, reason: invalid class name */
                @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "LazyLayoutSemantics.kt", FlutterError = "androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$scrollByAction$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {83}, ToggleMessage = {}, ToggleMessageCompanion = {})
                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    int FlutterError;
                    final /* synthetic */ float IsEnabledMessage;
                    final /* synthetic */ LazyLayoutSemanticState IsEnabledMessageCompanion;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.FlutterError;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            this.FlutterError = 1;
                            if (this.IsEnabledMessageCompanion.ColorUtilsCompanion(this.IsEnabledMessage, this) == coroutine_suspended) {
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
                        return new AnonymousClass1(this.IsEnabledMessageCompanion, this.IsEnabledMessage, continuation);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(LazyLayoutSemanticState lazyLayoutSemanticState, float f, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.IsEnabledMessageCompanion = lazyLayoutSemanticState;
                        this.IsEnabledMessage = f;
                    }
                }

                public final Boolean ColorUtils(float f, float f2) {
                    if (z3) {
                        f = f2;
                    }
                    BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(colorUtilsCompanion, null, null, new AnonymousClass1(lazyLayoutSemanticState, f, null), 3, null);
                    return Boolean.TRUE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            } : null;
            final Function1<Integer, Boolean> function12 = z ? new Function1<Integer, Boolean>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$scrollToIndexAction$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Boolean invoke(Integer num) {
                    return ColorUtilsCompanion(num.intValue());
                }

                public final Boolean ColorUtilsCompanion(int i2) {
                    LazyLayoutItemProvider lazyLayoutItemProviderInvoke = function0.invoke();
                    if (i2 >= 0 && i2 < lazyLayoutItemProviderInvoke.IsEnabledMessage()) {
                        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(colorUtilsCompanion, null, null, new AnonymousClass2(lazyLayoutSemanticState, i2, null), 3, null);
                        return Boolean.TRUE;
                    }
                    StringBuilder sb = new StringBuilder("Can't scroll to index ");
                    sb.append(i2);
                    sb.append(", it is out of bounds [0, ");
                    sb.append(lazyLayoutItemProviderInvoke.IsEnabledMessage());
                    sb.append(')');
                    throw new IllegalArgumentException(sb.toString().toString());
                }

                /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$scrollToIndexAction$1$2, reason: invalid class name */
                @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "LazyLayoutSemantics.kt", FlutterError = "androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$scrollToIndexAction$1$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {100}, ToggleMessage = {}, ToggleMessageCompanion = {})
                static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ LazyLayoutSemanticState ColorUtilsCompanion;
                    final /* synthetic */ int IsEnabledMessage;
                    int IsEnabledMessageCompanion;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.IsEnabledMessageCompanion;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            this.IsEnabledMessageCompanion = 1;
                            if (this.ColorUtilsCompanion.ColorUtils(this.IsEnabledMessage, this) == coroutine_suspended) {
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
                        return new AnonymousClass2(this.ColorUtilsCompanion, this.IsEnabledMessage, continuation);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass2(LazyLayoutSemanticState lazyLayoutSemanticState, int i, Continuation<? super AnonymousClass2> continuation) {
                        super(2, continuation);
                        this.ColorUtilsCompanion = lazyLayoutSemanticState;
                        this.IsEnabledMessage = i;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }
            } : null;
            final CollectionInfo collectionInfoColorUtils = lazyLayoutSemanticState.ColorUtils();
            objICustomTabsCallback_Parcel2 = Modifier.INSTANCE.FlutterError(new AppendedSemanticsElement(false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    IsEnabledMessageCompanion(semanticsPropertyReceiver);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.ToggleMessageCompanion(semanticsPropertyReceiver);
                    SemanticsPropertiesKt.ColorUtilsCompanion(semanticsPropertyReceiver, function1);
                    if (z3) {
                        SemanticsPropertiesKt.IsEnabledMessageCompanion(semanticsPropertyReceiver, scrollAxisRange);
                    } else {
                        SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, scrollAxisRange);
                    }
                    Function2<Float, Float, Boolean> function22 = function2;
                    if (function22 != null) {
                        SemanticsPropertiesKt.IsEnabledMessageCompanion(semanticsPropertyReceiver, function22);
                    }
                    Function1<Integer, Boolean> function13 = function12;
                    if (function13 != null) {
                        SemanticsPropertiesKt.FlutterError(semanticsPropertyReceiver, function13);
                    }
                    SemanticsPropertiesKt.ColorUtilsCompanion(semanticsPropertyReceiver, collectionInfoColorUtils);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }
            }));
            composer.FlutterError(objICustomTabsCallback_Parcel2);
        }
        composer.Messages_gKt();
        Modifier modifierFlutterError = modifier.FlutterError((Modifier) objICustomTabsCallback_Parcel2);
        composer.Messages_gKt();
        return modifierFlutterError;
    }
}
