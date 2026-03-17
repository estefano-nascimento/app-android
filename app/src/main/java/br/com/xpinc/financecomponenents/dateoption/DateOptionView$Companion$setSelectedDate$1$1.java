package br.com.xpinc.financecomponenents.dateoption;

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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "DateOptionView.kt", FlutterError = "br.com.xpinc.financecomponenents.dateoption.DateOptionView$Companion$setSelectedDate$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {131}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class DateOptionView$Companion$setSelectedDate$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    final /* synthetic */ String ColorUtils;
    final /* synthetic */ DateOptionView ColorUtilsCompanion;
    int FlutterError;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.FlutterError;
        if (i4 != 0) {
            int i5 = IsEnabledMessageCompanion;
            int i6 = i5 + 43;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i8 = i5 + 17;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                ResultKt.throwOnFailure(obj);
                int i9 = 36 / 0;
            } else {
                ResultKt.throwOnFailure(obj);
            }
        } else {
            ResultKt.throwOnFailure(obj);
            this.FlutterError = 1;
            if (DelayKt.ColorUtilsCompanion(10L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        DateOptionView dateOptionView = this.ColorUtilsCompanion;
        String str = this.ColorUtils;
        dateOptionView.getBinding().ColorUtilsCompanion.setChecked(true);
        DateOptionView.ColorUtilsCompanion(dateOptionView);
        dateOptionView.setSelectedDate(str);
        return Unit.INSTANCE;
    }

    private Object ColorUtils(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((DateOptionView$Companion$setSelectedDate$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i2 % 128;
        CoroutineScope coroutineScope2 = coroutineScope;
        Continuation<? super Unit> continuation2 = continuation;
        if (i2 % 2 != 0) {
            return ColorUtils(coroutineScope2, continuation2);
        }
        ColorUtils(coroutineScope2, continuation2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        DateOptionView$Companion$setSelectedDate$1$1 dateOptionView$Companion$setSelectedDate$1$1 = new DateOptionView$Companion$setSelectedDate$1$1(this.ColorUtilsCompanion, this.ColorUtils, continuation);
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 72 / 0;
        }
        return dateOptionView$Companion$setSelectedDate$1$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DateOptionView$Companion$setSelectedDate$1$1(DateOptionView dateOptionView, String str, Continuation<? super DateOptionView$Companion$setSelectedDate$1$1> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = dateOptionView;
        this.ColorUtils = str;
    }
}
