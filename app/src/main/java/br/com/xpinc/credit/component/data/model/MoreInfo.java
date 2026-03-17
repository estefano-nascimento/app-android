package br.com.xpinc.credit.component.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\nJ\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\n"}, d2 = {"Lbr/com/xpinc/credit/component/data/model/MoreInfo;", "Landroid/os/Parcelable;", "", "linkTitle", "title", "info", "callToAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/component/data/model/MoreInfo;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getLinkTitle", "getTitle", "getInfo", "getCallToAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MoreInfo implements Parcelable {
    public static final Parcelable.Creator<MoreInfo> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String callToAction;
    private final String info;
    private final String linkTitle;
    private final String title;

    public MoreInfo(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.linkTitle = str;
        this.title = str2;
        this.info = str3;
        this.callToAction = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.linkTitle);
        dest.writeString(this.title);
        dest.writeString(this.info);
        dest.writeString(this.callToAction);
        int i4 = IsEnabledMessage + 81;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.linkTitle;
        String str2 = this.title;
        String str3 = this.info;
        String str4 = this.callToAction;
        StringBuilder sb = new StringBuilder("MoreInfo(linkTitle=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", info=");
        sb.append(str3);
        sb.append(", callToAction=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.linkTitle.hashCode() * 31) + this.title.hashCode()) * 31) + this.info.hashCode()) * 31) + this.callToAction.hashCode();
        int i4 = IsEnabledMessage + 65;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 89;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getLinkTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.linkTitle;
        int i4 = i3 + 87;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getInfo() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.info;
        int i5 = i2 + 121;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 13 / 0;
        }
        return str;
    }

    public final String getCallToAction() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 71;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.callToAction;
        int i4 = i2 + 79;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 47 / 0;
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r7 instanceof br.com.xpinc.credit.component.data.model.MoreInfo) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        r1 = r1 + 23;
        br.com.xpinc.credit.component.data.model.MoreInfo.FlutterError = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if ((r1 % 2) == 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        r7 = (br.com.xpinc.credit.component.data.model.MoreInfo) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.linkTitle, r7.linkTitle) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        r7 = br.com.xpinc.credit.component.data.model.MoreInfo.IsEnabledMessage + 109;
        r1 = r7 % 128;
        br.com.xpinc.credit.component.data.model.MoreInfo.FlutterError = r1;
        r7 = r7 % 2;
        r1 = r1 + 39;
        br.com.xpinc.credit.component.data.model.MoreInfo.IsEnabledMessage = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if ((r1 % 2) != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        r7 = 51 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.title, r7.title) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r6.info, r7.info)) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0067, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.callToAction, r7.callToAction) != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0072, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0073, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r3 = r3 + 101;
        br.com.xpinc.credit.component.data.model.MoreInfo.IsEnabledMessage = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.component.data.model.MoreInfo.IsEnabledMessage
            int r2 = r1 + 91
            int r3 = r2 % 128
            br.com.xpinc.credit.component.data.model.MoreInfo.FlutterError = r3
            int r2 = r2 % r0
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L16
            r2 = 91
            int r2 = r2 / r5
            if (r6 != r7) goto L20
            goto L18
        L16:
            if (r6 != r7) goto L20
        L18:
            int r3 = r3 + 101
            int r7 = r3 % 128
            br.com.xpinc.credit.component.data.model.MoreInfo.IsEnabledMessage = r7
            int r3 = r3 % r0
            return r4
        L20:
            boolean r2 = r7 instanceof br.com.xpinc.credit.component.data.model.MoreInfo
            if (r2 != 0) goto L2f
            int r1 = r1 + 23
            int r7 = r1 % 128
            br.com.xpinc.credit.component.data.model.MoreInfo.FlutterError = r7
            int r1 = r1 % r0
            if (r1 == 0) goto L2e
            return r4
        L2e:
            return r5
        L2f:
            br.com.xpinc.credit.component.data.model.MoreInfo r7 = (br.com.xpinc.credit.component.data.model.MoreInfo) r7
            java.lang.String r1 = r6.linkTitle
            java.lang.String r2 = r7.linkTitle
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L51
            int r7 = br.com.xpinc.credit.component.data.model.MoreInfo.IsEnabledMessage
            int r7 = r7 + 109
            int r1 = r7 % 128
            br.com.xpinc.credit.component.data.model.MoreInfo.FlutterError = r1
            int r7 = r7 % r0
            int r1 = r1 + 39
            int r7 = r1 % 128
            br.com.xpinc.credit.component.data.model.MoreInfo.IsEnabledMessage = r7
            int r1 = r1 % r0
            if (r1 != 0) goto L50
            r7 = 51
            int r7 = r7 / r5
        L50:
            return r5
        L51:
            java.lang.String r0 = r6.title
            java.lang.String r1 = r7.title
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L5c
            return r5
        L5c:
            java.lang.String r0 = r6.info
            java.lang.String r1 = r7.info
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r0 = r0 ^ r4
            if (r0 == 0) goto L68
            return r5
        L68:
            java.lang.String r0 = r6.callToAction
            java.lang.String r7 = r7.callToAction
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r7 != 0) goto L73
            return r5
        L73:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.component.data.model.MoreInfo.equals(java.lang.Object):boolean");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 63;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final MoreInfo copy(String linkTitle, String title, String info, String callToAction) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(linkTitle, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(info, "");
        Intrinsics.checkNotNullParameter(callToAction, "");
        MoreInfo moreInfo = new MoreInfo(linkTitle, title, info, callToAction);
        int i2 = IsEnabledMessage + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return moreInfo;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MoreInfo> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ MoreInfo[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 107;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            MoreInfo[] moreInfoArrIsEnabledMessage = IsEnabledMessage(i);
            if (i4 != 0) {
                int i5 = 29 / 0;
            }
            return moreInfoArrIsEnabledMessage;
        }

        private static MoreInfo[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i3 % 128;
            MoreInfo[] moreInfoArr = new MoreInfo[i];
            if (i3 % 2 != 0) {
                int i4 = 55 / 0;
            }
            return moreInfoArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ MoreInfo createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            MoreInfo moreInfoColorUtilsCompanion = ColorUtilsCompanion(parcel);
            int i4 = ColorUtilsCompanion + 77;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return moreInfoColorUtilsCompanion;
            }
            throw null;
        }

        private static MoreInfo ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            MoreInfo moreInfo = new MoreInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            int i2 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return moreInfo;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 45;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.callToAction;
            int i4 = 81 / 0;
        } else {
            str = this.callToAction;
        }
        int i5 = i2 + 75;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.info;
        int i5 = i2 + 67;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 73;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.linkTitle;
        int i4 = i3 + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 50 / 0;
        }
        return str;
    }

    public static /* synthetic */ MoreInfo copy$default(MoreInfo moreInfo, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 95;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str = moreInfo.linkTitle;
        }
        if ((i & 2) != 0) {
            str2 = moreInfo.title;
        }
        if ((i & 4) != 0) {
            str3 = moreInfo.info;
        }
        if ((i & 8) != 0) {
            str4 = moreInfo.callToAction;
            int i8 = IsEnabledMessage + 3;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
        }
        return moreInfo.copy(str, str2, str3, str4);
    }

    static {
        int i = ColorUtils + 31;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 48 / 0;
        }
    }
}
