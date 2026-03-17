package br.com.xpinc.pix.pix_receipts.expanded.presentation;

import br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixReceiptExpandedViewModel.kt", FlutterError = "br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedViewModel$onShareClicked$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {75}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PixReceiptExpandedViewModel$onShareClicked$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    final /* synthetic */ PixReceiptExpandedViewModel ColorUtilsCompanion;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.IsEnabledMessageCompanion;
        if (i2 != 0) {
            int i3 = FlutterError;
            int i4 = i3 + 125;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i6 = i3 + 103;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            ResultKt.throwOnFailure(obj);
            int i8 = FlutterError + 19;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
        } else {
            ResultKt.throwOnFailure(obj);
            this.ColorUtilsCompanion.ColorUtils().setValue(Boxing.boxInt(2));
            this.IsEnabledMessageCompanion = 1;
            if (DelayKt.ColorUtilsCompanion(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.ColorUtilsCompanion.ColorUtils().setValue(Boxing.boxInt(1));
        this.ColorUtilsCompanion.ToggleMessage().setValue(BaseExpandedReceiptState.ShareReceipt.INSTANCE);
        return Unit.INSTANCE;
    }

    private Object ColorUtils(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((PixReceiptExpandedViewModel$onShareClicked$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = FlutterError + 97;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        CoroutineScope coroutineScope2 = coroutineScope;
        Continuation<? super Unit> continuation2 = continuation;
        if (i2 % 2 == 0) {
            ColorUtils(coroutineScope2, continuation2);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Object objColorUtils = ColorUtils(coroutineScope2, continuation2);
        int i3 = FlutterError + 19;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return objColorUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        PixReceiptExpandedViewModel$onShareClicked$1 pixReceiptExpandedViewModel$onShareClicked$1 = new PixReceiptExpandedViewModel$onShareClicked$1(this.ColorUtilsCompanion, continuation);
        int i2 = ColorUtils + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pixReceiptExpandedViewModel$onShareClicked$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PixReceiptExpandedViewModel$onShareClicked$1(PixReceiptExpandedViewModel pixReceiptExpandedViewModel, Continuation<? super PixReceiptExpandedViewModel$onShareClicked$1> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = pixReceiptExpandedViewModel;
    }
}
