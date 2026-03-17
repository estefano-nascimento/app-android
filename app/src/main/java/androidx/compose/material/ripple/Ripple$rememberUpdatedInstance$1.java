package androidx.compose.material.ripple;

import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Ripple.kt", FlutterError = "androidx.compose.material.ripple.Ripple$rememberUpdatedInstance$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {136}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class Ripple$rememberUpdatedInstance$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int ColorUtils;
    final /* synthetic */ InteractionSource ColorUtilsCompanion;
    private /* synthetic */ Object FlutterError;
    final /* synthetic */ RippleIndicationInstance IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtils;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.FlutterError;
            Flow<Interaction> flowFlutterError = this.ColorUtilsCompanion.FlutterError();
            final RippleIndicationInstance rippleIndicationInstance = this.IsEnabledMessage;
            this.ColorUtils = 1;
            if (flowFlutterError.collect(new FlowCollector() { // from class: androidx.compose.material.ripple.Ripple$rememberUpdatedInstance$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                public final Object emit(Interaction interaction, Continuation<? super Unit> continuation) {
                    float flutterError;
                    if (interaction instanceof PressInteraction.Press) {
                        rippleIndicationInstance.IsEnabledMessage((PressInteraction.Press) interaction, coroutineScope);
                    } else if (interaction instanceof PressInteraction.Release) {
                        rippleIndicationInstance.IsEnabledMessage(((PressInteraction.Release) interaction).getIsEnabledMessageCompanion());
                    } else if (interaction instanceof PressInteraction.Cancel) {
                        rippleIndicationInstance.IsEnabledMessage(((PressInteraction.Cancel) interaction).getColorUtilsCompanion());
                    } else {
                        RippleIndicationInstance rippleIndicationInstance2 = rippleIndicationInstance;
                        CoroutineScope coroutineScope2 = coroutineScope;
                        StateLayer stateLayer = rippleIndicationInstance2.FlutterError;
                        boolean z = interaction instanceof HoverInteraction.Enter;
                        if (z) {
                            stateLayer.IsEnabledMessageCompanion.add(interaction);
                        } else if (interaction instanceof HoverInteraction.Exit) {
                            stateLayer.IsEnabledMessageCompanion.remove(((HoverInteraction.Exit) interaction).getColorUtils());
                        } else if (interaction instanceof FocusInteraction.Focus) {
                            stateLayer.IsEnabledMessageCompanion.add(interaction);
                        } else if (interaction instanceof FocusInteraction.Unfocus) {
                            stateLayer.IsEnabledMessageCompanion.remove(((FocusInteraction.Unfocus) interaction).getColorUtilsCompanion());
                        } else if (interaction instanceof DragInteraction.Start) {
                            stateLayer.IsEnabledMessageCompanion.add(interaction);
                        } else if (interaction instanceof DragInteraction.Stop) {
                            stateLayer.IsEnabledMessageCompanion.remove(((DragInteraction.Stop) interaction).getFlutterError());
                        } else if (interaction instanceof DragInteraction.Cancel) {
                            stateLayer.IsEnabledMessageCompanion.remove(((DragInteraction.Cancel) interaction).getColorUtilsCompanion());
                        }
                        Interaction interaction2 = (Interaction) CollectionsKt.lastOrNull((List) stateLayer.IsEnabledMessageCompanion);
                        if (!Intrinsics.areEqual(stateLayer.ColorUtilsCompanion, interaction2)) {
                            if (interaction2 != null) {
                                if (z) {
                                    flutterError = stateLayer.ColorUtils.getIsEnabledMessage().getIsEnabledMessageCompanion();
                                } else if (interaction instanceof FocusInteraction.Focus) {
                                    flutterError = stateLayer.ColorUtils.getIsEnabledMessage().getColorUtils();
                                } else {
                                    flutterError = interaction instanceof DragInteraction.Start ? stateLayer.ColorUtils.getIsEnabledMessage().getFlutterError() : 0.0f;
                                }
                                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope2, null, null, new StateLayer$handleInteraction$1(stateLayer, flutterError, RippleKt.IsEnabledMessage(interaction2), null), 3, null);
                            } else {
                                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope2, null, null, new StateLayer$handleInteraction$2(stateLayer, RippleKt.IsEnabledMessageCompanion(stateLayer.ColorUtilsCompanion), null), 3, null);
                            }
                            stateLayer.ColorUtilsCompanion = interaction2;
                        }
                    }
                    return Unit.INSTANCE;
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
        return ((Ripple$rememberUpdatedInstance$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Ripple$rememberUpdatedInstance$1 ripple$rememberUpdatedInstance$1 = new Ripple$rememberUpdatedInstance$1(this.ColorUtilsCompanion, this.IsEnabledMessage, continuation);
        ripple$rememberUpdatedInstance$1.FlutterError = obj;
        return ripple$rememberUpdatedInstance$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Ripple$rememberUpdatedInstance$1(InteractionSource interactionSource, RippleIndicationInstance rippleIndicationInstance, Continuation<? super Ripple$rememberUpdatedInstance$1> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = interactionSource;
        this.IsEnabledMessage = rippleIndicationInstance;
    }
}
