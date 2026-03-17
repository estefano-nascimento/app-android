package br.com.xpinc.stock.services.list.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/model/CheckBox;", "", "", "termsLinkTitle", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/services/list/data/model/CheckBox;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTermsLinkTitle", "getText"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CheckBox {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String termsLinkTitle;
    private final String text;

    public CheckBox(String str, String str2) {
        this.termsLinkTitle = str;
        this.text = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CheckBox(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 103;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 77;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i6 = 2 % 2;
            str2 = null;
        }
        this(str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.termsLinkTitle;
        String str2 = this.text;
        StringBuilder sb = new StringBuilder("CheckBox(termsLinkTitle=");
        sb.append(str);
        sb.append(", text=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.termsLinkTitle;
        int iHashCode = 0;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        String str2 = this.text;
        if (str2 != null) {
            int i4 = FlutterError + 53;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                str2.hashCode();
                throw null;
            }
            iHashCode = str2.hashCode();
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.text;
        }
        throw null;
    }

    public final String getTermsLinkTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.termsLinkTitle;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        r7 = 71 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
    
        if ((r7 instanceof br.com.xpinc.stock.services.list.data.model.CheckBox) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        r1 = r1 + 39;
        br.com.xpinc.stock.services.list.data.model.CheckBox.FlutterError = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        r7 = (br.com.xpinc.stock.services.list.data.model.CheckBox) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.termsLinkTitle, r7.termsLinkTitle) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.text, r7.text) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        r7 = br.com.xpinc.stock.services.list.data.model.CheckBox.IsEnabledMessageCompanion + 77;
        br.com.xpinc.stock.services.list.data.model.CheckBox.FlutterError = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        if ((r7 % 2) == 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        r7 = 30 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r3 = r3 + 39;
        br.com.xpinc.stock.services.list.data.model.CheckBox.IsEnabledMessageCompanion = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if ((r3 % 2) != 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.list.data.model.CheckBox.IsEnabledMessageCompanion
            int r2 = r1 + 105
            int r3 = r2 % 128
            br.com.xpinc.stock.services.list.data.model.CheckBox.FlutterError = r3
            int r2 = r2 % r0
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L16
            r2 = 28
            int r2 = r2 / r5
            if (r6 != r7) goto L25
            goto L18
        L16:
            if (r6 != r7) goto L25
        L18:
            int r3 = r3 + 39
            int r7 = r3 % 128
            br.com.xpinc.stock.services.list.data.model.CheckBox.IsEnabledMessageCompanion = r7
            int r3 = r3 % r0
            if (r3 != 0) goto L24
            r7 = 71
            int r7 = r7 / r5
        L24:
            return r4
        L25:
            boolean r2 = r7 instanceof br.com.xpinc.stock.services.list.data.model.CheckBox
            if (r2 != 0) goto L31
            int r1 = r1 + 39
            int r7 = r1 % 128
            br.com.xpinc.stock.services.list.data.model.CheckBox.FlutterError = r7
            int r1 = r1 % r0
            return r5
        L31:
            br.com.xpinc.stock.services.list.data.model.CheckBox r7 = (br.com.xpinc.stock.services.list.data.model.CheckBox) r7
            java.lang.String r1 = r6.termsLinkTitle
            java.lang.String r2 = r7.termsLinkTitle
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L3e
            return r5
        L3e:
            java.lang.String r1 = r6.text
            java.lang.String r7 = r7.text
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            if (r7 != 0) goto L49
            return r5
        L49:
            int r7 = br.com.xpinc.stock.services.list.data.model.CheckBox.IsEnabledMessageCompanion
            int r7 = r7 + 77
            int r1 = r7 % 128
            br.com.xpinc.stock.services.list.data.model.CheckBox.FlutterError = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L57
            r7 = 30
            int r7 = r7 / r5
        L57:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.list.data.model.CheckBox.equals(java.lang.Object):boolean");
    }

    public final CheckBox copy(String termsLinkTitle, String text) {
        int i = 2 % 2;
        CheckBox checkBox = new CheckBox(termsLinkTitle, text);
        int i2 = IsEnabledMessageCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return checkBox;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.termsLinkTitle;
        int i5 = i3 + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ CheckBox copy$default(CheckBox checkBox, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 79;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = checkBox.termsLinkTitle;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 109;
            int i6 = i5 % 128;
            FlutterError = i6;
            int i7 = i5 % 2;
            str2 = checkBox.text;
            int i8 = i6 + 83;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
        return checkBox.copy(str, str2);
    }

    public CheckBox() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
