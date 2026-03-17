package androidx.compose.material3;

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

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Button.kt", FlutterError = "androidx.compose.material3.ButtonElevation$animateElevation$2$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {954, 962}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class ButtonElevation$animateElevation$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float ColorUtils;
    final /* synthetic */ Interaction ColorUtilsCompanion;
    int FlutterError;
    final /* synthetic */ boolean IsEnabledMessage;
    final /* synthetic */ Animatable<Dp, AnimationVector1D> IsEnabledMessageCompanion;
    final /* synthetic */ ButtonElevation ToggleMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.FlutterError;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!Dp.ColorUtils(this.IsEnabledMessageCompanion.ColorUtils().FlutterError, this.ColorUtils)) {
                if (!this.IsEnabledMessage) {
                    this.FlutterError = 1;
                    if (this.IsEnabledMessageCompanion.ColorUtils(Dp.IsEnabledMessageCompanion(this.ColorUtils), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    float f = this.IsEnabledMessageCompanion.ColorUtils().FlutterError;
                    FocusInteraction.Focus focus = null;
                    if (Dp.ColorUtils(f, this.ToggleMessage.FlutterError)) {
                        Offset.Companion companion = Offset.ColorUtilsCompanion;
                        focus = new PressInteraction.Press(Offset.Companion.IsEnabledMessageCompanion(), null);
                    } else if (Dp.ColorUtils(f, this.ToggleMessage.ColorUtils)) {
                        focus = new HoverInteraction.Enter();
                    } else if (Dp.ColorUtils(f, this.ToggleMessage.ColorUtilsCompanion)) {
                        focus = new FocusInteraction.Focus();
                    }
                    this.FlutterError = 2;
                    if (ElevationKt.ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ColorUtils, focus, this.ColorUtilsCompanion, this) == coroutine_suspended) {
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
        return ((ButtonElevation$animateElevation$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ButtonElevation$animateElevation$2$1(this.IsEnabledMessageCompanion, this.ColorUtils, this.IsEnabledMessage, this.ToggleMessage, this.ColorUtilsCompanion, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ButtonElevation$animateElevation$2$1(Animatable<Dp, AnimationVector1D> animatable, float f, boolean z, ButtonElevation buttonElevation, Interaction interaction, Continuation<? super ButtonElevation$animateElevation$2$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = animatable;
        this.ColorUtils = f;
        this.IsEnabledMessage = z;
        this.ToggleMessage = buttonElevation;
        this.ColorUtilsCompanion = interaction;
    }
}
