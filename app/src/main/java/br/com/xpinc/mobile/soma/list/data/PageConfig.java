package br.com.xpinc.mobile.soma.list.data;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\fJ\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0014"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/data/PageConfig;", "Landroid/os/Parcelable;", "", "pageCount", "offset", "limit", "pageSize", "", "forwardUri", "<init>", "(IIIILjava/lang/String;)V", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getPageCount", "getOffset", "getLimit", "getPageSize", "Ljava/lang/String;", "getForwardUri"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PageConfig implements Parcelable {
    public static final Parcelable.Creator<PageConfig> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String forwardUri;
    private final int limit;
    private final int offset;
    private final int pageCount;
    private final int pageSize;

    public PageConfig(int i, int i2, int i3, int i4, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.pageCount = i;
        this.offset = i2;
        this.limit = i3;
        this.pageSize = i4;
        this.forwardUri = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.writeInt(this.pageCount);
        p0.writeInt(this.offset);
        p0.writeInt(this.limit);
        p0.writeInt(this.pageSize);
        p0.writeString(this.forwardUri);
        int i4 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.pageCount;
        int i3 = this.offset;
        int i4 = this.limit;
        int i5 = this.pageSize;
        String str = this.forwardUri;
        StringBuilder sb = new StringBuilder("PageConfig(pageCount=");
        sb.append(i2);
        sb.append(", offset=");
        sb.append(i3);
        sb.append(", limit=");
        sb.append(i4);
        sb.append(", pageSize=");
        sb.append(i5);
        sb.append(", forwardUri=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i6 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 74 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.pageCount * 31) + this.offset) * 31) + this.limit) * 31) + this.pageSize) * 31) + this.forwardUri.hashCode();
        int i4 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getPageSize() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.pageSize;
        int i6 = i2 + 93;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getPageCount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.pageCount;
        int i5 = i3 + 69;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PageConfig> {
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PageConfig[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 75;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            PageConfig[] pageConfigArrFlutterError = FlutterError(i);
            int i5 = ColorUtils + 63;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return pageConfigArrFlutterError;
        }

        private static PageConfig[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 67;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            PageConfig[] pageConfigArr = new PageConfig[i];
            int i6 = i4 + 83;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return pageConfigArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PageConfig createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 111;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            PageConfig pageConfigIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i4 = ColorUtils + 15;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return pageConfigIsEnabledMessageCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static PageConfig IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            PageConfig pageConfig = new PageConfig(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString());
            int i2 = FlutterError + 117;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 68 / 0;
            }
            return pageConfig;
        }
    }

    public final int getOffset() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.offset;
        int i6 = i3 + 65;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final int getLimit() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.limit;
        int i5 = i3 + 5;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 95 / 0;
        }
        return i4;
    }

    public final String getForwardUri() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.forwardUri;
        int i4 = i3 + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = ColorUtilsCompanion + 39;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(p0 instanceof PageConfig)) {
            int i3 = IsEnabledMessage + 59;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        PageConfig pageConfig = (PageConfig) p0;
        if (this.pageCount != pageConfig.pageCount) {
            int i5 = ColorUtilsCompanion + 23;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return false;
            }
            throw null;
        }
        if (this.offset != pageConfig.offset) {
            int i6 = IsEnabledMessage;
            int i7 = i6 + 1;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = i6 + 111;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (this.limit != pageConfig.limit) {
            int i11 = IsEnabledMessage + 71;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (this.pageSize != pageConfig.pageSize) {
            return false;
        }
        if (Intrinsics.areEqual(this.forwardUri, pageConfig.forwardUri)) {
            return true;
        }
        int i13 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i13 % 128;
        return i13 % 2 != 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 31;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 67;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 43;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
