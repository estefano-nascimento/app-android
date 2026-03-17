package br.com.xp.productoperations.acquisition.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0016\u0018\u00002\u00020\u0001B;\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/OrderRequest;", "Landroid/os/Parcelable;", "", "", "SignatureKeys", "notificationId", "orderTrackId", "", "closeMobileNotification", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getSignatureKeys", "()Ljava/util/List;", "setSignatureKeys", "(Ljava/util/List;)V", "Ljava/lang/String;", "getNotificationId", "()Ljava/lang/String;", "setNotificationId", "(Ljava/lang/String;)V", "getOrderTrackId", "setOrderTrackId", "Ljava/lang/Boolean;", "getCloseMobileNotification", "()Ljava/lang/Boolean;", "setCloseMobileNotification", "(Ljava/lang/Boolean;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class OrderRequest implements Parcelable {
    public static final Parcelable.Creator<OrderRequest> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;
    private List<String> SignatureKeys;
    private Boolean closeMobileNotification;
    private String notificationId;
    private String orderTrackId;

    public OrderRequest(List<String> list, String str, String str2, Boolean bool) {
        Intrinsics.checkNotNullParameter(list, "");
        this.SignatureKeys = list;
        this.notificationId = str;
        this.orderTrackId = str2;
        this.closeMobileNotification = bool;
    }

    public /* synthetic */ OrderRequest(List list, String str, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            list = new ArrayList();
            int i2 = FlutterError + 85;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 2;
            }
        }
        str = (i & 2) != 0 ? null : str;
        if ((i & 4) != 0) {
            int i4 = ColorUtils + 109;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str2 = null;
        }
        if ((i & 8) != 0) {
            int i7 = FlutterError + 87;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            bool = null;
        }
        this(list, str, str2, bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.os.Parcel, java.lang.Object] */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ?? BooleanValue;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeStringList(this.SignatureKeys);
        dest.writeString(this.notificationId);
        dest.writeString(this.orderTrackId);
        Boolean bool = this.closeMobileNotification;
        if (bool == null) {
            int i2 = ColorUtils + 85;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            BooleanValue = 0;
        } else {
            dest.writeInt(1);
            BooleanValue = bool.booleanValue();
        }
        dest.writeInt(BooleanValue);
        int i4 = ColorUtils + 21;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 6 / 0;
        }
    }

    public final void setSignatureKeys(List<String> list) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.SignatureKeys = list;
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 13;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 66 / 0;
        }
    }

    public final void setOrderTrackId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.orderTrackId = str;
        int i5 = i3 + 99;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setNotificationId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 53;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.notificationId = str;
        int i5 = i2 + 23;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 16 / 0;
        }
    }

    public final void setCloseMobileNotification(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 19;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.closeMobileNotification = bool;
        int i5 = i2 + 79;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final List<String> getSignatureKeys() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<String> list = this.SignatureKeys;
        int i5 = i3 + 19;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrderRequest> {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ OrderRequest[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 19;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            OrderRequest[] orderRequestArrIsEnabledMessage = IsEnabledMessage(i);
            if (i4 == 0) {
                int i5 = 28 / 0;
            }
            return orderRequestArrIsEnabledMessage;
        }

        private static OrderRequest[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 87;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            OrderRequest[] orderRequestArr = new OrderRequest[i];
            int i6 = i4 + 31;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 69 / 0;
            }
            return orderRequestArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ OrderRequest createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 111;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                IsEnabledMessage(parcel);
                throw null;
            }
            OrderRequest orderRequestIsEnabledMessage = IsEnabledMessage(parcel);
            int i3 = ColorUtils + 9;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return orderRequestIsEnabledMessage;
        }

        private static OrderRequest IsEnabledMessage(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                int i2 = ColorUtils + 121;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    int i4 = ColorUtilsCompanion + 43;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new OrderRequest(arrayListCreateStringArrayList, string, string2, boolValueOf);
        }
    }

    public final String getOrderTrackId() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.orderTrackId;
            int i4 = 84 / 0;
        } else {
            str = this.orderTrackId;
        }
        int i5 = i3 + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getNotificationId() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.notificationId;
        int i5 = i3 + 109;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Boolean getCloseMobileNotification() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Boolean bool = this.closeMobileNotification;
        int i5 = i3 + 45;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return bool;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        FlutterError = i2 % 128;
        return i2 % 2 != 0 ? 1 : 0;
    }

    public OrderRequest() {
        this(null, null, null, null, 15, null);
    }

    static {
        int i = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
