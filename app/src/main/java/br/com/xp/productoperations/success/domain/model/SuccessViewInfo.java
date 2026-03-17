package br.com.xp.productoperations.success.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00050\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0013J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR&\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00050\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010!R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b\"\u0010!R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b#\u0010\u001d"}, d2 = {"Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;", "Landroid/os/Parcelable;", "", "headerText", "assetName", "", "middleValues", "Lbr/com/xp/productoperations/success/domain/model/EventStatus;", "eventStatusList", "footerText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "describeContents", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getHeaderText", "()Ljava/lang/String;", "getAssetName", "Ljava/util/List;", "getMiddleValues", "()Ljava/util/List;", "getEventStatusList", "getFooterText"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuccessViewInfo implements Parcelable {
    public static final Parcelable.Creator<SuccessViewInfo> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final String assetName;
    private final List<EventStatus> eventStatusList;
    private final String footerText;
    private final String headerText;
    private final List<List<String>> middleValues;

    /* JADX WARN: Multi-variable type inference failed */
    public SuccessViewInfo(String str, String str2, List<? extends List<String>> list, List<EventStatus> list2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.headerText = str;
        this.assetName = str2;
        this.middleValues = list;
        this.eventStatusList = list2;
        this.footerText = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SuccessViewInfo(String str, String str2, List list, List list2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        String str5 = "";
        if ((i & 1) != 0) {
            int i2 = 2 % 2;
            str = "";
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 107;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 2 % 2;
            }
            str4 = "";
        } else {
            str4 = str2;
        }
        List listEmptyList = (i & 4) != 0 ? CollectionsKt.emptyList() : list;
        List listEmptyList2 = (i & 8) != 0 ? CollectionsKt.emptyList() : list2;
        if ((i & 16) != 0) {
            int i5 = IsEnabledMessageCompanion + 41;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        } else {
            str5 = str3;
        }
        this(str, str4, listEmptyList, listEmptyList2, str5);
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (!(other instanceof SuccessViewInfo)) {
            return super.equals(other);
        }
        int i2 = IsEnabledMessageCompanion + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SuccessViewInfo successViewInfo = (SuccessViewInfo) other;
        if (!(!Intrinsics.areEqual(this.headerText, successViewInfo.headerText))) {
            int i4 = FlutterError + 63;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (Intrinsics.areEqual(this.assetName, successViewInfo.assetName) && Intrinsics.areEqual(this.middleValues.toString(), successViewInfo.middleValues.toString())) {
                int i6 = IsEnabledMessageCompanion + 97;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                if (Intrinsics.areEqual(this.eventStatusList.toString(), successViewInfo.eventStatusList.toString()) && Intrinsics.areEqual(this.footerText, successViewInfo.footerText)) {
                    int i8 = FlutterError + 83;
                    IsEnabledMessageCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.headerText.hashCode();
        int iHashCode2 = this.assetName.hashCode();
        int iHashCode3 = this.middleValues.hashCode();
        int iHashCode4 = (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + this.eventStatusList.hashCode()) * 31) + this.footerText.hashCode();
        int i4 = FlutterError + 81;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.headerText);
        dest.writeString(this.assetName);
        List<List<String>> list = this.middleValues;
        dest.writeInt(list.size());
        Iterator<List<String>> it = list.iterator();
        while (it.hasNext()) {
            dest.writeStringList(it.next());
        }
        List<EventStatus> list2 = this.eventStatusList;
        dest.writeInt(list2.size());
        Iterator<EventStatus> it2 = list2.iterator();
        while (it2.hasNext()) {
            int i2 = FlutterError + 45;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                it2.next().writeToParcel(dest, flags);
                throw null;
            }
            it2.next().writeToParcel(dest, flags);
            int i3 = FlutterError + 13;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        dest.writeString(this.footerText);
    }

    public final List<List<String>> getMiddleValues() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        List<List<String>> list = this.middleValues;
        int i4 = i2 + 43;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    public final String getHeaderText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 99;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.headerText;
        int i4 = i2 + 67;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SuccessViewInfo> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SuccessViewInfo[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 1;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            SuccessViewInfo[] successViewInfoArrColorUtilsCompanion = ColorUtilsCompanion(i);
            if (i4 == 0) {
                int i5 = 20 / 0;
            }
            return successViewInfoArrColorUtilsCompanion;
        }

        private static SuccessViewInfo[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 55;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            SuccessViewInfo[] successViewInfoArr = new SuccessViewInfo[i];
            int i6 = i4 + 41;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                return successViewInfoArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SuccessViewInfo createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 57;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            SuccessViewInfo successViewInfoColorUtilsCompanion = ColorUtilsCompanion(parcel);
            if (i3 != 0) {
                int i4 = 96 / 0;
            }
            int i5 = IsEnabledMessage + 51;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return successViewInfoColorUtilsCompanion;
        }

        private static SuccessViewInfo ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = IsEnabledMessage + 113;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 0;
            for (int i6 = 0; i6 != i2; i6++) {
                arrayList.add(parcel.createStringArrayList());
            }
            ArrayList arrayList2 = arrayList;
            int i7 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i7);
            while (i5 != i7) {
                int i8 = ColorUtils + 61;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 != 0) {
                    arrayList3.add(EventStatus.CREATOR.createFromParcel(parcel));
                    i5 += 100;
                } else {
                    arrayList3.add(EventStatus.CREATOR.createFromParcel(parcel));
                    i5++;
                }
            }
            return new SuccessViewInfo(string, string2, arrayList2, arrayList3, parcel.readString());
        }
    }

    public final String getFooterText() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.footerText;
        int i4 = i2 + 85;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final List<EventStatus> getEventStatusList() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<EventStatus> list = this.eventStatusList;
        int i5 = i2 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getAssetName() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.assetName;
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public SuccessViewInfo() {
        this(null, null, null, null, null, 31, null);
    }

    static {
        int i = ColorUtils + 83;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
