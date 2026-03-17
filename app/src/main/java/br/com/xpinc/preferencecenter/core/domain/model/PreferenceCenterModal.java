package br.com.xpinc.preferencecenter.core.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJL\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001f\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b \u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b!\u0010\u000e"}, d2 = {"Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;", "", "", "type", "", "title", "dismissButtonTitle", "confirmButtonTitle", "description", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/Integer;", "getType", "Ljava/lang/String;", "getTitle", "getDismissButtonTitle", "getConfirmButtonTitle", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PreferenceCenterModal {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String confirmButtonTitle;
    private final String description;
    private final String dismissButtonTitle;
    private final String title;
    private final Integer type;

    public PreferenceCenterModal(Integer num, String str, String str2, String str3, String str4) {
        this.type = num;
        this.title = str;
        this.dismissButtonTitle = str2;
        this.confirmButtonTitle = str3;
        this.description = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PreferenceCenterModal(Integer num, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Integer num2;
        String str5;
        if ((i & 1) != 0) {
            int i2 = FlutterError + 85;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 / 4;
            } else {
                int i4 = 2 % 2;
            }
            num2 = null;
        } else {
            num2 = num;
        }
        if ((i & 16) != 0) {
            int i5 = IsEnabledMessage + 81;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
            str5 = null;
        } else {
            str5 = str4;
        }
        this(num2, str, str2, str3, str5);
    }

    public final String toString() {
        int i = 2 % 2;
        Integer num = this.type;
        String str = this.title;
        String str2 = this.dismissButtonTitle;
        String str3 = this.confirmButtonTitle;
        String str4 = this.description;
        StringBuilder sb = new StringBuilder("PreferenceCenterModal(type=");
        sb.append(num);
        sb.append(", title=");
        sb.append(str);
        sb.append(", dismissButtonTitle=");
        sb.append(str2);
        sb.append(", confirmButtonTitle=");
        sb.append(str3);
        sb.append(", description=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        Integer num = this.type;
        int iHashCode4 = 0;
        int iHashCode5 = num == null ? 0 : num.hashCode();
        String str = this.title;
        if (str == null) {
            int i2 = FlutterError + 41;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.dismissButtonTitle;
        if (str2 == null) {
            int i4 = FlutterError + 13;
            IsEnabledMessage = i4 % 128;
            iHashCode2 = i4 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        String str3 = this.confirmButtonTitle;
        if (str3 == null) {
            iHashCode3 = 0;
        } else {
            iHashCode3 = str3.hashCode();
            int i5 = IsEnabledMessage + 121;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        String str4 = this.description;
        if (str4 != null) {
            int i7 = IsEnabledMessage + 69;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            iHashCode4 = str4.hashCode();
        }
        return (((((((iHashCode5 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4;
    }

    public final Integer getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 91;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Integer num = this.type;
        int i4 = i2 + 113;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return num;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 51;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 67;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getDismissButtonTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.dismissButtonTitle;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.description;
        if (i3 != 0) {
            int i4 = 15 / 0;
        }
        return str;
    }

    public final String getConfirmButtonTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.confirmButtonTitle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreferenceCenterModal)) {
            return false;
        }
        PreferenceCenterModal preferenceCenterModal = (PreferenceCenterModal) other;
        if (!Intrinsics.areEqual(this.type, preferenceCenterModal.type)) {
            int i4 = IsEnabledMessage + 9;
            FlutterError = i4 % 128;
            return i4 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.title, preferenceCenterModal.title)) {
            int i5 = FlutterError + 17;
            int i6 = i5 % 128;
            IsEnabledMessage = i6;
            int i7 = i5 % 2;
            int i8 = i6 + 45;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.dismissButtonTitle, preferenceCenterModal.dismissButtonTitle)) {
            return Intrinsics.areEqual(this.confirmButtonTitle, preferenceCenterModal.confirmButtonTitle) && Intrinsics.areEqual(this.description, preferenceCenterModal.description);
        }
        int i10 = IsEnabledMessage;
        int i11 = i10 + 115;
        FlutterError = i11 % 128;
        int i12 = i11 % 2;
        int i13 = i10 + 125;
        FlutterError = i13 % 128;
        if (i13 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final PreferenceCenterModal copy(Integer type, String title, String dismissButtonTitle, String confirmButtonTitle, String description) {
        int i = 2 % 2;
        PreferenceCenterModal preferenceCenterModal = new PreferenceCenterModal(type, title, dismissButtonTitle, confirmButtonTitle, description);
        int i2 = IsEnabledMessage + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return preferenceCenterModal;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 25;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 101;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.confirmButtonTitle;
        int i5 = i2 + 29;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.dismissButtonTitle;
        if (i3 != 0) {
            int i4 = 31 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 13;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 105;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Integer component1() {
        Integer num;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            num = this.type;
            int i4 = 46 / 0;
        } else {
            num = this.type;
        }
        int i5 = i3 + 5;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PreferenceCenterModal copy$default(PreferenceCenterModal preferenceCenterModal, Integer num, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 89;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            num = preferenceCenterModal.type;
        }
        Integer num2 = num;
        if ((i & 2) != 0) {
            str = preferenceCenterModal.title;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            int i6 = i4 + 39;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str2 = preferenceCenterModal.dismissButtonTitle;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = preferenceCenterModal.confirmButtonTitle;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = preferenceCenterModal.description;
        }
        return preferenceCenterModal.copy(num2, str5, str6, str7, str4);
    }
}
