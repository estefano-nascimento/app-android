package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJ\\\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b%\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b&\u0010\u000eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b'\u0010\u000eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b(\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountRequest;", "", "", "beneficiaryAccount", "", "amount", "correlationId", "schedulingDate", "otp", "receiptComment", "requesterFingerPrint", "<init>", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()D", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBeneficiaryAccount", "D", "getAmount", "getCorrelationId", "getSchedulingDate", "getOtp", "getReceiptComment", "getRequesterFingerPrint"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransferenceToOtherXPAccountRequest {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final double amount;
    private final String beneficiaryAccount;
    private final String correlationId;
    private final String otp;
    private final String receiptComment;
    private final String requesterFingerPrint;
    private final String schedulingDate;

    public TransferenceToOtherXPAccountRequest(String str, double d, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.beneficiaryAccount = str;
        this.amount = d;
        this.correlationId = str2;
        this.schedulingDate = str3;
        this.otp = str4;
        this.receiptComment = str5;
        this.requesterFingerPrint = str6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TransferenceToOtherXPAccountRequest(String str, double d, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        String str8;
        if ((i & 32) != 0) {
            int i2 = IsEnabledMessage + 61;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            str7 = null;
        } else {
            str7 = str5;
        }
        if ((i & 64) != 0) {
            int i4 = ColorUtils + 49;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 28 / 0;
            }
            int i6 = 2 % 2;
            str8 = null;
        } else {
            str8 = str6;
        }
        this(str, d, str2, str3, str4, str7, str8);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.beneficiaryAccount;
        double d = this.amount;
        String str2 = this.correlationId;
        String str3 = this.schedulingDate;
        String str4 = this.otp;
        String str5 = this.receiptComment;
        String str6 = this.requesterFingerPrint;
        StringBuilder sb = new StringBuilder("TransferenceToOtherXPAccountRequest(beneficiaryAccount=");
        sb.append(str);
        sb.append(", amount=");
        sb.append(d);
        sb.append(", correlationId=");
        sb.append(str2);
        sb.append(", schedulingDate=");
        sb.append(str3);
        sb.append(", otp=");
        sb.append(str4);
        sb.append(", receiptComment=");
        sb.append(str5);
        sb.append(", requesterFingerPrint=");
        sb.append(str6);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.beneficiaryAccount.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.amount);
        int iHashCode3 = this.correlationId.hashCode();
        String str = this.schedulingDate;
        int iHashCode4 = 0;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        int iHashCode6 = this.otp.hashCode();
        String str2 = this.receiptComment;
        if (str2 == null) {
            int i4 = ColorUtils + 61;
            int i5 = i4 % 128;
            IsEnabledMessage = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 73;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        String str3 = this.requesterFingerPrint;
        if (str3 != null) {
            int i9 = IsEnabledMessage + 87;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            iHashCode4 = str3.hashCode();
        }
        return (((((((((((iHashCode2 * 31) + iM) * 31) + iHashCode3) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode) * 31) + iHashCode4;
    }

    public final String getSchedulingDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.schedulingDate;
        }
        throw null;
    }

    public final String getRequesterFingerPrint() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.requesterFingerPrint;
        int i5 = i3 + 81;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getReceiptComment() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.receiptComment;
        int i5 = i3 + 113;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getOtp() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.otp;
        int i5 = i3 + 27;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.correlationId;
        int i5 = i3 + 39;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBeneficiaryAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.beneficiaryAccount;
        int i5 = i2 + 109;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final double getAmount() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.amount;
        int i4 = i2 + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 28 / 0;
        }
        return d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if ((!(r8 instanceof br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest)) == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        r8 = (br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.beneficiaryAccount, r8.beneficiaryAccount) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        if (java.lang.Double.compare(r7.amount, r8.amount) == 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.correlationId, r8.correlationId) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.schedulingDate, r8.schedulingDate) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        r8 = br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest.IsEnabledMessage + 77;
        br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest.ColorUtils = r8 % 128;
        r8 = r8 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0065, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.otp, r8.otp) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.receiptComment, r8.receiptComment) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0072, code lost:
    
        r8 = br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest.IsEnabledMessage + 117;
        br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest.ColorUtils = r8 % 128;
        r8 = r8 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.requesterFingerPrint, r8.requesterFingerPrint) != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0086, code lost:
    
        r8 = br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest.IsEnabledMessage + 107;
        br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest.ColorUtils = r8 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008f, code lost:
    
        if ((r8 % 2) == 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0091, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0092, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0093, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r2 = r2 + 35;
        br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest.IsEnabledMessage = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest.IsEnabledMessage
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest.ColorUtils = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L16
            r1 = 30
            int r1 = r1 / r4
            if (r7 != r8) goto L20
            goto L18
        L16:
            if (r7 != r8) goto L20
        L18:
            int r2 = r2 + 35
            int r8 = r2 % 128
            br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest.IsEnabledMessage = r8
            int r2 = r2 % r0
            return r3
        L20:
            boolean r1 = r8 instanceof br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest
            r1 = r1 ^ r3
            if (r1 == 0) goto L26
            return r4
        L26:
            br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest r8 = (br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest) r8
            java.lang.String r1 = r7.beneficiaryAccount
            java.lang.String r2 = r8.beneficiaryAccount
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L33
            return r4
        L33:
            double r1 = r7.amount
            double r5 = r8.amount
            int r1 = java.lang.Double.compare(r1, r5)
            if (r1 == 0) goto L3e
            return r4
        L3e:
            java.lang.String r1 = r7.correlationId
            java.lang.String r2 = r8.correlationId
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L49
            return r4
        L49:
            java.lang.String r1 = r7.schedulingDate
            java.lang.String r2 = r8.schedulingDate
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L5d
            int r8 = br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest.IsEnabledMessage
            int r8 = r8 + 77
            int r1 = r8 % 128
            br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest.ColorUtils = r1
            int r8 = r8 % r0
            return r4
        L5d:
            java.lang.String r1 = r7.otp
            java.lang.String r2 = r8.otp
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L68
            return r4
        L68:
            java.lang.String r1 = r7.receiptComment
            java.lang.String r2 = r8.receiptComment
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L7c
            int r8 = br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest.IsEnabledMessage
            int r8 = r8 + 117
            int r1 = r8 % 128
            br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest.ColorUtils = r1
            int r8 = r8 % r0
            return r4
        L7c:
            java.lang.String r1 = r7.requesterFingerPrint
            java.lang.String r8 = r8.requesterFingerPrint
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r8 != 0) goto L93
            int r8 = br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest.IsEnabledMessage
            int r8 = r8 + 107
            int r1 = r8 % 128
            br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest.ColorUtils = r1
            int r8 = r8 % r0
            if (r8 == 0) goto L92
            return r3
        L92:
            return r4
        L93:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest.equals(java.lang.Object):boolean");
    }

    public final TransferenceToOtherXPAccountRequest copy(String beneficiaryAccount, double amount, String correlationId, String schedulingDate, String otp, String receiptComment, String requesterFingerPrint) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(beneficiaryAccount, "");
        Intrinsics.checkNotNullParameter(correlationId, "");
        Intrinsics.checkNotNullParameter(otp, "");
        TransferenceToOtherXPAccountRequest transferenceToOtherXPAccountRequest = new TransferenceToOtherXPAccountRequest(beneficiaryAccount, amount, correlationId, schedulingDate, otp, receiptComment, requesterFingerPrint);
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return transferenceToOtherXPAccountRequest;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.requesterFingerPrint;
        int i5 = i3 + 87;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.receiptComment;
        int i4 = i3 + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.otp;
        int i5 = i3 + 87;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.schedulingDate;
        int i5 = i3 + 93;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.correlationId;
        }
        throw null;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 61;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.amount;
        int i5 = i2 + 57;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.beneficiaryAccount;
        int i5 = i3 + 121;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ TransferenceToOtherXPAccountRequest copy$default(TransferenceToOtherXPAccountRequest transferenceToOtherXPAccountRequest, String str, double d, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        String str7;
        String str8;
        String str9;
        String str10;
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 63;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                String str11 = transferenceToOtherXPAccountRequest.beneficiaryAccount;
                obj2.hashCode();
                throw null;
            }
            str7 = transferenceToOtherXPAccountRequest.beneficiaryAccount;
        } else {
            str7 = str;
        }
        double d2 = (i & 2) != 0 ? transferenceToOtherXPAccountRequest.amount : d;
        String str12 = (i & 4) != 0 ? transferenceToOtherXPAccountRequest.correlationId : str2;
        if ((i & 8) != 0) {
            int i4 = IsEnabledMessage + 23;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                String str13 = transferenceToOtherXPAccountRequest.schedulingDate;
                throw null;
            }
            str8 = transferenceToOtherXPAccountRequest.schedulingDate;
        } else {
            str8 = str3;
        }
        if ((i & 16) != 0) {
            int i5 = ColorUtils;
            int i6 = i5 + 99;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str9 = transferenceToOtherXPAccountRequest.otp;
            int i8 = i5 + 47;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
        } else {
            str9 = str4;
        }
        String str14 = (i & 32) != 0 ? transferenceToOtherXPAccountRequest.receiptComment : str5;
        if ((i & 64) != 0) {
            int i10 = ColorUtils + 83;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            str10 = transferenceToOtherXPAccountRequest.requesterFingerPrint;
        } else {
            str10 = str6;
        }
        return transferenceToOtherXPAccountRequest.copy(str7, d2, str12, str8, str9, str14, str10);
    }
}
