package br.com.xpinc.financecomponenents.success.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adobe.marketing.mobile.services.ui.alert.views.AlertTestTags;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0001%B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0012\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ.\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b$\u0010\f"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOText;", "Landroid/os/Parcelable;", "", "title", "header", "footer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOText$Builder;", "builder", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOText$Builder;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOText;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getHeader", "getFooter", "Builder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ReceiptVOText implements Parcelable {
    public static final Parcelable.Creator<ReceiptVOText> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String footer;
    private final String header;
    private final String title;

    public ReceiptVOText(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.title = str;
        this.header = str2;
        this.footer = str3;
    }

    private ReceiptVOText(Builder builder) {
        this(builder.getTitleText(), builder.getHeaderText(), builder.getFooterText());
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\u00020\u00078\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000e\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\"\u0010\u0011\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\r"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOText$Builder;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOText;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOText;", "", AlertTestTags.TITLE_TEXT, "Ljava/lang/String;", "getTitleText", "()Ljava/lang/String;", "setTitleText", "(Ljava/lang/String;)V", "headerText", "getHeaderText", "setHeaderText", "footerText", "getFooterText", "setFooterText"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        private String titleText = "";
        private String headerText = "";
        private String footerText = "";

        public final ReceiptVOText build() {
            int i = 2 % 2;
            ReceiptVOText receiptVOText = new ReceiptVOText(this, null);
            int i2 = IsEnabledMessage + 33;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return receiptVOText;
        }

        public final void setTitleText(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 97;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            this.titleText = str;
            int i4 = IsEnabledMessage + 37;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 94 / 0;
            }
        }

        public final void setHeaderText(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 27;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            this.headerText = str;
            int i4 = IsEnabledMessage + 125;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        public final void setFooterText(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 119;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            this.footerText = str;
            int i4 = IsEnabledMessage + 93;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        public final String getTitleText() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 121;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.titleText;
            int i5 = i2 + 43;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getHeaderText() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 45;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.headerText;
            int i5 = i2 + 21;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final String getFooterText() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 7;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                str = this.footerText;
                int i4 = 29 / 0;
            } else {
                str = this.footerText;
            }
            int i5 = i2 + 77;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.title);
        dest.writeString(this.header);
        dest.writeString(this.footer);
        int i4 = ColorUtils + 29;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.header;
        String str3 = this.footer;
        StringBuilder sb = new StringBuilder("ReceiptVOText(title=");
        sb.append(str);
        sb.append(", header=");
        sb.append(str2);
        sb.append(", footer=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.title.hashCode() * 31) + this.header.hashCode()) * 31) + this.footer.hashCode();
        int i4 = ColorUtils + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getHeader() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.header;
        int i5 = i3 + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getFooter() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.footer;
        int i4 = i3 + 7;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReceiptVOText)) {
            return false;
        }
        ReceiptVOText receiptVOText = (ReceiptVOText) other;
        if (!Intrinsics.areEqual(this.title, receiptVOText.title)) {
            int i4 = IsEnabledMessage + 63;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.header, receiptVOText.header)) {
            return Intrinsics.areEqual(this.footer, receiptVOText.footer);
        }
        int i6 = ColorUtils + 17;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    public final ReceiptVOText copy(String title, String header, String footer) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(header, "");
        Intrinsics.checkNotNullParameter(footer, "");
        ReceiptVOText receiptVOText = new ReceiptVOText(title, header, footer);
        int i2 = IsEnabledMessage + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return receiptVOText;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ReceiptVOText> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ReceiptVOText[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 111;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            ReceiptVOText[] receiptVOTextArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i5 = IsEnabledMessageCompanion + 17;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return receiptVOTextArrColorUtilsCompanion;
        }

        private static ReceiptVOText[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 109;
            ColorUtils = i3 % 128;
            ReceiptVOText[] receiptVOTextArr = new ReceiptVOText[i];
            if (i3 % 2 == 0) {
                int i4 = 95 / 0;
            }
            return receiptVOTextArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ReceiptVOText createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 111;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            ReceiptVOText receiptVOTextColorUtils = ColorUtils(parcel);
            if (i3 != 0) {
                int i4 = 84 / 0;
            }
            int i5 = ColorUtils + 21;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return receiptVOTextColorUtils;
        }

        private static ReceiptVOText ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            ReceiptVOText receiptVOText = new ReceiptVOText(parcel.readString(), parcel.readString(), parcel.readString());
            int i2 = ColorUtils + 89;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return receiptVOText;
            }
            throw null;
        }
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.footer;
        int i5 = i2 + 53;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 77 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 81;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.header;
        int i5 = i2 + 23;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        throw null;
    }

    public static /* synthetic */ ReceiptVOText copy$default(ReceiptVOText receiptVOText, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = receiptVOText.title;
            int i3 = IsEnabledMessage + 63;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 59;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                String str4 = receiptVOText.header;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = receiptVOText.header;
        }
        if ((i & 4) != 0) {
            str3 = receiptVOText.footer;
        }
        return receiptVOText.copy(str, str2, str3);
    }

    public /* synthetic */ ReceiptVOText(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    static {
        int i = FlutterError + 13;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
