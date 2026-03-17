package br.com.xp.notificationcenter.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018Jf\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\"\u0010\u001dJ\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u000fJ\u001d\u0010(\u001a\u00020'2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001b¢\u0006\u0004\b(\u0010)R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010*\u001a\u0004\b,\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b-\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b.\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b/\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b0\u0010\u000fR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b2\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00103\u001a\u0004\b4\u0010\u0018"}, d2 = {"Lbr/com/xp/notificationcenter/domain/model/XPNotificationContent;", "Landroid/os/Parcelable;", "", "title", "header", "url", "documentType", "rightButtonTitle", "leftButtonTitle", "", "shared", "validateScroll", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Ljava/lang/Boolean;", "component8", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)Lbr/com/xp/notificationcenter/domain/model/XPNotificationContent;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getHeader", "getUrl", "getDocumentType", "getRightButtonTitle", "getLeftButtonTitle", "Ljava/lang/Boolean;", "getShared", "Z", "getValidateScroll"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPNotificationContent implements Parcelable {
    public static final Parcelable.Creator<XPNotificationContent> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final String documentType;
    private final String header;
    private final String leftButtonTitle;
    private final String rightButtonTitle;
    private final Boolean shared;
    private final String title;
    private final String url;
    private final boolean validateScroll;

    public XPNotificationContent(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.title = str;
        this.header = str2;
        this.url = str3;
        this.documentType = str4;
        this.rightButtonTitle = str5;
        this.leftButtonTitle = str6;
        this.shared = bool;
        this.validateScroll = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPNotificationContent(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        boolean z2;
        String str8 = (i & 16) != 0 ? "" : str5;
        if ((i & 32) != 0) {
            int i2 = FlutterError + 33;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str7 = "";
        } else {
            str7 = str6;
        }
        Boolean bool2 = (i & 64) != 0 ? Boolean.TRUE : bool;
        if ((i & 128) != 0) {
            int i5 = IsEnabledMessageCompanion + 69;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            z2 = false;
        } else {
            z2 = z;
        }
        this(str, str2, str3, str4, str8, str7, bool2, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.os.Parcel, java.lang.Object] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.title);
        dest.writeString(this.header);
        dest.writeString(this.url);
        dest.writeString(this.documentType);
        dest.writeString(this.rightButtonTitle);
        dest.writeString(this.leftButtonTitle);
        Boolean bool = this.shared;
        ?? r1 = 1;
        if (bool == null) {
            int i4 = FlutterError + 103;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                r1 = 0;
            }
        } else {
            dest.writeInt(1);
            boolean zBooleanValue = bool.booleanValue();
            int i5 = FlutterError + 25;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            r1 = zBooleanValue;
        }
        dest.writeInt(r1);
        int i7 = FlutterError + 125;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        dest.writeInt(this.validateScroll ? 1 : 0);
        if (i8 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.header;
        String str3 = this.url;
        String str4 = this.documentType;
        String str5 = this.rightButtonTitle;
        String str6 = this.leftButtonTitle;
        Boolean bool = this.shared;
        boolean z = this.validateScroll;
        StringBuilder sb = new StringBuilder("XPNotificationContent(title=");
        sb.append(str);
        sb.append(", header=");
        sb.append(str2);
        sb.append(", url=");
        sb.append(str3);
        sb.append(", documentType=");
        sb.append(str4);
        sb.append(", rightButtonTitle=");
        sb.append(str5);
        sb.append(", leftButtonTitle=");
        sb.append(str6);
        sb.append(", shared=");
        sb.append(bool);
        sb.append(", validateScroll=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 71 / 0;
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0055 A[PHI: r1 r3 r4 r5 r6 r7
      0x0055: PHI (r1v22 int) = (r1v5 int), (r1v24 int) binds: [B:8:0x0048, B:5:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r3v4 int) = (r3v1 int), (r3v6 int) binds: [B:8:0x0048, B:5:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r4v4 int) = (r4v1 int), (r4v6 int) binds: [B:8:0x0048, B:5:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r5v4 int) = (r5v1 int), (r5v6 int) binds: [B:8:0x0048, B:5:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r6v6 java.lang.String) = (r6v0 java.lang.String), (r6v8 java.lang.String) binds: [B:8:0x0048, B:5:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r7v8 int) = (r7v0 int), (r7v9 int) binds: [B:8:0x0048, B:5:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004a A[PHI: r1 r3 r4 r5 r7
      0x004a: PHI (r1v6 int) = (r1v5 int), (r1v24 int) binds: [B:8:0x0048, B:5:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x004a: PHI (r3v2 int) = (r3v1 int), (r3v6 int) binds: [B:8:0x0048, B:5:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x004a: PHI (r4v2 int) = (r4v1 int), (r4v6 int) binds: [B:8:0x0048, B:5:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x004a: PHI (r5v2 int) = (r5v1 int), (r5v6 int) binds: [B:8:0x0048, B:5:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x004a: PHI (r7v1 int) = (r7v0 int), (r7v9 int) binds: [B:8:0x0048, B:5:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.notificationcenter.domain.model.XPNotificationContent.FlutterError
            int r1 = r1 + 21
            int r2 = r1 % 128
            br.com.xp.notificationcenter.domain.model.XPNotificationContent.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L2d
            java.lang.String r1 = r10.title
            int r1 = r1.hashCode()
            java.lang.String r3 = r10.header
            int r3 = r3.hashCode()
            java.lang.String r4 = r10.url
            int r4 = r4.hashCode()
            java.lang.String r5 = r10.documentType
            int r5 = r5.hashCode()
            java.lang.String r6 = r10.rightButtonTitle
            r7 = 1
            if (r6 != 0) goto L55
            goto L4a
        L2d:
            java.lang.String r1 = r10.title
            int r1 = r1.hashCode()
            java.lang.String r3 = r10.header
            int r3 = r3.hashCode()
            java.lang.String r4 = r10.url
            int r4 = r4.hashCode()
            java.lang.String r5 = r10.documentType
            int r5 = r5.hashCode()
            java.lang.String r6 = r10.rightButtonTitle
            r7 = r2
            if (r6 != 0) goto L55
        L4a:
            int r6 = br.com.xp.notificationcenter.domain.model.XPNotificationContent.FlutterError
            int r6 = r6 + 63
            int r8 = r6 % 128
            br.com.xp.notificationcenter.domain.model.XPNotificationContent.IsEnabledMessageCompanion = r8
            int r6 = r6 % r0
            r6 = r2
            goto L59
        L55:
            int r6 = r6.hashCode()
        L59:
            java.lang.String r8 = r10.leftButtonTitle
            if (r8 != 0) goto L5e
            goto L62
        L5e:
            int r2 = r8.hashCode()
        L62:
            java.lang.Boolean r8 = r10.shared
            if (r8 == 0) goto L73
            int r7 = br.com.xp.notificationcenter.domain.model.XPNotificationContent.FlutterError
            int r7 = r7 + 15
            int r9 = r7 % 128
            br.com.xp.notificationcenter.domain.model.XPNotificationContent.IsEnabledMessageCompanion = r9
            int r7 = r7 % r0
            int r7 = r8.hashCode()
        L73:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r5
            int r1 = r1 * 31
            int r1 = r1 + r6
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r1 = r1 * 31
            int r1 = r1 + r7
            int r1 = r1 * 31
            boolean r0 = r10.validateScroll
            int r0 = kotlin.UByte$$ExternalSyntheticBackport0.m(r0)
            int r1 = r1 + r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.notificationcenter.domain.model.XPNotificationContent.hashCode():int");
    }

    public final boolean getValidateScroll() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.validateScroll;
        int i5 = i3 + 29;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getUrl() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 81;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.url;
            int i4 = 30 / 0;
        } else {
            str = this.url;
        }
        int i5 = i2 + 33;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Boolean getShared() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Boolean bool = this.shared;
        int i5 = i3 + 1;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String getRightButtonTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.rightButtonTitle;
        }
        throw null;
    }

    public final String getLeftButtonTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 107;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.leftButtonTitle;
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getHeader() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.header;
        }
        throw null;
    }

    public final String getDocumentType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 21;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.documentType;
        int i5 = i2 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 31;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof XPNotificationContent)) {
            int i3 = FlutterError + 125;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        XPNotificationContent xPNotificationContent = (XPNotificationContent) other;
        if (!Intrinsics.areEqual(this.title, xPNotificationContent.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.header, xPNotificationContent.header)) {
            int i5 = FlutterError + 33;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.url, xPNotificationContent.url)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.documentType, xPNotificationContent.documentType)) {
            int i7 = IsEnabledMessageCompanion + 55;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.rightButtonTitle, xPNotificationContent.rightButtonTitle) || !Intrinsics.areEqual(this.leftButtonTitle, xPNotificationContent.leftButtonTitle)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.shared, xPNotificationContent.shared)) {
            int i9 = IsEnabledMessageCompanion + 105;
            FlutterError = i9 % 128;
            return i9 % 2 == 0;
        }
        if (this.validateScroll == xPNotificationContent.validateScroll) {
            return true;
        }
        int i10 = FlutterError + 7;
        IsEnabledMessageCompanion = i10 % 128;
        return i10 % 2 != 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 5;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 35;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        throw null;
    }

    public final XPNotificationContent copy(String title, String header, String url, String documentType, String rightButtonTitle, String leftButtonTitle, Boolean shared, boolean validateScroll) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(header, "");
        Intrinsics.checkNotNullParameter(url, "");
        Intrinsics.checkNotNullParameter(documentType, "");
        XPNotificationContent xPNotificationContent = new XPNotificationContent(title, header, url, documentType, rightButtonTitle, leftButtonTitle, shared, validateScroll);
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return xPNotificationContent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component8() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.validateScroll;
        int i5 = i2 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final Boolean component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Boolean bool = this.shared;
        int i5 = i3 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 7;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.leftButtonTitle;
        int i5 = i2 + 91;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 27 / 0;
        }
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.rightButtonTitle;
        if (i3 == 0) {
            int i4 = 60 / 0;
        }
        return str;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<XPNotificationContent> {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ XPNotificationContent[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 47;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            XPNotificationContent[] xPNotificationContentArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = ColorUtilsCompanion + 83;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return xPNotificationContentArrIsEnabledMessageCompanion;
            }
            throw null;
        }

        private static XPNotificationContent[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 7;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            XPNotificationContent[] xPNotificationContentArr = new XPNotificationContent[i];
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i5 = i4 + 55;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 51 / 0;
            }
            return xPNotificationContentArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ XPNotificationContent createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 3;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            XPNotificationContent xPNotificationContentIsEnabledMessage = IsEnabledMessage(parcel);
            int i4 = ColorUtilsCompanion + 97;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return xPNotificationContentIsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static br.com.xp.notificationcenter.domain.model.XPNotificationContent IsEnabledMessage(android.os.Parcel r11) {
            /*
                r0 = 2
                int r1 = r0 % r0
                java.lang.String r1 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
                java.lang.String r3 = r11.readString()
                java.lang.String r4 = r11.readString()
                java.lang.String r5 = r11.readString()
                java.lang.String r6 = r11.readString()
                java.lang.String r7 = r11.readString()
                java.lang.String r8 = r11.readString()
                int r1 = r11.readInt()
                r2 = 1
                r9 = 0
                if (r1 != 0) goto L38
                int r1 = br.com.xp.notificationcenter.domain.model.XPNotificationContent.Creator.ColorUtils
                int r1 = r1 + 85
                int r10 = r1 % 128
                br.com.xp.notificationcenter.domain.model.XPNotificationContent.Creator.ColorUtilsCompanion = r10
                int r1 = r1 % r0
                if (r1 == 0) goto L36
                r1 = 18
                int r1 = r1 / r9
            L36:
                r1 = 0
                goto L51
            L38:
                int r1 = r11.readInt()
                if (r1 == 0) goto L4c
                int r1 = br.com.xp.notificationcenter.domain.model.XPNotificationContent.Creator.ColorUtils
                int r1 = r1 + 43
                int r10 = r1 % 128
                br.com.xp.notificationcenter.domain.model.XPNotificationContent.Creator.ColorUtilsCompanion = r10
                int r1 = r1 % r0
                if (r1 == 0) goto L4a
                goto L4c
            L4a:
                r1 = r2
                goto L4d
            L4c:
                r1 = r9
            L4d:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            L51:
                int r11 = r11.readInt()
                if (r11 == 0) goto L62
                int r11 = br.com.xp.notificationcenter.domain.model.XPNotificationContent.Creator.ColorUtilsCompanion
                int r11 = r11 + 69
                int r9 = r11 % 128
                br.com.xp.notificationcenter.domain.model.XPNotificationContent.Creator.ColorUtils = r9
                int r11 = r11 % r0
                r10 = r2
                goto L63
            L62:
                r10 = r9
            L63:
                br.com.xp.notificationcenter.domain.model.XPNotificationContent r11 = new br.com.xp.notificationcenter.domain.model.XPNotificationContent
                r2 = r11
                r9 = r1
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.notificationcenter.domain.model.XPNotificationContent.Creator.IsEnabledMessage(android.os.Parcel):br.com.xp.notificationcenter.domain.model.XPNotificationContent");
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.documentType;
        if (i3 == 0) {
            int i4 = 21 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.url;
        if (i3 == 0) {
            int i4 = 99 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.header;
        int i5 = i2 + 31;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 62 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 101;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ XPNotificationContent copy$default(XPNotificationContent xPNotificationContent, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, boolean z, int i, Object obj) {
        String str7;
        String str8;
        String str9;
        int i2 = 2 % 2;
        String str10 = (i & 1) != 0 ? xPNotificationContent.title : str;
        if ((i & 2) != 0) {
            int i3 = FlutterError + 25;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str7 = xPNotificationContent.header;
        } else {
            str7 = str2;
        }
        if ((i & 4) != 0) {
            int i5 = FlutterError + 101;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                String str11 = xPNotificationContent.url;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str8 = xPNotificationContent.url;
        } else {
            str8 = str3;
        }
        if ((i & 8) != 0) {
            str9 = xPNotificationContent.documentType;
            int i6 = FlutterError + 35;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else {
            str9 = str4;
        }
        return xPNotificationContent.copy(str10, str7, str8, str9, (i & 16) != 0 ? xPNotificationContent.rightButtonTitle : str5, (i & 32) != 0 ? xPNotificationContent.leftButtonTitle : str6, (i & 64) != 0 ? xPNotificationContent.shared : bool, (i & 128) != 0 ? xPNotificationContent.validateScroll : z);
    }

    static {
        int i = ColorUtilsCompanion + 85;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
