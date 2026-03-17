package br.com.xpinc.credit.rotativeloan.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.sdk.samsungpay.v2.card.Card;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0001-B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J8\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0019J\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0010J\u001d\u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0017¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010\u0014"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;", "Landroid/os/Parcelable;", "", "title", "description", "illustration", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO$AnalyticsType;", "analyticsType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO$AnalyticsType;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackModel;", "model", "analytics", "map", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackModel;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO$AnalyticsType;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO$AnalyticsType;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO$AnalyticsType;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getDescription", "getIllustration", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO$AnalyticsType;", "getAnalyticsType", "AnalyticsType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanFeedbackVO implements Parcelable {
    public static final Parcelable.Creator<RotativeLoanFeedbackVO> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final AnalyticsType analyticsType;
    private final String description;
    private final String illustration;
    private final String title;

    public RotativeLoanFeedbackVO(String str, String str2, String str3, AnalyticsType analyticsType) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(analyticsType, "");
        this.title = str;
        this.description = str2;
        this.illustration = str3;
        this.analyticsType = analyticsType;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RotativeLoanFeedbackVO(String str, String str2, String str3, AnalyticsType analyticsType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 45;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i3 = 2 % 2;
            str = "";
        }
        str2 = (i & 2) != 0 ? "" : str2;
        if ((i & 4) != 0) {
            int i4 = IsEnabledMessage + 13;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str3 = "";
        }
        if ((i & 8) != 0) {
            int i7 = ColorUtils + 33;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                analyticsType = AnalyticsType.PAYMENT;
                int i8 = IsEnabledMessage + 3;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                int i10 = 2 % 2;
            } else {
                AnalyticsType analyticsType2 = AnalyticsType.PAYMENT;
                throw null;
            }
        }
        this(str, str2, str3, analyticsType);
    }

    public final RotativeLoanFeedbackVO map(RotativeLoanFeedbackModel model, AnalyticsType analytics) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(model, "");
            Intrinsics.checkNotNullParameter(analytics, "");
            return copy(model.getTitle(), model.getDescription(), model.getIllustration(), analytics);
        }
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(analytics, "");
        copy(model.getTitle(), model.getDescription(), model.getIllustration(), analytics);
        throw null;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO$AnalyticsType;", "", "<init>", "(Ljava/lang/String;I)V", Card.CARD_TYPE_CREDIT_DEBIT, "ACTIVATION", "DEACTIVATION"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AnalyticsType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AnalyticsType[] $VALUES;
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private static int IsEnabledMessageCompanion;
        public static final AnalyticsType PAYMENT = new AnalyticsType(Card.CARD_TYPE_CREDIT_DEBIT, 0);
        public static final AnalyticsType ACTIVATION = new AnalyticsType("ACTIVATION", 1);
        public static final AnalyticsType DEACTIVATION = new AnalyticsType("DEACTIVATION", 2);

        private AnalyticsType(String str, int i) {
        }

        static {
            AnalyticsType[] analyticsTypeArr$values = $values();
            $VALUES = analyticsTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(analyticsTypeArr$values);
            int i = ColorUtils + 69;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }

        public static AnalyticsType valueOf(String str) {
            int i = 2 % 2;
            int i2 = FlutterError + 99;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            AnalyticsType analyticsType = (AnalyticsType) Enum.valueOf(AnalyticsType.class, str);
            int i4 = FlutterError + 41;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return analyticsType;
        }

        public static AnalyticsType[] values() {
            AnalyticsType[] analyticsTypeArr;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 103;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                analyticsTypeArr = (AnalyticsType[]) $VALUES.clone();
                int i3 = 30 / 0;
            } else {
                analyticsTypeArr = (AnalyticsType[]) $VALUES.clone();
            }
            int i4 = FlutterError + 33;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 66 / 0;
            }
            return analyticsTypeArr;
        }

        public static EnumEntries<AnalyticsType> getEntries() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 113;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            EnumEntries<AnalyticsType> enumEntries = $ENTRIES;
            int i5 = i2 + 59;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return enumEntries;
        }

        private static final /* synthetic */ AnalyticsType[] $values() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 25;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            AnalyticsType[] analyticsTypeArr = {PAYMENT, ACTIVATION, DEACTIVATION};
            int i5 = i2 + 21;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 32 / 0;
            }
            return analyticsTypeArr;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeString(this.title);
            dest.writeString(this.description);
            dest.writeString(this.illustration);
            dest.writeString(this.analyticsType.name());
            throw null;
        }
        dest.writeString(this.title);
        dest.writeString(this.description);
        dest.writeString(this.illustration);
        dest.writeString(this.analyticsType.name());
        int i4 = ColorUtils + 15;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.illustration;
        AnalyticsType analyticsType = this.analyticsType;
        StringBuilder sb = new StringBuilder("RotativeLoanFeedbackVO(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", illustration=");
        sb.append(str3);
        sb.append(", analyticsType=");
        sb.append(analyticsType);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.illustration.hashCode()) * 31) + this.analyticsType.hashCode();
        int i4 = IsEnabledMessage + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getIllustration() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.illustration;
        if (i3 == 0) {
            int i4 = 11 / 0;
        }
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final AnalyticsType getAnalyticsType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AnalyticsType analyticsType = this.analyticsType;
        int i5 = i3 + 65;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return analyticsType;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 47;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof RotativeLoanFeedbackVO)) {
            return false;
        }
        RotativeLoanFeedbackVO rotativeLoanFeedbackVO = (RotativeLoanFeedbackVO) other;
        return Intrinsics.areEqual(this.title, rotativeLoanFeedbackVO.title) && Intrinsics.areEqual(this.description, rotativeLoanFeedbackVO.description) && Intrinsics.areEqual(this.illustration, rotativeLoanFeedbackVO.illustration) && this.analyticsType == rotativeLoanFeedbackVO.analyticsType;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 9;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        throw null;
    }

    public final RotativeLoanFeedbackVO copy(String title, String description, String illustration, AnalyticsType analyticsType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(illustration, "");
        Intrinsics.checkNotNullParameter(analyticsType, "");
        RotativeLoanFeedbackVO rotativeLoanFeedbackVO = new RotativeLoanFeedbackVO(title, description, illustration, analyticsType);
        int i2 = ColorUtils + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanFeedbackVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AnalyticsType component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 39;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AnalyticsType analyticsType = this.analyticsType;
        int i5 = i2 + 95;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return analyticsType;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RotativeLoanFeedbackVO> {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RotativeLoanFeedbackVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 55;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            RotativeLoanFeedbackVO[] rotativeLoanFeedbackVOArrFlutterError = FlutterError(i);
            if (i4 != 0) {
                int i5 = 78 / 0;
            }
            int i6 = IsEnabledMessage + 29;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 49 / 0;
            }
            return rotativeLoanFeedbackVOArrFlutterError;
        }

        private static RotativeLoanFeedbackVO[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 13;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            RotativeLoanFeedbackVO[] rotativeLoanFeedbackVOArr = new RotativeLoanFeedbackVO[i];
            int i6 = i4 + 119;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return rotativeLoanFeedbackVOArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RotativeLoanFeedbackVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 79;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            RotativeLoanFeedbackVO rotativeLoanFeedbackVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            if (i3 != 0) {
                int i4 = 61 / 0;
            }
            return rotativeLoanFeedbackVOIsEnabledMessageCompanion;
        }

        private static RotativeLoanFeedbackVO IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            RotativeLoanFeedbackVO rotativeLoanFeedbackVO = new RotativeLoanFeedbackVO(parcel.readString(), parcel.readString(), parcel.readString(), AnalyticsType.valueOf(parcel.readString()));
            int i2 = IsEnabledMessage + 5;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return rotativeLoanFeedbackVO;
        }
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.illustration;
        int i5 = i3 + 121;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 121;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 23 / 0;
        }
        return str;
    }

    public static /* synthetic */ RotativeLoanFeedbackVO copy$default(RotativeLoanFeedbackVO rotativeLoanFeedbackVO, String str, String str2, String str3, AnalyticsType analyticsType, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 113;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            str = rotativeLoanFeedbackVO.title;
        }
        if ((i & 2) != 0) {
            str2 = rotativeLoanFeedbackVO.description;
        }
        if ((i & 4) != 0) {
            int i5 = ColorUtils + 69;
            int i6 = i5 % 128;
            IsEnabledMessage = i6;
            int i7 = i5 % 2;
            str3 = rotativeLoanFeedbackVO.illustration;
            int i8 = i6 + 89;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
        }
        if ((i & 8) != 0) {
            analyticsType = rotativeLoanFeedbackVO.analyticsType;
            int i10 = IsEnabledMessage + 39;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
        }
        return rotativeLoanFeedbackVO.copy(str, str2, str3, analyticsType);
    }

    public RotativeLoanFeedbackVO() {
        this(null, null, null, null, 15, null);
    }

    static {
        int i = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 14 / 0;
        }
    }
}
