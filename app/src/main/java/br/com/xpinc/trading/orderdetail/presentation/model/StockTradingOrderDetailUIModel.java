package br.com.xpinc.trading.orderdetail.presentation.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001dJ\u0010\u0010 \u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001dJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001dJ\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001dJ\u0010\u0010%\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b%\u0010!J\u0010\u0010&\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001dJ\u0010\u0010)\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b)\u0010!J\u0010\u0010*\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u001dJ\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b/\u00100J\u0012\u00101\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b1\u00102J¼\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00022\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÆ\u0001¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0006¢\u0006\u0004\b5\u0010!J\u001a\u00109\u001a\u0002082\b\u00107\u001a\u0004\u0018\u000106HÖ\u0003¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b;\u0010!J\u0010\u0010<\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b<\u0010\u001dJ\u001d\u0010A\u001a\u00020@2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020\u0006¢\u0006\u0004\bA\u0010BR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010C\u001a\u0004\bD\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010C\u001a\u0004\bE\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010C\u001a\u0004\bF\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010G\u001a\u0004\bH\u0010!R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010C\u001a\u0004\bI\u0010\u001dR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010C\u001a\u0004\bJ\u0010\u001dR\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010C\u001a\u0004\bK\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010G\u001a\u0004\bL\u0010!R\u001a\u0010\r\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010M\u001a\u0004\bN\u0010'R\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010C\u001a\u0004\bO\u0010\u001dR\u001a\u0010\u000f\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010G\u001a\u0004\bP\u0010!R\u001a\u0010\u0010\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010C\u001a\u0004\bQ\u0010\u001dR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010R\u001a\u0004\bS\u0010,R\u001a\u0010\u0015\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010T\u001a\u0004\bU\u0010.R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010V\u001a\u0004\bW\u00100R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010X\u001a\u0004\bY\u00102"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;", "Landroid/os/Parcelable;", "", "orderId", "statusDate", "statusDescription", "", "statusColor", "assetSymbol", "assetDescription", "sentExecutedQuantity", "sentQuantity", "", "sentPrice", "type", "sideId", "sideText", "", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderItemDetailUIModel;", "detail", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailActionUIModel;", "action", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailDialogInfoUIModel;", "dialogInfo", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailAdicionalFieldsUIModel;", "adicionalFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IDLjava/lang/String;ILjava/lang/String;Ljava/util/List;Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailActionUIModel;Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailDialogInfoUIModel;Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailAdicionalFieldsUIModel;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "component5", "component6", "component7", "component8", "component9", "()D", "component10", "component11", "component12", "component13", "()Ljava/util/List;", "component14", "()Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailActionUIModel;", "component15", "()Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailDialogInfoUIModel;", "component16", "()Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailAdicionalFieldsUIModel;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IDLjava/lang/String;ILjava/lang/String;Ljava/util/List;Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailActionUIModel;Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailDialogInfoUIModel;Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailAdicionalFieldsUIModel;)Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getOrderId", "getStatusDate", "getStatusDescription", "I", "getStatusColor", "getAssetSymbol", "getAssetDescription", "getSentExecutedQuantity", "getSentQuantity", "D", "getSentPrice", "getType", "getSideId", "getSideText", "Ljava/util/List;", "getDetail", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailActionUIModel;", "getAction", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailDialogInfoUIModel;", "getDialogInfo", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailAdicionalFieldsUIModel;", "getAdicionalFields"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderDetailUIModel implements Parcelable {
    public static final Parcelable.Creator<StockTradingOrderDetailUIModel> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final StockTradingOrderDetailActionUIModel action;
    private final StockTradingOrderDetailAdicionalFieldsUIModel adicionalFields;
    private final String assetDescription;
    private final String assetSymbol;
    private final List<StockTradingOrderItemDetailUIModel> detail;
    private final StockTradingOrderDetailDialogInfoUIModel dialogInfo;
    private final String orderId;
    private final String sentExecutedQuantity;
    private final double sentPrice;
    private final int sentQuantity;
    private final int sideId;
    private final String sideText;
    private final int statusColor;
    private final String statusDate;
    private final String statusDescription;
    private final String type;

    public StockTradingOrderDetailUIModel(String str, String str2, String str3, int i, String str4, String str5, String str6, int i2, double d, String str7, int i3, String str8, List<StockTradingOrderItemDetailUIModel> list, StockTradingOrderDetailActionUIModel stockTradingOrderDetailActionUIModel, StockTradingOrderDetailDialogInfoUIModel stockTradingOrderDetailDialogInfoUIModel, StockTradingOrderDetailAdicionalFieldsUIModel stockTradingOrderDetailAdicionalFieldsUIModel) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(str7, "");
        Intrinsics.checkNotNullParameter(str8, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailActionUIModel, "");
        this.orderId = str;
        this.statusDate = str2;
        this.statusDescription = str3;
        this.statusColor = i;
        this.assetSymbol = str4;
        this.assetDescription = str5;
        this.sentExecutedQuantity = str6;
        this.sentQuantity = i2;
        this.sentPrice = d;
        this.type = str7;
        this.sideId = i3;
        this.sideText = str8;
        this.detail = list;
        this.action = stockTradingOrderDetailActionUIModel;
        this.dialogInfo = stockTradingOrderDetailDialogInfoUIModel;
        this.adicionalFields = stockTradingOrderDetailAdicionalFieldsUIModel;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.orderId);
        dest.writeString(this.statusDate);
        dest.writeString(this.statusDescription);
        dest.writeInt(this.statusColor);
        dest.writeString(this.assetSymbol);
        dest.writeString(this.assetDescription);
        dest.writeString(this.sentExecutedQuantity);
        dest.writeInt(this.sentQuantity);
        dest.writeDouble(this.sentPrice);
        dest.writeString(this.type);
        dest.writeInt(this.sideId);
        dest.writeString(this.sideText);
        List<StockTradingOrderItemDetailUIModel> list = this.detail;
        dest.writeInt(list.size());
        Iterator<StockTradingOrderItemDetailUIModel> it = list.iterator();
        while (it.hasNext()) {
            int i4 = IsEnabledMessage + 101;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            it.next().writeToParcel(dest, flags);
        }
        this.action.writeToParcel(dest, flags);
        StockTradingOrderDetailDialogInfoUIModel stockTradingOrderDetailDialogInfoUIModel = this.dialogInfo;
        if (stockTradingOrderDetailDialogInfoUIModel == null) {
            int i6 = IsEnabledMessage + 73;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stockTradingOrderDetailDialogInfoUIModel.writeToParcel(dest, flags);
        }
        StockTradingOrderDetailAdicionalFieldsUIModel stockTradingOrderDetailAdicionalFieldsUIModel = this.adicionalFields;
        if (stockTradingOrderDetailAdicionalFieldsUIModel == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stockTradingOrderDetailAdicionalFieldsUIModel.writeToParcel(dest, flags);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.orderId;
        String str2 = this.statusDate;
        String str3 = this.statusDescription;
        int i2 = this.statusColor;
        String str4 = this.assetSymbol;
        String str5 = this.assetDescription;
        String str6 = this.sentExecutedQuantity;
        int i3 = this.sentQuantity;
        double d = this.sentPrice;
        String str7 = this.type;
        int i4 = this.sideId;
        String str8 = this.sideText;
        List<StockTradingOrderItemDetailUIModel> list = this.detail;
        StockTradingOrderDetailActionUIModel stockTradingOrderDetailActionUIModel = this.action;
        StockTradingOrderDetailDialogInfoUIModel stockTradingOrderDetailDialogInfoUIModel = this.dialogInfo;
        StockTradingOrderDetailAdicionalFieldsUIModel stockTradingOrderDetailAdicionalFieldsUIModel = this.adicionalFields;
        StringBuilder sb = new StringBuilder("StockTradingOrderDetailUIModel(orderId=");
        sb.append(str);
        sb.append(", statusDate=");
        sb.append(str2);
        sb.append(", statusDescription=");
        sb.append(str3);
        sb.append(", statusColor=");
        sb.append(i2);
        sb.append(", assetSymbol=");
        sb.append(str4);
        sb.append(", assetDescription=");
        sb.append(str5);
        sb.append(", sentExecutedQuantity=");
        sb.append(str6);
        sb.append(", sentQuantity=");
        sb.append(i3);
        sb.append(", sentPrice=");
        sb.append(d);
        sb.append(", type=");
        sb.append(str7);
        sb.append(", sideId=");
        sb.append(i4);
        sb.append(", sideText=");
        sb.append(str8);
        sb.append(", detail=");
        sb.append(list);
        sb.append(", action=");
        sb.append(stockTradingOrderDetailActionUIModel);
        sb.append(", dialogInfo=");
        sb.append(stockTradingOrderDetailDialogInfoUIModel);
        sb.append(", adicionalFields=");
        sb.append(stockTradingOrderDetailAdicionalFieldsUIModel);
        sb.append(")");
        String string = sb.toString();
        int i5 = IsEnabledMessage + 79;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i;
        int iHashCode;
        int i2;
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage + 53;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        int iHashCode2 = this.orderId.hashCode();
        int iHashCode3 = this.statusDate.hashCode();
        int iHashCode4 = this.statusDescription.hashCode();
        int i6 = this.statusColor;
        int iHashCode5 = this.assetSymbol.hashCode();
        String str = this.assetDescription;
        int iHashCode6 = str == null ? 0 : str.hashCode();
        int iHashCode7 = this.sentExecutedQuantity.hashCode();
        int i7 = this.sentQuantity;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.sentPrice);
        int iHashCode8 = this.type.hashCode();
        int i8 = this.sideId;
        int iHashCode9 = this.sideText.hashCode();
        int iHashCode10 = this.detail.hashCode();
        int iHashCode11 = this.action.hashCode();
        StockTradingOrderDetailDialogInfoUIModel stockTradingOrderDetailDialogInfoUIModel = this.dialogInfo;
        if (stockTradingOrderDetailDialogInfoUIModel == null) {
            int i9 = FlutterError + 119;
            i = iHashCode11;
            IsEnabledMessage = i9 % 128;
            iHashCode = i9 % 2 == 0 ? 1 : 0;
        } else {
            i = iHashCode11;
            iHashCode = stockTradingOrderDetailDialogInfoUIModel.hashCode();
        }
        StockTradingOrderDetailAdicionalFieldsUIModel stockTradingOrderDetailAdicionalFieldsUIModel = this.adicionalFields;
        if (stockTradingOrderDetailAdicionalFieldsUIModel != null) {
            int iHashCode12 = stockTradingOrderDetailAdicionalFieldsUIModel.hashCode();
            int i10 = FlutterError + 115;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            i2 = iHashCode12;
        } else {
            i2 = 0;
        }
        return (((((((((((((((((((((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + i6) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + i7) * 31) + iM) * 31) + iHashCode8) * 31) + i8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + i) * 31) + iHashCode) * 31) + i2;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 21;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.type;
        int i5 = i2 + 73;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getStatusDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.statusDescription;
        int i5 = i3 + 11;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getStatusDate() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 25;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.statusDate;
        int i5 = i2 + 117;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int getStatusColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.statusColor;
        int i6 = i3 + 39;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 99 / 0;
        }
        return i5;
    }

    public final String getSideText() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.sideText;
        int i5 = i2 + 11;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 67 / 0;
        }
        return str;
    }

    public final int getSideId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 21;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.sideId;
        int i6 = i2 + 75;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getSentQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.sentQuantity;
        int i6 = i3 + 11;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getSentPrice() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.sentPrice;
        int i5 = i3 + 59;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 49 / 0;
        }
        return d;
    }

    public final String getSentExecutedQuantity() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.sentExecutedQuantity;
        int i5 = i3 + 63;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 48 / 0;
        }
        return str;
    }

    public final String getOrderId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 15;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.orderId;
        int i4 = i2 + 113;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final StockTradingOrderDetailDialogInfoUIModel getDialogInfo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 121;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        StockTradingOrderDetailDialogInfoUIModel stockTradingOrderDetailDialogInfoUIModel = this.dialogInfo;
        int i5 = i2 + 39;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingOrderDetailDialogInfoUIModel;
    }

    public final List<StockTradingOrderItemDetailUIModel> getDetail() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        List<StockTradingOrderItemDetailUIModel> list = this.detail;
        int i4 = i3 + 51;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    public final String getAssetSymbol() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 51;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.assetSymbol;
            int i4 = 0 / 0;
        } else {
            str = this.assetSymbol;
        }
        int i5 = i2 + 91;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAssetDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.assetDescription;
        int i5 = i3 + 35;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final StockTradingOrderDetailAdicionalFieldsUIModel getAdicionalFields() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        StockTradingOrderDetailAdicionalFieldsUIModel stockTradingOrderDetailAdicionalFieldsUIModel = this.adicionalFields;
        int i4 = i3 + 47;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingOrderDetailAdicionalFieldsUIModel;
    }

    public final StockTradingOrderDetailActionUIModel getAction() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        StockTradingOrderDetailActionUIModel stockTradingOrderDetailActionUIModel = this.action;
        int i5 = i3 + 39;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingOrderDetailActionUIModel;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 75;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof StockTradingOrderDetailUIModel)) {
            return false;
        }
        StockTradingOrderDetailUIModel stockTradingOrderDetailUIModel = (StockTradingOrderDetailUIModel) other;
        if (!Intrinsics.areEqual(this.orderId, stockTradingOrderDetailUIModel.orderId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.statusDate, stockTradingOrderDetailUIModel.statusDate)) {
            int i4 = IsEnabledMessage + 45;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.statusDescription, stockTradingOrderDetailUIModel.statusDescription) || this.statusColor != stockTradingOrderDetailUIModel.statusColor) {
            return false;
        }
        if (!Intrinsics.areEqual(this.assetSymbol, stockTradingOrderDetailUIModel.assetSymbol)) {
            int i6 = IsEnabledMessage + 5;
            FlutterError = i6 % 128;
            return i6 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.assetDescription, stockTradingOrderDetailUIModel.assetDescription)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.sentExecutedQuantity, stockTradingOrderDetailUIModel.sentExecutedQuantity)) {
            int i7 = IsEnabledMessage + 21;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (this.sentQuantity != stockTradingOrderDetailUIModel.sentQuantity || Double.compare(this.sentPrice, stockTradingOrderDetailUIModel.sentPrice) != 0 || !Intrinsics.areEqual(this.type, stockTradingOrderDetailUIModel.type)) {
            return false;
        }
        if (this.sideId == stockTradingOrderDetailUIModel.sideId) {
            return Intrinsics.areEqual(this.sideText, stockTradingOrderDetailUIModel.sideText) && Intrinsics.areEqual(this.detail, stockTradingOrderDetailUIModel.detail) && Intrinsics.areEqual(this.action, stockTradingOrderDetailUIModel.action) && Intrinsics.areEqual(this.dialogInfo, stockTradingOrderDetailUIModel.dialogInfo) && Intrinsics.areEqual(this.adicionalFields, stockTradingOrderDetailUIModel.adicionalFields);
        }
        int i9 = FlutterError + 125;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessage = i2 % 128;
        return i2 % 2 == 0 ? 1 : 0;
    }

    public final StockTradingOrderDetailUIModel copy(String orderId, String statusDate, String statusDescription, int statusColor, String assetSymbol, String assetDescription, String sentExecutedQuantity, int sentQuantity, double sentPrice, String type, int sideId, String sideText, List<StockTradingOrderItemDetailUIModel> detail, StockTradingOrderDetailActionUIModel action, StockTradingOrderDetailDialogInfoUIModel dialogInfo, StockTradingOrderDetailAdicionalFieldsUIModel adicionalFields) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderId, "");
        Intrinsics.checkNotNullParameter(statusDate, "");
        Intrinsics.checkNotNullParameter(statusDescription, "");
        Intrinsics.checkNotNullParameter(assetSymbol, "");
        Intrinsics.checkNotNullParameter(sentExecutedQuantity, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(sideText, "");
        Intrinsics.checkNotNullParameter(detail, "");
        Intrinsics.checkNotNullParameter(action, "");
        StockTradingOrderDetailUIModel stockTradingOrderDetailUIModel = new StockTradingOrderDetailUIModel(orderId, statusDate, statusDescription, statusColor, assetSymbol, assetDescription, sentExecutedQuantity, sentQuantity, sentPrice, type, sideId, sideText, detail, action, dialogInfo, adicionalFields);
        int i2 = IsEnabledMessage + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 22 / 0;
        }
        return stockTradingOrderDetailUIModel;
    }

    public final double component9() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 73;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.sentPrice;
        int i5 = i2 + 67;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final int component8() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.sentQuantity;
        int i6 = i3 + 9;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.sentExecutedQuantity;
        int i5 = i2 + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 10 / 0;
        }
        return str;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.assetDescription;
        int i5 = i3 + 59;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 47 / 0;
        }
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 93;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.assetSymbol;
        int i5 = i2 + 7;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.statusColor;
        int i5 = i3 + 33;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.statusDescription;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.statusDate;
        int i4 = i3 + 11;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final StockTradingOrderDetailAdicionalFieldsUIModel component16() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        StockTradingOrderDetailAdicionalFieldsUIModel stockTradingOrderDetailAdicionalFieldsUIModel = this.adicionalFields;
        int i5 = i2 + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingOrderDetailAdicionalFieldsUIModel;
    }

    public final StockTradingOrderDetailDialogInfoUIModel component15() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.dialogInfo;
        }
        throw null;
    }

    public final StockTradingOrderDetailActionUIModel component14() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        StockTradingOrderDetailActionUIModel stockTradingOrderDetailActionUIModel = this.action;
        int i5 = i2 + 13;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingOrderDetailActionUIModel;
    }

    public final List<StockTradingOrderItemDetailUIModel> component13() {
        List<StockTradingOrderItemDetailUIModel> list;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 53;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            list = this.detail;
            int i4 = 50 / 0;
        } else {
            list = this.detail;
        }
        int i5 = i2 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StockTradingOrderDetailUIModel> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingOrderDetailUIModel[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 93;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            StockTradingOrderDetailUIModel[] stockTradingOrderDetailUIModelArrFlutterError = FlutterError(i);
            int i5 = ColorUtilsCompanion + 87;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 12 / 0;
            }
            return stockTradingOrderDetailUIModelArrFlutterError;
        }

        private static StockTradingOrderDetailUIModel[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 33;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            StockTradingOrderDetailUIModel[] stockTradingOrderDetailUIModelArr = new StockTradingOrderDetailUIModel[i];
            int i6 = i3 + 75;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return stockTradingOrderDetailUIModelArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingOrderDetailUIModel createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 75;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            StockTradingOrderDetailUIModel stockTradingOrderDetailUIModelColorUtilsCompanion = ColorUtilsCompanion(parcel);
            int i4 = IsEnabledMessage + 85;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return stockTradingOrderDetailUIModelColorUtilsCompanion;
        }

        private static StockTradingOrderDetailUIModel ColorUtilsCompanion(Parcel parcel) {
            StockTradingOrderDetailDialogInfoUIModel stockTradingOrderDetailDialogInfoUIModel;
            StockTradingOrderDetailAdicionalFieldsUIModel stockTradingOrderDetailAdicionalFieldsUIModel;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i2 = parcel.readInt();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            int i3 = parcel.readInt();
            double d = parcel.readDouble();
            String string7 = parcel.readString();
            int i4 = parcel.readInt();
            String string8 = parcel.readString();
            int i5 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i5);
            int i6 = 0;
            while (i6 != i5) {
                arrayList.add(StockTradingOrderItemDetailUIModel.CREATOR.createFromParcel(parcel));
                i6++;
                i5 = i5;
            }
            ArrayList arrayList2 = arrayList;
            StockTradingOrderDetailActionUIModel stockTradingOrderDetailActionUIModelCreateFromParcel = StockTradingOrderDetailActionUIModel.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                int i7 = IsEnabledMessage + 55;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                stockTradingOrderDetailDialogInfoUIModel = null;
            } else {
                StockTradingOrderDetailDialogInfoUIModel stockTradingOrderDetailDialogInfoUIModelCreateFromParcel = StockTradingOrderDetailDialogInfoUIModel.CREATOR.createFromParcel(parcel);
                int i9 = IsEnabledMessage + 15;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                stockTradingOrderDetailDialogInfoUIModel = stockTradingOrderDetailDialogInfoUIModelCreateFromParcel;
            }
            StockTradingOrderDetailDialogInfoUIModel stockTradingOrderDetailDialogInfoUIModel2 = stockTradingOrderDetailDialogInfoUIModel;
            if (parcel.readInt() == 0) {
                int i11 = ColorUtilsCompanion + 3;
                IsEnabledMessage = i11 % 128;
                if (i11 % 2 == 0) {
                    throw null;
                }
                stockTradingOrderDetailAdicionalFieldsUIModel = null;
            } else {
                StockTradingOrderDetailAdicionalFieldsUIModel stockTradingOrderDetailAdicionalFieldsUIModelCreateFromParcel = StockTradingOrderDetailAdicionalFieldsUIModel.CREATOR.createFromParcel(parcel);
                int i12 = IsEnabledMessage + 73;
                ColorUtilsCompanion = i12 % 128;
                int i13 = i12 % 2;
                stockTradingOrderDetailAdicionalFieldsUIModel = stockTradingOrderDetailAdicionalFieldsUIModelCreateFromParcel;
            }
            return new StockTradingOrderDetailUIModel(string, string2, string3, i2, string4, string5, string6, i3, d, string7, i4, string8, arrayList2, stockTradingOrderDetailActionUIModelCreateFromParcel, stockTradingOrderDetailDialogInfoUIModel2, stockTradingOrderDetailAdicionalFieldsUIModel);
        }
    }

    public final String component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.sideText;
        int i4 = i3 + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 88 / 0;
        }
        return str;
    }

    public final int component11() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.sideId;
        int i6 = i3 + 117;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.type;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 37;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.orderId;
        int i5 = i2 + 101;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StockTradingOrderDetailUIModel copy$default(StockTradingOrderDetailUIModel stockTradingOrderDetailUIModel, String str, String str2, String str3, int i, String str4, String str5, String str6, int i2, double d, String str7, int i3, String str8, List list, StockTradingOrderDetailActionUIModel stockTradingOrderDetailActionUIModel, StockTradingOrderDetailDialogInfoUIModel stockTradingOrderDetailDialogInfoUIModel, StockTradingOrderDetailAdicionalFieldsUIModel stockTradingOrderDetailAdicionalFieldsUIModel, int i4, Object obj) {
        int i5;
        String str9;
        int i6;
        double d2;
        String str10;
        List list2;
        List list3;
        StockTradingOrderDetailDialogInfoUIModel stockTradingOrderDetailDialogInfoUIModel2;
        int i7 = 2 % 2;
        String str11 = (i4 & 1) != 0 ? stockTradingOrderDetailUIModel.orderId : str;
        String str12 = (i4 & 2) != 0 ? stockTradingOrderDetailUIModel.statusDate : str2;
        String str13 = (i4 & 4) != 0 ? stockTradingOrderDetailUIModel.statusDescription : str3;
        if ((i4 & 8) != 0) {
            i5 = stockTradingOrderDetailUIModel.statusColor;
            int i8 = FlutterError + 19;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
        } else {
            i5 = i;
        }
        String str14 = (i4 & 16) != 0 ? stockTradingOrderDetailUIModel.assetSymbol : str4;
        String str15 = (i4 & 32) != 0 ? stockTradingOrderDetailUIModel.assetDescription : str5;
        if ((i4 & 64) != 0) {
            int i10 = IsEnabledMessage + 81;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            str9 = stockTradingOrderDetailUIModel.sentExecutedQuantity;
        } else {
            str9 = str6;
        }
        if ((i4 & 128) != 0) {
            int i12 = IsEnabledMessage + 15;
            FlutterError = i12 % 128;
            if (i12 % 2 != 0) {
                int i13 = stockTradingOrderDetailUIModel.sentQuantity;
                throw null;
            }
            i6 = stockTradingOrderDetailUIModel.sentQuantity;
        } else {
            i6 = i2;
        }
        if ((i4 & 256) != 0) {
            int i14 = FlutterError + 49;
            IsEnabledMessage = i14 % 128;
            if (i14 % 2 == 0) {
                double d3 = stockTradingOrderDetailUIModel.sentPrice;
                throw null;
            }
            d2 = stockTradingOrderDetailUIModel.sentPrice;
        } else {
            d2 = d;
        }
        String str16 = (i4 & 512) != 0 ? stockTradingOrderDetailUIModel.type : str7;
        int i15 = (i4 & 1024) != 0 ? stockTradingOrderDetailUIModel.sideId : i3;
        String str17 = (i4 & 2048) != 0 ? stockTradingOrderDetailUIModel.sideText : str8;
        if ((i4 & 4096) != 0) {
            List<StockTradingOrderItemDetailUIModel> list4 = stockTradingOrderDetailUIModel.detail;
            int i16 = IsEnabledMessage + 115;
            str10 = str17;
            FlutterError = i16 % 128;
            int i17 = i16 % 2;
            list2 = list4;
        } else {
            str10 = str17;
            list2 = list;
        }
        StockTradingOrderDetailActionUIModel stockTradingOrderDetailActionUIModel2 = (i4 & 8192) != 0 ? stockTradingOrderDetailUIModel.action : stockTradingOrderDetailActionUIModel;
        if ((i4 & 16384) != 0) {
            int i18 = IsEnabledMessage + 121;
            list3 = list2;
            FlutterError = i18 % 128;
            if (i18 % 2 != 0) {
                StockTradingOrderDetailDialogInfoUIModel stockTradingOrderDetailDialogInfoUIModel3 = stockTradingOrderDetailUIModel.dialogInfo;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            stockTradingOrderDetailDialogInfoUIModel2 = stockTradingOrderDetailUIModel.dialogInfo;
        } else {
            list3 = list2;
            stockTradingOrderDetailDialogInfoUIModel2 = stockTradingOrderDetailDialogInfoUIModel;
        }
        return stockTradingOrderDetailUIModel.copy(str11, str12, str13, i5, str14, str15, str9, i6, d2, str16, i15, str10, list3, stockTradingOrderDetailActionUIModel2, stockTradingOrderDetailDialogInfoUIModel2, (i4 & 32768) != 0 ? stockTradingOrderDetailUIModel.adicionalFields : stockTradingOrderDetailAdicionalFieldsUIModel);
    }

    static {
        int i = ColorUtils + 23;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 4 / 0;
        }
    }
}
