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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Chip.kt", FlutterError = "androidx.compose.material3.SelectableChipElevation$animateElevation$2$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {2327, 2329}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SelectableChipElevation$animateElevation$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Animatable<Dp, AnimationVector1D> ColorUtils;
    final /* synthetic */ float ColorUtilsCompanion;
    final /* synthetic */ boolean FlutterError;
    final /* synthetic */ Interaction IsEnabledMessage;
    final /* synthetic */ MutableState<Interaction> IsEnabledMessageCompanion;
    int ToggleMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ToggleMessage;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!Dp.ColorUtils(this.ColorUtils.ColorUtils().FlutterError, this.ColorUtilsCompanion)) {
                if (!this.FlutterError) {
                    this.ToggleMessage = 1;
                    if (this.ColorUtils.ColorUtils(Dp.IsEnabledMessageCompanion(this.ColorUtilsCompanion), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    Interaction interactionColorUtils = SelectableChipElevation.ColorUtils(this.IsEnabledMessageCompanion);
                    this.ToggleMessage = 2;
                    if (ElevationKt.ColorUtilsCompanion(this.ColorUtils, this.ColorUtilsCompanion, interactionColorUtils, this.IsEnabledMessage, this) == coroutine_suspended) {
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
        this.IsEnabledMessageCompanion.IsEnabledMessage(this.IsEnabledMessage);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SelectableChipElevation$animateElevation$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SelectableChipElevation$animateElevation$2$1(this.ColorUtils, this.ColorUtilsCompanion, this.FlutterError, this.IsEnabledMessage, this.IsEnabledMessageCompanion, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SelectableChipElevation$animateElevation$2$1(Animatable<Dp, AnimationVector1D> animatable, float f, boolean z, Interaction interaction, MutableState<Interaction> mutableState, Continuation<? super SelectableChipElevation$animateElevation$2$1> continuation) {
        super(2, continuation);
        this.ColorUtils = animatable;
        this.ColorUtilsCompanion = f;
        this.FlutterError = z;
        this.IsEnabledMessage = interaction;
        this.IsEnabledMessageCompanion = mutableState;
    }
}
