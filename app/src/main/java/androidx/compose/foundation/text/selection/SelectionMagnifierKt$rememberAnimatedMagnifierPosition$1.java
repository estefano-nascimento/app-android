package androidx.compose.foundation.text.selection;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SelectionMagnifier.kt", FlutterError = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {86}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object ColorUtils;
    int ColorUtilsCompanion;
    final /* synthetic */ State<Offset> FlutterError;
    final /* synthetic */ Animatable<Offset, AnimationVector2D> IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtilsCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.ColorUtils;
            final State<Offset> state = this.FlutterError;
            Flow flowColorUtilsCompanion = SnapshotStateKt.ColorUtilsCompanion(new Function0<Offset>() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1.1
                public final long IsEnabledMessage() {
                    return ((Offset) state.getIsEnabledMessage()).ColorUtils;
                }

                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Offset invoke() {
                    return Offset.ColorUtilsCompanion(IsEnabledMessage());
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            });
            final Animatable<Offset, AnimationVector2D> animatable = this.IsEnabledMessage;
            this.ColorUtilsCompanion = 1;
            if (flowColorUtilsCompanion.collect(new FlowCollector() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1.2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return ColorUtilsCompanion(((Offset) obj2).ColorUtils, continuation);
                }

                public final Object ColorUtilsCompanion(long j, Continuation<? super Unit> continuation) {
                    if (OffsetKt.IsEnabledMessage(((Offset) animatable.ColorUtils.getIsEnabledMessage()).ColorUtils) && OffsetKt.IsEnabledMessage(j) && Offset.Messages_gKt(((Offset) animatable.ColorUtils.getIsEnabledMessage()).ColorUtils) != Offset.Messages_gKt(j)) {
                        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, null, new AnonymousClass1(animatable, j, null), 3, null);
                        return Unit.INSTANCE;
                    }
                    Object objColorUtils = animatable.ColorUtils(Offset.ColorUtilsCompanion(j), continuation);
                    return objColorUtils == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtils : Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$2$1, reason: invalid class name */
                @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SelectionMagnifier.kt", FlutterError = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$2$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {100}, ToggleMessage = {}, ToggleMessageCompanion = {})
                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    int ColorUtils;
                    final /* synthetic */ long ColorUtilsCompanion;
                    final /* synthetic */ Animatable<Offset, AnimationVector2D> FlutterError;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.ColorUtils;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            this.ColorUtils = 1;
                            if (Animatable.FlutterError(this.FlutterError, Offset.ColorUtilsCompanion(this.ColorUtilsCompanion), SelectionMagnifierKt.ColorUtils(), null, null, this, 12) == coroutine_suspended) {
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
                        return new AnonymousClass1(this.FlutterError, this.ColorUtilsCompanion, continuation);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(Animatable<Offset, AnimationVector2D> animatable, long j, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.FlutterError = animatable;
                        this.ColorUtilsCompanion = j;
                    }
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
        return ((SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1 selectionMagnifierKt$rememberAnimatedMagnifierPosition$1 = new SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1(this.FlutterError, this.IsEnabledMessage, continuation);
        selectionMagnifierKt$rememberAnimatedMagnifierPosition$1.ColorUtils = obj;
        return selectionMagnifierKt$rememberAnimatedMagnifierPosition$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1(State<Offset> state, Animatable<Offset, AnimationVector2D> animatable, Continuation<? super SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1> continuation) {
        super(2, continuation);
        this.FlutterError = state;
        this.IsEnabledMessage = animatable;
    }
}
