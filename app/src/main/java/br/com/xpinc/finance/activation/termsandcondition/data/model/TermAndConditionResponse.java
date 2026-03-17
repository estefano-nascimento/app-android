package br.com.xpinc.finance.activation.termsandcondition.data.model;

import com.google.firebase.firestore.PropertyName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/data/model/TermAndConditionResponse;", "", "", "id", "title", "subtitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/activation/termsandcondition/data/model/TermAndConditionResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TermAndConditionResponse {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    @PropertyName("id")
    public final String id;

    @PropertyName("subtitle")
    public final String subtitle;

    @PropertyName("title")
    public final String title;

    public TermAndConditionResponse(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.id = str;
        this.title = str2;
        this.subtitle = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TermAndConditionResponse(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 125;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
            str = "";
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtilsCompanion + 77;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            str2 = "";
        }
        if ((i & 4) != 0) {
            int i6 = 2 % 2;
            str3 = "";
        }
        this(str, str2, str3);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.title;
        String str3 = this.subtitle;
        StringBuilder sb = new StringBuilder("TermAndConditionResponse(id=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", subtitle=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode();
        int i4 = ColorUtilsCompanion + 21;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.finance.activation.termsandcondition.data.model.TermAndConditionResponse) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r6 = (br.com.xpinc.finance.activation.termsandcondition.data.model.TermAndConditionResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.id, r6.id)) == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.title, r6.title) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        r6 = br.com.xpinc.finance.activation.termsandcondition.data.model.TermAndConditionResponse.ColorUtils + 15;
        br.com.xpinc.finance.activation.termsandcondition.data.model.TermAndConditionResponse.ColorUtilsCompanion = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        if ((r6 % 2) != 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.subtitle, r6.subtitle) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:
    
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
            int r1 = br.com.xpinc.finance.activation.termsandcondition.data.model.TermAndConditionResponse.ColorUtils
            int r1 = r1 + 89
            int r2 = r1 % 128
            br.com.xpinc.finance.activation.termsandcondition.data.model.TermAndConditionResponse.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L16
            r1 = 11
            int r1 = r1 / r3
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.finance.activation.termsandcondition.data.model.TermAndConditionResponse
            if (r1 != 0) goto L1e
            return r3
        L1e:
            br.com.xpinc.finance.activation.termsandcondition.data.model.TermAndConditionResponse r6 = (br.com.xpinc.finance.activation.termsandcondition.data.model.TermAndConditionResponse) r6
            java.lang.String r1 = r5.id
            java.lang.String r4 = r6.id
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            r1 = r1 ^ r2
            if (r1 == 0) goto L2c
            return r3
        L2c:
            java.lang.String r1 = r5.title
            java.lang.String r4 = r6.title
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L43
            int r6 = br.com.xpinc.finance.activation.termsandcondition.data.model.TermAndConditionResponse.ColorUtils
            int r6 = r6 + 15
            int r1 = r6 % 128
            br.com.xpinc.finance.activation.termsandcondition.data.model.TermAndConditionResponse.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L42
            return r2
        L42:
            return r3
        L43:
            java.lang.String r0 = r5.subtitle
            java.lang.String r6 = r6.subtitle
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L4e
            return r3
        L4e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.activation.termsandcondition.data.model.TermAndConditionResponse.equals(java.lang.Object):boolean");
    }

    public final TermAndConditionResponse copy(String id, String title, String subtitle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        TermAndConditionResponse termAndConditionResponse = new TermAndConditionResponse(id, title, subtitle);
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return termAndConditionResponse;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.subtitle;
        int i5 = i3 + 67;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 != 0) {
            int i4 = 49 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 79;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ TermAndConditionResponse copy$default(TermAndConditionResponse termAndConditionResponse, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = termAndConditionResponse.id;
            int i6 = i3 + 21;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 2) != 0) {
            str2 = termAndConditionResponse.title;
        }
        if ((i & 4) != 0) {
            int i8 = ColorUtils + 21;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            str3 = termAndConditionResponse.subtitle;
        }
        TermAndConditionResponse termAndConditionResponseCopy = termAndConditionResponse.copy(str, str2, str3);
        int i10 = ColorUtils + 83;
        ColorUtilsCompanion = i10 % 128;
        int i11 = i10 % 2;
        return termAndConditionResponseCopy;
    }

    public TermAndConditionResponse() {
        this(null, null, null, 7, null);
    }
}
