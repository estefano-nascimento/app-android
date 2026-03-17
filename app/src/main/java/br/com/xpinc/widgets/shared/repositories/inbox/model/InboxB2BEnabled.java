package br.com.xpinc.widgets.shared.repositories.inbox.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\fJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\b"}, d2 = {"Lbr/com/xpinc/widgets/shared/repositories/inbox/model/InboxB2BEnabled;", "Landroid/os/Parcelable;", "", "", "officeType", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/widgets/shared/repositories/inbox/model/InboxB2BEnabled;", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getOfficeType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InboxB2BEnabled implements Parcelable {
    public static final Parcelable.Creator<InboxB2BEnabled> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<Integer> officeType;

    public InboxB2BEnabled(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.officeType = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        List<Integer> list = this.officeType;
        dest.writeInt(list.size());
        Iterator<Integer> it = list.iterator();
        int i2 = ColorUtils + 111;
        while (true) {
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (!it.hasNext()) {
                return;
            }
            int i4 = ColorUtils + 19;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                dest.writeInt(it.next().intValue());
                int i5 = 2 / 0;
            } else {
                dest.writeInt(it.next().intValue());
            }
            i2 = ColorUtils + 55;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        List<Integer> list = this.officeType;
        StringBuilder sb = new StringBuilder("InboxB2BEnabled(officeType=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.officeType.hashCode();
        int i4 = ColorUtilsCompanion + 67;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<Integer> getOfficeType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<Integer> list = this.officeType;
        int i4 = i3 + 27;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<InboxB2BEnabled> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ InboxB2BEnabled[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 111;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            InboxB2BEnabled[] inboxB2BEnabledArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = ColorUtilsCompanion + 85;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return inboxB2BEnabledArrIsEnabledMessageCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static InboxB2BEnabled[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 1;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            InboxB2BEnabled[] inboxB2BEnabledArr = new InboxB2BEnabled[i];
            int i6 = i3 + 111;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 37 / 0;
            }
            return inboxB2BEnabledArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ InboxB2BEnabled createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 45;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            InboxB2BEnabled inboxB2BEnabledColorUtilsCompanion = ColorUtilsCompanion(parcel);
            if (i3 == 0) {
                int i4 = 84 / 0;
            }
            int i5 = FlutterError + 13;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 76 / 0;
            }
            return inboxB2BEnabledColorUtilsCompanion;
        }

        private static InboxB2BEnabled ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = FlutterError + 63;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            for (int i5 = 0; i5 != i2; i5++) {
                int i6 = ColorUtilsCompanion + 123;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                arrayList.add(Integer.valueOf(parcel.readInt()));
            }
            InboxB2BEnabled inboxB2BEnabled = new InboxB2BEnabled(arrayList);
            int i8 = ColorUtilsCompanion + 51;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                return inboxB2BEnabled;
            }
            throw null;
        }
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof InboxB2BEnabled)) {
            int i2 = ColorUtilsCompanion + 9;
            ColorUtils = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(!Intrinsics.areEqual(this.officeType, ((InboxB2BEnabled) other).officeType))) {
            return true;
        }
        int i3 = ColorUtils + 89;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 7;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 69;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final InboxB2BEnabled copy(List<Integer> officeType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(officeType, "");
        InboxB2BEnabled inboxB2BEnabled = new InboxB2BEnabled(officeType);
        int i2 = ColorUtils + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 20 / 0;
        }
        return inboxB2BEnabled;
    }

    public final List<Integer> component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 103;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<Integer> list = this.officeType;
        int i5 = i2 + 37;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InboxB2BEnabled copy$default(InboxB2BEnabled inboxB2BEnabled, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 103;
        ColorUtils = i4 % 128;
        int i5 = i & 1;
        if (i4 % 2 != 0 ? i5 != 0 : i5 != 0) {
            list = inboxB2BEnabled.officeType;
            int i6 = i3 + 77;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        return inboxB2BEnabled.copy(list);
    }

    static {
        int i = FlutterError + 93;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 27 / 0;
        }
    }
}
