package br.com.xpinc.financecomponenents.success.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001&B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0012\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ.\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u000fJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000fJ\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\rJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b%\u0010\r"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOAction;", "Landroid/os/Parcelable;", "", "label", "", "icon", "action", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOAction$Builder;", "builder", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOAction$Builder;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "copy", "(Ljava/lang/String;ILjava/lang/String;)Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOAction;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getLabel", "I", "getIcon", "getAction", "Builder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ReceiptVOAction implements Parcelable {
    public static final Parcelable.Creator<ReceiptVOAction> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String action;
    private final int icon;
    private final String label;

    public ReceiptVOAction(String str, int i, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.label = str;
        this.icon = i;
        this.action = str2;
    }

    private ReceiptVOAction(Builder builder) {
        this(builder.getLabel(), builder.getIcon(), builder.getActionToTake());
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\u00020\u00078\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOAction$Builder;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOAction;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOAction;", "", "label", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "", "icon", "I", "getIcon", "()I", "setIcon", "(I)V", "actionToTake", "getActionToTake", "setActionToTake"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;
        private int icon;
        private String label = "";
        private String actionToTake = "";

        public final ReceiptVOAction build() {
            int i = 2 % 2;
            ReceiptVOAction receiptVOAction = new ReceiptVOAction(this, null);
            int i2 = FlutterError + 93;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return receiptVOAction;
        }

        public final void setLabel(String str) {
            int i = 2 % 2;
            int i2 = FlutterError + 73;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            this.label = str;
            int i4 = FlutterError + 39;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        public final void setIcon(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 103;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            this.icon = i;
            if (i4 != 0) {
                throw null;
            }
        }

        public final void setActionToTake(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 125;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Object obj = null;
            Intrinsics.checkNotNullParameter(str, "");
            this.actionToTake = str;
            if (i3 == 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = IsEnabledMessageCompanion + 117;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = FlutterError + 95;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.label;
            if (i3 != 0) {
                int i4 = 57 / 0;
            }
            return str;
        }

        public final int getIcon() {
            int i;
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 69;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                i = this.icon;
                int i5 = 41 / 0;
            } else {
                i = this.icon;
            }
            int i6 = i3 + 97;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 12 / 0;
            }
            return i;
        }

        public final String getActionToTake() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 29;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.actionToTake;
            int i5 = i2 + 91;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 61 / 0;
            }
            return str;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        String str = this.label;
        if (i3 != 0) {
            dest.writeString(str);
            dest.writeInt(this.icon);
            dest.writeString(this.action);
        } else {
            dest.writeString(str);
            dest.writeInt(this.icon);
            dest.writeString(this.action);
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        int i2 = this.icon;
        String str2 = this.action;
        StringBuilder sb = new StringBuilder("ReceiptVOAction(label=");
        sb.append(str);
        sb.append(", icon=");
        sb.append(i2);
        sb.append(", action=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 3;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.label.hashCode() * 31) + this.icon) * 31) + this.action.hashCode();
        int i4 = IsEnabledMessage + 33;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 125;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.icon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 65;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 28 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 7;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (other instanceof ReceiptVOAction) {
            ReceiptVOAction receiptVOAction = (ReceiptVOAction) other;
            return Intrinsics.areEqual(this.label, receiptVOAction.label) && this.icon == receiptVOAction.icon && Intrinsics.areEqual(this.action, receiptVOAction.action);
        }
        int i5 = i2 + 73;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2 == 0 ? 1 : 0;
        int i5 = i3 + 15;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final ReceiptVOAction copy(String label, int icon, String action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(action, "");
        ReceiptVOAction receiptVOAction = new ReceiptVOAction(label, icon, action);
        int i2 = IsEnabledMessage + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 43 / 0;
        }
        return receiptVOAction;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ReceiptVOAction> {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ReceiptVOAction[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 61;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            ReceiptVOAction[] receiptVOActionArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = ColorUtils + 55;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return receiptVOActionArrIsEnabledMessageCompanion;
        }

        private static ReceiptVOAction[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 21;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            ReceiptVOAction[] receiptVOActionArr = new ReceiptVOAction[i];
            int i6 = i3 + 59;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return receiptVOActionArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ReceiptVOAction createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 123;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return IsEnabledMessage(parcel);
            }
            IsEnabledMessage(parcel);
            throw null;
        }

        private static ReceiptVOAction IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            ReceiptVOAction receiptVOAction = new ReceiptVOAction(parcel.readString(), parcel.readInt(), parcel.readString());
            int i2 = ColorUtils + 87;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 9 / 0;
            }
            return receiptVOAction;
        }
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 61;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 109;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component2() {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError + 109;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 == 0) {
            i = this.icon;
            int i5 = 16 / 0;
        } else {
            i = this.icon;
        }
        int i6 = i4 + 13;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.label;
        }
        throw null;
    }

    public static /* synthetic */ ReceiptVOAction copy$default(ReceiptVOAction receiptVOAction, String str, int i, String str2, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = IsEnabledMessage + 69;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                String str3 = receiptVOAction.label;
                throw null;
            }
            str = receiptVOAction.label;
        }
        if ((i2 & 2) != 0) {
            i = receiptVOAction.icon;
        }
        if ((i2 & 4) != 0) {
            str2 = receiptVOAction.action;
        }
        ReceiptVOAction receiptVOActionCopy = receiptVOAction.copy(str, i, str2);
        int i5 = IsEnabledMessage + 7;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return receiptVOActionCopy;
    }

    public /* synthetic */ ReceiptVOAction(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    static {
        int i = IsEnabledMessageCompanion + 39;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
