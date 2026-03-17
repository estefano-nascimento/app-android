package rico.com.br.library.bull.socketsdk.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import java.util.Date;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001BÅ\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010(J\u0012\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b.\u0010-J\u0012\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b/\u0010-J\u0012\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b0\u0010-J\u0012\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b1\u0010-J\u0012\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b2\u0010-J\u0012\u00103\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b3\u0010-J\u0012\u00104\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b4\u0010-J\u0012\u00105\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b5\u0010-J\u0012\u00106\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b6\u0010-J\u0012\u00107\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b7\u0010-J\u0012\u00108\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b8\u0010(J\u0012\u00109\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b9\u0010(J\u0010\u0010:\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0010\u0010<\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b<\u0010;J\u0010\u0010=\u001a\u00020\u0017HÆ\u0003¢\u0006\u0004\b=\u0010>J\u0012\u0010?\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b?\u0010-J\u0012\u0010@\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b@\u0010-J\u0012\u0010A\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\bA\u0010-J\u0012\u0010B\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\bB\u0010-J\u0012\u0010C\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\bC\u0010-J\u0012\u0010D\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bD\u0010(J\u0012\u0010E\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0004\bE\u0010FJ\u0012\u0010G\u001a\u0004\u0018\u00010!HÆ\u0003¢\u0006\u0004\bG\u0010HJÎ\u0002\u0010I\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!HÆ\u0001¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020\u0017¢\u0006\u0004\bK\u0010>J\u001a\u0010O\u001a\u00020N2\b\u0010M\u001a\u0004\u0018\u00010LHÖ\u0003¢\u0006\u0004\bO\u0010PJ\u0010\u0010Q\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\bQ\u0010>J\u0010\u0010R\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bR\u0010(J\u001d\u0010W\u001a\u00020V2\u0006\u0010T\u001a\u00020S2\u0006\u0010U\u001a\u00020\u0017¢\u0006\u0004\bW\u0010XR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010Y\u001a\u0004\bZ\u0010(R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010Y\u001a\u0004\b[\u0010(R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\\\u001a\u0004\b]\u0010+R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010^\u001a\u0004\b_\u0010-R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010^\u001a\u0004\b`\u0010-R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010^\u001a\u0004\ba\u0010-R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010^\u001a\u0004\bb\u0010-R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010^\u001a\u0004\bc\u0010-R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010^\u001a\u0004\bd\u0010-R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010^\u001a\u0004\be\u0010-R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010^\u001a\u0004\bf\u0010-R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010^\u001a\u0004\bg\u0010-R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010^\u001a\u0004\bh\u0010-R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010^\u001a\u0004\bi\u0010-R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010Y\u001a\u0004\bj\u0010(R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010Y\u001a\u0004\bk\u0010(R\u001a\u0010\u0015\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010l\u001a\u0004\bm\u0010;R\u001a\u0010\u0016\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010l\u001a\u0004\bn\u0010;R\u001a\u0010\u0018\u001a\u00020\u00178\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010o\u001a\u0004\bp\u0010>R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010^\u001a\u0004\bq\u0010-R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010^\u001a\u0004\br\u0010-R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010^\u001a\u0004\bs\u0010-R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010^\u001a\u0004\bt\u0010-R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010^\u001a\u0004\bu\u0010-R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010Y\u001a\u0004\bv\u0010(R\u001c\u0010 \u001a\u0004\u0018\u00010\u001f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010w\u001a\u0004\bx\u0010FR\u001c\u0010\"\u001a\u0004\u0018\u00010!8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010y\u001a\u0004\bz\u0010H"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/Quote;", "Landroid/os/Parcelable;", "", "name", "description", "Lrico/com/br/library/bull/socketsdk/data/model/StockDetail;", "detail", "", "value", "opening", "bestBuyValue", "bestBuyQuantity", "bestSellValue", "bestSellQuantity", "previousClosing", "closing", "lowValue", "highValue", "netChange", "status", "lastTime", "availableQuantity", "winLossValue", "", "tickDirection", "vWap", "financialVolume", "numberOfTrades", "theoreticalOpeningQty", "theoreticalOpeningPrice", "dateTrade", "", "optionMaturityDate", "Ljava/util/Date;", "optionMaturityDateUnix", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/StockDetail;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;DDILjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Long;Ljava/util/Date;)V", "withDetail", "(Lrico/com/br/library/bull/socketsdk/data/model/StockDetail;)Lrico/com/br/library/bull/socketsdk/data/model/Quote;", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lrico/com/br/library/bull/socketsdk/data/model/StockDetail;", "component4", "()Ljava/lang/Double;", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "()D", "component18", "component19", "()I", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "()Ljava/lang/Long;", "component27", "()Ljava/util/Date;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/StockDetail;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;DDILjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Long;Ljava/util/Date;)Lrico/com/br/library/bull/socketsdk/data/model/Quote;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getName", "getDescription", "Lrico/com/br/library/bull/socketsdk/data/model/StockDetail;", "getDetail", "Ljava/lang/Double;", "getValue", "getOpening", "getBestBuyValue", "getBestBuyQuantity", "getBestSellValue", "getBestSellQuantity", "getPreviousClosing", "getClosing", "getLowValue", "getHighValue", "getNetChange", "getStatus", "getLastTime", "D", "getAvailableQuantity", "getWinLossValue", "I", "getTickDirection", "getVWap", "getFinancialVolume", "getNumberOfTrades", "getTheoreticalOpeningQty", "getTheoreticalOpeningPrice", "getDateTrade", "Ljava/lang/Long;", "getOptionMaturityDate", "Ljava/util/Date;", "getOptionMaturityDateUnix"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Quote implements Parcelable {
    public static final Parcelable.Creator<Quote> CREATOR = new Creator();
    private final double availableQuantity;
    private final Double bestBuyQuantity;
    private final Double bestBuyValue;
    private final Double bestSellQuantity;
    private final Double bestSellValue;
    private final Double closing;
    private final String dateTrade;
    private final String description;
    private final StockDetail detail;
    private final Double financialVolume;
    private final Double highValue;
    private final String lastTime;
    private final Double lowValue;
    private final String name;
    private final Double netChange;
    private final Double numberOfTrades;
    private final Double opening;
    private final Long optionMaturityDate;
    private final Date optionMaturityDateUnix;
    private final Double previousClosing;
    private final String status;
    private final Double theoreticalOpeningPrice;
    private final Double theoreticalOpeningQty;
    private final int tickDirection;
    private final Double vWap;
    private final Double value;
    private final double winLossValue;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public Quote(String str, String str2, StockDetail stockDetail, Double d, Double d2, Double d3, Double d4, Double d5, Double d6, Double d7, Double d8, Double d9, Double d10, Double d11, String str3, String str4, double d12, double d13, int i, Double d14, Double d15, Double d16, Double d17, Double d18, String str5, Long l, Date date) {
        this.name = str;
        this.description = str2;
        this.detail = stockDetail;
        this.value = d;
        this.opening = d2;
        this.bestBuyValue = d3;
        this.bestBuyQuantity = d4;
        this.bestSellValue = d5;
        this.bestSellQuantity = d6;
        this.previousClosing = d7;
        this.closing = d8;
        this.lowValue = d9;
        this.highValue = d10;
        this.netChange = d11;
        this.status = str3;
        this.lastTime = str4;
        this.availableQuantity = d12;
        this.winLossValue = d13;
        this.tickDirection = i;
        this.vWap = d14;
        this.financialVolume = d15;
        this.numberOfTrades = d16;
        this.theoreticalOpeningQty = d17;
        this.theoreticalOpeningPrice = d18;
        this.dateTrade = str5;
        this.optionMaturityDate = l;
        this.optionMaturityDateUnix = date;
    }

    public /* synthetic */ Quote(String str, String str2, StockDetail stockDetail, Double d, Double d2, Double d3, Double d4, Double d5, Double d6, Double d7, Double d8, Double d9, Double d10, Double d11, String str3, String str4, double d12, double d13, int i, Double d14, Double d15, Double d16, Double d17, Double d18, String str5, Long l, Date date, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : stockDetail, (i2 & 8) != 0 ? null : d, (i2 & 16) != 0 ? null : d2, (i2 & 32) != 0 ? null : d3, (i2 & 64) != 0 ? null : d4, (i2 & 128) != 0 ? null : d5, (i2 & 256) != 0 ? null : d6, (i2 & 512) != 0 ? null : d7, (i2 & 1024) != 0 ? null : d8, (i2 & 2048) != 0 ? null : d9, (i2 & 4096) != 0 ? null : d10, (i2 & 8192) != 0 ? null : d11, (i2 & 16384) != 0 ? null : str3, (i2 & 32768) != 0 ? null : str4, (i2 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? 0.0d : d12, (i2 & 131072) == 0 ? d13 : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, (i2 & 262144) != 0 ? 0 : i, (i2 & 524288) != 0 ? null : d14, (i2 & 1048576) != 0 ? null : d15, (i2 & 2097152) != 0 ? null : d16, (i2 & ErrorCode.YT_SDK_VERIFY_ERROR) != 0 ? null : d17, (i2 & 8388608) != 0 ? null : d18, (i2 & 16777216) != 0 ? null : str5, (i2 & 33554432) != 0 ? null : l, (i2 & 67108864) != 0 ? null : date);
    }

    public final Quote withDetail(StockDetail detail) {
        return copy$default(this, null, null, detail, null, null, null, null, null, null, null, null, null, null, null, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 0, null, null, null, null, null, null, null, null, 134217723, null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.name);
        dest.writeString(this.description);
        StockDetail stockDetail = this.detail;
        if (stockDetail == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stockDetail.writeToParcel(dest, flags);
        }
        Double d = this.value;
        if (d == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        Double d2 = this.opening;
        if (d2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d2.doubleValue());
        }
        Double d3 = this.bestBuyValue;
        if (d3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d3.doubleValue());
        }
        Double d4 = this.bestBuyQuantity;
        if (d4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d4.doubleValue());
        }
        Double d5 = this.bestSellValue;
        if (d5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d5.doubleValue());
        }
        Double d6 = this.bestSellQuantity;
        if (d6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d6.doubleValue());
        }
        Double d7 = this.previousClosing;
        if (d7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d7.doubleValue());
        }
        Double d8 = this.closing;
        if (d8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d8.doubleValue());
        }
        Double d9 = this.lowValue;
        if (d9 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d9.doubleValue());
        }
        Double d10 = this.highValue;
        if (d10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d10.doubleValue());
        }
        Double d11 = this.netChange;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        dest.writeString(this.status);
        dest.writeString(this.lastTime);
        dest.writeDouble(this.availableQuantity);
        dest.writeDouble(this.winLossValue);
        dest.writeInt(this.tickDirection);
        Double d12 = this.vWap;
        if (d12 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d12.doubleValue());
        }
        Double d13 = this.financialVolume;
        if (d13 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d13.doubleValue());
        }
        Double d14 = this.numberOfTrades;
        if (d14 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d14.doubleValue());
        }
        Double d15 = this.theoreticalOpeningQty;
        if (d15 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d15.doubleValue());
        }
        Double d16 = this.theoreticalOpeningPrice;
        if (d16 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d16.doubleValue());
        }
        dest.writeString(this.dateTrade);
        Long l = this.optionMaturityDate;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeSerializable(this.optionMaturityDateUnix);
    }

    public final String toString() {
        String str = this.name;
        String str2 = this.description;
        StockDetail stockDetail = this.detail;
        Double d = this.value;
        Double d2 = this.opening;
        Double d3 = this.bestBuyValue;
        Double d4 = this.bestBuyQuantity;
        Double d5 = this.bestSellValue;
        Double d6 = this.bestSellQuantity;
        Double d7 = this.previousClosing;
        Double d8 = this.closing;
        Double d9 = this.lowValue;
        Double d10 = this.highValue;
        Double d11 = this.netChange;
        String str3 = this.status;
        String str4 = this.lastTime;
        double d12 = this.availableQuantity;
        double d13 = this.winLossValue;
        int i = this.tickDirection;
        Double d14 = this.vWap;
        Double d15 = this.financialVolume;
        Double d16 = this.numberOfTrades;
        Double d17 = this.theoreticalOpeningQty;
        Double d18 = this.theoreticalOpeningPrice;
        String str5 = this.dateTrade;
        Long l = this.optionMaturityDate;
        Date date = this.optionMaturityDateUnix;
        StringBuilder sb = new StringBuilder("Quote(name=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", detail=");
        sb.append(stockDetail);
        sb.append(", value=");
        sb.append(d);
        sb.append(", opening=");
        sb.append(d2);
        sb.append(", bestBuyValue=");
        sb.append(d3);
        sb.append(", bestBuyQuantity=");
        sb.append(d4);
        sb.append(", bestSellValue=");
        sb.append(d5);
        sb.append(", bestSellQuantity=");
        sb.append(d6);
        sb.append(", previousClosing=");
        sb.append(d7);
        sb.append(", closing=");
        sb.append(d8);
        sb.append(", lowValue=");
        sb.append(d9);
        sb.append(", highValue=");
        sb.append(d10);
        sb.append(", netChange=");
        sb.append(d11);
        sb.append(", status=");
        sb.append(str3);
        sb.append(", lastTime=");
        sb.append(str4);
        sb.append(", availableQuantity=");
        sb.append(d12);
        sb.append(", winLossValue=");
        sb.append(d13);
        sb.append(", tickDirection=");
        sb.append(i);
        sb.append(", vWap=");
        sb.append(d14);
        sb.append(", financialVolume=");
        sb.append(d15);
        sb.append(", numberOfTrades=");
        sb.append(d16);
        sb.append(", theoreticalOpeningQty=");
        sb.append(d17);
        sb.append(", theoreticalOpeningPrice=");
        sb.append(d18);
        sb.append(", dateTrade=");
        sb.append(str5);
        sb.append(", optionMaturityDate=");
        sb.append(l);
        sb.append(", optionMaturityDateUnix=");
        sb.append(date);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode;
        int i;
        int i2;
        String str = this.name;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        String str2 = this.description;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        StockDetail stockDetail = this.detail;
        int iHashCode4 = stockDetail == null ? 0 : stockDetail.hashCode();
        Double d = this.value;
        int iHashCode5 = d == null ? 0 : d.hashCode();
        Double d2 = this.opening;
        int iHashCode6 = d2 == null ? 0 : d2.hashCode();
        Double d3 = this.bestBuyValue;
        int iHashCode7 = d3 == null ? 0 : d3.hashCode();
        Double d4 = this.bestBuyQuantity;
        int iHashCode8 = d4 == null ? 0 : d4.hashCode();
        Double d5 = this.bestSellValue;
        int iHashCode9 = d5 == null ? 0 : d5.hashCode();
        Double d6 = this.bestSellQuantity;
        int iHashCode10 = d6 == null ? 0 : d6.hashCode();
        Double d7 = this.previousClosing;
        int iHashCode11 = d7 == null ? 0 : d7.hashCode();
        Double d8 = this.closing;
        int iHashCode12 = d8 == null ? 0 : d8.hashCode();
        Double d9 = this.lowValue;
        int iHashCode13 = d9 == null ? 0 : d9.hashCode();
        Double d10 = this.highValue;
        int iHashCode14 = d10 == null ? 0 : d10.hashCode();
        Double d11 = this.netChange;
        int iHashCode15 = d11 == null ? 0 : d11.hashCode();
        String str3 = this.status;
        int iHashCode16 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.lastTime;
        if (str4 == null) {
            i = iHashCode14;
            i2 = iHashCode15;
            iHashCode = 0;
        } else {
            iHashCode = str4.hashCode();
            i = iHashCode14;
            i2 = iHashCode15;
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.availableQuantity);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.winLossValue);
        int i3 = this.tickDirection;
        Double d12 = this.vWap;
        int iHashCode17 = d12 == null ? 0 : d12.hashCode();
        Double d13 = this.financialVolume;
        int iHashCode18 = d13 == null ? 0 : d13.hashCode();
        Double d14 = this.numberOfTrades;
        int iHashCode19 = d14 == null ? 0 : d14.hashCode();
        Double d15 = this.theoreticalOpeningQty;
        int iHashCode20 = d15 == null ? 0 : d15.hashCode();
        Double d16 = this.theoreticalOpeningPrice;
        int iHashCode21 = d16 == null ? 0 : d16.hashCode();
        String str5 = this.dateTrade;
        int iHashCode22 = str5 == null ? 0 : str5.hashCode();
        Long l = this.optionMaturityDate;
        int iHashCode23 = l == null ? 0 : l.hashCode();
        Date date = this.optionMaturityDateUnix;
        return (((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + i) * 31) + i2) * 31) + iHashCode16) * 31) + iHashCode) * 31) + iM) * 31) + iM2) * 31) + i3) * 31) + iHashCode17) * 31) + iHashCode18) * 31) + iHashCode19) * 31) + iHashCode20) * 31) + iHashCode21) * 31) + iHashCode22) * 31) + iHashCode23) * 31) + (date != null ? date.hashCode() : 0);
    }

    public final double getWinLossValue() {
        return this.winLossValue;
    }

    public final Double getValue() {
        return this.value;
    }

    public final Double getVWap() {
        return this.vWap;
    }

    public final int getTickDirection() {
        return this.tickDirection;
    }

    public final Double getTheoreticalOpeningQty() {
        return this.theoreticalOpeningQty;
    }

    public final Double getTheoreticalOpeningPrice() {
        return this.theoreticalOpeningPrice;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Double getPreviousClosing() {
        return this.previousClosing;
    }

    public final Date getOptionMaturityDateUnix() {
        return this.optionMaturityDateUnix;
    }

    public final Long getOptionMaturityDate() {
        return this.optionMaturityDate;
    }

    public final Double getOpening() {
        return this.opening;
    }

    public final Double getNumberOfTrades() {
        return this.numberOfTrades;
    }

    public final Double getNetChange() {
        return this.netChange;
    }

    public final String getName() {
        return this.name;
    }

    public final Double getLowValue() {
        return this.lowValue;
    }

    public final String getLastTime() {
        return this.lastTime;
    }

    public final Double getHighValue() {
        return this.highValue;
    }

    public final Double getFinancialVolume() {
        return this.financialVolume;
    }

    public final StockDetail getDetail() {
        return this.detail;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDateTrade() {
        return this.dateTrade;
    }

    public final Double getClosing() {
        return this.closing;
    }

    public final Double getBestSellValue() {
        return this.bestSellValue;
    }

    public final Double getBestSellQuantity() {
        return this.bestSellQuantity;
    }

    public final Double getBestBuyValue() {
        return this.bestBuyValue;
    }

    public final Double getBestBuyQuantity() {
        return this.bestBuyQuantity;
    }

    public final double getAvailableQuantity() {
        return this.availableQuantity;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Quote)) {
            return false;
        }
        Quote quote = (Quote) other;
        return Intrinsics.areEqual(this.name, quote.name) && Intrinsics.areEqual(this.description, quote.description) && Intrinsics.areEqual(this.detail, quote.detail) && Intrinsics.areEqual((Object) this.value, (Object) quote.value) && Intrinsics.areEqual((Object) this.opening, (Object) quote.opening) && Intrinsics.areEqual((Object) this.bestBuyValue, (Object) quote.bestBuyValue) && Intrinsics.areEqual((Object) this.bestBuyQuantity, (Object) quote.bestBuyQuantity) && Intrinsics.areEqual((Object) this.bestSellValue, (Object) quote.bestSellValue) && Intrinsics.areEqual((Object) this.bestSellQuantity, (Object) quote.bestSellQuantity) && Intrinsics.areEqual((Object) this.previousClosing, (Object) quote.previousClosing) && Intrinsics.areEqual((Object) this.closing, (Object) quote.closing) && Intrinsics.areEqual((Object) this.lowValue, (Object) quote.lowValue) && Intrinsics.areEqual((Object) this.highValue, (Object) quote.highValue) && Intrinsics.areEqual((Object) this.netChange, (Object) quote.netChange) && Intrinsics.areEqual(this.status, quote.status) && Intrinsics.areEqual(this.lastTime, quote.lastTime) && Double.compare(this.availableQuantity, quote.availableQuantity) == 0 && Double.compare(this.winLossValue, quote.winLossValue) == 0 && this.tickDirection == quote.tickDirection && Intrinsics.areEqual((Object) this.vWap, (Object) quote.vWap) && Intrinsics.areEqual((Object) this.financialVolume, (Object) quote.financialVolume) && Intrinsics.areEqual((Object) this.numberOfTrades, (Object) quote.numberOfTrades) && Intrinsics.areEqual((Object) this.theoreticalOpeningQty, (Object) quote.theoreticalOpeningQty) && Intrinsics.areEqual((Object) this.theoreticalOpeningPrice, (Object) quote.theoreticalOpeningPrice) && Intrinsics.areEqual(this.dateTrade, quote.dateTrade) && Intrinsics.areEqual(this.optionMaturityDate, quote.optionMaturityDate) && Intrinsics.areEqual(this.optionMaturityDateUnix, quote.optionMaturityDateUnix);
    }

    public final Quote copy(String name, String description, StockDetail detail, Double value, Double opening, Double bestBuyValue, Double bestBuyQuantity, Double bestSellValue, Double bestSellQuantity, Double previousClosing, Double closing, Double lowValue, Double highValue, Double netChange, String status, String lastTime, double availableQuantity, double winLossValue, int tickDirection, Double vWap, Double financialVolume, Double numberOfTrades, Double theoreticalOpeningQty, Double theoreticalOpeningPrice, String dateTrade, Long optionMaturityDate, Date optionMaturityDateUnix) {
        return new Quote(name, description, detail, value, opening, bestBuyValue, bestBuyQuantity, bestSellValue, bestSellQuantity, previousClosing, closing, lowValue, highValue, netChange, status, lastTime, availableQuantity, winLossValue, tickDirection, vWap, financialVolume, numberOfTrades, theoreticalOpeningQty, theoreticalOpeningPrice, dateTrade, optionMaturityDate, optionMaturityDateUnix);
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getBestSellQuantity() {
        return this.bestSellQuantity;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getBestSellValue() {
        return this.bestSellValue;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getBestBuyQuantity() {
        return this.bestBuyQuantity;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getBestBuyValue() {
        return this.bestBuyValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getOpening() {
        return this.opening;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StockDetail getDetail() {
        return this.detail;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Date getOptionMaturityDateUnix() {
        return this.optionMaturityDateUnix;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Long getOptionMaturityDate() {
        return this.optionMaturityDate;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getDateTrade() {
        return this.dateTrade;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Double getTheoreticalOpeningPrice() {
        return this.theoreticalOpeningPrice;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Double getTheoreticalOpeningQty() {
        return this.theoreticalOpeningQty;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Double getNumberOfTrades() {
        return this.numberOfTrades;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Double getFinancialVolume() {
        return this.financialVolume;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Double getVWap() {
        return this.vWap;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getTickDirection() {
        return this.tickDirection;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final double getWinLossValue() {
        return this.winLossValue;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final double getAvailableQuantity() {
        return this.availableQuantity;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getLastTime() {
        return this.lastTime;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Double getNetChange() {
        return this.netChange;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Double getHighValue() {
        return this.highValue;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Double getLowValue() {
        return this.lowValue;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Quote> {
        @Override // android.os.Parcelable.Creator
        public final Quote[] newArray(int i) {
            return new Quote[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Quote createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "");
            return new Quote(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : StockDetail.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readString(), parcel.readString(), parcel.readDouble(), parcel.readDouble(), parcel.readInt(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), (Date) parcel.readSerializable());
        }
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Double getClosing() {
        return this.closing;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getPreviousClosing() {
        return this.previousClosing;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public static /* synthetic */ Quote copy$default(Quote quote, String str, String str2, StockDetail stockDetail, Double d, Double d2, Double d3, Double d4, Double d5, Double d6, Double d7, Double d8, Double d9, Double d10, Double d11, String str3, String str4, double d12, double d13, int i, Double d14, Double d15, Double d16, Double d17, Double d18, String str5, Long l, Date date, int i2, Object obj) {
        return quote.copy((i2 & 1) != 0 ? quote.name : str, (i2 & 2) != 0 ? quote.description : str2, (i2 & 4) != 0 ? quote.detail : stockDetail, (i2 & 8) != 0 ? quote.value : d, (i2 & 16) != 0 ? quote.opening : d2, (i2 & 32) != 0 ? quote.bestBuyValue : d3, (i2 & 64) != 0 ? quote.bestBuyQuantity : d4, (i2 & 128) != 0 ? quote.bestSellValue : d5, (i2 & 256) != 0 ? quote.bestSellQuantity : d6, (i2 & 512) != 0 ? quote.previousClosing : d7, (i2 & 1024) != 0 ? quote.closing : d8, (i2 & 2048) != 0 ? quote.lowValue : d9, (i2 & 4096) != 0 ? quote.highValue : d10, (i2 & 8192) != 0 ? quote.netChange : d11, (i2 & 16384) != 0 ? quote.status : str3, (i2 & 32768) != 0 ? quote.lastTime : str4, (i2 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? quote.availableQuantity : d12, (i2 & 131072) != 0 ? quote.winLossValue : d13, (i2 & 262144) != 0 ? quote.tickDirection : i, (524288 & i2) != 0 ? quote.vWap : d14, (i2 & 1048576) != 0 ? quote.financialVolume : d15, (i2 & 2097152) != 0 ? quote.numberOfTrades : d16, (i2 & ErrorCode.YT_SDK_VERIFY_ERROR) != 0 ? quote.theoreticalOpeningQty : d17, (i2 & 8388608) != 0 ? quote.theoreticalOpeningPrice : d18, (i2 & 16777216) != 0 ? quote.dateTrade : str5, (i2 & 33554432) != 0 ? quote.optionMaturityDate : l, (i2 & 67108864) != 0 ? quote.optionMaturityDateUnix : date);
    }

    public Quote() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 0, null, null, null, null, null, null, null, null, 134217727, null);
    }
}
