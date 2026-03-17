package br.com.xpinc.financeui.bankcontacts.contacts.presentation;

import br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModelState;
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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BankContactsViewModel.kt", FlutterError = "br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel$onSearchFocusChange$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {112}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class BankContactsViewModel$onSearchFocusChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    int ColorUtilsCompanion;
    final /* synthetic */ BankContactsViewModel IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.ColorUtilsCompanion;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            this.ColorUtilsCompanion = 1;
            if (DelayKt.ColorUtilsCompanion(120L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int i5 = FlutterError + 7;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 5 / 2;
            }
        }
        this.IsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2().setValue(BankContactsViewModelState.ShowFocusInContacts.INSTANCE);
        return Unit.INSTANCE;
    }

    private Object IsEnabledMessage(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        BankContactsViewModel$onSearchFocusChange$1 bankContactsViewModel$onSearchFocusChange$1 = (BankContactsViewModel$onSearchFocusChange$1) create(coroutineScope, continuation);
        if (i3 != 0) {
            bankContactsViewModel$onSearchFocusChange$1.invokeSuspend(Unit.INSTANCE);
            throw null;
        }
        Object objInvokeSuspend = bankContactsViewModel$onSearchFocusChange$1.invokeSuspend(Unit.INSTANCE);
        int i4 = FlutterError + 55;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return objInvokeSuspend;
        }
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        CoroutineScope coroutineScope2 = coroutineScope;
        Continuation<? super Unit> continuation2 = continuation;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(coroutineScope2, continuation2);
        }
        Object objIsEnabledMessage = IsEnabledMessage(coroutineScope2, continuation2);
        int i3 = 24 / 0;
        return objIsEnabledMessage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        BankContactsViewModel$onSearchFocusChange$1 bankContactsViewModel$onSearchFocusChange$1 = new BankContactsViewModel$onSearchFocusChange$1(this.IsEnabledMessageCompanion, continuation);
        int i2 = ColorUtils + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return bankContactsViewModel$onSearchFocusChange$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BankContactsViewModel$onSearchFocusChange$1(BankContactsViewModel bankContactsViewModel, Continuation<? super BankContactsViewModel$onSearchFocusChange$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = bankContactsViewModel;
    }
}
