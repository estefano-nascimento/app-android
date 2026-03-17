package br.com.xpinc.plugin.digital_wallet;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SamsungPayWalletHandler.kt", FlutterError = "br.com.xpinc.plugin.digital_wallet.SamsungPayWalletHandler$checkActiveToken$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {244}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SamsungPayWalletHandler$checkActiveToken$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    final /* synthetic */ SamsungPayWalletHandler ColorUtilsCompanion;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtils = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            throw null;
        }
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.IsEnabledMessage;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            this.IsEnabledMessage = 1;
            if (DelayKt.ColorUtilsCompanion(1000L, this) == coroutine_suspended) {
                int i4 = FlutterError + 113;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return coroutine_suspended;
                }
                obj2.hashCode();
                throw null;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.ColorUtilsCompanion.IsEnabledMessage();
        return Unit.INSTANCE;
    }

    private Object IsEnabledMessageCompanion(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SamsungPayWalletHandler$checkActiveToken$1 samsungPayWalletHandler$checkActiveToken$1 = (SamsungPayWalletHandler$checkActiveToken$1) create(coroutineScope, continuation);
        if (i3 == 0) {
            samsungPayWalletHandler$checkActiveToken$1.invokeSuspend(Unit.INSTANCE);
            throw null;
        }
        Object objInvokeSuspend = samsungPayWalletHandler$checkActiveToken$1.invokeSuspend(Unit.INSTANCE);
        int i4 = ColorUtils + 119;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 33 / 0;
        }
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion(coroutineScope, continuation);
        if (i3 != 0) {
            int i4 = 27 / 0;
        }
        return objIsEnabledMessageCompanion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        SamsungPayWalletHandler$checkActiveToken$1 samsungPayWalletHandler$checkActiveToken$1 = new SamsungPayWalletHandler$checkActiveToken$1(this.ColorUtilsCompanion, continuation);
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return samsungPayWalletHandler$checkActiveToken$1;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SamsungPayWalletHandler$checkActiveToken$1(SamsungPayWalletHandler samsungPayWalletHandler, Continuation<? super SamsungPayWalletHandler$checkActiveToken$1> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = samsungPayWalletHandler;
    }
}
