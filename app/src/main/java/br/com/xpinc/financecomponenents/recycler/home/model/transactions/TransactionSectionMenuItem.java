package br.com.xpinc.financecomponenents.recycler.home.model.transactions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionSectionMenuItem;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/ITransactionSectionItem;", "", "title", "", "icon", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;", "action", "<init>", "(Ljava/lang/String;ILbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "()Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;", "copy", "(Ljava/lang/String;ILbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;)Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionSectionMenuItem;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "I", "getIcon", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransactionSectionMenuItem implements ITransactionSectionItem {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final TransactionItemAction action;
    private final int icon;
    private final String title;

    public TransactionSectionMenuItem(String str, int i, TransactionItemAction transactionItemAction) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(transactionItemAction, "");
        this.title = str;
        this.icon = i;
        this.action = transactionItemAction;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        int i2 = this.icon;
        TransactionItemAction transactionItemAction = this.action;
        StringBuilder sb = new StringBuilder("TransactionSectionMenuItem(title=");
        sb.append(str);
        sb.append(", icon=");
        sb.append(i2);
        sb.append(", action=");
        sb.append(transactionItemAction);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 103;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.title.hashCode() * 31) + this.icon) * 31) + this.action.hashCode();
        int i4 = ColorUtilsCompanion + 33;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 119;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        throw null;
    }

    public final TransactionItemAction getAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        TransactionItemAction transactionItemAction = this.action;
        int i5 = i3 + 53;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return transactionItemAction;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransactionSectionMenuItem)) {
            int i5 = i3 + 87;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        TransactionSectionMenuItem transactionSectionMenuItem = (TransactionSectionMenuItem) other;
        if (!Intrinsics.areEqual(this.title, transactionSectionMenuItem.title) || this.icon != transactionSectionMenuItem.icon) {
            return false;
        }
        if (Intrinsics.areEqual(this.action, transactionSectionMenuItem.action)) {
            return true;
        }
        int i7 = ColorUtils + 49;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final TransactionSectionMenuItem copy(String title, int icon, TransactionItemAction action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(action, "");
        TransactionSectionMenuItem transactionSectionMenuItem = new TransactionSectionMenuItem(title, icon, action);
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return transactionSectionMenuItem;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TransactionItemAction component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        TransactionItemAction transactionItemAction = this.action;
        int i4 = i3 + 113;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return transactionItemAction;
        }
        obj.hashCode();
        throw null;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.icon;
        int i6 = i2 + 69;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 117;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ TransactionSectionMenuItem copy$default(TransactionSectionMenuItem transactionSectionMenuItem, String str, int i, TransactionItemAction transactionItemAction, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion;
        int i5 = i4 + 33;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        if ((i2 & 1) != 0) {
            int i7 = i4 + 35;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            str = transactionSectionMenuItem.title;
        }
        if ((i2 & 2) != 0) {
            int i9 = i4 + 111;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            i = transactionSectionMenuItem.icon;
        }
        if ((i2 & 4) != 0) {
            transactionItemAction = transactionSectionMenuItem.action;
        }
        return transactionSectionMenuItem.copy(str, i, transactionItemAction);
    }
}
