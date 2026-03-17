package br.com.xpinc.financecomponenents.success.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.dynatrace.android.agent.Global;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\"B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0012\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ$\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0011J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bJ\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/Receipt;", "Landroid/os/Parcelable;", "", "label", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/financecomponenents/success/model/Receipt$Builder;", "builder", "(Lbr/com/xpinc/financecomponenents/success/model/Receipt$Builder;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/financecomponenents/success/model/Receipt;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getLabel", "getValue", "Builder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Receipt implements Parcelable {
    public static final Parcelable.Creator<Receipt> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String label;
    private final String value;

    public Receipt(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.label = str;
        this.value = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private Receipt(Builder builder) {
        String label = builder.getLabel();
        String value = builder.getValue();
        if (value == null) {
            int i = FlutterError + 25;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
            int i2 = 2 % 2;
            value = Global.HYPHEN;
        }
        this(label, value);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\u00020\u00078\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\r"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/Receipt$Builder;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/success/model/Receipt;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lbr/com/xpinc/financecomponenents/success/model/Receipt;", "", "label", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "value", "getValue", "setValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private String label = "";
        private String value;

        public final Receipt build() {
            int i = 2 % 2;
            Receipt receipt = new Receipt(this, (DefaultConstructorMarker) null);
            int i2 = IsEnabledMessageCompanion + 27;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return receipt;
        }

        public final void setValue(String str) {
            int i = 2 % 2;
            int i2 = ColorUtils + 37;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            this.value = str;
            int i5 = i3 + 15;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 33 / 0;
            }
        }

        public final void setLabel(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 103;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            this.label = str;
            if (i3 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = ColorUtils + 111;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 35;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            String str = this.value;
            int i4 = i2 + 93;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final String getLabel() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 51;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                str = this.label;
                int i4 = 39 / 0;
            } else {
                str = this.label;
            }
            int i5 = i2 + 35;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 != 0) {
            dest.writeString(this.label);
            dest.writeString(this.value);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        dest.writeString(this.label);
        dest.writeString(this.value);
        int i4 = FlutterError + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 42 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        String str2 = this.value;
        StringBuilder sb = new StringBuilder("Receipt(label=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.label.hashCode() * 31) + this.value.hashCode();
        int i4 = ColorUtils + 123;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.value;
        int i4 = i3 + 19;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.label;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 3;
            ColorUtils = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!(!(other instanceof Receipt))) {
            Receipt receipt = (Receipt) other;
            return Intrinsics.areEqual(this.label, receipt.label) && Intrinsics.areEqual(this.value, receipt.value);
        }
        int i6 = i3 + 103;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Receipt> {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Receipt[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 31;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                IsEnabledMessage(i);
                throw null;
            }
            Receipt[] receiptArrIsEnabledMessage = IsEnabledMessage(i);
            int i4 = ColorUtilsCompanion + 27;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return receiptArrIsEnabledMessage;
        }

        private static Receipt[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 81;
            ColorUtilsCompanion = i3 % 128;
            Receipt[] receiptArr = new Receipt[i];
            if (i3 % 2 == 0) {
                return receiptArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Receipt createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 37;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Receipt receiptIsEnabledMessage = IsEnabledMessage(parcel);
            int i4 = ColorUtilsCompanion + 13;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 67 / 0;
            }
            return receiptIsEnabledMessage;
        }

        private static Receipt IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            Receipt receipt = new Receipt(parcel.readString(), parcel.readString());
            int i2 = ColorUtilsCompanion + 57;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return receipt;
            }
            throw null;
        }
    }

    public final Receipt copy(String label, String value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(value, "");
        Receipt receipt = new Receipt(label, value);
        int i2 = ColorUtils + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return receipt;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.value;
        if (i3 == 0) {
            int i4 = 19 / 0;
        }
        return str;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            str = this.label;
            int i4 = 99 / 0;
        } else {
            str = this.label;
        }
        int i5 = i3 + 33;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ Receipt copy$default(Receipt receipt, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 117;
            int i4 = i3 % 128;
            FlutterError = i4;
            if (i3 % 2 != 0) {
                str = receipt.label;
                int i5 = 67 / 0;
            } else {
                str = receipt.label;
            }
            int i6 = i4 + 35;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 2) != 0) {
            str2 = receipt.value;
        }
        return receipt.copy(str, str2);
    }

    public /* synthetic */ Receipt(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    static {
        int i = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 26 / 0;
        }
    }
}
