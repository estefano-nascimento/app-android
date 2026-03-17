package androidx.compose.material;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.ui.geometry.Offset;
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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Button.kt", FlutterError = "androidx.compose.material.DefaultButtonElevation$elevation$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {554, 562}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class DefaultButtonElevation$elevation$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Interaction ColorUtils;
    int ColorUtilsCompanion;
    final /* synthetic */ Animatable<Dp, AnimationVector1D> FlutterError;
    final /* synthetic */ boolean IsEnabledMessage;
    final /* synthetic */ float IsEnabledMessageCompanion;
    final /* synthetic */ DefaultButtonElevation ToggleMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtilsCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!Dp.ColorUtils(this.FlutterError.ColorUtils().FlutterError, this.IsEnabledMessageCompanion)) {
                if (!this.IsEnabledMessage) {
                    this.ColorUtilsCompanion = 1;
                    if (this.FlutterError.ColorUtils(Dp.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    float f = this.FlutterError.ColorUtils().FlutterError;
                    FocusInteraction.Focus focus = null;
                    if (Dp.ColorUtils(f, this.ToggleMessage.IsEnabledMessageCompanion)) {
                        Offset.Companion companion = Offset.ColorUtilsCompanion;
                        focus = new PressInteraction.Press(Offset.Companion.IsEnabledMessageCompanion(), null);
                    } else if (Dp.ColorUtils(f, this.ToggleMessage.ColorUtilsCompanion)) {
                        focus = new HoverInteraction.Enter();
                    } else if (Dp.ColorUtils(f, this.ToggleMessage.IsEnabledMessage)) {
                        focus = new FocusInteraction.Focus();
                    }
                    this.ColorUtilsCompanion = 2;
                    if (ElevationKt.FlutterError(this.FlutterError, this.IsEnabledMessageCompanion, focus, this.ColorUtils, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
        return ((DefaultButtonElevation$elevation$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultButtonElevation$elevation$2(this.FlutterError, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.ToggleMessage, this.ColorUtils, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DefaultButtonElevation$elevation$2(Animatable<Dp, AnimationVector1D> animatable, float f, boolean z, DefaultButtonElevation defaultButtonElevation, Interaction interaction, Continuation<? super DefaultButtonElevation$elevation$2> continuation) {
        super(2, continuation);
        this.FlutterError = animatable;
        this.IsEnabledMessageCompanion = f;
        this.IsEnabledMessage = z;
        this.ToggleMessage = defaultButtonElevation;
        this.ColorUtils = interaction;
    }
}
