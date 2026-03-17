package br.com.xp.shared.investment.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\rJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nJ\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\r"}, d2 = {"Lbr/com/xp/shared/investment/model/CardProduct;", "Landroid/os/Parcelable;", "", "name", "description", "", "productType", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "copy", "(Ljava/lang/String;Ljava/lang/String;I)Lbr/com/xp/shared/investment/model/CardProduct;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getName", "getDescription", "I", "getProductType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CardProduct implements Parcelable {
    public static final Parcelable.Creator<CardProduct> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String description;
    private final String name;
    private final int productType;

    public CardProduct(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.name = str;
        this.description = str2;
        this.productType = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.name);
        dest.writeString(this.description);
        dest.writeInt(this.productType);
        int i4 = ColorUtilsCompanion + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        String str2 = this.description;
        int i2 = this.productType;
        StringBuilder sb = new StringBuilder("CardProduct(name=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", productType=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 57;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.name.hashCode() * 31) + this.description.hashCode()) * 31) + this.productType;
        int i4 = ColorUtils + 119;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getProductType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.productType;
        }
        throw null;
    }

    public final String getName() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.name;
            int i4 = 27 / 0;
        } else {
            str = this.name;
        }
        int i5 = i3 + 77;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 15;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r6 instanceof br.com.xp.shared.investment.model.CardProduct) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xp.shared.investment.model.CardProduct) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.name, r6.name)) == true) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.description, r6.description)) == true) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (r5.productType == r6.productType) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
    
        r6 = br.com.xp.shared.investment.model.CardProduct.ColorUtils;
        r1 = r6 + 7;
        br.com.xp.shared.investment.model.CardProduct.ColorUtilsCompanion = r1 % 128;
        r1 = r1 % 2;
        r6 = r6 + 95;
        br.com.xp.shared.investment.model.CardProduct.ColorUtilsCompanion = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        if ((r6 % 2) != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        r6 = 83 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 39;
        br.com.xp.shared.investment.model.CardProduct.ColorUtilsCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.shared.investment.model.CardProduct.ColorUtils
            int r2 = r1 + 27
            int r3 = r2 % 128
            br.com.xp.shared.investment.model.CardProduct.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L16
            r2 = 90
            int r2 = r2 / r4
            if (r5 != r6) goto L20
            goto L18
        L16:
            if (r5 != r6) goto L20
        L18:
            int r1 = r1 + 39
            int r6 = r1 % 128
            br.com.xp.shared.investment.model.CardProduct.ColorUtilsCompanion = r6
            int r1 = r1 % r0
            return r3
        L20:
            boolean r1 = r6 instanceof br.com.xp.shared.investment.model.CardProduct
            if (r1 != 0) goto L25
            return r4
        L25:
            br.com.xp.shared.investment.model.CardProduct r6 = (br.com.xp.shared.investment.model.CardProduct) r6
            java.lang.String r1 = r5.name
            java.lang.String r2 = r6.name
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r1 = r1 ^ r3
            if (r1 == r3) goto L46
            java.lang.String r0 = r5.description
            java.lang.String r1 = r6.description
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r0 = r0 ^ r3
            if (r0 == r3) goto L45
            int r0 = r5.productType
            int r6 = r6.productType
            if (r0 == r6) goto L44
            return r4
        L44:
            return r3
        L45:
            return r4
        L46:
            int r6 = br.com.xp.shared.investment.model.CardProduct.ColorUtils
            int r1 = r6 + 7
            int r2 = r1 % 128
            br.com.xp.shared.investment.model.CardProduct.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            int r6 = r6 + 95
            int r1 = r6 % 128
            br.com.xp.shared.investment.model.CardProduct.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L5b
            r6 = 83
            int r6 = r6 / r4
        L5b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.shared.investment.model.CardProduct.equals(java.lang.Object):boolean");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 101;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CardProduct> {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CardProduct[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 71;
            FlutterError = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                IsEnabledMessage(i);
                obj.hashCode();
                throw null;
            }
            CardProduct[] cardProductArrIsEnabledMessage = IsEnabledMessage(i);
            int i4 = FlutterError + 15;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return cardProductArrIsEnabledMessage;
            }
            obj.hashCode();
            throw null;
        }

        private static CardProduct[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 13;
            IsEnabledMessageCompanion = i3 % 128;
            CardProduct[] cardProductArr = new CardProduct[i];
            if (i3 % 2 != 0) {
                return cardProductArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CardProduct createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 35;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return FlutterError(parcel);
            }
            FlutterError(parcel);
            throw null;
        }

        private static CardProduct FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            CardProduct cardProduct = new CardProduct(parcel.readString(), parcel.readString(), parcel.readInt());
            int i2 = IsEnabledMessageCompanion + 11;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return cardProduct;
        }
    }

    public final CardProduct copy(String name, String description, int productType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(description, "");
        CardProduct cardProduct = new CardProduct(name, description, productType);
        int i2 = ColorUtilsCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return cardProduct;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.productType;
        int i5 = i3 + 87;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 95;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 113;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 83;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ CardProduct copy$default(CardProduct cardProduct, String str, String str2, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            str = cardProduct.name;
        }
        if ((i2 & 2) != 0) {
            str2 = cardProduct.description;
            int i4 = ColorUtils + 89;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        if ((i2 & 4) != 0) {
            i = cardProduct.productType;
        }
        CardProduct cardProductCopy = cardProduct.copy(str, str2, i);
        int i6 = ColorUtils + 109;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return cardProductCopy;
    }

    static {
        int i = FlutterError + 13;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
