package br.com.xpinc.termspolicy.core.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ4\u0010\f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\nR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b!\u0010\n"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/model/TermsAccordance;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "", "", "acceptedTermsIds", "rejectedTermsIds", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lbr/com/xpinc/termspolicy/core/data/model/TermsAccordance;", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getAcceptedTermsIds", "getRejectedTermsIds"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TermsAccordance implements Parcelable, Serializable {
    public static final Parcelable.Creator<TermsAccordance> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final List<Integer> acceptedTermsIds;
    private final List<Integer> rejectedTermsIds;

    public TermsAccordance(List<Integer> list, List<Integer> list2) {
        this.acceptedTermsIds = list;
        this.rejectedTermsIds = list2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TermsAccordance(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 43;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            list = null;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 1;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            int i4 = 2 % 2;
            list2 = null;
        }
        this(list, list2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        List<Integer> list = this.acceptedTermsIds;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int i2 = ColorUtils + 57;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    dest.writeInt(it.next().intValue());
                    throw null;
                }
                dest.writeInt(it.next().intValue());
            }
        }
        List<Integer> list2 = this.rejectedTermsIds;
        if (list2 == null) {
            int i3 = ColorUtils + 19;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            dest.writeInt(0);
            int i5 = ColorUtils + 7;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list2.size());
        Iterator<Integer> it2 = list2.iterator();
        while (it2.hasNext()) {
            int i7 = IsEnabledMessageCompanion + 115;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                dest.writeInt(it2.next().intValue());
                int i8 = 84 / 0;
            } else {
                dest.writeInt(it2.next().intValue());
            }
        }
    }

    public final String toString() {
        int i = 2 % 2;
        List<Integer> list = this.acceptedTermsIds;
        List<Integer> list2 = this.rejectedTermsIds;
        StringBuilder sb = new StringBuilder("TermsAccordance(acceptedTermsIds=");
        sb.append(list);
        sb.append(", rejectedTermsIds=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        List<Integer> list;
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int iHashCode2 = 0;
        if (i3 % 2 != 0 ? (list = this.acceptedTermsIds) != null : (list = this.acceptedTermsIds) != null) {
            iHashCode = list.hashCode();
        } else {
            int i4 = i2 + 67;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        }
        List<Integer> list2 = this.rejectedTermsIds;
        if (list2 != null) {
            int i6 = IsEnabledMessageCompanion + 95;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                int iHashCode3 = list2.hashCode();
                int i7 = 69 / 0;
                iHashCode2 = iHashCode3;
            } else {
                iHashCode2 = list2.hashCode();
            }
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final List<Integer> getRejectedTermsIds() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<Integer> list = this.rejectedTermsIds;
        if (i3 == 0) {
            int i4 = 33 / 0;
        }
        return list;
    }

    public final List<Integer> getAcceptedTermsIds() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 79;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<Integer> list = this.acceptedTermsIds;
        int i5 = i2 + 101;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i2 + 65;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof TermsAccordance)) {
            int i8 = i4 + 99;
            IsEnabledMessageCompanion = i8 % 128;
            return i8 % 2 == 0;
        }
        TermsAccordance termsAccordance = (TermsAccordance) other;
        if (!Intrinsics.areEqual(this.acceptedTermsIds, termsAccordance.acceptedTermsIds)) {
            int i9 = ColorUtils + 31;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.rejectedTermsIds, termsAccordance.rejectedTermsIds)) {
            return true;
        }
        int i11 = ColorUtils + 11;
        IsEnabledMessageCompanion = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<TermsAccordance> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TermsAccordance[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 61;
            FlutterError = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                IsEnabledMessage(i);
                throw null;
            }
            TermsAccordance[] termsAccordanceArrIsEnabledMessage = IsEnabledMessage(i);
            int i4 = ColorUtilsCompanion + 69;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return termsAccordanceArrIsEnabledMessage;
            }
            obj.hashCode();
            throw null;
        }

        private static TermsAccordance[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 91;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            TermsAccordance[] termsAccordanceArr = new TermsAccordance[i];
            int i6 = i3 + 1;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return termsAccordanceArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TermsAccordance createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 85;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            TermsAccordance termsAccordanceColorUtils = ColorUtils(parcel);
            int i4 = FlutterError + 33;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return termsAccordanceColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static TermsAccordance ColorUtils(Parcel parcel) {
            ArrayList arrayList;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList.add(Integer.valueOf(parcel.readInt()));
                }
            }
            ArrayList arrayList3 = arrayList;
            if (parcel.readInt() != 0) {
                int i4 = parcel.readInt();
                arrayList2 = new ArrayList(i4);
                int i5 = 0;
                while (i5 != i4) {
                    int i6 = ColorUtilsCompanion + 81;
                    FlutterError = i6 % 128;
                    if (i6 % 2 != 0) {
                        arrayList2.add(Integer.valueOf(parcel.readInt()));
                        i5 += 16;
                    } else {
                        arrayList2.add(Integer.valueOf(parcel.readInt()));
                        i5++;
                    }
                }
            }
            TermsAccordance termsAccordance = new TermsAccordance(arrayList3, arrayList2);
            int i7 = ColorUtilsCompanion + 67;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 0 / 0;
            }
            return termsAccordance;
        }
    }

    public final TermsAccordance copy(List<Integer> acceptedTermsIds, List<Integer> rejectedTermsIds) {
        int i = 2 % 2;
        TermsAccordance termsAccordance = new TermsAccordance(acceptedTermsIds, rejectedTermsIds);
        int i2 = ColorUtils + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return termsAccordance;
    }

    public final List<Integer> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 105;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<Integer> list = this.rejectedTermsIds;
        int i5 = i2 + 73;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final List<Integer> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<Integer> list = this.acceptedTermsIds;
        int i5 = i2 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 63 / 0;
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TermsAccordance copy$default(TermsAccordance termsAccordance, List list, List list2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 21;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            list = termsAccordance.acceptedTermsIds;
        }
        if ((i & 2) != 0) {
            list2 = termsAccordance.rejectedTermsIds;
        }
        TermsAccordance termsAccordanceCopy = termsAccordance.copy(list, list2);
        int i4 = ColorUtils + 73;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return termsAccordanceCopy;
    }

    public TermsAccordance() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    static {
        int i = ColorUtilsCompanion + 113;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            int i2 = 93 / 0;
        }
    }
}
