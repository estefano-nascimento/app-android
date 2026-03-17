package br.com.xp.productoperations.acquisition.domain.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/PrivateCreditValidation;", "", "", "disclaimer", "Lbr/com/xp/productoperations/acquisition/domain/model/PrivateCreditTerm;", FirebaseAnalytics.Param.TERM, "<init>", "(Ljava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/model/PrivateCreditTerm;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xp/productoperations/acquisition/domain/model/PrivateCreditTerm;", "copy", "(Ljava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/model/PrivateCreditTerm;)Lbr/com/xp/productoperations/acquisition/domain/model/PrivateCreditValidation;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDisclaimer", "Lbr/com/xp/productoperations/acquisition/domain/model/PrivateCreditTerm;", "getTerm"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PrivateCreditValidation {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String disclaimer;
    private final PrivateCreditTerm term;

    public PrivateCreditValidation(String str, PrivateCreditTerm privateCreditTerm) {
        Intrinsics.checkNotNullParameter(str, "");
        this.disclaimer = str;
        this.term = privateCreditTerm;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PrivateCreditValidation(String str, PrivateCreditTerm privateCreditTerm, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = FlutterError + 1;
            IsEnabledMessageCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            privateCreditTerm = null;
        }
        this(str, privateCreditTerm);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.disclaimer;
        PrivateCreditTerm privateCreditTerm = this.term;
        StringBuilder sb = new StringBuilder("PrivateCreditValidation(disclaimer=");
        sb.append(str);
        sb.append(", term=");
        sb.append(privateCreditTerm);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError + 71;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.disclaimer.hashCode();
            throw null;
        }
        int iHashCode = this.disclaimer.hashCode();
        PrivateCreditTerm privateCreditTerm = this.term;
        if (privateCreditTerm == null) {
            i = 0;
        } else {
            int iHashCode2 = privateCreditTerm.hashCode();
            int i4 = FlutterError + 33;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            i = iHashCode2;
        }
        return (iHashCode * 31) + i;
    }

    public final PrivateCreditTerm getTerm() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        PrivateCreditTerm privateCreditTerm = this.term;
        int i5 = i3 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 23 / 0;
        }
        return privateCreditTerm;
    }

    public final String getDisclaimer() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.disclaimer;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrivateCreditValidation)) {
            int i4 = i3 + 27;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        PrivateCreditValidation privateCreditValidation = (PrivateCreditValidation) other;
        if (!Intrinsics.areEqual(this.disclaimer, privateCreditValidation.disclaimer)) {
            int i6 = FlutterError + 7;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.term, privateCreditValidation.term)) {
            return true;
        }
        int i8 = FlutterError + 121;
        IsEnabledMessageCompanion = i8 % 128;
        return i8 % 2 != 0;
    }

    public final PrivateCreditValidation copy(String disclaimer, PrivateCreditTerm term) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(disclaimer, "");
        PrivateCreditValidation privateCreditValidation = new PrivateCreditValidation(disclaimer, term);
        int i2 = FlutterError + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 46 / 0;
        }
        return privateCreditValidation;
    }

    public final PrivateCreditTerm component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 47;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        PrivateCreditTerm privateCreditTerm = this.term;
        int i4 = i2 + 39;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return privateCreditTerm;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.disclaimer;
        int i5 = i3 + 67;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ PrivateCreditValidation copy$default(PrivateCreditValidation privateCreditValidation, String str, PrivateCreditTerm privateCreditTerm, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 73;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 29;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str = privateCreditValidation.disclaimer;
        }
        if ((i & 2) != 0) {
            int i8 = FlutterError + 65;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                PrivateCreditTerm privateCreditTerm2 = privateCreditValidation.term;
                throw null;
            }
            privateCreditTerm = privateCreditValidation.term;
        }
        return privateCreditValidation.copy(str, privateCreditTerm);
    }
}
