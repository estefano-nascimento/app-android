package br.com.xp.push.summary.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0086\b\u0018\u0000 -2\u00020\u0001:\u0001-B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\fJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0014J8\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u0014J\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\fJ\u001d\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010\u0018R\"\u0010\b\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010&\u001a\u0004\b*\u0010\u0014\"\u0004\b+\u0010,"}, d2 = {"Lbr/com/xp/push/summary/domain/model/PendingItem;", "Landroid/os/Parcelable;", "", "notificationId", "", "category", "Lbr/com/xp/push/summary/domain/model/PendingItemContent;", "content", "status", "<init>", "(Ljava/lang/String;ILbr/com/xp/push/summary/domain/model/PendingItemContent;I)V", "categoryName", "()Ljava/lang/String;", "categoryStatusName", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "component1", "component2", "component3", "()Lbr/com/xp/push/summary/domain/model/PendingItemContent;", "component4", "copy", "(Ljava/lang/String;ILbr/com/xp/push/summary/domain/model/PendingItemContent;I)Lbr/com/xp/push/summary/domain/model/PendingItem;", "describeContents", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getNotificationId", "I", "getCategory", "Lbr/com/xp/push/summary/domain/model/PendingItemContent;", "getContent", "getStatus", "setStatus", "(I)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PendingItem implements Parcelable {
    public static final int APPROVED = 2;
    public static final int CANCELED = 7;
    public static final int CANCELED_DEPRECATED = 4;
    public static final int CATEGORY_EDIT_ORDER = 4;
    public static final int CATEGORY_LIST = 0;
    public static final int CATEGORY_NEWS = 3;
    public static final int CATEGORY_NOT_CLIENT = 7;
    public static final int CATEGORY_ORDER = 2;
    public static final int CATEGORY_ORDER_CHECKOUT = 7;
    public static final String CATEGORY_ORDER_STRING = "Ordem";
    public static final int CATEGORY_ROLLOUT_ORDER = 5;
    public static final int CATEGORY_SHOPPING_CART = 6;
    public static final int CATEGORY_TERM = 1;
    public static final String CATEGORY_TERM_STRING = "Termo";
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 0;
    public static final int PENDING = -1;
    public static final int REJECTED = 3;
    private final int category;
    private final PendingItemContent content;
    private final String notificationId;
    private int status;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<PendingItem> CREATOR = new Creator();

    public PendingItem(String str, int i, PendingItemContent pendingItemContent, int i2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(pendingItemContent, "");
        this.notificationId = str;
        this.category = i;
        this.content = pendingItemContent;
        this.status = i2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PendingItem(String str, int i, PendingItemContent pendingItemContent, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 8) != 0) {
            int i4 = ColorUtils;
            int i5 = i4 + 35;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 76 / 0;
            }
            int i7 = i4 + 81;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 2 / 4;
            } else {
                int i9 = 2 % 2;
            }
            i2 = -1;
        }
        this(str, i, pendingItemContent, i2);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\nR\u0014\u0010\u0012\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\nR\u0014\u0010\u0013\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\nR\u0014\u0010\u0014\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\nR\u0014\u0010\u0015\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\nR\u0014\u0010\u0016\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\nR\u0014\u0010\u0017\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\n"}, d2 = {"Lbr/com/xp/push/summary/domain/model/PendingItem$Companion;", "", "<init>", "()V", "", "CATEGORY_TERM_STRING", "Ljava/lang/String;", "CATEGORY_ORDER_STRING", "", "CATEGORY_LIST", "I", "CATEGORY_TERM", "CATEGORY_ORDER", "CATEGORY_NEWS", "CATEGORY_EDIT_ORDER", "CATEGORY_ROLLOUT_ORDER", "CATEGORY_SHOPPING_CART", "CATEGORY_ORDER_CHECKOUT", "CATEGORY_NOT_CLIENT", "REJECTED", "APPROVED", "PENDING", "CANCELED", "CANCELED_DEPRECATED"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (other instanceof PendingItem) {
            int i2 = IsEnabledMessageCompanion + 79;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return Intrinsics.areEqual(this.notificationId, ((PendingItem) other).notificationId);
        }
        boolean zEquals = super.equals(other);
        int i4 = IsEnabledMessageCompanion + 107;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return zEquals;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int iHashCode = this.notificationId.hashCode();
            return (((iHashCode / 71) + this.category) % 27) >> this.content.hashCode();
        }
        int iHashCode2 = this.notificationId.hashCode();
        return (((iHashCode2 * 31) + this.category) * 31) + this.content.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeString(this.notificationId);
            dest.writeInt(this.category);
            this.content.writeToParcel(dest, flags);
            dest.writeInt(this.status);
            throw null;
        }
        dest.writeString(this.notificationId);
        dest.writeInt(this.category);
        this.content.writeToParcel(dest, flags);
        dest.writeInt(this.status);
        int i4 = IsEnabledMessageCompanion + 9;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.notificationId;
        int i2 = this.category;
        PendingItemContent pendingItemContent = this.content;
        int i3 = this.status;
        StringBuilder sb = new StringBuilder("PendingItem(notificationId=");
        sb.append(str);
        sb.append(", category=");
        sb.append(i2);
        sb.append(", content=");
        sb.append(pendingItemContent);
        sb.append(", status=");
        sb.append(i3);
        sb.append(")");
        String string = sb.toString();
        int i4 = IsEnabledMessageCompanion + 87;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setStatus(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 7;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        this.status = i;
        if (i5 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i6 = i4 + 87;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
    }

    public final int getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.status;
        int i5 = i3 + 7;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        throw null;
    }

    public final String getNotificationId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.notificationId;
        int i5 = i2 + 101;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final PendingItemContent getContent() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 81;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        PendingItemContent pendingItemContent = this.content;
        int i4 = i2 + 33;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 47 / 0;
        }
        return pendingItemContent;
    }

    public final int getCategory() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 27;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.category;
        int i6 = i2 + 55;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        throw null;
    }

    public final PendingItem copy(String notificationId, int category, PendingItemContent content, int status) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(notificationId, "");
        Intrinsics.checkNotNullParameter(content, "");
        PendingItem pendingItem = new PendingItem(notificationId, category, content, status);
        int i2 = ColorUtils + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pendingItem;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.status;
        int i6 = i2 + 65;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final PendingItemContent component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 65;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        PendingItemContent pendingItemContent = this.content;
        int i5 = i2 + 61;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return pendingItemContent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PendingItem> {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PendingItem[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 29;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            PendingItem[] pendingItemArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = FlutterError + 59;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 74 / 0;
            }
            return pendingItemArrIsEnabledMessage;
        }

        private static PendingItem[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 5;
            ColorUtils = i3 % 128;
            PendingItem[] pendingItemArr = new PendingItem[i];
            if (i3 % 2 == 0) {
                return pendingItemArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PendingItem createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 123;
            FlutterError = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                FlutterError(parcel);
                throw null;
            }
            PendingItem pendingItemFlutterError = FlutterError(parcel);
            int i3 = ColorUtils + 19;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return pendingItemFlutterError;
            }
            obj.hashCode();
            throw null;
        }

        private static PendingItem FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            PendingItem pendingItem = new PendingItem(parcel.readString(), parcel.readInt(), PendingItemContent.CREATOR.createFromParcel(parcel), parcel.readInt());
            int i2 = FlutterError + 101;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return pendingItem;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.category;
        int i6 = i3 + 29;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.notificationId;
        }
        throw null;
    }

    public final String categoryStatusName() {
        int i = 2 % 2;
        int i2 = this.status;
        if (i2 == -1) {
            return "Pendente(s)";
        }
        if (i2 == 2) {
            return "Aprovada(s)";
        }
        int i3 = IsEnabledMessageCompanion + 41;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 != 0 ? i2 == 3 : i2 == 4) {
            return "Rejeitada(s)";
        }
        int i5 = i4 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return "";
    }

    public final String categoryName() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 7;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 == 0 ? (i = this.category) == 1 : (i = this.category) == 0) {
            return CATEGORY_TERM_STRING;
        }
        if (i == 2) {
            return CATEGORY_ORDER_STRING;
        }
        int i5 = i4 + 81;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return "";
    }

    public static /* synthetic */ PendingItem copy$default(PendingItem pendingItem, String str, int i, PendingItemContent pendingItemContent, int i2, int i3, Object obj) {
        int i4 = 2 % 2;
        int i5 = IsEnabledMessageCompanion + 113;
        int i6 = i5 % 128;
        ColorUtils = i6;
        int i7 = i5 % 2;
        if ((i3 & 1) != 0) {
            str = pendingItem.notificationId;
        }
        if ((i3 & 2) != 0) {
            int i8 = i6 + 95;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            i = pendingItem.category;
            if (i9 != 0) {
                int i10 = 2 / 0;
            }
        }
        if ((i3 & 4) != 0) {
            pendingItemContent = pendingItem.content;
        }
        if ((i3 & 8) != 0) {
            i2 = pendingItem.status;
        }
        return pendingItem.copy(str, i, pendingItemContent, i2);
    }

    static {
        int i = FlutterError + 23;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
