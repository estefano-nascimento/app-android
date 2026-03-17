package br.com.xpinc.widgets.shared.repositories.preferencecenter.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ0\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b \u0010\t"}, d2 = {"Lbr/com/xpinc/widgets/shared/repositories/preferencecenter/model/PreferenceCenterSegmentation;", "Landroid/os/Parcelable;", "", "", "profileType", "officeType", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lbr/com/xpinc/widgets/shared/repositories/preferencecenter/model/PreferenceCenterSegmentation;", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getProfileType", "getOfficeType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PreferenceCenterSegmentation implements Parcelable {
    public static final Parcelable.Creator<PreferenceCenterSegmentation> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final List<Integer> officeType;
    private final List<Integer> profileType;

    public PreferenceCenterSegmentation(List<Integer> list, List<Integer> list2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.profileType = list;
        this.officeType = list2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        List<Integer> list = this.profileType;
        dest.writeInt(list.size());
        Iterator<Integer> it = list.iterator();
        while (!(!it.hasNext())) {
            dest.writeInt(it.next().intValue());
            int i4 = ColorUtils + 97;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        List<Integer> list2 = this.officeType;
        dest.writeInt(list2.size());
        Iterator<Integer> it2 = list2.iterator();
        while (it2.hasNext()) {
            int i6 = ColorUtils + 49;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            dest.writeInt(it2.next().intValue());
        }
        int i8 = ColorUtils + 41;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        List<Integer> list = this.profileType;
        List<Integer> list2 = this.officeType;
        StringBuilder sb = new StringBuilder("PreferenceCenterSegmentation(profileType=");
        sb.append(list);
        sb.append(", officeType=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.profileType.hashCode();
        return i3 != 0 ? (iHashCode / 109) >>> this.officeType.hashCode() : (iHashCode * 31) + this.officeType.hashCode();
    }

    public final List<Integer> getProfileType() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<Integer> list = this.profileType;
        int i5 = i2 + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 46 / 0;
        }
        return list;
    }

    public final List<Integer> getOfficeType() {
        List<Integer> list;
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            list = this.officeType;
            int i4 = 47 / 0;
        } else {
            list = this.officeType;
        }
        int i5 = i3 + 71;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreferenceCenterSegmentation)) {
            return false;
        }
        PreferenceCenterSegmentation preferenceCenterSegmentation = (PreferenceCenterSegmentation) other;
        if (Intrinsics.areEqual(this.profileType, preferenceCenterSegmentation.profileType)) {
            return Intrinsics.areEqual(this.officeType, preferenceCenterSegmentation.officeType);
        }
        int i3 = ColorUtilsCompanion + 9;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 83;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 43 / 0;
        }
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PreferenceCenterSegmentation> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PreferenceCenterSegmentation[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            PreferenceCenterSegmentation[] preferenceCenterSegmentationArrColorUtils = ColorUtils(i);
            if (i4 == 0) {
                int i5 = 64 / 0;
            }
            int i6 = ColorUtilsCompanion + 79;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return preferenceCenterSegmentationArrColorUtils;
        }

        private static PreferenceCenterSegmentation[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 79;
            IsEnabledMessage = i3 % 128;
            PreferenceCenterSegmentation[] preferenceCenterSegmentationArr = new PreferenceCenterSegmentation[i];
            if (i3 % 2 != 0) {
                int i4 = 55 / 0;
            }
            return preferenceCenterSegmentationArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PreferenceCenterSegmentation createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 53;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return ColorUtils(parcel);
            }
            ColorUtils(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static PreferenceCenterSegmentation ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            for (int i5 = 0; i5 != i2; i5++) {
                arrayList.add(Integer.valueOf(parcel.readInt()));
            }
            ArrayList arrayList2 = arrayList;
            int i6 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i6);
            for (int i7 = 0; i7 != i6; i7++) {
                int i8 = ColorUtilsCompanion + 39;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                arrayList3.add(Integer.valueOf(parcel.readInt()));
            }
            PreferenceCenterSegmentation preferenceCenterSegmentation = new PreferenceCenterSegmentation(arrayList2, arrayList3);
            int i10 = ColorUtilsCompanion + 51;
            IsEnabledMessage = i10 % 128;
            if (i10 % 2 == 0) {
                return preferenceCenterSegmentation;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
        return 1 ^ (i2 % 2 == 0 ? 0 : 1);
    }

    public final PreferenceCenterSegmentation copy(List<Integer> profileType, List<Integer> officeType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(profileType, "");
        Intrinsics.checkNotNullParameter(officeType, "");
        PreferenceCenterSegmentation preferenceCenterSegmentation = new PreferenceCenterSegmentation(profileType, officeType);
        int i2 = ColorUtils + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterSegmentation;
    }

    public final List<Integer> component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 15;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<Integer> list = this.officeType;
        int i5 = i2 + 95;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<Integer> component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 49;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<Integer> list = this.profileType;
        int i5 = i2 + 99;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PreferenceCenterSegmentation copy$default(PreferenceCenterSegmentation preferenceCenterSegmentation, List list, List list2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 91;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            list = preferenceCenterSegmentation.profileType;
        }
        if ((i & 2) != 0) {
            int i6 = i3 + 103;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            list2 = preferenceCenterSegmentation.officeType;
        }
        return preferenceCenterSegmentation.copy(list, list2);
    }

    static {
        int i = FlutterError + 87;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
