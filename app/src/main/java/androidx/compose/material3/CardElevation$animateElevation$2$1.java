package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.interaction.DragInteraction;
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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Card.kt", FlutterError = "androidx.compose.material3.CardElevation$animateElevation$2$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {732, 741}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class CardElevation$animateElevation$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean ColorUtils;
    final /* synthetic */ Animatable<Dp, AnimationVector1D> ColorUtilsCompanion;
    final /* synthetic */ float FlutterError;
    final /* synthetic */ Interaction IsEnabledMessage;
    int IsEnabledMessageCompanion;
    final /* synthetic */ CardElevation ToggleMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessageCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!Dp.ColorUtils(this.ColorUtilsCompanion.ColorUtils().FlutterError, this.FlutterError)) {
                if (!this.ColorUtils) {
                    this.IsEnabledMessageCompanion = 1;
                    if (this.ColorUtilsCompanion.ColorUtils(Dp.IsEnabledMessageCompanion(this.FlutterError), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    float f = this.ColorUtilsCompanion.ColorUtils().FlutterError;
                    DragInteraction.Start start = null;
                    if (Dp.ColorUtils(f, this.ToggleMessage.ToggleMessageCompanion)) {
                        Offset.Companion companion = Offset.ColorUtilsCompanion;
                        start = new PressInteraction.Press(Offset.Companion.IsEnabledMessageCompanion(), null);
                    } else if (Dp.ColorUtils(f, this.ToggleMessage.IsEnabledMessage)) {
                        start = new HoverInteraction.Enter();
                    } else if (Dp.ColorUtils(f, this.ToggleMessage.ColorUtils)) {
                        start = new FocusInteraction.Focus();
                    } else if (Dp.ColorUtils(f, this.ToggleMessage.ColorUtilsCompanion)) {
                        start = new DragInteraction.Start();
                    }
                    this.IsEnabledMessageCompanion = 2;
                    if (ElevationKt.ColorUtilsCompanion(this.ColorUtilsCompanion, this.FlutterError, start, this.IsEnabledMessage, this) == coroutine_suspended) {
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
        return ((CardElevation$animateElevation$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CardElevation$animateElevation$2$1(this.ColorUtilsCompanion, this.FlutterError, this.ColorUtils, this.ToggleMessage, this.IsEnabledMessage, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CardElevation$animateElevation$2$1(Animatable<Dp, AnimationVector1D> animatable, float f, boolean z, CardElevation cardElevation, Interaction interaction, Continuation<? super CardElevation$animateElevation$2$1> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = animatable;
        this.FlutterError = f;
        this.ColorUtils = z;
        this.ToggleMessage = cardElevation;
        this.IsEnabledMessage = interaction;
    }
}
