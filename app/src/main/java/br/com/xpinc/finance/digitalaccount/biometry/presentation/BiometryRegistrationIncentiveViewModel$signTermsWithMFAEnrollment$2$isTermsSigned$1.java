package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BiometryRegistrationIncentiveViewModel.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$isTermsSigned$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {PsExtractor.VIDEO_STREAM_MASK}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$isTermsSigned$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    final /* synthetic */ String ColorUtils;
    final /* synthetic */ BiometryRegistrationIncentiveViewModel ColorUtilsCompanion;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.IsEnabledMessageCompanion;
        if (i2 != 0) {
            int i3 = IsEnabledMessage + 79;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0 ? i2 != 1 : i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.IsEnabledMessageCompanion = 1;
            obj = BiometryRegistrationIncentiveViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion).IsEnabledMessage(this.ColorUtils, this);
            if (obj == coroutine_suspended) {
                int i4 = IsEnabledMessage + 29;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return coroutine_suspended;
            }
        }
        return obj;
    }

    private Object ColorUtilsCompanion(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$isTermsSigned$1 biometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$isTermsSigned$1 = (BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$isTermsSigned$1) create(coroutineScope, continuation);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            return biometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$isTermsSigned$1.invokeSuspend(unit);
        }
        biometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$isTermsSigned$1.invokeSuspend(unit);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtilsCompanion = ColorUtilsCompanion(coroutineScope, continuation);
        int i4 = FlutterError + 61;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return objColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$isTermsSigned$1 biometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$isTermsSigned$1 = new BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$isTermsSigned$1(this.ColorUtilsCompanion, this.ColorUtils, continuation);
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return biometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$isTermsSigned$1;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$isTermsSigned$1(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, String str, Continuation<? super BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$isTermsSigned$1> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = biometryRegistrationIncentiveViewModel;
        this.ColorUtils = str;
    }
}
