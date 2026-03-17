package br.com.xpinc.termspolicy.core.rx2.lgpd;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "LgpdCoreRxAdapter.kt", FlutterError = "br.com.xpinc.termspolicy.core.rx2.lgpd.LgpdCoreRxAdapter$hasPendindAccordance$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {23}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class LgpdCoreRxAdapter$hasPendindAccordance$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    int ColorUtilsCompanion;
    final /* synthetic */ LgpdCoreRxAdapter FlutterError;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.ColorUtilsCompanion;
        if (i4 != 0) {
            int i5 = IsEnabledMessageCompanion + 101;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.ColorUtilsCompanion = 1;
            obj = LgpdCoreRxAdapter.ColorUtilsCompanion(this.FlutterError).ColorUtils(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }

    private Object ColorUtils(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        LgpdCoreRxAdapter$hasPendindAccordance$1 lgpdCoreRxAdapter$hasPendindAccordance$1 = (LgpdCoreRxAdapter$hasPendindAccordance$1) create(coroutineScope, continuation);
        if (i3 != 0) {
            return lgpdCoreRxAdapter$hasPendindAccordance$1.invokeSuspend(Unit.INSTANCE);
        }
        lgpdCoreRxAdapter$hasPendindAccordance$1.invokeSuspend(Unit.INSTANCE);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtils = i2 % 128;
        CoroutineScope coroutineScope2 = coroutineScope;
        Continuation<? super Boolean> continuation2 = continuation;
        if (i2 % 2 != 0) {
            return ColorUtils(coroutineScope2, continuation2);
        }
        ColorUtils(coroutineScope2, continuation2);
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        LgpdCoreRxAdapter$hasPendindAccordance$1 lgpdCoreRxAdapter$hasPendindAccordance$1 = new LgpdCoreRxAdapter$hasPendindAccordance$1(this.FlutterError, continuation);
        int i2 = ColorUtils + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return lgpdCoreRxAdapter$hasPendindAccordance$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private LgpdCoreRxAdapter$hasPendindAccordance$1(LgpdCoreRxAdapter lgpdCoreRxAdapter, Continuation<? super LgpdCoreRxAdapter$hasPendindAccordance$1> continuation) {
        super(2, continuation);
        this.FlutterError = lgpdCoreRxAdapter;
    }
}
