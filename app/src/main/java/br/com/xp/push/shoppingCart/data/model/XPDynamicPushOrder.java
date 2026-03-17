package br.com.xp.push.shoppingCart.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001BA\b\u0007\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u001c\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJH\u0010\u0010\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\u0014\b\u0003\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0014J\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000bJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0012¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u000bR&\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u000f"}, d2 = {"Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushOrder;", "Landroid/os/Parcelable;", "", "header", "title", "summaryTitle", "", PaymentManager.EXTRA_KEY_ADDITIONAL_DATA, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushOrder;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getHeader", "getTitle", "getSummaryTitle", "Ljava/util/List;", "getAdditionalData"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPDynamicPushOrder implements Parcelable {
    public static final Parcelable.Creator<XPDynamicPushOrder> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final List<List<String>> additionalData;
    private final String header;
    private final String summaryTitle;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public XPDynamicPushOrder(@JsonProperty("header") String str, @JsonProperty("title") String str2, @JsonProperty("summaryTitle") String str3, @JsonProperty(PaymentManager.EXTRA_KEY_ADDITIONAL_DATA) List<? extends List<String>> list) {
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.header = str;
        this.title = str2;
        this.summaryTitle = str3;
        this.additionalData = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPDynamicPushOrder(String str, String str2, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 95;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            str = "";
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessage + 55;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 53;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            str2 = "";
        }
        this(str, str2, str3, list);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.header);
        dest.writeString(this.title);
        dest.writeString(this.summaryTitle);
        List<List<String>> list = this.additionalData;
        dest.writeInt(list.size());
        Iterator<List<String>> it = list.iterator();
        while (!(!it.hasNext())) {
            dest.writeStringList(it.next());
            int i4 = ColorUtils + 37;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.header;
        String str2 = this.title;
        String str3 = this.summaryTitle;
        List<List<String>> list = this.additionalData;
        StringBuilder sb = new StringBuilder("XPDynamicPushOrder(header=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", summaryTitle=");
        sb.append(str3);
        sb.append(", additionalData=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c A[PHI: r1 r3
      0x001c: PHI (r1v13 java.lang.String) = (r1v4 java.lang.String), (r1v15 java.lang.String) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]
      0x001c: PHI (r3v12 int) = (r3v0 int), (r3v13 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a A[PHI: r3
      0x001a: PHI (r3v1 int) = (r3v0 int), (r3v13 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.push.shoppingCart.data.model.XPDynamicPushOrder.ColorUtils
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xp.push.shoppingCart.data.model.XPDynamicPushOrder.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L15
            java.lang.String r1 = r5.header
            r3 = 1
            if (r1 != 0) goto L1c
            goto L1a
        L15:
            java.lang.String r1 = r5.header
            r3 = r2
            if (r1 != 0) goto L1c
        L1a:
            r1 = r2
            goto L20
        L1c:
            int r1 = r1.hashCode()
        L20:
            java.lang.String r4 = r5.title
            if (r4 == 0) goto L28
            int r3 = r4.hashCode()
        L28:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            java.lang.String r3 = r5.summaryTitle
            int r3 = r3.hashCode()
            int r1 = r1 + r3
            int r1 = r1 * 31
            java.util.List<java.util.List<java.lang.String>> r3 = r5.additionalData
            int r3 = r3.hashCode()
            int r1 = r1 + r3
            int r3 = br.com.xp.push.shoppingCart.data.model.XPDynamicPushOrder.ColorUtils
            int r3 = r3 + 109
            int r4 = r3 % 128
            br.com.xp.push.shoppingCart.data.model.XPDynamicPushOrder.IsEnabledMessage = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L4a
            r0 = 3
            int r0 = r0 / r2
        L4a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.shoppingCart.data.model.XPDynamicPushOrder.hashCode():int");
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        throw null;
    }

    public final String getSummaryTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.summaryTitle;
        int i4 = i3 + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getHeader() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.header;
        int i5 = i3 + 63;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 43 / 0;
        }
        return str;
    }

    public final List<List<String>> getAdditionalData() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.additionalData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof XPDynamicPushOrder)) {
            return false;
        }
        XPDynamicPushOrder xPDynamicPushOrder = (XPDynamicPushOrder) other;
        if (!Intrinsics.areEqual(this.header, xPDynamicPushOrder.header)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.title, xPDynamicPushOrder.title)) {
            int i2 = ColorUtils + 115;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.summaryTitle, xPDynamicPushOrder.summaryTitle))) {
            return Intrinsics.areEqual(this.additionalData, xPDynamicPushOrder.additionalData);
        }
        int i4 = ColorUtils + 25;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 67;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final XPDynamicPushOrder copy(@JsonProperty("header") String header, @JsonProperty("title") String title, @JsonProperty("summaryTitle") String summaryTitle, @JsonProperty(PaymentManager.EXTRA_KEY_ADDITIONAL_DATA) List<? extends List<String>> additionalData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(summaryTitle, "");
        Intrinsics.checkNotNullParameter(additionalData, "");
        XPDynamicPushOrder xPDynamicPushOrder = new XPDynamicPushOrder(header, title, summaryTitle, additionalData);
        int i2 = IsEnabledMessage + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return xPDynamicPushOrder;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<XPDynamicPushOrder> {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ XPDynamicPushOrder[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 121;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            XPDynamicPushOrder[] xPDynamicPushOrderArrIsEnabledMessage = IsEnabledMessage(i);
            if (i4 == 0) {
                int i5 = 51 / 0;
            }
            return xPDynamicPushOrderArrIsEnabledMessage;
        }

        private static XPDynamicPushOrder[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 21;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            XPDynamicPushOrder[] xPDynamicPushOrderArr = new XPDynamicPushOrder[i];
            int i6 = i3 + 75;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 94 / 0;
            }
            return xPDynamicPushOrderArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ XPDynamicPushOrder createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 47;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                FlutterError(parcel);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            XPDynamicPushOrder xPDynamicPushOrderFlutterError = FlutterError(parcel);
            int i3 = ColorUtils + 117;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 50 / 0;
            }
            return xPDynamicPushOrderFlutterError;
        }

        private static XPDynamicPushOrder FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                int i4 = ColorUtilsCompanion + 29;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                arrayList.add(parcel.createStringArrayList());
            }
            XPDynamicPushOrder xPDynamicPushOrder = new XPDynamicPushOrder(string, string2, string3, arrayList);
            int i6 = ColorUtils + 73;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return xPDynamicPushOrder;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final List<List<String>> component4() {
        List<List<String>> list;
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            list = this.additionalData;
            int i4 = 58 / 0;
        } else {
            list = this.additionalData;
        }
        int i5 = i3 + 99;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.summaryTitle;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 15;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.header;
        int i5 = i2 + 91;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XPDynamicPushOrder copy$default(XPDynamicPushOrder xPDynamicPushOrder, String str, String str2, String str3, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 111;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = xPDynamicPushOrder.header;
        }
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i5 = i4 + 75;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                String str4 = xPDynamicPushOrder.title;
                obj2.hashCode();
                throw null;
            }
            str2 = xPDynamicPushOrder.title;
        }
        if ((i & 4) != 0) {
            str3 = xPDynamicPushOrder.summaryTitle;
        }
        if ((i & 8) != 0) {
            int i6 = ColorUtils + 73;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                List<List<String>> list2 = xPDynamicPushOrder.additionalData;
                throw null;
            }
            list = xPDynamicPushOrder.additionalData;
        }
        return xPDynamicPushOrder.copy(str, str2, str3, list);
    }

    static {
        int i = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
