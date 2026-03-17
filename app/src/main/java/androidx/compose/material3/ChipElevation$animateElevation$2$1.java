package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Chip.kt", FlutterError = "androidx.compose.material3.ChipElevation$animateElevation$2$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {2163, 2165}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class ChipElevation$animateElevation$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean ColorUtils;
    final /* synthetic */ float ColorUtilsCompanion;
    final /* synthetic */ Animatable<Dp, AnimationVector1D> FlutterError;
    final /* synthetic */ MutableState<Interaction> IsEnabledMessage;
    final /* synthetic */ Interaction IsEnabledMessageCompanion;
    int ToggleMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ToggleMessage;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!Dp.ColorUtils(this.FlutterError.ColorUtils().FlutterError, this.ColorUtilsCompanion)) {
                if (!this.ColorUtils) {
                    this.ToggleMessage = 1;
                    if (this.FlutterError.ColorUtils(Dp.IsEnabledMessageCompanion(this.ColorUtilsCompanion), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    Interaction interactionIsEnabledMessage = ChipElevation.IsEnabledMessage(this.IsEnabledMessage);
                    this.ToggleMessage = 2;
                    if (ElevationKt.ColorUtilsCompanion(this.FlutterError, this.ColorUtilsCompanion, interactionIsEnabledMessage, this.IsEnabledMessageCompanion, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1 && i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.IsEnabledMessage.IsEnabledMessage(this.IsEnabledMessageCompanion);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChipElevation$animateElevation$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChipElevation$animateElevation$2$1(this.FlutterError, this.ColorUtilsCompanion, this.ColorUtils, this.IsEnabledMessageCompanion, this.IsEnabledMessage, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChipElevation$animateElevation$2$1(Animatable<Dp, AnimationVector1D> animatable, float f, boolean z, Interaction interaction, MutableState<Interaction> mutableState, Continuation<? super ChipElevation$animateElevation$2$1> continuation) {
        super(2, continuation);
        this.FlutterError = animatable;
        this.ColorUtilsCompanion = f;
        this.ColorUtils = z;
        this.IsEnabledMessageCompanion = interaction;
        this.IsEnabledMessage = mutableState;
    }
}
