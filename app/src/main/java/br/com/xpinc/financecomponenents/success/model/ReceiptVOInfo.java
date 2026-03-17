package br.com.xpinc.financecomponenents.success.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0012\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nJ\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\r¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\n"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOInfo;", "Landroid/os/Parcelable;", "", "text", "<init>", "(Ljava/lang/String;)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOInfo$Builder;", "builder", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOInfo$Builder;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOInfo;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getText", "Builder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ReceiptVOInfo implements Parcelable {
    public static final Parcelable.Creator<ReceiptVOInfo> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String text;

    public ReceiptVOInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.text = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private ReceiptVOInfo(Builder builder) {
        String text = builder.getText();
        if (text == null) {
            int i = IsEnabledMessageCompanion + 27;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
            text = "";
            int i2 = 2 % 2;
        }
        this(text);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOInfo$Builder;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOInfo;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOInfo;", "", "text", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private String text;

        public final ReceiptVOInfo build() {
            int i = 2 % 2;
            ReceiptVOInfo receiptVOInfo = new ReceiptVOInfo(this, null);
            int i2 = IsEnabledMessage + 93;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return receiptVOInfo;
        }

        public final void setText(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 51;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            this.text = str;
            if (i4 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i5 = i2 + 117;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }

        public final String getText() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 41;
            IsEnabledMessage = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                throw null;
            }
            String str = this.text;
            int i4 = i2 + 31;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        String str = this.text;
        if (i3 != 0) {
            dest.writeString(str);
            return;
        }
        dest.writeString(str);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.text;
        StringBuilder sb = new StringBuilder("ReceiptVOInfo(text=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.text.hashCode();
        int i4 = IsEnabledMessageCompanion + 5;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.text;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 61;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ReceiptVOInfo)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.text, ((ReceiptVOInfo) other).text))) {
            return true;
        }
        int i4 = ColorUtils + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ReceiptVOInfo> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ReceiptVOInfo[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 117;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            ReceiptVOInfo[] receiptVOInfoArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = ColorUtilsCompanion + 49;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return receiptVOInfoArrIsEnabledMessageCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static ReceiptVOInfo[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 87;
            IsEnabledMessageCompanion = i3 % 128;
            ReceiptVOInfo[] receiptVOInfoArr = new ReceiptVOInfo[i];
            if (i3 % 2 == 0) {
                return receiptVOInfoArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ReceiptVOInfo createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 115;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return IsEnabledMessage(parcel);
            }
            IsEnabledMessage(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static ReceiptVOInfo IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            ReceiptVOInfo receiptVOInfo = new ReceiptVOInfo(parcel.readString());
            int i2 = ColorUtilsCompanion + 25;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return receiptVOInfo;
            }
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 41;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final ReceiptVOInfo copy(String text) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(text, "");
        ReceiptVOInfo receiptVOInfo = new ReceiptVOInfo(text);
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 27 / 0;
        }
        return receiptVOInfo;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.text;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ReceiptVOInfo copy$default(ReceiptVOInfo receiptVOInfo, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils;
            int i4 = i3 + 47;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                String str2 = receiptVOInfo.text;
                throw null;
            }
            String str3 = receiptVOInfo.text;
            int i5 = i3 + 17;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str = str3;
        }
        return receiptVOInfo.copy(str);
    }

    public /* synthetic */ ReceiptVOInfo(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    static {
        int i = FlutterError + 105;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
