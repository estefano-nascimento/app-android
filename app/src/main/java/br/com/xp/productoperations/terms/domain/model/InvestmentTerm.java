package br.com.xp.productoperations.terms.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import br.com.xp.push.summary.domain.model.PendingItemContent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000bJ\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000b"}, d2 = {"Lbr/com/xp/productoperations/terms/domain/model/InvestmentTerm;", "Landroid/os/Parcelable;", "", "id", "", PendingItemContent.TYPE_HTML, "<init>", "(JLjava/lang/String;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "copy", "(JLjava/lang/String;)Lbr/com/xp/productoperations/terms/domain/model/InvestmentTerm;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "J", "getId", "Ljava/lang/String;", "getHtml"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestmentTerm implements Parcelable {
    public static final Parcelable.Creator<InvestmentTerm> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String html;
    private final long id;

    public InvestmentTerm(long j, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.id = j;
        this.html = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeLong(this.id);
            dest.writeString(this.html);
            int i4 = 85 / 0;
        } else {
            dest.writeLong(this.id);
            dest.writeString(this.html);
        }
        int i5 = ColorUtilsCompanion + 125;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        long j = this.id;
        String str = this.html;
        StringBuilder sb = new StringBuilder("InvestmentTerm(id=");
        sb.append(j);
        sb.append(", html=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        ColorUtilsCompanion = i2 % 128;
        int iM = (i2 % 2 == 0 ? ResponseStatus$$ExternalSyntheticBackport0.m(this.id) % 88 : ResponseStatus$$ExternalSyntheticBackport0.m(this.id) * 31) + this.html.hashCode();
        int i3 = ColorUtilsCompanion + 79;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iM;
    }

    public final long getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 47;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        long j = this.id;
        int i5 = i2 + 47;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return j;
        }
        throw null;
    }

    public final String getHtml() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.html;
        int i5 = i3 + 11;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 6 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 109;
            ColorUtils = i3 % 128;
            boolean z = i3 % 2 == 0;
            int i4 = i2 + 125;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }
        if (!(other instanceof InvestmentTerm)) {
            return false;
        }
        InvestmentTerm investmentTerm = (InvestmentTerm) other;
        if (this.id != investmentTerm.id) {
            return false;
        }
        if (Intrinsics.areEqual(this.html, investmentTerm.html)) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 103;
        ColorUtils = i6 % 128;
        return i6 % 2 != 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<InvestmentTerm> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ InvestmentTerm[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 123;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            InvestmentTerm[] investmentTermArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = ColorUtils + 73;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return investmentTermArrIsEnabledMessageCompanion;
        }

        private static InvestmentTerm[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 75;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            InvestmentTerm[] investmentTermArr = new InvestmentTerm[i];
            int i6 = i4 + 47;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return investmentTermArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ InvestmentTerm createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 53;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            InvestmentTerm investmentTermColorUtils = ColorUtils(parcel);
            int i4 = IsEnabledMessage + 41;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return investmentTermColorUtils;
        }

        private static InvestmentTerm ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            InvestmentTerm investmentTerm = new InvestmentTerm(parcel.readLong(), parcel.readString());
            int i2 = ColorUtils + 31;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return investmentTerm;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 111;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final InvestmentTerm copy(long id, String html) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(html, "");
        InvestmentTerm investmentTerm = new InvestmentTerm(id, html);
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return investmentTerm;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 29;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.html;
        int i5 = i2 + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 65 / 0;
        }
        return str;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        long j = this.id;
        int i5 = i3 + 75;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public static /* synthetic */ InvestmentTerm copy$default(InvestmentTerm investmentTerm, long j, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            j = investmentTerm.id;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtils + 1;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                String str2 = investmentTerm.html;
                throw null;
            }
            str = investmentTerm.html;
        }
        InvestmentTerm investmentTermCopy = investmentTerm.copy(j, str);
        int i4 = ColorUtilsCompanion + 89;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 59 / 0;
        }
        return investmentTermCopy;
    }

    static {
        int i = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
