package androidx.compose.foundation.text2;

import androidx.compose.foundation.text2.input.CodepointTransformation;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\r\u001a\u0004\b\u0007\u0010\u000eR\u001a\u0010\t\u001a\u00020\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000b\u0010\u0013R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016"}, d2 = {"Landroidx/compose/foundation/text2/SecureTextFieldController;", "", "Lkotlinx/coroutines/CoroutineScope;", "p0", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "Landroidx/compose/foundation/text2/input/CodepointTransformation;", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/text2/input/CodepointTransformation;", "IsEnabledMessage", "()Landroidx/compose/foundation/text2/input/CodepointTransformation;", "FlutterError", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "ColorUtils", "Landroidx/compose/foundation/text2/PasswordRevealFilter;", "ColorUtilsCompanion", "Landroidx/compose/foundation/text2/PasswordRevealFilter;", "()Landroidx/compose/foundation/text2/PasswordRevealFilter;", "Lkotlinx/coroutines/channels/Channel;", "", "Lkotlinx/coroutines/channels/Channel;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SecureTextFieldController {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PasswordRevealFilter IsEnabledMessage = new PasswordRevealFilter(new SecureTextFieldController$passwordRevealFilter$1(this));

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CodepointTransformation FlutterError = new CodepointTransformation() { // from class: androidx.compose.foundation.text2.SecureTextFieldController$$ExternalSyntheticLambda0
        @Override // androidx.compose.foundation.text2.input.CodepointTransformation
        public final int IsEnabledMessage(int i, int i2) {
            return SecureTextFieldController.ColorUtilsCompanion(this.ColorUtils, i, i2);
        }
    };

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Modifier ColorUtils = FocusChangedModifierKt.ColorUtils(Modifier.INSTANCE, new Function1<FocusState, Unit>() { // from class: androidx.compose.foundation.text2.SecureTextFieldController$focusChangeModifier$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(FocusState focusState) {
            ColorUtils(focusState);
            return Unit.INSTANCE;
        }

        public final void ColorUtils(FocusState focusState) {
            if (focusState.IsEnabledMessage()) {
                return;
            }
            this.IsEnabledMessage.getIsEnabledMessage().IsEnabledMessage(-1);
        }

        {
            super(1);
        }
    });

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Channel<Unit> ColorUtilsCompanion = ChannelKt.ColorUtilsCompanion(Integer.MAX_VALUE, null, 6);

    public SecureTextFieldController(CoroutineScope coroutineScope) {
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, null, new AnonymousClass1(null), 3, null);
    }

    public static final /* synthetic */ void ColorUtils(SecureTextFieldController secureTextFieldController) {
        if (ChannelResult.WakelockPlusApi(secureTextFieldController.ColorUtilsCompanion.ColorUtilsCompanion(Unit.INSTANCE))) {
            return;
        }
        secureTextFieldController.IsEnabledMessage.IsEnabledMessage(-1);
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.SecureTextFieldController$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BasicSecureTextField.kt", FlutterError = "androidx.compose.foundation.text2.SecureTextFieldController$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {384}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int IsEnabledMessageCompanion;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.IsEnabledMessageCompanion;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.IsEnabledMessageCompanion = 1;
                if (FlowKt.ColorUtilsCompanion(FlowKt.IsEnabledMessage((ReceiveChannel) SecureTextFieldController.this.ColorUtilsCompanion), new C00341(SecureTextFieldController.this, null), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: androidx.compose.foundation.text2.SecureTextFieldController$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "it", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BasicSecureTextField.kt", FlutterError = "androidx.compose.foundation.text2.SecureTextFieldController$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {385}, ToggleMessage = {}, ToggleMessageCompanion = {})
        static final class C00341 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
            final /* synthetic */ SecureTextFieldController FlutterError;
            int IsEnabledMessageCompanion;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.IsEnabledMessageCompanion;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.IsEnabledMessageCompanion = 1;
                    if (DelayKt.ColorUtilsCompanion(1500L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.FlutterError.getIsEnabledMessage().IsEnabledMessage(-1);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                return ((C00341) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00341(this.FlutterError, continuation);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00341(SecureTextFieldController secureTextFieldController, Continuation<? super C00341> continuation) {
                super(2, continuation);
                this.FlutterError = secureTextFieldController;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SecureTextFieldController.this.new AnonymousClass1(continuation);
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }
    }

    public static /* synthetic */ int ColorUtilsCompanion(SecureTextFieldController secureTextFieldController, int i, int i2) {
        if (i != secureTextFieldController.IsEnabledMessage.ColorUtilsCompanion()) {
            return 8226;
        }
        return i2;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final PasswordRevealFilter getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final Modifier getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final CodepointTransformation getFlutterError() {
        return this.FlutterError;
    }
}
