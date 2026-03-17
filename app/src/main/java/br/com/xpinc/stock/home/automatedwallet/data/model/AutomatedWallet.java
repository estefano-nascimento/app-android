package br.com.xpinc.stock.home.automatedwallet.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J6\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWallet;", "", "", "title", "Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWalletHeaderLink;", "headerLink", "", "Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWalletItem;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/lang/String;Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWalletHeaderLink;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWalletHeaderLink;", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWalletHeaderLink;Ljava/util/List;)Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWallet;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWalletHeaderLink;", "getHeaderLink", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AutomatedWallet {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final AutomatedWalletHeaderLink headerLink;
    private final List<AutomatedWalletItem> items;
    private final String title;

    public AutomatedWallet(String str, AutomatedWalletHeaderLink automatedWalletHeaderLink, List<AutomatedWalletItem> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.headerLink = automatedWalletHeaderLink;
        this.items = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        AutomatedWalletHeaderLink automatedWalletHeaderLink = this.headerLink;
        List<AutomatedWalletItem> list = this.items;
        StringBuilder sb = new StringBuilder("AutomatedWallet(title=");
        sb.append(str);
        sb.append(", headerLink=");
        sb.append(automatedWalletHeaderLink);
        sb.append(", items=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.title.hashCode();
        AutomatedWalletHeaderLink automatedWalletHeaderLink = this.headerLink;
        if (automatedWalletHeaderLink == null) {
            int i2 = FlutterError + 45;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = automatedWalletHeaderLink.hashCode();
        }
        int iHashCode3 = (((iHashCode2 * 31) + iHashCode) * 31) + this.items.hashCode();
        int i4 = IsEnabledMessageCompanion + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode3;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        throw null;
    }

    public final List<AutomatedWalletItem> getItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        List<AutomatedWalletItem> list = this.items;
        if (i3 == 0) {
            int i4 = 71 / 0;
        }
        return list;
    }

    public final AutomatedWalletHeaderLink getHeaderLink() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        AutomatedWalletHeaderLink automatedWalletHeaderLink = this.headerLink;
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 3 / 0;
        }
        return automatedWalletHeaderLink;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutomatedWallet)) {
            return false;
        }
        AutomatedWallet automatedWallet = (AutomatedWallet) other;
        if (!Intrinsics.areEqual(this.title, automatedWallet.title)) {
            int i2 = FlutterError + 59;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.headerLink, automatedWallet.headerLink)) {
            int i4 = IsEnabledMessageCompanion + 61;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.items, automatedWallet.items)) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion + 77;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final AutomatedWallet copy(String title, AutomatedWalletHeaderLink headerLink, List<AutomatedWalletItem> items) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(items, "");
        AutomatedWallet automatedWallet = new AutomatedWallet(title, headerLink, items);
        int i2 = FlutterError + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return automatedWallet;
    }

    public final List<AutomatedWalletItem> component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 15;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<AutomatedWalletItem> list = this.items;
        int i4 = i2 + 103;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final AutomatedWalletHeaderLink component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AutomatedWalletHeaderLink automatedWalletHeaderLink = this.headerLink;
        int i5 = i3 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return automatedWalletHeaderLink;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AutomatedWallet copy$default(AutomatedWallet automatedWallet, String str, AutomatedWalletHeaderLink automatedWalletHeaderLink, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 125;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = automatedWallet.title;
        }
        if ((i & 2) != 0) {
            int i6 = i3 + 101;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            automatedWalletHeaderLink = automatedWallet.headerLink;
        }
        if ((i & 4) != 0) {
            int i8 = i3 + 101;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            list = automatedWallet.items;
        }
        return automatedWallet.copy(str, automatedWalletHeaderLink, list);
    }
}
