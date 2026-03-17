package br.com.xpinc.financeui.bankcontacts.detail.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/ChangeLimitCTACellVO;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactListItem;", "", "heading", "", "amount", "action", "id", "<init>", "(ILjava/lang/String;ILjava/lang/String;)V", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactAccountCellTypesEnum;", "getType", "()Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactAccountCellTypesEnum;", "I", "getHeading", "()I", "Ljava/lang/String;", "getAmount", "()Ljava/lang/String;", "getAction", "getId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ChangeLimitCTACellVO implements BankContactListItem {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final int action;
    private final String amount;
    private final int heading;
    private final String id;

    public ChangeLimitCTACellVO(int i, String str, int i2, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.heading = i;
        this.amount = str;
        this.action = i2;
        this.id = str2;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactListItem
    public final BankContactAccountCellTypesEnum getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BankContactAccountCellTypesEnum bankContactAccountCellTypesEnum = BankContactAccountCellTypesEnum.ChangeLimitCell;
        int i4 = FlutterError + 89;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return bankContactAccountCellTypesEnum;
        }
        throw null;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactListItem
    public final String getId() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.id;
            int i4 = 20 / 0;
        } else {
            str = this.id;
        }
        int i5 = i3 + 61;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getHeading() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.heading;
        int i6 = i3 + 69;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.amount;
        int i4 = i3 + 15;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final int getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.action;
        int i6 = i2 + 123;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }
}
