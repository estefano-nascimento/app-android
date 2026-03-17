package br.com.xpinc.financeui.bankcontacts.detail.presentation;

import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactListItem;
import com.google.android.gms.internal.gtm.zzqq;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BankContactDetailActivity$accountsAdapter$2$1 extends FunctionReferenceImpl implements Function1<BankContactListItem, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final void FlutterError(BankContactListItem bankContactListItem) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankContactListItem, "");
        BankContactDetailActivity.IsEnabledMessageCompanion(zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{(BankContactDetailActivity) this.receiver, bankContactListItem}, zzqq.ColorUtilsCompanion(), -2080307052, zzqq.ColorUtilsCompanion(), 2080307056);
        int i4 = IsEnabledMessageCompanion + 7;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(BankContactListItem bankContactListItem) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(bankContactListItem);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 103;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    BankContactDetailActivity$accountsAdapter$2$1(Object obj) {
        super(1, obj, BankContactDetailActivity.class, "onDeleteContactAccountClick", "onDeleteContactAccountClick(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactListItem;)V", 0);
    }
}
