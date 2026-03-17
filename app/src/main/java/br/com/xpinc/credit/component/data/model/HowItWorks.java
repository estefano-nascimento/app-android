package br.com.xpinc.credit.component.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ4\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000bJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u000bR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u000e"}, d2 = {"Lbr/com/xpinc/credit/component/data/model/HowItWorks;", "Landroid/os/Parcelable;", "", "title", "subtitle", "", "Lbr/com/xpinc/credit/component/data/model/HowItWorksInfo;", "info", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/credit/component/data/model/HowItWorks;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getSubtitle", "Ljava/util/List;", "getInfo"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HowItWorks implements Parcelable {
    public static final Parcelable.Creator<HowItWorks> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final List<HowItWorksInfo> info;
    private final String subtitle;
    private final String title;

    public HowItWorks(String str, String str2, List<HowItWorksInfo> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.subtitle = str2;
        this.info = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Iterator<HowItWorksInfo> it;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeString(this.title);
            dest.writeString(this.subtitle);
            List<HowItWorksInfo> list = this.info;
            dest.writeInt(list.size());
            it = list.iterator();
            int i4 = 71 / 0;
        } else {
            dest.writeString(this.title);
            dest.writeString(this.subtitle);
            List<HowItWorksInfo> list2 = this.info;
            dest.writeInt(list2.size());
            it = list2.iterator();
        }
        while (it.hasNext()) {
            int i5 = IsEnabledMessage + 5;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                it.next().writeToParcel(dest, flags);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            it.next().writeToParcel(dest, flags);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.subtitle;
        List<HowItWorksInfo> list = this.info;
        StringBuilder sb = new StringBuilder("HowItWorks(title=");
        sb.append(str);
        sb.append(", subtitle=");
        sb.append(str2);
        sb.append(", info=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        return i2 % 2 == 0 ? (((r0 - 46) % this.subtitle.hashCode()) - 29) - this.info.hashCode() : (((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.info.hashCode();
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 63;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getSubtitle() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.subtitle;
            int i4 = 15 / 0;
        } else {
            str = this.subtitle;
        }
        int i5 = i3 + 67;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<HowItWorksInfo> getInfo() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List<HowItWorksInfo> list = this.info;
        if (i3 != 0) {
            int i4 = 53 / 0;
        }
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof HowItWorks)) {
            int i5 = i3 + 121;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        HowItWorks howItWorks = (HowItWorks) other;
        if (!Intrinsics.areEqual(this.title, howItWorks.title)) {
            int i7 = IsEnabledMessage + 7;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.subtitle, howItWorks.subtitle))) {
            return Intrinsics.areEqual(this.info, howItWorks.info);
        }
        int i9 = FlutterError + 97;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 63;
        FlutterError = i3 % 128;
        int i4 = i3 % 2 == 0 ? 1 : 0;
        int i5 = i2 + 31;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<HowItWorks> {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ HowItWorks[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 25;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return ColorUtilsCompanion(i);
            }
            ColorUtilsCompanion(i);
            throw null;
        }

        private static HowItWorks[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 37;
            FlutterError = i3 % 128;
            HowItWorks[] howItWorksArr = new HowItWorks[i];
            if (i3 % 2 != 0) {
                return howItWorksArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ HowItWorks createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 61;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                IsEnabledMessageCompanion(parcel);
                throw null;
            }
            HowItWorks howItWorksIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i3 = ColorUtils + 19;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 6 / 0;
            }
            return howItWorksIsEnabledMessageCompanion;
        }

        private static HowItWorks IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = ColorUtils + 71;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            for (int i5 = 0; i5 != i2; i5++) {
                arrayList.add(HowItWorksInfo.CREATOR.createFromParcel(parcel));
            }
            HowItWorks howItWorks = new HowItWorks(string, string2, arrayList);
            int i6 = ColorUtils + 27;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                return howItWorks;
            }
            throw null;
        }
    }

    public final HowItWorks copy(String title, String subtitle, List<HowItWorksInfo> info) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        Intrinsics.checkNotNullParameter(info, "");
        HowItWorks howItWorks = new HowItWorks(title, subtitle, info);
        int i2 = FlutterError + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return howItWorks;
    }

    public final List<HowItWorksInfo> component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 103;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<HowItWorksInfo> list = this.info;
        int i5 = i2 + 73;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.subtitle;
        int i4 = i3 + 103;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 51;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HowItWorks copy$default(HowItWorks howItWorks, String str, String str2, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 75;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = howItWorks.title;
        }
        if ((i & 2) != 0) {
            int i6 = i4 + 121;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str2 = howItWorks.subtitle;
        }
        if ((i & 4) != 0) {
            list = howItWorks.info;
        }
        HowItWorks howItWorksCopy = howItWorks.copy(str, str2, list);
        int i8 = FlutterError + 93;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return howItWorksCopy;
    }

    static {
        int i = ColorUtils + 41;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
