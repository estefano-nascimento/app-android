package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/AccountTypeResponse;", "", "<init>", "(Ljava/lang/String;I)V", "CC", "CP", "CI"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AccountTypeResponse {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AccountTypeResponse[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    public static final AccountTypeResponse CC = new AccountTypeResponse("CC", 0);
    public static final AccountTypeResponse CP = new AccountTypeResponse("CP", 1);
    public static final AccountTypeResponse CI = new AccountTypeResponse("CI", 2);

    private AccountTypeResponse(String str, int i) {
    }

    static {
        AccountTypeResponse[] accountTypeResponseArr$values = $values();
        $VALUES = accountTypeResponseArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(accountTypeResponseArr$values);
        int i = IsEnabledMessageCompanion + 111;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AccountTypeResponse valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AccountTypeResponse accountTypeResponse = (AccountTypeResponse) Enum.valueOf(AccountTypeResponse.class, str);
        int i4 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return accountTypeResponse;
    }

    public static AccountTypeResponse[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (AccountTypeResponse[]) $VALUES.clone();
        }
        throw null;
    }

    public static EnumEntries<AccountTypeResponse> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return $ENTRIES;
        }
        throw null;
    }

    private static final /* synthetic */ AccountTypeResponse[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return new AccountTypeResponse[]{CC, CP, CI};
        }
        AccountTypeResponse[] accountTypeResponseArr = new AccountTypeResponse[5];
        accountTypeResponseArr[1] = CC;
        accountTypeResponseArr[0] = CP;
        accountTypeResponseArr[4] = CI;
        return accountTypeResponseArr;
    }
}
