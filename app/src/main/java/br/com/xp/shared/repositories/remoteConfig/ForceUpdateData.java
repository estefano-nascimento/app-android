package br.com.xp.shared.repositories.remoteConfig;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ.\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0005\u0010\f¨\u0006\u001f"}, d2 = {"Lbr/com/xp/shared/repositories/remoteConfig/ForceUpdateData;", "Landroid/os/Parcelable;", "title", "", "description", "isCloseButtonVisible", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lbr/com/xp/shared/repositories/remoteConfig/ForceUpdateData;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shared_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ForceUpdateData implements Parcelable {
    public static final Parcelable.Creator<ForceUpdateData> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String description;
    private final Boolean isCloseButtonVisible;
    private final String title;

    public ForceUpdateData(String str, String str2, Boolean bool) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.description = str2;
        this.isCloseButtonVisible = bool;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ForceUpdateData(String str, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = ColorUtilsCompanion + 95;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                bool = Boolean.TRUE;
                int i3 = 2 % 2;
            } else {
                Boolean bool2 = Boolean.TRUE;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        this(str, str2, bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.os.Parcel, java.lang.Object] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        ?? BooleanValue;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.title);
        dest.writeString(this.description);
        Boolean bool = this.isCloseButtonVisible;
        if (bool == null) {
            int i4 = ColorUtilsCompanion + 111;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            BooleanValue = 0;
        } else {
            dest.writeInt(1);
            BooleanValue = bool.booleanValue();
        }
        dest.writeInt(BooleanValue);
        int i6 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        Boolean bool = this.isCloseButtonVisible;
        StringBuilder sb = new StringBuilder("ForceUpdateData(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", isCloseButtonVisible=");
        sb.append(bool);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final Boolean isCloseButtonVisible() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.isCloseButtonVisible;
        int i5 = i2 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 17 / 0;
        }
        return bool;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.title.hashCode();
        int iHashCode3 = this.description.hashCode();
        Boolean bool = this.isCloseButtonVisible;
        if (bool == null) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 31;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 87;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = bool.hashCode();
        }
        return (((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 99;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 69;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 63 / 0;
        }
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ForceUpdateData> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ForceUpdateData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 65;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                IsEnabledMessageCompanion(i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            ForceUpdateData[] forceUpdateDataArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i4 = ColorUtilsCompanion + 55;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 5 / 0;
            }
            return forceUpdateDataArrIsEnabledMessageCompanion;
        }

        private static ForceUpdateData[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 89;
            ColorUtilsCompanion = i4 % 128;
            ForceUpdateData[] forceUpdateDataArr = new ForceUpdateData[i];
            if (i4 % 2 != 0) {
                int i5 = 43 / 0;
            }
            int i6 = i3 + 59;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 26 / 0;
            }
            return forceUpdateDataArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ForceUpdateData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 63;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            ForceUpdateData forceUpdateDataIsEnabledMessage = IsEnabledMessage(parcel);
            int i4 = IsEnabledMessage + 5;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return forceUpdateDataIsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static ForceUpdateData IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 119;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Boolean boolValueOf = null;
            Intrinsics.checkNotNullParameter(parcel, "");
            if (i3 == 0) {
                parcel.readString();
                parcel.readString();
                parcel.readInt();
                boolValueOf.hashCode();
                throw null;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                int i4 = ColorUtilsCompanion + 61;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new ForceUpdateData(string, string2, boolValueOf);
        }
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ForceUpdateData)) {
            return false;
        }
        ForceUpdateData forceUpdateData = (ForceUpdateData) other;
        if (!Intrinsics.areEqual(this.title, forceUpdateData.title)) {
            return false;
        }
        if (Intrinsics.areEqual(this.description, forceUpdateData.description)) {
            return Intrinsics.areEqual(this.isCloseButtonVisible, forceUpdateData.isCloseButtonVisible);
        }
        int i4 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 32 / 0;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 27;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        throw null;
    }

    private static ForceUpdateData FlutterError(String str, String str2, Boolean bool) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        ForceUpdateData forceUpdateData = new ForceUpdateData(str, str2, bool);
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return forceUpdateData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ForceUpdateData copy$default(ForceUpdateData forceUpdateData, String str, String str2, Boolean bool, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 47;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = forceUpdateData.title;
        }
        if ((i & 2) != 0) {
            str2 = forceUpdateData.description;
            int i6 = i4 + 91;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 4) != 0) {
            bool = forceUpdateData.isCloseButtonVisible;
        }
        return FlutterError(str, str2, bool);
    }

    static {
        int i = ColorUtils + 23;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 54 / 0;
        }
    }
}
