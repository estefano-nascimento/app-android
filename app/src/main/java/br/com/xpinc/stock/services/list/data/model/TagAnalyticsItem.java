package br.com.xpinc.stock.services.list.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/model/TagAnalyticsItem;", "Landroid/os/Parcelable;", "", "value", Constants.KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/services/list/data/model/TagAnalyticsItem;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getValue", "getKey"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TagAnalyticsItem implements Parcelable {
    public static final Parcelable.Creator<TagAnalyticsItem> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String key;
    private final String value;

    public TagAnalyticsItem(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.value = str;
        this.key = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 != 0) {
            dest.writeString(this.value);
            dest.writeString(this.key);
            int i4 = 0 / 0;
        } else {
            dest.writeString(this.value);
            dest.writeString(this.key);
        }
        int i5 = ColorUtils + 113;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.value;
        String str2 = this.key;
        StringBuilder sb = new StringBuilder("TagAnalyticsItem(value=");
        sb.append(str);
        sb.append(", key=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (this.value.hashCode() >> 70) - this.key.hashCode() : (this.value.hashCode() * 31) + this.key.hashCode();
        int i3 = IsEnabledMessage + 43;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.value;
        if (i3 != 0) {
            int i4 = 76 / 0;
        }
        return str;
    }

    public final String getKey() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.key;
            int i4 = 37 / 0;
        } else {
            str = this.key;
        }
        int i5 = i3 + 99;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        if ((r7 instanceof br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
    
        r1 = r1 + 37;
        br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem.IsEnabledMessage = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        r7 = (br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.value, r7.value) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        r7 = br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem.IsEnabledMessage + 71;
        br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem.ColorUtils = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        if ((r7 % 2) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0051, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.key, r7.key) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r3 = r3 + 65;
        br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem.ColorUtils = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if ((r3 % 2) != 0) goto L11;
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
            int r1 = br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem.ColorUtils
            int r2 = r1 + 79
            int r3 = r2 % 128
            br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem.IsEnabledMessage = r3
            int r2 = r2 % r0
            r4 = 1
            r5 = 0
            if (r2 != 0) goto L16
            r2 = 86
            int r2 = r2 / r5
            if (r6 != r7) goto L24
            goto L18
        L16:
            if (r6 != r7) goto L24
        L18:
            int r3 = r3 + 65
            int r7 = r3 % 128
            br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem.ColorUtils = r7
            int r3 = r3 % r0
            if (r3 != 0) goto L22
            return r4
        L22:
            r7 = 0
            throw r7
        L24:
            boolean r2 = r7 instanceof br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem
            if (r2 != 0) goto L30
            int r1 = r1 + 37
            int r7 = r1 % 128
            br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem.IsEnabledMessage = r7
            int r1 = r1 % r0
            return r5
        L30:
            br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem r7 = (br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem) r7
            java.lang.String r1 = r6.value
            java.lang.String r2 = r7.value
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L49
            int r7 = br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem.IsEnabledMessage
            int r7 = r7 + 71
            int r1 = r7 % 128
            br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem.ColorUtils = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L48
            return r4
        L48:
            return r5
        L49:
            java.lang.String r0 = r6.key
            java.lang.String r7 = r7.key
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r7 != 0) goto L54
            return r5
        L54:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem.equals(java.lang.Object):boolean");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<TagAnalyticsItem> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TagAnalyticsItem[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 43;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            TagAnalyticsItem[] tagAnalyticsItemArrColorUtils = ColorUtils(i);
            int i5 = IsEnabledMessageCompanion + 123;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 21 / 0;
            }
            return tagAnalyticsItemArrColorUtils;
        }

        private static TagAnalyticsItem[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 81;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            TagAnalyticsItem[] tagAnalyticsItemArr = new TagAnalyticsItem[i];
            int i6 = i4 + 125;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return tagAnalyticsItemArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TagAnalyticsItem createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 71;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            TagAnalyticsItem tagAnalyticsItemIsEnabledMessage = IsEnabledMessage(parcel);
            int i4 = IsEnabledMessageCompanion + 91;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return tagAnalyticsItemIsEnabledMessage;
        }

        private static TagAnalyticsItem IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            TagAnalyticsItem tagAnalyticsItem = new TagAnalyticsItem(parcel.readString(), parcel.readString());
            int i2 = ColorUtils + 27;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return tagAnalyticsItem;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 107;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TagAnalyticsItem copy(String value, String key) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(value, "");
        Intrinsics.checkNotNullParameter(key, "");
        TagAnalyticsItem tagAnalyticsItem = new TagAnalyticsItem(value, key);
        int i2 = ColorUtils + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return tagAnalyticsItem;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.key;
        int i5 = i2 + 105;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 49;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 73 / 0;
        }
        return str;
    }

    public static /* synthetic */ TagAnalyticsItem copy$default(TagAnalyticsItem tagAnalyticsItem, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 11;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                String str3 = tagAnalyticsItem.value;
                throw null;
            }
            str = tagAnalyticsItem.value;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtils + 55;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                String str4 = tagAnalyticsItem.key;
                obj2.hashCode();
                throw null;
            }
            str2 = tagAnalyticsItem.key;
        }
        return tagAnalyticsItem.copy(str, str2);
    }

    static {
        int i = FlutterError + 45;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
