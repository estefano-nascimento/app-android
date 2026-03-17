package br.com.xpinc.financecomponenents.recycler.home.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/TitleSection;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "", "title", "", "style", "<init>", "(Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "()I", "copy", "(Ljava/lang/String;I)Lbr/com/xpinc/financecomponenents/recycler/home/model/TitleSection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "I", "getStyle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TitleSection implements IHomeSection {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final int style;
    private final String title;

    public TitleSection(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.style = i;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        int i2 = this.style;
        StringBuilder sb = new StringBuilder("TitleSection(title=");
        sb.append(str);
        sb.append(", style=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.title.hashCode() * 31) + this.style;
        int i4 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        throw null;
    }

    public final int getStyle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.style;
        int i6 = i3 + 81;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if ((!(r6 instanceof br.com.xpinc.financecomponenents.recycler.home.model.TitleSection)) == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
    
        r6 = (br.com.xpinc.financecomponenents.recycler.home.model.TitleSection) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.title, r6.title) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        r6 = br.com.xpinc.financecomponenents.recycler.home.model.TitleSection.IsEnabledMessageCompanion + 55;
        r1 = r6 % 128;
        br.com.xpinc.financecomponenents.recycler.home.model.TitleSection.IsEnabledMessage = r1;
        r6 = r6 % 2;
        r1 = r1 + 51;
        br.com.xpinc.financecomponenents.recycler.home.model.TitleSection.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        if (r5.style == r6.style) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0042, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.recycler.home.model.TitleSection.IsEnabledMessage
            int r1 = r1 + 79
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.recycler.home.model.TitleSection.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L16
            r1 = 44
            int r1 = r1 / r3
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.financecomponenents.recycler.home.model.TitleSection
            r1 = r1 ^ r2
            if (r1 == 0) goto L1f
            return r3
        L1f:
            br.com.xpinc.financecomponenents.recycler.home.model.TitleSection r6 = (br.com.xpinc.financecomponenents.recycler.home.model.TitleSection) r6
            java.lang.String r1 = r5.title
            java.lang.String r4 = r6.title
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L3c
            int r6 = br.com.xpinc.financecomponenents.recycler.home.model.TitleSection.IsEnabledMessageCompanion
            int r6 = r6 + 55
            int r1 = r6 % 128
            br.com.xpinc.financecomponenents.recycler.home.model.TitleSection.IsEnabledMessage = r1
            int r6 = r6 % r0
            int r1 = r1 + 51
            int r6 = r1 % 128
            br.com.xpinc.financecomponenents.recycler.home.model.TitleSection.IsEnabledMessageCompanion = r6
            int r1 = r1 % r0
            return r3
        L3c:
            int r0 = r5.style
            int r6 = r6.style
            if (r0 == r6) goto L43
            return r3
        L43:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.recycler.home.model.TitleSection.equals(java.lang.Object):boolean");
    }

    public final TitleSection copy(String title, int style) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        TitleSection titleSection = new TitleSection(title, style);
        int i2 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return titleSection;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.style;
        int i6 = i2 + 25;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 19;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 43;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ TitleSection copy$default(TitleSection titleSection, String str, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage;
        int i5 = i4 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0 && (i2 & 1) != 0) {
            str = titleSection.title;
        }
        if ((i2 & 2) != 0) {
            int i6 = i4 + 5;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = titleSection.style;
                throw null;
            }
            i = titleSection.style;
        }
        return titleSection.copy(str, i);
    }
}
