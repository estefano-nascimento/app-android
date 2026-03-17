package br.com.xpinc.stock.commonsui.header.presentation.model;

import br.com.xpinc.stock.shared.R;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011JL\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\rJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010 R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010$R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010!\u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010!\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010!\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010$"}, d2 = {"Lbr/com/xpinc/stock/commonsui/header/presentation/model/StockHeaderQuoteUIModel;", "", "", "netChange", "", "netChangeString", "name", "valueString", "lastTimeString", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getColorVariation", "()I", "component1", "()Ljava/lang/Double;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "copy", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/commonsui/header/presentation/model/StockHeaderQuoteUIModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/Double;", "getNetChange", "setNetChange", "(Ljava/lang/Double;)V", "Ljava/lang/String;", "getNetChangeString", "setNetChangeString", "(Ljava/lang/String;)V", "getName", "setName", "getValueString", "setValueString", "getLastTimeString", "setLastTimeString"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockHeaderQuoteUIModel {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private String lastTimeString;
    private String name;
    private Double netChange;
    private String netChangeString;
    private String valueString;

    public StockHeaderQuoteUIModel(Double d, String str, String str2, String str3, String str4) {
        this.netChange = d;
        this.netChangeString = str;
        this.name = str2;
        this.valueString = str3;
        this.lastTimeString = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockHeaderQuoteUIModel(Double d, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        String str6;
        String str7 = null;
        if ((i & 1) != 0) {
            int i2 = FlutterError + 43;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            d = null;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 3;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
            int i6 = 2 % 2;
            str5 = null;
        } else {
            str5 = str;
        }
        if ((i & 4) != 0) {
            int i7 = IsEnabledMessage + 73;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            str6 = null;
        } else {
            str6 = str2;
        }
        String str8 = (i & 8) != 0 ? null : str3;
        if ((i & 16) != 0) {
            int i10 = FlutterError + 121;
            IsEnabledMessage = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 2 % 2;
            }
        } else {
            str7 = str4;
        }
        this(d, str5, str6, str8, str7);
    }

    public final int getColorVariation() {
        int i;
        int i2 = 2 % 2;
        Double d = this.netChange;
        if (d == null) {
            return -1;
        }
        int i3 = IsEnabledMessage + 45;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (d.doubleValue() >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            int i5 = IsEnabledMessage + 121;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            i = R.color.IsEnabledMessage;
        } else {
            i = R.color.FlutterError;
            int i7 = FlutterError + 21;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        int i9 = IsEnabledMessage + 97;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        return i;
    }

    public final String toString() {
        int i = 2 % 2;
        Double d = this.netChange;
        String str = this.netChangeString;
        String str2 = this.name;
        String str3 = this.valueString;
        String str4 = this.lastTimeString;
        StringBuilder sb = new StringBuilder("StockHeaderQuoteUIModel(netChange=");
        sb.append(d);
        sb.append(", netChangeString=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", valueString=");
        sb.append(str3);
        sb.append(", lastTimeString=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setValueString(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.valueString = str;
        if (i4 == 0) {
            int i5 = 79 / 0;
        }
        int i6 = i2 + 107;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setNetChangeString(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Object obj = null;
        this.netChangeString = str;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 99;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setNetChange(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.netChange = d;
        int i5 = i3 + 109;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setName(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.name = str;
        int i5 = i3 + 49;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setLastTimeString(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.lastTimeString = str;
        int i5 = i3 + 123;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.netChange;
        int iHashCode3 = 0;
        if (d == null) {
            int i5 = i3 + 5;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
        }
        String str = this.netChangeString;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.name;
        if (str2 == null) {
            int i7 = FlutterError + 47;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        String str3 = this.valueString;
        int iHashCode5 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.lastTimeString;
        if (str4 != null) {
            int i9 = IsEnabledMessage + 103;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            iHashCode3 = str4.hashCode();
        }
        return (((((((iHashCode * 31) + iHashCode4) * 31) + iHashCode2) * 31) + iHashCode5) * 31) + iHashCode3;
    }

    public final String getValueString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.valueString;
        int i4 = i3 + 121;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 53 / 0;
        }
        return str;
    }

    public final String getNetChangeString() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.netChangeString;
        int i5 = i3 + 61;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getNetChange() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.netChange;
        if (i3 == 0) {
            int i4 = 91 / 0;
        }
        return d;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 51;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 81;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getLastTimeString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.lastTimeString;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockHeaderQuoteUIModel)) {
            return false;
        }
        StockHeaderQuoteUIModel stockHeaderQuoteUIModel = (StockHeaderQuoteUIModel) other;
        if (!Intrinsics.areEqual((Object) this.netChange, (Object) stockHeaderQuoteUIModel.netChange) || !Intrinsics.areEqual(this.netChangeString, stockHeaderQuoteUIModel.netChangeString)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.name, stockHeaderQuoteUIModel.name)) {
            int i2 = IsEnabledMessage + 125;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.valueString, stockHeaderQuoteUIModel.valueString))) {
            if (!(!Intrinsics.areEqual(this.lastTimeString, stockHeaderQuoteUIModel.lastTimeString))) {
                return true;
            }
            int i4 = IsEnabledMessage + 75;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        return false;
    }

    public final StockHeaderQuoteUIModel copy(Double netChange, String netChangeString, String name, String valueString, String lastTimeString) {
        int i = 2 % 2;
        StockHeaderQuoteUIModel stockHeaderQuoteUIModel = new StockHeaderQuoteUIModel(netChange, netChangeString, name, valueString, lastTimeString);
        int i2 = IsEnabledMessage + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockHeaderQuoteUIModel;
    }

    public final String component5() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 101;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.lastTimeString;
            int i4 = 89 / 0;
        } else {
            str = this.lastTimeString;
        }
        int i5 = i2 + 7;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.valueString;
        int i5 = i3 + 83;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 35 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 53;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 19;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.netChangeString;
        if (i3 == 0) {
            int i4 = 56 / 0;
        }
        return str;
    }

    public final Double component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.netChange;
        int i5 = i3 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public static /* synthetic */ StockHeaderQuoteUIModel copy$default(StockHeaderQuoteUIModel stockHeaderQuoteUIModel, Double d, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 51;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            d = stockHeaderQuoteUIModel.netChange;
        }
        Double d2 = d;
        if ((i & 2) != 0) {
            str = stockHeaderQuoteUIModel.netChangeString;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = stockHeaderQuoteUIModel.name;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            int i6 = i4 + 15;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                String str7 = stockHeaderQuoteUIModel.valueString;
                throw null;
            }
            str3 = stockHeaderQuoteUIModel.valueString;
        }
        String str8 = str3;
        if ((i & 16) != 0) {
            int i7 = IsEnabledMessage + 83;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            str4 = stockHeaderQuoteUIModel.lastTimeString;
        }
        return stockHeaderQuoteUIModel.copy(d2, str5, str6, str8, str4);
    }

    public StockHeaderQuoteUIModel() {
        this(null, null, null, null, null, 31, null);
    }
}
