package br.com.xpinc.financecomponenents.success.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOStatusIcon;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001(B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0012\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J.\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0015J\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0013¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010\u0010"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatus;", "Landroid/os/Parcelable;", "", "title", "description", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon;", "icon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon;)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatus$Builder;", "builder", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatus$Builder;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon;)Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatus;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getDescription", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon;", "getIcon", "Builder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ReceiptVOStatus implements Parcelable {
    public static final Parcelable.Creator<ReceiptVOStatus> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String description;
    private final ReceiptVOStatusIcon icon;
    private final String title;

    public ReceiptVOStatus(String str, String str2, ReceiptVOStatusIcon receiptVOStatusIcon) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(receiptVOStatusIcon, "");
        this.title = str;
        this.description = str2;
        this.icon = receiptVOStatusIcon;
    }

    private ReceiptVOStatus(Builder builder) {
        this(builder.getTitle(), builder.getDescription(), builder.getIcon());
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\u00020\u00078\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000e\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\"\u0010\u0012\u001a\u00020\u00118\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatus$Builder;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatus;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatus;", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "description", "getDescription", "setDescription", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon;", "icon", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon;", "getIcon", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon;", "setIcon", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;
        private String title = "";
        private String description = "";
        private ReceiptVOStatusIcon icon = ReceiptVOStatusIcon.Check.INSTANCE;

        public final ReceiptVOStatus build() {
            int i = 2 % 2;
            ReceiptVOStatus receiptVOStatus = new ReceiptVOStatus(this, null);
            int i2 = ColorUtils + 37;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 85 / 0;
            }
            return receiptVOStatus;
        }

        public final void setTitle(String str) {
            int i = 2 % 2;
            int i2 = ColorUtils + 95;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            this.title = str;
            if (i3 != 0) {
                throw null;
            }
            int i4 = ColorUtils + 41;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }

        public final void setIcon(ReceiptVOStatusIcon receiptVOStatusIcon) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 51;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(receiptVOStatusIcon, "");
            this.icon = receiptVOStatusIcon;
            if (i3 == 0) {
                int i4 = 12 / 0;
            }
        }

        public final void setDescription(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 79;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            this.description = str;
            int i4 = IsEnabledMessage + 11;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 92 / 0;
            }
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtils + 117;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            String str = this.title;
            if (i3 != 0) {
                int i4 = 91 / 0;
            }
            return str;
        }

        public final ReceiptVOStatusIcon getIcon() {
            int i = 2 % 2;
            int i2 = ColorUtils + 19;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            ReceiptVOStatusIcon receiptVOStatusIcon = this.icon;
            int i5 = i3 + 105;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return receiptVOStatusIcon;
            }
            throw null;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 57;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.description;
            int i5 = i3 + 27;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 95 / 0;
            }
            return str;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        String str = this.title;
        if (i3 == 0) {
            dest.writeString(str);
            dest.writeString(this.description);
            dest.writeParcelable(this.icon, flags);
        } else {
            dest.writeString(str);
            dest.writeString(this.description);
            dest.writeParcelable(this.icon, flags);
            int i4 = 53 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        ReceiptVOStatusIcon receiptVOStatusIcon = this.icon;
        StringBuilder sb = new StringBuilder("ReceiptVOStatus(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(receiptVOStatusIcon);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.icon.hashCode();
        int i4 = FlutterError + 81;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 121;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 41;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ReceiptVOStatusIcon getIcon() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ReceiptVOStatusIcon receiptVOStatusIcon = this.icon;
        if (i3 != 0) {
            int i4 = 28 / 0;
        }
        return receiptVOStatusIcon;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.description;
        if (i3 != 0) {
            int i4 = 65 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 109;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof ReceiptVOStatus)) {
            int i3 = FlutterError + 55;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        ReceiptVOStatus receiptVOStatus = (ReceiptVOStatus) other;
        if (Intrinsics.areEqual(this.title, receiptVOStatus.title)) {
            return Intrinsics.areEqual(this.description, receiptVOStatus.description) && !(Intrinsics.areEqual(this.icon, receiptVOStatus.icon) ^ true);
        }
        int i5 = ColorUtilsCompanion + 69;
        FlutterError = i5 % 128;
        return i5 % 2 == 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final ReceiptVOStatus copy(String title, String description, ReceiptVOStatusIcon icon) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(icon, "");
        ReceiptVOStatus receiptVOStatus = new ReceiptVOStatus(title, description, icon);
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return receiptVOStatus;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ReceiptVOStatus> {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ReceiptVOStatus[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 7;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return IsEnabledMessageCompanion(i);
            }
            IsEnabledMessageCompanion(i);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static ReceiptVOStatus[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 123;
            IsEnabledMessageCompanion = i3 % 128;
            ReceiptVOStatus[] receiptVOStatusArr = new ReceiptVOStatus[i];
            if (i3 % 2 == 0) {
                return receiptVOStatusArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ReceiptVOStatus createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 65;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return ColorUtilsCompanion(parcel);
            }
            ColorUtilsCompanion(parcel);
            throw null;
        }

        private static ReceiptVOStatus ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            ReceiptVOStatus receiptVOStatus = new ReceiptVOStatus(parcel.readString(), parcel.readString(), (ReceiptVOStatusIcon) parcel.readParcelable(ReceiptVOStatus.class.getClassLoader()));
            int i2 = IsEnabledMessageCompanion + 51;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return receiptVOStatus;
            }
            throw null;
        }
    }

    public final ReceiptVOStatusIcon component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 105;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 13;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 71;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ReceiptVOStatus copy$default(ReceiptVOStatus receiptVOStatus, String str, String str2, ReceiptVOStatusIcon receiptVOStatusIcon, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = receiptVOStatus.title;
        }
        if ((i & 2) != 0) {
            str2 = receiptVOStatus.description;
        }
        if ((i & 4) != 0) {
            receiptVOStatusIcon = receiptVOStatus.icon;
            int i3 = ColorUtilsCompanion + 9;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        ReceiptVOStatus receiptVOStatusCopy = receiptVOStatus.copy(str, str2, receiptVOStatusIcon);
        int i5 = ColorUtilsCompanion + 59;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return receiptVOStatusCopy;
        }
        throw null;
    }

    public /* synthetic */ ReceiptVOStatus(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    static {
        int i = IsEnabledMessageCompanion + 31;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
