package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveIntent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BiometryRegistrationIncentiveViewModel.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$onIntent$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {74}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class BiometryRegistrationIncentiveViewModel$onIntent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    final /* synthetic */ BiometryRegistrationIncentiveViewModel FlutterError;
    int IsEnabledMessage;
    final /* synthetic */ BiometryRegistrationIncentiveIntent IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.IsEnabledMessage;
        Object obj2 = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            this.IsEnabledMessage = 1;
            if (BiometryRegistrationIncentiveViewModel.ColorUtilsCompanion(this.FlutterError).emit(this.IsEnabledMessageCompanion, this) == coroutine_suspended) {
                int i3 = ColorUtils + 67;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return coroutine_suspended;
                }
                throw null;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = ColorUtils + 73;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                ResultKt.throwOnFailure(obj);
                obj2.hashCode();
                throw null;
            }
            ResultKt.throwOnFailure(obj);
        }
        Unit unit = Unit.INSTANCE;
        int i5 = ColorUtilsCompanion + 115;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 80 / 0;
        }
        return unit;
    }

    private Object FlutterError(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        BiometryRegistrationIncentiveViewModel$onIntent$1 biometryRegistrationIncentiveViewModel$onIntent$1 = (BiometryRegistrationIncentiveViewModel$onIntent$1) create(coroutineScope, continuation);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            biometryRegistrationIncentiveViewModel$onIntent$1.invokeSuspend(unit);
            obj.hashCode();
            throw null;
        }
        Object objInvokeSuspend = biometryRegistrationIncentiveViewModel$onIntent$1.invokeSuspend(unit);
        int i4 = ColorUtils + 25;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return objInvokeSuspend;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objFlutterError = FlutterError(coroutineScope, continuation);
        int i4 = ColorUtilsCompanion + 7;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return objFlutterError;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        BiometryRegistrationIncentiveViewModel$onIntent$1 biometryRegistrationIncentiveViewModel$onIntent$1 = new BiometryRegistrationIncentiveViewModel$onIntent$1(this.FlutterError, this.IsEnabledMessageCompanion, continuation);
        int i2 = ColorUtils + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 7 / 0;
        }
        return biometryRegistrationIncentiveViewModel$onIntent$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationIncentiveViewModel$onIntent$1(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, BiometryRegistrationIncentiveIntent biometryRegistrationIncentiveIntent, Continuation<? super BiometryRegistrationIncentiveViewModel$onIntent$1> continuation) {
        super(2, continuation);
        this.FlutterError = biometryRegistrationIncentiveViewModel;
        this.IsEnabledMessageCompanion = biometryRegistrationIncentiveIntent;
    }
}
