package br.com.xpinc.stock.trading.newturbotrade.terms.domain.model;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/terms/domain/model/Term;", "", "Ljava/util/Date;", "dateTimeAccepted", "<init>", "(Ljava/util/Date;)V", "component1", "()Ljava/util/Date;", "copy", "(Ljava/util/Date;)Lbr/com/xpinc/stock/trading/newturbotrade/terms/domain/model/Term;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/Date;", "getDateTimeAccepted"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Term {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Date dateTimeAccepted;

    public Term(Date date) {
        Intrinsics.checkNotNullParameter(date, "");
        this.dateTimeAccepted = date;
    }

    public final String toString() {
        int i = 2 % 2;
        Date date = this.dateTimeAccepted;
        StringBuilder sb = new StringBuilder("Term(dateTimeAccepted=");
        sb.append(date);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.dateTimeAccepted.hashCode();
        int i4 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Date getDateTimeAccepted() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Date date = this.dateTimeAccepted;
        int i5 = i3 + 91;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return date;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof Term)) {
            int i4 = i3 + 9;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.dateTimeAccepted, ((Term) other).dateTimeAccepted)) {
            return true;
        }
        int i5 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final Term copy(Date dateTimeAccepted) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dateTimeAccepted, "");
        Term term = new Term(dateTimeAccepted);
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return term;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Date component1() {
        Date date;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            date = this.dateTimeAccepted;
            int i4 = 61 / 0;
        } else {
            date = this.dateTimeAccepted;
        }
        int i5 = i2 + 1;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return date;
        }
        throw null;
    }

    public static /* synthetic */ Term copy$default(Term term, Date date, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 77;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            date = term.dateTimeAccepted;
            int i5 = i4 + 53;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        Term termCopy = term.copy(date);
        int i7 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return termCopy;
    }
}
