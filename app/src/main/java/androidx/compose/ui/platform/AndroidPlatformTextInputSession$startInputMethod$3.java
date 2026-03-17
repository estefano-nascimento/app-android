package androidx.compose.ui.platform;

import androidx.compose.ui.text.input.NullableInputConnectionWrapper;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/platform/InputMethodSession;", "methodSession", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "AndroidPlatformTextInputSession.android.kt", FlutterError = "androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {158}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"methodSession"})
final class AndroidPlatformTextInputSession$startInputMethod$3 extends SuspendLambda implements Function2<InputMethodSession, Continuation<?>, Object> {
    final /* synthetic */ AndroidPlatformTextInputSession ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;
    int IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessage;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final InputMethodSession inputMethodSession = (InputMethodSession) this.FlutterError;
            final AndroidPlatformTextInputSession androidPlatformTextInputSession = this.ColorUtilsCompanion;
            this.FlutterError = inputMethodSession;
            this.IsEnabledMessageCompanion = androidPlatformTextInputSession;
            this.IsEnabledMessage = 1;
            AndroidPlatformTextInputSession$startInputMethod$3 androidPlatformTextInputSession$startInputMethod$3 = this;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(androidPlatformTextInputSession$startInputMethod$3), 1);
            cancellableContinuationImpl.WakelockPlusApi();
            androidPlatformTextInputSession.IsEnabledMessage.IsEnabledMessage.IsEnabledMessage();
            cancellableContinuationImpl.FlutterError((Function1<? super Throwable, Unit>) new Function1<Throwable, Unit>() { // from class: androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3$1$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Throwable th) {
                    IsEnabledMessage(th);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(Throwable th) {
                    InputMethodSession inputMethodSession2 = inputMethodSession;
                    synchronized (inputMethodSession2.IsEnabledMessage) {
                        inputMethodSession2.ColorUtilsCompanion = true;
                        NullableInputConnectionWrapper nullableInputConnectionWrapper = inputMethodSession2.FlutterError;
                        if (nullableInputConnectionWrapper != null) {
                            nullableInputConnectionWrapper.IsEnabledMessage();
                        }
                        inputMethodSession2.FlutterError = null;
                        Unit unit = Unit.INSTANCE;
                    }
                    androidPlatformTextInputSession.IsEnabledMessage.IsEnabledMessage.ColorUtils();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            });
            Object objToggleMessageCompanion = cancellableContinuationImpl.ToggleMessageCompanion();
            if (objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(androidPlatformTextInputSession$startInputMethod$3);
            }
            if (objToggleMessageCompanion == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(InputMethodSession inputMethodSession, Continuation<?> continuation) {
        return ((AndroidPlatformTextInputSession$startInputMethod$3) create(inputMethodSession, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AndroidPlatformTextInputSession$startInputMethod$3 androidPlatformTextInputSession$startInputMethod$3 = new AndroidPlatformTextInputSession$startInputMethod$3(this.ColorUtilsCompanion, continuation);
        androidPlatformTextInputSession$startInputMethod$3.FlutterError = obj;
        return androidPlatformTextInputSession$startInputMethod$3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidPlatformTextInputSession$startInputMethod$3(AndroidPlatformTextInputSession androidPlatformTextInputSession, Continuation<? super AndroidPlatformTextInputSession$startInputMethod$3> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = androidPlatformTextInputSession;
    }
}
