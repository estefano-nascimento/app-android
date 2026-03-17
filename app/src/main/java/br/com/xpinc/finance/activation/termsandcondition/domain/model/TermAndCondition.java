package br.com.xpinc.finance.activation.termsandcondition.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010JB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b\u0007\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b\b\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndCondition;", "", "", "id", "title", "subtitle", "", "isSigned", "isDigitalAccountTerm", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndCondition;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getTitle", "getSubtitle", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TermAndCondition {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String id;
    private final boolean isDigitalAccountTerm;
    private final boolean isSigned;
    private final String subtitle;
    private final String title;

    public TermAndCondition(String str, String str2, String str3, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.id = str;
        this.title = str2;
        this.subtitle = str3;
        this.isSigned = z;
        this.isDigitalAccountTerm = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TermAndCondition(String str, String str2, String str3, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z3;
        boolean z4;
        if ((i & 8) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 5;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 23;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 3;
            } else {
                int i7 = 2 % 2;
            }
            z3 = false;
        } else {
            z3 = z;
        }
        if ((i & 16) != 0) {
            int i8 = FlutterError + 123;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            z4 = false;
        } else {
            z4 = z2;
        }
        this(str, str2, str3, z3, z4);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.title;
        String str3 = this.subtitle;
        boolean z = this.isSigned;
        boolean z2 = this.isDigitalAccountTerm;
        StringBuilder sb = new StringBuilder("TermAndCondition(id=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", subtitle=");
        sb.append(str3);
        sb.append(", isSigned=");
        sb.append(z);
        sb.append(", isDigitalAccountTerm=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isSigned() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.isSigned;
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean isDigitalAccountTerm() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 7;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isDigitalAccountTerm;
        int i5 = i2 + 3;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isSigned)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isDigitalAccountTerm);
        int i4 = FlutterError + 123;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 63;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 57;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.subtitle;
        int i5 = i2 + 117;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 73;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 35;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 63;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof TermAndCondition)) {
            return false;
        }
        TermAndCondition termAndCondition = (TermAndCondition) other;
        if (Intrinsics.areEqual(this.id, termAndCondition.id)) {
            return Intrinsics.areEqual(this.title, termAndCondition.title) && !(Intrinsics.areEqual(this.subtitle, termAndCondition.subtitle) ^ true) && this.isSigned == termAndCondition.isSigned && this.isDigitalAccountTerm == termAndCondition.isDigitalAccountTerm;
        }
        int i7 = FlutterError + 115;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final TermAndCondition copy(String id, String title, String subtitle, boolean isSigned, boolean isDigitalAccountTerm) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        TermAndCondition termAndCondition = new TermAndCondition(id, title, subtitle, isSigned, isDigitalAccountTerm);
        int i2 = IsEnabledMessageCompanion + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return termAndCondition;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.isDigitalAccountTerm;
        int i5 = i3 + 45;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isSigned;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.subtitle;
        int i5 = i3 + 93;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 59;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.title;
            int i4 = 50 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.id;
        }
        throw null;
    }

    public static /* synthetic */ TermAndCondition copy$default(TermAndCondition termAndCondition, String str, String str2, String str3, boolean z, boolean z2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 57;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i6 = i4 + 13;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                String str4 = termAndCondition.id;
                obj2.hashCode();
                throw null;
            }
            str = termAndCondition.id;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            int i7 = i4 + 41;
            int i8 = i7 % 128;
            FlutterError = i8;
            int i9 = i7 % 2;
            str2 = termAndCondition.title;
            int i10 = i8 + 15;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = termAndCondition.subtitle;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            int i12 = FlutterError + 19;
            IsEnabledMessageCompanion = i12 % 128;
            if (i12 % 2 != 0) {
                boolean z3 = termAndCondition.isSigned;
                throw null;
            }
            z = termAndCondition.isSigned;
        }
        boolean z4 = z;
        if ((i & 16) != 0) {
            int i13 = IsEnabledMessageCompanion + 101;
            FlutterError = i13 % 128;
            int i14 = i13 % 2;
            z2 = termAndCondition.isDigitalAccountTerm;
        }
        return termAndCondition.copy(str5, str6, str7, z4, z2);
    }
}
