package br.com.xpinc.financecomponenents.recycler.home.model.transactions;

import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSection;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionSectionMenu;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionSectionMenuItem;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionSectionMenu;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransactionSectionMenu implements IHomeSection {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<TransactionSectionMenuItem> items;

    public TransactionSectionMenu(List<TransactionSectionMenuItem> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.items = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<TransactionSectionMenuItem> list = this.items;
        StringBuilder sb = new StringBuilder("TransactionSectionMenu(items=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.items.hashCode();
        if (i3 != 0) {
            int i4 = 18 / 0;
        }
        return iHashCode;
    }

    public final List<TransactionSectionMenuItem> getItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        List<TransactionSectionMenuItem> list = this.items;
        int i4 = i2 + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (other instanceof TransactionSectionMenu) {
            return Intrinsics.areEqual(this.items, ((TransactionSectionMenu) other).items);
        }
        int i4 = i2 + 5;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final TransactionSectionMenu copy(List<TransactionSectionMenuItem> items) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(items, "");
        TransactionSectionMenu transactionSectionMenu = new TransactionSectionMenu(items);
        int i2 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return transactionSectionMenu;
    }

    public final List<TransactionSectionMenuItem> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<TransactionSectionMenuItem> list = this.items;
        int i5 = i3 + 125;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TransactionSectionMenu copy$default(TransactionSectionMenu transactionSectionMenu, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 21;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i & 1;
        if (i3 % 2 == 0 ? i5 != 0 : i5 != 0) {
            list = transactionSectionMenu.items;
            int i6 = i4 + 15;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return transactionSectionMenu.copy(list);
    }
}
