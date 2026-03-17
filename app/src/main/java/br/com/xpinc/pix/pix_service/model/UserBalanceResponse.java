package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\r"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/UserBalanceResponse;", "", "", "balance", "balanceWithOverdraft", "Lbr/com/xpinc/pix/pix_service/model/OverdraftTransactionResponse;", "overdraft", "<init>", "(DDLbr/com/xpinc/pix/pix_service/model/OverdraftTransactionResponse;)V", "component1", "()D", "component2", "component3", "()Lbr/com/xpinc/pix/pix_service/model/OverdraftTransactionResponse;", "copy", "(DDLbr/com/xpinc/pix/pix_service/model/OverdraftTransactionResponse;)Lbr/com/xpinc/pix/pix_service/model/UserBalanceResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D", "getBalance", "getBalanceWithOverdraft", "Lbr/com/xpinc/pix/pix_service/model/OverdraftTransactionResponse;", "getOverdraft"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserBalanceResponse {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final double balance;
    private final double balanceWithOverdraft;
    private final OverdraftTransactionResponse overdraft;

    public UserBalanceResponse(double d, double d2, OverdraftTransactionResponse overdraftTransactionResponse) {
        Intrinsics.checkNotNullParameter(overdraftTransactionResponse, "");
        this.balance = d;
        this.balanceWithOverdraft = d2;
        this.overdraft = overdraftTransactionResponse;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.balance;
        double d2 = this.balanceWithOverdraft;
        OverdraftTransactionResponse overdraftTransactionResponse = this.overdraft;
        StringBuilder sb = new StringBuilder("UserBalanceResponse(balance=");
        sb.append(d);
        sb.append(", balanceWithOverdraft=");
        sb.append(d2);
        sb.append(", overdraft=");
        sb.append(overdraftTransactionResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((UByte$$ExternalSyntheticBackport0.m(this.balance) * 31) + UByte$$ExternalSyntheticBackport0.m(this.balanceWithOverdraft)) * 31) + this.overdraft.hashCode();
        int i4 = ColorUtils + 61;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final OverdraftTransactionResponse getOverdraft() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.overdraft;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getBalanceWithOverdraft() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.balanceWithOverdraft;
        }
        throw null;
    }

    public final double getBalance() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.balance;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 119;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof UserBalanceResponse)) {
            int i4 = ColorUtilsCompanion + 97;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        UserBalanceResponse userBalanceResponse = (UserBalanceResponse) other;
        if (Double.compare(this.balance, userBalanceResponse.balance) != 0) {
            int i6 = ColorUtilsCompanion + 83;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Double.compare(this.balanceWithOverdraft, userBalanceResponse.balanceWithOverdraft) != 0 || !Intrinsics.areEqual(this.overdraft, userBalanceResponse.overdraft)) {
            return false;
        }
        int i8 = ColorUtils + 117;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            int i9 = 68 / 0;
        }
        return true;
    }

    public final UserBalanceResponse copy(double balance, double balanceWithOverdraft, OverdraftTransactionResponse overdraft) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(overdraft, "");
        UserBalanceResponse userBalanceResponse = new UserBalanceResponse(balance, balanceWithOverdraft, overdraft);
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return userBalanceResponse;
        }
        throw null;
    }

    public final OverdraftTransactionResponse component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.overdraft;
        }
        throw null;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.balanceWithOverdraft;
        }
        throw null;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.balance;
        if (i4 == 0) {
            int i5 = 74 / 0;
        }
        int i6 = i3 + 5;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ UserBalanceResponse copy$default(UserBalanceResponse userBalanceResponse, double d, double d2, OverdraftTransactionResponse overdraftTransactionResponse, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            d = userBalanceResponse.balance;
        }
        double d3 = d;
        if ((i & 2) != 0) {
            int i3 = ColorUtils + 49;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            d2 = userBalanceResponse.balanceWithOverdraft;
        }
        double d4 = d2;
        if ((i & 4) != 0) {
            int i5 = ColorUtilsCompanion + 55;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                OverdraftTransactionResponse overdraftTransactionResponse2 = userBalanceResponse.overdraft;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            overdraftTransactionResponse = userBalanceResponse.overdraft;
        }
        return userBalanceResponse.copy(d3, d4, overdraftTransactionResponse);
    }
}
