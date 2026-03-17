package br.com.xp.components.keyboard.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nJ\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\f"}, d2 = {"Lbr/com/xp/components/keyboard/model/Key;", "Landroid/os/Parcelable;", "", "id", "", "", "options", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xp/components/keyboard/model/Key;", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getId", "Ljava/util/List;", "getOptions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Key implements Parcelable {
    public static final Parcelable.Creator<Key> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String id;
    private final List<Integer> options;

    public Key(String str, List<Integer> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.id = str;
        this.options = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.id);
        List<Integer> list = this.options;
        dest.writeInt(list.size());
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int i4 = IsEnabledMessage + 123;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            dest.writeInt(it.next().intValue());
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        List<Integer> list = this.options;
        StringBuilder sb = new StringBuilder("Key(id=");
        sb.append(str);
        sb.append(", options=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.id.hashCode() * 31) + this.options.hashCode();
        int i4 = IsEnabledMessage + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final List<Integer> getOptions() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<Integer> list = this.options;
        int i5 = i2 + 1;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 47;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 103;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof Key)) {
            int i4 = FlutterError + 111;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        Key key = (Key) other;
        if (Intrinsics.areEqual(this.id, key.id)) {
            return Intrinsics.areEqual(this.options, key.options);
        }
        int i6 = FlutterError + 93;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Key> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Key[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 117;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return ColorUtilsCompanion(i);
            }
            ColorUtilsCompanion(i);
            throw null;
        }

        private static Key[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 93;
            ColorUtilsCompanion = i3 % 128;
            Key[] keyArr = new Key[i];
            if (i3 % 2 == 0) {
                int i4 = 70 / 0;
            }
            return keyArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Key createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 29;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return IsEnabledMessageCompanion(parcel);
            }
            IsEnabledMessageCompanion(parcel);
            throw null;
        }

        private static Key IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = IsEnabledMessageCompanion + 35;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 0;
            while (i5 != i2) {
                int i6 = IsEnabledMessageCompanion + 35;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    arrayList.add(Integer.valueOf(parcel.readInt()));
                    i5 += 56;
                } else {
                    arrayList.add(Integer.valueOf(parcel.readInt()));
                    i5++;
                }
            }
            return new Key(string, arrayList);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 117;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 0 / 0;
        }
        return 0;
    }

    public final Key copy(String id, List<Integer> options) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(options, "");
        Key key = new Key(id, options);
        int i2 = FlutterError + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 71 / 0;
        }
        return key;
    }

    public final List<Integer> component2() {
        List<Integer> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            list = this.options;
            int i4 = 39 / 0;
        } else {
            list = this.options;
        }
        int i5 = i3 + 19;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 81;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 26 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Key copy$default(Key key, String str, List list, int i, Object obj) {
        List<Integer> list2;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 89;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 49;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str = key.id;
        }
        if ((i & 2) != 0) {
            int i8 = IsEnabledMessage;
            int i9 = i8 + 69;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                list2 = key.options;
                int i10 = 94 / 0;
            } else {
                list2 = key.options;
            }
            int i11 = i8 + 57;
            FlutterError = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 4 / 2;
            }
            list = list2;
        }
        return key.copy(str, list);
    }

    static {
        int i = ColorUtils + 111;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
