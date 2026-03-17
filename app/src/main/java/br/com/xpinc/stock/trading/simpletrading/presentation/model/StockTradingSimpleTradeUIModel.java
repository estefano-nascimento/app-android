package br.com.xpinc.stock.trading.simpletrading.presentation.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Date;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0086\b\u0018\u0000 <2\u00020\u0001:\u0001<B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019JD\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b$\u0010\u001eJ\u0010\u0010%\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010\u000eJ\u001d\u0010*\u001a\u00020)2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u001c¢\u0006\u0004\b*\u0010+R\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0013\"\u0004\b.\u0010/R\"\u0010\u0004\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010,\u001a\u0004\b0\u0010\u0013\"\u0004\b1\u0010/R\"\u0010\u0005\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010,\u001a\u0004\b2\u0010\u0013\"\u0004\b3\u0010/R\"\u0010\u0007\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u00104\u001a\u0004\b5\u0010\u0017\"\u0004\b6\u00107R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u00108\u001a\u0004\b9\u0010\u0019\"\u0004\b:\u0010;"}, d2 = {"Lbr/com/xpinc/stock/trading/simpletrading/presentation/model/StockTradingSimpleTradeUIModel;", "Landroid/os/Parcelable;", "", FirebaseAnalytics.Param.PRICE, FirebaseAnalytics.Param.QUANTITY, "multiplier", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "timeInForce", "Ljava/util/Date;", "dateScheduled", "<init>", "(DDDLbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;Ljava/util/Date;)V", "", "estimatedPrice", "()Ljava/lang/String;", "stockType", "getFormattedPrice", "(Ljava/lang/String;)Ljava/lang/String;", "component1", "()D", "component2", "component3", "component4", "()Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "component5", "()Ljava/util/Date;", "copy", "(DDDLbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;Ljava/util/Date;)Lbr/com/xpinc/stock/trading/simpletrading/presentation/model/StockTradingSimpleTradeUIModel;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "D", "getPrice", "setPrice", "(D)V", "getQuantity", "setQuantity", "getMultiplier", "setMultiplier", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "getTimeInForce", "setTimeInForce", "(Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;)V", "Ljava/util/Date;", "getDateScheduled", "setDateScheduled", "(Ljava/util/Date;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingSimpleTradeUIModel implements Parcelable {
    private static int ColorUtils = 1;
    public static final String FUTURE = "FUTURE";
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private Date dateScheduled;
    private double multiplier;
    private double price;
    private double quantity;
    private OrderTimeInForce timeInForce;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<StockTradingSimpleTradeUIModel> CREATOR = new Creator();

    public StockTradingSimpleTradeUIModel(double d, double d2, double d3, OrderTimeInForce orderTimeInForce, Date date) {
        Intrinsics.checkNotNullParameter(orderTimeInForce, "");
        this.price = d;
        this.quantity = d2;
        this.multiplier = d3;
        this.timeInForce = orderTimeInForce;
        this.dateScheduled = date;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockTradingSimpleTradeUIModel(double d, double d2, double d3, OrderTimeInForce orderTimeInForce, Date date, int i, DefaultConstructorMarker defaultConstructorMarker) {
        double d4;
        double d5;
        OrderTimeInForce orderTimeInForce2;
        Date date2;
        if ((i & 1) != 0) {
            int i2 = FlutterError + 3;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            d4 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            d4 = d;
        }
        double d6 = 1.0d;
        if ((i & 2) != 0) {
            int i4 = ColorUtils + 49;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            d5 = 1.0d;
        } else {
            d5 = d2;
        }
        if ((i & 4) != 0) {
            int i6 = ColorUtils + 117;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
        } else {
            d6 = d3;
        }
        if ((i & 8) != 0) {
            orderTimeInForce2 = OrderTimeInForce.DAY;
            int i9 = 2 % 2;
        } else {
            orderTimeInForce2 = orderTimeInForce;
        }
        if ((i & 16) != 0) {
            int i10 = FlutterError + 5;
            ColorUtils = i10 % 128;
            date2 = null;
            if (i10 % 2 == 0) {
                int i11 = 2 / 0;
            }
        } else {
            date2 = date;
        }
        this(d4, d5, d6, orderTimeInForce2, date2);
    }

    public final String estimatedPrice() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = KotlinExtensionsKt.IsEnabledMessageCompanion(Double.valueOf(this.price * this.quantity * this.multiplier));
        int i4 = ColorUtils + 97;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    public final String getFormattedPrice(String stockType) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockType, "");
        boolean zAreEqual = Intrinsics.areEqual(stockType, "FUTURE");
        double d = this.price;
        if (zAreEqual) {
            Object[] objArr = {Double.valueOf(d)};
            return (String) KotlinExtensionsKt.ColorUtils(-318092115, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 318092121, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        }
        int i4 = FlutterError + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return KotlinExtensionsKt.IsEnabledMessageCompanion(Double.valueOf(d));
        }
        KotlinExtensionsKt.IsEnabledMessageCompanion(Double.valueOf(d));
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/trading/simpletrading/presentation/model/StockTradingSimpleTradeUIModel$Companion;", "", "<init>", "()V", "", "FUTURE", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeDouble(this.price);
        dest.writeDouble(this.quantity);
        dest.writeDouble(this.multiplier);
        dest.writeString(this.timeInForce.name());
        dest.writeSerializable(this.dateScheduled);
        int i4 = FlutterError + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.price;
        double d2 = this.quantity;
        double d3 = this.multiplier;
        OrderTimeInForce orderTimeInForce = this.timeInForce;
        Date date = this.dateScheduled;
        StringBuilder sb = new StringBuilder("StockTradingSimpleTradeUIModel(price=");
        sb.append(d);
        sb.append(", quantity=");
        sb.append(d2);
        sb.append(", multiplier=");
        sb.append(d3);
        sb.append(", timeInForce=");
        sb.append(orderTimeInForce);
        sb.append(", dateScheduled=");
        sb.append(date);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 40 / 0;
        }
        return string;
    }

    public final void setTimeInForce(OrderTimeInForce orderTimeInForce) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(orderTimeInForce, "");
        this.timeInForce = orderTimeInForce;
        if (i3 != 0) {
            int i4 = 15 / 0;
        }
    }

    public final void setQuantity(double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.quantity = d;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 57;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 53 / 0;
        }
    }

    public final void setPrice(double d) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.price = d;
        int i5 = i2 + 75;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setMultiplier(double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.multiplier = d;
        int i5 = i3 + 69;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setDateScheduled(Date date) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.dateScheduled = date;
        if (i4 != 0) {
            int i5 = 79 / 0;
        }
        int i6 = i3 + 121;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 62 / 0;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.price);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.quantity);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.multiplier);
        int iHashCode2 = this.timeInForce.hashCode();
        Date date = this.dateScheduled;
        if (date == null) {
            int i2 = ColorUtils;
            int i3 = i2 + 7;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 41;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = date.hashCode();
        }
        return (((((((iM * 31) + iM2) * 31) + iM3) * 31) + iHashCode2) * 31) + iHashCode;
    }

    public final OrderTimeInForce getTimeInForce() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        OrderTimeInForce orderTimeInForce = this.timeInForce;
        int i4 = i3 + 9;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return orderTimeInForce;
        }
        obj.hashCode();
        throw null;
    }

    public final double getQuantity() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        double d = this.quantity;
        int i4 = i3 + 25;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final double getPrice() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        double d = this.price;
        int i4 = i3 + 1;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final double getMultiplier() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 93;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.multiplier;
        int i5 = i2 + 123;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Date getDateScheduled() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Date date = this.dateScheduled;
        int i5 = i3 + 21;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return date;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r8 instanceof br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        r1 = r1 + 79;
        br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.FlutterError = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        r8 = (br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        if (java.lang.Double.compare(r7.price, r8.price) == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        r8 = br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.ColorUtils + 121;
        br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.FlutterError = r8 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
    
        if ((r8 % 2) == 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
    
        if (java.lang.Double.compare(r7.quantity, r8.quantity) == 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        if (java.lang.Double.compare(r7.multiplier, r8.multiplier) == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0060, code lost:
    
        if (r7.timeInForce == r8.timeInForce) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        r8 = br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.FlutterError + 101;
        br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.ColorUtils = r8 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006b, code lost:
    
        if ((r8 % 2) != 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0077, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.dateScheduled, r8.dateScheduled) == true) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0079, code lost:
    
        r8 = br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.FlutterError + 119;
        br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.ColorUtils = r8 % 128;
        r8 = r8 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0082, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0083, code lost:
    
        r8 = br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.FlutterError + 99;
        br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.ColorUtils = r8 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008c, code lost:
    
        if ((r8 % 2) == 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008f, code lost:
    
        r8 = null;
        r8.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0093, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 101;
        br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.FlutterError = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.ColorUtils
            int r2 = r1 + 11
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.FlutterError = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L16
            r2 = 37
            int r2 = r2 / r4
            if (r7 != r8) goto L20
            goto L18
        L16:
            if (r7 != r8) goto L20
        L18:
            int r1 = r1 + 101
            int r8 = r1 % 128
            br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.FlutterError = r8
            int r1 = r1 % r0
            return r3
        L20:
            boolean r2 = r8 instanceof br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel
            if (r2 != 0) goto L2c
            int r1 = r1 + 79
            int r8 = r1 % 128
            br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.FlutterError = r8
            int r1 = r1 % r0
            return r4
        L2c:
            br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel r8 = (br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel) r8
            double r1 = r7.price
            double r5 = r8.price
            int r1 = java.lang.Double.compare(r1, r5)
            if (r1 == 0) goto L46
            int r8 = br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.ColorUtils
            int r8 = r8 + 121
            int r1 = r8 % 128
            br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.FlutterError = r1
            int r8 = r8 % r0
            if (r8 == 0) goto L44
            goto L45
        L44:
            r3 = r4
        L45:
            return r3
        L46:
            double r1 = r7.quantity
            double r5 = r8.quantity
            int r1 = java.lang.Double.compare(r1, r5)
            if (r1 == 0) goto L51
            return r4
        L51:
            double r1 = r7.multiplier
            double r5 = r8.multiplier
            int r1 = java.lang.Double.compare(r1, r5)
            if (r1 == 0) goto L5c
            return r4
        L5c:
            br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce r1 = r7.timeInForce
            br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce r2 = r8.timeInForce
            if (r1 == r2) goto L6f
            int r8 = br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.FlutterError
            int r8 = r8 + 101
            int r1 = r8 % 128
            br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.ColorUtils = r1
            int r8 = r8 % r0
            if (r8 != 0) goto L6e
            return r3
        L6e:
            return r4
        L6f:
            java.util.Date r1 = r7.dateScheduled
            java.util.Date r8 = r8.dateScheduled
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r8 == r3) goto L83
            int r8 = br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.FlutterError
            int r8 = r8 + 119
            int r1 = r8 % 128
            br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.ColorUtils = r1
            int r8 = r8 % r0
            return r4
        L83:
            int r8 = br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.FlutterError
            int r8 = r8 + 99
            int r1 = r8 % 128
            br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.ColorUtils = r1
            int r8 = r8 % r0
            if (r8 == 0) goto L8f
            return r3
        L8f:
            r8 = 0
            r8.hashCode()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel.equals(java.lang.Object):boolean");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 7;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final StockTradingSimpleTradeUIModel copy(double price, double quantity, double multiplier, OrderTimeInForce timeInForce, Date dateScheduled) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(timeInForce, "");
        StockTradingSimpleTradeUIModel stockTradingSimpleTradeUIModel = new StockTradingSimpleTradeUIModel(price, quantity, multiplier, timeInForce, dateScheduled);
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingSimpleTradeUIModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Date component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.dateScheduled;
        }
        throw null;
    }

    public final OrderTimeInForce component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        OrderTimeInForce orderTimeInForce = this.timeInForce;
        int i4 = i3 + 45;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return orderTimeInForce;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StockTradingSimpleTradeUIModel> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingSimpleTradeUIModel[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 87;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                return IsEnabledMessage(i);
            }
            IsEnabledMessage(i);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static StockTradingSimpleTradeUIModel[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 21;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            StockTradingSimpleTradeUIModel[] stockTradingSimpleTradeUIModelArr = new StockTradingSimpleTradeUIModel[i];
            int i6 = i4 + 95;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                return stockTradingSimpleTradeUIModelArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingSimpleTradeUIModel createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 57;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                ColorUtilsCompanion(parcel);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            StockTradingSimpleTradeUIModel stockTradingSimpleTradeUIModelColorUtilsCompanion = ColorUtilsCompanion(parcel);
            int i3 = IsEnabledMessage + 101;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return stockTradingSimpleTradeUIModelColorUtilsCompanion;
        }

        private static StockTradingSimpleTradeUIModel ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            StockTradingSimpleTradeUIModel stockTradingSimpleTradeUIModel = new StockTradingSimpleTradeUIModel(parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), OrderTimeInForce.valueOf(parcel.readString()), (Date) parcel.readSerializable());
            int i2 = IsEnabledMessage + 39;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 5 / 0;
            }
            return stockTradingSimpleTradeUIModel;
        }
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.multiplier;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.quantity;
        int i5 = i2 + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 11;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.price;
        int i5 = i2 + 73;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public static /* synthetic */ StockTradingSimpleTradeUIModel copy$default(StockTradingSimpleTradeUIModel stockTradingSimpleTradeUIModel, double d, double d2, double d3, OrderTimeInForce orderTimeInForce, Date date, int i, Object obj) {
        double d4;
        double d5;
        OrderTimeInForce orderTimeInForce2;
        int i2 = 2 % 2;
        int i3 = FlutterError + 89;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 83;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                double d6 = stockTradingSimpleTradeUIModel.price;
                throw null;
            }
            d4 = stockTradingSimpleTradeUIModel.price;
        } else {
            d4 = d;
        }
        if ((i & 2) != 0) {
            d5 = stockTradingSimpleTradeUIModel.quantity;
            int i7 = i4 + 17;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 2 % 4;
            }
        } else {
            d5 = d2;
        }
        double d7 = (i & 4) != 0 ? stockTradingSimpleTradeUIModel.multiplier : d3;
        if ((i & 8) != 0) {
            int i9 = i4 + 87;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            orderTimeInForce2 = stockTradingSimpleTradeUIModel.timeInForce;
        } else {
            orderTimeInForce2 = orderTimeInForce;
        }
        return stockTradingSimpleTradeUIModel.copy(d4, d5, d7, orderTimeInForce2, (i & 16) != 0 ? stockTradingSimpleTradeUIModel.dateScheduled : date);
    }

    public StockTradingSimpleTradeUIModel() {
        this(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, 31, null);
    }

    static {
        int i = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
