package br.com.xpinc.stock.commonsui.onboarding.presentation.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u000eJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bJ\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b%\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingUIModel;", "Landroid/os/Parcelable;", "", "title", "description", "", "background", "buttonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingUIModel;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getDescription", "I", "getBackground", "getButtonText"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockOnboardingUIModel implements Parcelable {
    public static final Parcelable.Creator<StockOnboardingUIModel> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final int background;
    private final String buttonText;
    private final String description;
    private final String title;

    public StockOnboardingUIModel(String str, String str2, int i, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.description = str2;
        this.background = i;
        this.buttonText = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockOnboardingUIModel(String str, String str2, int i, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 8) != 0) {
            int i3 = ColorUtils;
            int i4 = i3 + 25;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 103;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 / 2;
            } else {
                int i8 = 2 % 2;
            }
            str3 = null;
        }
        this(str, str2, i, str3);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.title);
        dest.writeString(this.description);
        dest.writeInt(this.background);
        dest.writeString(this.buttonText);
        int i4 = ColorUtilsCompanion + 53;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        int i2 = this.background;
        String str3 = this.buttonText;
        StringBuilder sb = new StringBuilder("StockOnboardingUIModel(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", background=");
        sb.append(i2);
        sb.append(", buttonText=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 11;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int iHashCode = this.title.hashCode();
        int iHashCode2 = this.description.hashCode();
        int i3 = this.background;
        String str = this.buttonText;
        if (str == null) {
            int i4 = ColorUtils + 117;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            i = 0;
        } else {
            int iHashCode3 = str.hashCode();
            int i6 = ColorUtilsCompanion + 107;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            i = iHashCode3;
        }
        return (((((iHashCode * 31) + iHashCode2) * 31) + i3) * 31) + i;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 101;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 39;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getButtonText() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.buttonText;
        int i4 = i3 + 77;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final int getBackground() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.background;
        int i6 = i2 + 119;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockOnboardingUIModel)) {
            return false;
        }
        StockOnboardingUIModel stockOnboardingUIModel = (StockOnboardingUIModel) other;
        if (!Intrinsics.areEqual(this.title, stockOnboardingUIModel.title)) {
            int i4 = ColorUtils + 97;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.description, stockOnboardingUIModel.description)) {
            return false;
        }
        if (this.background != stockOnboardingUIModel.background) {
            int i6 = ColorUtilsCompanion + 111;
            ColorUtils = i6 % 128;
            return i6 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.buttonText, stockOnboardingUIModel.buttonText)) {
            int i7 = ColorUtils + 21;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return true;
        }
        int i9 = ColorUtils + 29;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        ColorUtils = i2 % 128;
        return i2 % 2 != 0 ? 1 : 0;
    }

    public final StockOnboardingUIModel copy(String title, String description, int background, String buttonText) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        StockOnboardingUIModel stockOnboardingUIModel = new StockOnboardingUIModel(title, description, background, buttonText);
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return stockOnboardingUIModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StockOnboardingUIModel> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockOnboardingUIModel[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 11;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            StockOnboardingUIModel[] stockOnboardingUIModelArrColorUtils = ColorUtils(i);
            int i5 = ColorUtils + 85;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return stockOnboardingUIModelArrColorUtils;
        }

        private static StockOnboardingUIModel[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 11;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            StockOnboardingUIModel[] stockOnboardingUIModelArr = new StockOnboardingUIModel[i];
            int i6 = i4 + 81;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                return stockOnboardingUIModelArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockOnboardingUIModel createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 11;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return IsEnabledMessageCompanion(parcel);
            }
            IsEnabledMessageCompanion(parcel);
            throw null;
        }

        private static StockOnboardingUIModel IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            StockOnboardingUIModel stockOnboardingUIModel = new StockOnboardingUIModel(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString());
            int i2 = IsEnabledMessageCompanion + 17;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return stockOnboardingUIModel;
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.buttonText;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.background;
        int i6 = i3 + 63;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 35;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 89;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ StockOnboardingUIModel copy$default(StockOnboardingUIModel stockOnboardingUIModel, String str, String str2, int i, String str3, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            str = stockOnboardingUIModel.title;
        }
        if ((i2 & 2) != 0) {
            int i4 = ColorUtilsCompanion + 13;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                String str4 = stockOnboardingUIModel.description;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = stockOnboardingUIModel.description;
        }
        if ((i2 & 4) != 0) {
            i = stockOnboardingUIModel.background;
            int i5 = ColorUtils + 115;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i2 & 8) != 0) {
            str3 = stockOnboardingUIModel.buttonText;
            int i7 = ColorUtils + 49;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 5 / 4;
            }
        }
        return stockOnboardingUIModel.copy(str, str2, i, str3);
    }

    static {
        int i = IsEnabledMessage + 57;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
