package br.com.xp.shared.investment.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u000fJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000fJ\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bJ\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u000f"}, d2 = {"Lbr/com/xp/shared/investment/model/CardProductResponse;", "Landroid/os/Parcelable;", "", "title", TtmlNode.ATTR_TTS_COLOR, "availableCount", "", "productType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lbr/com/xp/shared/investment/model/CardProductResponse;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getColor", "getAvailableCount", "I", "getProductType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CardProductResponse implements Parcelable {
    public static final Parcelable.Creator<CardProductResponse> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String availableCount;
    private final String color;
    private final int productType;
    private final String title;

    public CardProductResponse(String str, String str2, String str3, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.title = str;
        this.color = str2;
        this.availableCount = str3;
        this.productType = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 != 0) {
            dest.writeString(this.title);
            dest.writeString(this.color);
            dest.writeString(this.availableCount);
            dest.writeInt(this.productType);
            int i4 = 81 / 0;
        } else {
            dest.writeString(this.title);
            dest.writeString(this.color);
            dest.writeString(this.availableCount);
            dest.writeInt(this.productType);
        }
        int i5 = FlutterError + 49;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.color;
        String str3 = this.availableCount;
        int i2 = this.productType;
        StringBuilder sb = new StringBuilder("CardProductResponse(title=");
        sb.append(str);
        sb.append(", color=");
        sb.append(str2);
        sb.append(", availableCount=");
        sb.append(str3);
        sb.append(", productType=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 49;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.title.hashCode();
        String str = this.color;
        if (str == null) {
            int i2 = FlutterError + 87;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int iHashCode3 = (((((iHashCode2 * 31) + iHashCode) * 31) + this.availableCount.hashCode()) * 31) + this.productType;
        int i4 = FlutterError + 51;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode3;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final int getProductType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.productType;
        int i5 = i2 + 75;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String getColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 109;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.color;
        int i5 = i2 + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAvailableCount() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.availableCount;
        if (i3 != 0) {
            int i4 = 57 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 65;
            int i6 = i5 % 128;
            FlutterError = i6;
            boolean z = i5 % 2 != 0;
            int i7 = i6 + 69;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return z;
        }
        if (!(other instanceof CardProductResponse)) {
            return false;
        }
        CardProductResponse cardProductResponse = (CardProductResponse) other;
        if (!Intrinsics.areEqual(this.title, cardProductResponse.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.color, cardProductResponse.color)) {
            int i9 = FlutterError + 71;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.availableCount, cardProductResponse.availableCount)) {
            return false;
        }
        if (this.productType == cardProductResponse.productType) {
            return true;
        }
        int i11 = IsEnabledMessage + 45;
        FlutterError = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 91;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 3;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        throw null;
    }

    public final CardProductResponse copy(String title, String color, String availableCount, int productType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(availableCount, "");
        CardProductResponse cardProductResponse = new CardProductResponse(title, color, availableCount, productType);
        int i2 = IsEnabledMessage + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 15 / 0;
        }
        return cardProductResponse;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CardProductResponse> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ CardProductResponse[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 23;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                newArray(i);
                throw null;
            }
            CardProductResponse[] cardProductResponseArrNewArray = newArray(i);
            int i4 = ColorUtils + 29;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return cardProductResponseArrNewArray;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CardProductResponse[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 51;
            ColorUtils = i4 % 128;
            CardProductResponse[] cardProductResponseArr = new CardProductResponse[i];
            if (i4 % 2 != 0) {
                throw null;
            }
            int i5 = i3 + 41;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 97 / 0;
            }
            return cardProductResponseArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ CardProductResponse createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 45;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return createFromParcel(parcel);
            }
            createFromParcel(parcel);
            throw null;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CardProductResponse createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            CardProductResponse cardProductResponse = new CardProductResponse(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt());
            int i2 = ColorUtils + 53;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 38 / 0;
            }
            return cardProductResponse;
        }
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.productType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 83;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.availableCount;
        int i5 = i2 + 63;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.color;
        int i5 = i2 + 125;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CardProductResponse copy$default(CardProductResponse cardProductResponse, String str, String str2, String str3, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage;
        int i5 = i4 + 97;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0 && (i2 & 1) != 0) {
            int i6 = i4 + 15;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str = cardProductResponse.title;
        }
        if ((i2 & 2) != 0) {
            int i8 = FlutterError + 67;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                String str4 = cardProductResponse.color;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = cardProductResponse.color;
        }
        if ((i2 & 4) != 0) {
            str3 = cardProductResponse.availableCount;
            int i9 = FlutterError + 95;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
        }
        if ((i2 & 8) != 0) {
            i = cardProductResponse.productType;
        }
        return cardProductResponse.copy(str, str2, str3, i);
    }

    static {
        int i = ColorUtilsCompanion + 45;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
