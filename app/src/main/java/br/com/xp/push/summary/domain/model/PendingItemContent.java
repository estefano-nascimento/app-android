package br.com.xp.push.summary.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0086\b\u0018\u0000 32\u00020\u0001:\u00013BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016Jd\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b!\u0010\u001cJ\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u000fJ\u001d\u0010'\u001a\u00020&2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u001a¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b+\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b,\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b-\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b.\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b/\u0010\u000fR\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b1\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b2\u0010\u0016"}, d2 = {"Lbr/com/xp/push/summary/domain/model/PendingItemContent;", "Landroid/os/Parcelable;", "", "title", "header", "documentType", "url", "rightButtonTitle", "leftButtonTitle", "", "shared", "validateScroll", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Z", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Lbr/com/xp/push/summary/domain/model/PendingItemContent;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getHeader", "getDocumentType", "getUrl", "getRightButtonTitle", "getLeftButtonTitle", "Z", "getShared", "getValidateScroll", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PendingItemContent implements Parcelable {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    public static final String TYPE_HTML = "html";
    public static final String TYPE_JSON = "json";
    public static final String TYPE_PDF = "pdf";
    public static final String TYPE_REDEMPTION = "redemption";
    private final String documentType;
    private final String header;
    private final String leftButtonTitle;
    private final String rightButtonTitle;
    private final boolean shared;
    private final String title;
    private final String url;
    private final boolean validateScroll;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<PendingItemContent> CREATOR = new Creator();

    public PendingItemContent(String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.title = str;
        this.header = str2;
        this.documentType = str3;
        this.url = str4;
        this.rightButtonTitle = str5;
        this.leftButtonTitle = str6;
        this.shared = z;
        this.validateScroll = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PendingItemContent(String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        boolean z3;
        boolean z4;
        if ((i & 16) != 0) {
            int i2 = IsEnabledMessage + 59;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            str7 = "";
        } else {
            str7 = str5;
        }
        String str8 = (i & 32) != 0 ? "" : str6;
        if ((i & 64) != 0) {
            int i3 = 2 % 2;
            z3 = true;
        } else {
            z3 = z;
        }
        if ((i & 128) != 0) {
            int i4 = FlutterError + 59;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            z4 = false;
        } else {
            z4 = z2;
        }
        this(str, str2, str3, str4, str7, str8, z3, z4);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006"}, d2 = {"Lbr/com/xp/push/summary/domain/model/PendingItemContent$Companion;", "", "<init>", "()V", "", "TYPE_PDF", "Ljava/lang/String;", "TYPE_JSON", "TYPE_HTML", "TYPE_REDEMPTION"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.title);
        dest.writeString(this.header);
        dest.writeString(this.documentType);
        dest.writeString(this.url);
        dest.writeString(this.rightButtonTitle);
        dest.writeString(this.leftButtonTitle);
        dest.writeInt(this.shared ? 1 : 0);
        dest.writeInt(this.validateScroll ? 1 : 0);
        int i4 = IsEnabledMessage + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.header;
        String str3 = this.documentType;
        String str4 = this.url;
        String str5 = this.rightButtonTitle;
        String str6 = this.leftButtonTitle;
        boolean z = this.shared;
        boolean z2 = this.validateScroll;
        StringBuilder sb = new StringBuilder("PendingItemContent(title=");
        sb.append(str);
        sb.append(", header=");
        sb.append(str2);
        sb.append(", documentType=");
        sb.append(str3);
        sb.append(", url=");
        sb.append(str4);
        sb.append(", rightButtonTitle=");
        sb.append(str5);
        sb.append(", leftButtonTitle=");
        sb.append(str6);
        sb.append(", shared=");
        sb.append(z);
        sb.append(", validateScroll=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.title.hashCode();
        int iHashCode3 = this.header.hashCode();
        int iHashCode4 = this.documentType.hashCode();
        int iHashCode5 = this.url.hashCode();
        String str = this.rightButtonTitle;
        int iHashCode6 = 0;
        if (str == null) {
            int i4 = IsEnabledMessage + 115;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.leftButtonTitle;
        if (str2 != null) {
            int i6 = FlutterError + 103;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            iHashCode6 = str2.hashCode();
        }
        int iM = (((((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode) * 31) + iHashCode6) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.shared)) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.validateScroll);
        int i8 = IsEnabledMessage + 63;
        FlutterError = i8 % 128;
        if (i8 % 2 == 0) {
            return iM;
        }
        throw null;
    }

    public final boolean getValidateScroll() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.validateScroll;
        int i5 = i3 + 125;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 8 / 0;
        }
        return z;
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.url;
        int i4 = i3 + 115;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 19;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean getShared() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.shared;
        int i5 = i3 + 93;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final String getRightButtonTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.rightButtonTitle;
        }
        throw null;
    }

    public final String getLeftButtonTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.leftButtonTitle;
        int i4 = i3 + 85;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getHeader() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.header;
        int i5 = i3 + 55;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDocumentType() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.documentType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 29;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PendingItemContent)) {
            int i4 = IsEnabledMessage + 9;
            FlutterError = i4 % 128;
            return i4 % 2 != 0;
        }
        PendingItemContent pendingItemContent = (PendingItemContent) other;
        if (!Intrinsics.areEqual(this.title, pendingItemContent.title) || !Intrinsics.areEqual(this.header, pendingItemContent.header)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.documentType, pendingItemContent.documentType)) {
            int i5 = FlutterError + 53;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.url, pendingItemContent.url)) {
            int i7 = IsEnabledMessage + 119;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.rightButtonTitle, pendingItemContent.rightButtonTitle)) {
            int i9 = FlutterError + 41;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.leftButtonTitle, pendingItemContent.leftButtonTitle) || this.shared != pendingItemContent.shared) {
            return false;
        }
        if (this.validateScroll == pendingItemContent.validateScroll) {
            return true;
        }
        int i11 = FlutterError + 115;
        IsEnabledMessage = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    public final PendingItemContent copy(String title, String header, String documentType, String url, String rightButtonTitle, String leftButtonTitle, boolean shared, boolean validateScroll) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(header, "");
        Intrinsics.checkNotNullParameter(documentType, "");
        Intrinsics.checkNotNullParameter(url, "");
        PendingItemContent pendingItemContent = new PendingItemContent(title, header, documentType, url, rightButtonTitle, leftButtonTitle, shared, validateScroll);
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pendingItemContent;
    }

    public final boolean component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.validateScroll;
        int i5 = i3 + 87;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 97 / 0;
        }
        return z;
    }

    public final boolean component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.shared;
        int i5 = i2 + 63;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.leftButtonTitle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.rightButtonTitle;
            int i4 = 81 / 0;
        } else {
            str = this.rightButtonTitle;
        }
        int i5 = i3 + 91;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PendingItemContent> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PendingItemContent[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 97;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            PendingItemContent[] pendingItemContentArrColorUtils = ColorUtils(i);
            if (i4 != 0) {
                int i5 = 59 / 0;
            }
            int i6 = ColorUtilsCompanion + 69;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return pendingItemContentArrColorUtils;
        }

        private static PendingItemContent[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 27;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            PendingItemContent[] pendingItemContentArr = new PendingItemContent[i];
            int i6 = i3 + 75;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return pendingItemContentArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PendingItemContent createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 93;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            PendingItemContent pendingItemContentIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i4 = ColorUtilsCompanion + 125;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 / 0;
            }
            return pendingItemContentIsEnabledMessageCompanion;
        }

        private static PendingItemContent IsEnabledMessageCompanion(Parcel parcel) {
            boolean z;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                int i2 = IsEnabledMessageCompanion + 11;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                z = true;
            } else {
                int i4 = ColorUtilsCompanion + 13;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                z = false;
            }
            return new PendingItemContent(string, string2, string3, string4, string5, string6, z, parcel.readInt() != 0);
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.url;
        int i5 = i3 + 121;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.documentType;
        int i5 = i3 + 87;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 49;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.header;
        int i5 = i2 + 121;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 59;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PendingItemContent copy$default(PendingItemContent pendingItemContent, String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, int i, Object obj) {
        String str7;
        String str8;
        boolean z3;
        int i2 = 2 % 2;
        int i3 = FlutterError + 45;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        String str9 = (i3 % 2 != 0 ? (i & 1) == 0 : (i & 1) == 0) ? str : pendingItemContent.title;
        String str10 = (i & 2) != 0 ? pendingItemContent.header : str2;
        if ((i & 4) != 0) {
            int i5 = i4 + 5;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                str7 = pendingItemContent.documentType;
                int i6 = 78 / 0;
            } else {
                str7 = pendingItemContent.documentType;
            }
        } else {
            str7 = str3;
        }
        if ((i & 8) != 0) {
            int i7 = i4 + 99;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                str8 = pendingItemContent.url;
                int i8 = 1 / 0;
            } else {
                str8 = pendingItemContent.url;
            }
        } else {
            str8 = str4;
        }
        String str11 = (i & 16) != 0 ? pendingItemContent.rightButtonTitle : str5;
        String str12 = (i & 32) != 0 ? pendingItemContent.leftButtonTitle : str6;
        if ((i & 64) != 0) {
            int i9 = FlutterError + 15;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            z3 = pendingItemContent.shared;
        } else {
            z3 = z;
        }
        return pendingItemContent.copy(str9, str10, str7, str8, str11, str12, z3, (i & 128) != 0 ? pendingItemContent.validateScroll : z2);
    }

    static {
        int i = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
