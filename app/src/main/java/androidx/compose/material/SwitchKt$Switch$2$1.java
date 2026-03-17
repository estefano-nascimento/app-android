package androidx.compose.material;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Switch.kt", FlutterError = "androidx.compose.material.SwitchKt$Switch$2$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {126}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SwitchKt$Switch$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int ColorUtils;
    final /* synthetic */ State<Function1<Boolean, Unit>> ColorUtilsCompanion;
    final /* synthetic */ State<Boolean> FlutterError;
    final /* synthetic */ AnchoredDraggableState<Boolean> IsEnabledMessage;
    final /* synthetic */ MutableState<Boolean> IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtils;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final AnchoredDraggableState<Boolean> anchoredDraggableState = this.IsEnabledMessage;
            this.ColorUtils = 1;
            if (FlowKt.ColorUtilsCompanion(SnapshotStateKt.ColorUtilsCompanion(new Function0<Boolean>() { // from class: androidx.compose.material.SwitchKt$Switch$2$1.1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke() {
                    return anchoredDraggableState.WakelockPlusApiCompanion();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            }), new AnonymousClass2(this.FlutterError, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, null), this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: androidx.compose.material.SwitchKt$Switch$2$1$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "newValue", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Switch.kt", FlutterError = "androidx.compose.material.SwitchKt$Switch$2$1$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        final /* synthetic */ State<Function1<Boolean, Unit>> ColorUtils;
        final /* synthetic */ State<Boolean> ColorUtilsCompanion;
        int FlutterError;
        final /* synthetic */ MutableState<Boolean> IsEnabledMessage;
        /* synthetic */ boolean IsEnabledMessageCompanion;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.FlutterError == 0) {
                ResultKt.throwOnFailure(obj);
                boolean z = this.IsEnabledMessageCompanion;
                if (((Boolean) this.ColorUtilsCompanion.getIsEnabledMessage()).booleanValue() != z) {
                    Function1 function1ColorUtils = SwitchKt.ColorUtils(this.ColorUtils);
                    if (function1ColorUtils != null) {
                        function1ColorUtils.invoke(Boxing.boxBoolean(z));
                    }
                    this.IsEnabledMessage.IsEnabledMessage(Boolean.valueOf(!((Boolean) r2.getIsEnabledMessage()).booleanValue()));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(Boolean.valueOf(bool.booleanValue()), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.ColorUtilsCompanion, this.ColorUtils, this.IsEnabledMessage, continuation);
            anonymousClass2.IsEnabledMessageCompanion = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(State<Boolean> state, State<? extends Function1<? super Boolean, Unit>> state2, MutableState<Boolean> mutableState, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.ColorUtilsCompanion = state;
            this.ColorUtils = state2;
            this.IsEnabledMessage = mutableState;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SwitchKt$Switch$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SwitchKt$Switch$2$1(this.IsEnabledMessage, this.FlutterError, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SwitchKt$Switch$2$1(AnchoredDraggableState<Boolean> anchoredDraggableState, State<Boolean> state, State<? extends Function1<? super Boolean, Unit>> state2, MutableState<Boolean> mutableState, Continuation<? super SwitchKt$Switch$2$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessage = anchoredDraggableState;
        this.FlutterError = state;
        this.ColorUtilsCompanion = state2;
        this.IsEnabledMessageCompanion = mutableState;
    }
}
