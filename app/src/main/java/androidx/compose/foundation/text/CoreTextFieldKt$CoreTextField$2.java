package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextInputService;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "CoreTextField.kt", FlutterError = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {348}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class CoreTextFieldKt$CoreTextField$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ OffsetMapping ColorUtils;
    final /* synthetic */ TextFieldState ColorUtilsCompanion;
    final /* synthetic */ ImeOptions FlutterError;
    final /* synthetic */ TextFieldSelectionManager IsEnabledMessage;
    final /* synthetic */ TextInputService IsEnabledMessageCompanion;
    final /* synthetic */ State<Boolean> Messages_gKt;
    int WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.WakelockPlusApiCompanion;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final State<Boolean> state = this.Messages_gKt;
                Flow flowColorUtilsCompanion = SnapshotStateKt.ColorUtilsCompanion(new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2.1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke() {
                        return Boolean.valueOf(((Boolean) state.getIsEnabledMessage()).booleanValue());
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                });
                final TextFieldState textFieldState = this.ColorUtilsCompanion;
                final TextInputService textInputService = this.IsEnabledMessageCompanion;
                final TextFieldSelectionManager textFieldSelectionManager = this.IsEnabledMessage;
                final ImeOptions imeOptions = this.FlutterError;
                final OffsetMapping offsetMapping = this.ColorUtils;
                this.WakelockPlusApiCompanion = 1;
                if (flowColorUtilsCompanion.collect(new FlowCollector() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return FlutterError(((Boolean) obj2).booleanValue(), continuation);
                    }

                    public final Object FlutterError(boolean z, Continuation<? super Unit> continuation) {
                        if (z && textFieldState.ColorUtilsCompanion()) {
                            CoreTextFieldKt.FlutterError(textInputService, textFieldState, textFieldSelectionManager.ToggleMessage(), imeOptions, offsetMapping);
                        } else {
                            CoreTextFieldKt.FlutterError(textFieldState);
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
            CoreTextFieldKt.FlutterError(this.ColorUtilsCompanion);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            CoreTextFieldKt.FlutterError(this.ColorUtilsCompanion);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CoreTextFieldKt$CoreTextField$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoreTextFieldKt$CoreTextField$2(this.ColorUtilsCompanion, this.Messages_gKt, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.FlutterError, this.ColorUtils, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoreTextFieldKt$CoreTextField$2(TextFieldState textFieldState, State<Boolean> state, TextInputService textInputService, TextFieldSelectionManager textFieldSelectionManager, ImeOptions imeOptions, OffsetMapping offsetMapping, Continuation<? super CoreTextFieldKt$CoreTextField$2> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = textFieldState;
        this.Messages_gKt = state;
        this.IsEnabledMessageCompanion = textInputService;
        this.IsEnabledMessage = textFieldSelectionManager;
        this.FlutterError = imeOptions;
        this.ColorUtils = offsetMapping;
    }
}
