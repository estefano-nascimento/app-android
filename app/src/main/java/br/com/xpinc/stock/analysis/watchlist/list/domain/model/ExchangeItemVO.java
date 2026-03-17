package br.com.xpinc.stock.analysis.watchlist.list.domain.model;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bJ\b\u0086\b\u0018\u00002\u00020\u0001B¡\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001b\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0012\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010!J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010!J\u0012\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b'\u0010$J\u0010\u0010(\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b(\u0010!J\u0012\u0010)\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010!J\u0012\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b,\u0010$J\u0012\u0010-\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b/\u0010$J\u0012\u00100\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b2\u0010\u001fJ\u0010\u00103\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b3\u0010\u001fJ¾\u0001\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b6\u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00107\u001a\u0004\b8\u0010!R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u00107\u001a\u0004\b9\u0010!\"\u0004\b:\u0010;R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010<\u001a\u0004\b=\u0010$\"\u0004\b>\u0010?R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u00107\u001a\u0004\b@\u0010!\"\u0004\bA\u0010;R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u00107\u001a\u0004\bB\u0010!\"\u0004\bC\u0010;R$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010<\u001a\u0004\bD\u0010$\"\u0004\bE\u0010?R\"\u0010\n\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u00107\u001a\u0004\bF\u0010!\"\u0004\bG\u0010;R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010H\u001a\u0004\b\f\u0010*\"\u0004\bI\u0010JR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u00107\u001a\u0004\bK\u0010!\"\u0004\bL\u0010;R$\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010<\u001a\u0004\bM\u0010$\"\u0004\bN\u0010?R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010O\u001a\u0004\bP\u0010.\"\u0004\bQ\u0010RR$\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010<\u001a\u0004\bS\u0010$\"\u0004\bT\u0010?R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010U\u001a\u0004\bV\u00101\"\u0004\bW\u0010XR\"\u0010\u0014\u001a\u00020\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010Y\u001a\u0004\b\u0014\u0010\u001f\"\u0004\bZ\u0010[R\"\u0010\u0015\u001a\u00020\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010Y\u001a\u0004\b\u0015\u0010\u001f\"\u0004\b\\\u0010["}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/ExchangeItemVO;", "", "", "text", "value", "", "valueOriginal", "asset", "assetImageUrl", "oldValueOriginal", "time", "", "isSale", "symbolName", "previousClosing", "", "maxLength", "valuePercentage", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/GraphVO;", "graph", "isUpdating", "isPositive", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/GraphVO;ZZ)V", "other", "contentEquals", "(Ljava/lang/Object;)Z", "equals", "hashCode", "()I", "newValueIsBiggerThanLastValue", "()Z", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Double;", "component4", "component5", "component6", "component7", "component8", "()Ljava/lang/Boolean;", "component9", "component10", "component11", "()Ljava/lang/Integer;", "component12", "component13", "()Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/GraphVO;", "component14", "component15", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/GraphVO;ZZ)Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/ExchangeItemVO;", "toString", "Ljava/lang/String;", "getText", "getValue", "setValue", "(Ljava/lang/String;)V", "Ljava/lang/Double;", "getValueOriginal", "setValueOriginal", "(Ljava/lang/Double;)V", "getAsset", "setAsset", "getAssetImageUrl", "setAssetImageUrl", "getOldValueOriginal", "setOldValueOriginal", "getTime", "setTime", "Ljava/lang/Boolean;", "setSale", "(Ljava/lang/Boolean;)V", "getSymbolName", "setSymbolName", "getPreviousClosing", "setPreviousClosing", "Ljava/lang/Integer;", "getMaxLength", "setMaxLength", "(Ljava/lang/Integer;)V", "getValuePercentage", "setValuePercentage", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/GraphVO;", "getGraph", "setGraph", "(Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/GraphVO;)V", "Z", "setUpdating", "(Z)V", "setPositive"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ExchangeItemVO {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private String asset;
    private String assetImageUrl;
    private GraphVO graph;
    private boolean isPositive;
    private Boolean isSale;
    private boolean isUpdating;
    private Integer maxLength;
    private Double oldValueOriginal;
    private Double previousClosing;
    private String symbolName;
    private final String text;
    private String time;
    private String value;
    private Double valueOriginal;
    private Double valuePercentage;

    public ExchangeItemVO(String str, String str2, Double d, String str3, String str4, Double d2, String str5, Boolean bool, String str6, Double d3, Integer num, Double d4, GraphVO graphVO, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str5, "");
        this.text = str;
        this.value = str2;
        this.valueOriginal = d;
        this.asset = str3;
        this.assetImageUrl = str4;
        this.oldValueOriginal = d2;
        this.time = str5;
        this.isSale = bool;
        this.symbolName = str6;
        this.previousClosing = d3;
        this.maxLength = num;
        this.valuePercentage = d4;
        this.graph = graphVO;
        this.isUpdating = z;
        this.isPositive = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ ExchangeItemVO(java.lang.String r22, java.lang.String r23, java.lang.Double r24, java.lang.String r25, java.lang.String r26, java.lang.Double r27, java.lang.String r28, java.lang.Boolean r29, java.lang.String r30, java.lang.Double r31, java.lang.Integer r32, java.lang.Double r33, br.com.xpinc.stock.analysis.watchlist.list.domain.model.GraphVO r34, boolean r35, boolean r36, int r37, kotlin.jvm.internal.DefaultConstructorMarker r38) {
        /*
            r21 = this;
            r0 = r37
            r1 = r0 & 32
            r2 = 0
            r4 = 2
            if (r1 == 0) goto L18
            int r1 = br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO.FlutterError
            int r1 = r1 + 121
            int r5 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO.ColorUtils = r5
            int r1 = r1 % r4
            java.lang.Double r1 = java.lang.Double.valueOf(r2)
            r11 = r1
            goto L1a
        L18:
            r11 = r27
        L1a:
            r1 = r0 & 128(0x80, float:1.8E-43)
            r5 = 0
            if (r1 == 0) goto L21
            r13 = r5
            goto L23
        L21:
            r13 = r29
        L23:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L2c
            int r1 = r4 % r4
            r18 = r5
            goto L2e
        L2c:
            r18 = r34
        L2e:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            r5 = 0
            if (r1 == 0) goto L44
            int r1 = br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO.ColorUtils
            int r1 = r1 + 111
            int r6 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO.FlutterError = r6
            int r1 = r1 % r4
            if (r1 == 0) goto L3f
            goto L41
        L3f:
            int r1 = r4 % r4
        L41:
            r19 = r5
            goto L46
        L44:
            r19 = r35
        L46:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L7e
            if (r33 == 0) goto L66
            int r0 = br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO.ColorUtils
            int r0 = r0 + 17
            int r1 = r0 % 128
            br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO.FlutterError = r1
            int r0 = r0 % r4
            if (r0 == 0) goto L5f
            double r0 = r33.doubleValue()
            r6 = 45
            int r6 = r6 / r5
            goto L63
        L5f:
            double r0 = r33.doubleValue()
        L63:
            int r6 = r4 % r4
            goto L67
        L66:
            r0 = r2
        L67:
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L7b
            int r0 = br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO.ColorUtils
            int r0 = r0 + 47
            int r1 = r0 % 128
            br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO.FlutterError = r1
            int r0 = r0 % r4
            if (r0 == 0) goto L77
            goto L7b
        L77:
            r0 = 1
            r20 = r0
            goto L80
        L7b:
            r20 = r5
            goto L80
        L7e:
            r20 = r36
        L80:
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r26
            r12 = r28
            r14 = r30
            r15 = r31
            r16 = r32
            r17 = r33
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO.<init>(java.lang.String, java.lang.String, java.lang.Double, java.lang.String, java.lang.String, java.lang.Double, java.lang.String, java.lang.Boolean, java.lang.String, java.lang.Double, java.lang.Integer, java.lang.Double, br.com.xpinc.stock.analysis.watchlist.list.domain.model.GraphVO, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final boolean contentEquals(Object other) {
        double dDoubleValue;
        boolean z;
        int i = 2 % 2;
        if (!Intrinsics.areEqual(this, other)) {
            int i2 = FlutterError + 3;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        Intrinsics.checkNotNull(other, "");
        ExchangeItemVO exchangeItemVO = (ExchangeItemVO) other;
        if (exchangeItemVO.value == null) {
            int i4 = ColorUtils + 79;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            exchangeItemVO.value = this.value;
        }
        if (exchangeItemVO.valuePercentage == null) {
            Double d = this.valuePercentage;
            exchangeItemVO.valuePercentage = d;
            if (d != null) {
                dDoubleValue = d.doubleValue();
                int i6 = FlutterError + 71;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            } else {
                dDoubleValue = 0.0d;
            }
            if (dDoubleValue >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                int i8 = FlutterError + 43;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                z = true;
            } else {
                z = false;
            }
            exchangeItemVO.isPositive = z;
        }
        if (exchangeItemVO.previousClosing == null) {
            exchangeItemVO.previousClosing = this.previousClosing;
        }
        if (exchangeItemVO.graph == null) {
            exchangeItemVO.graph = this.graph;
        }
        if (exchangeItemVO.symbolName == null) {
            int i10 = ColorUtils + 39;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            exchangeItemVO.symbolName = this.symbolName;
        }
        if (exchangeItemVO.isSale == null) {
            exchangeItemVO.isSale = this.isSale;
            int i12 = FlutterError + 79;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
        }
        if (!Intrinsics.areEqual(this.isSale, exchangeItemVO.isSale) || !Intrinsics.areEqual(this.value, exchangeItemVO.value) || !Intrinsics.areEqual(this.valuePercentage, exchangeItemVO.valuePercentage) || (!Intrinsics.areEqual(this.graph, exchangeItemVO.graph))) {
            return false;
        }
        int i14 = FlutterError + 17;
        ColorUtils = i14 % 128;
        int i15 = i14 % 2;
        return true;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 51;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "");
        if (!Intrinsics.areEqual(this.text, ((ExchangeItemVO) other).text)) {
            int i4 = ColorUtils;
            int i5 = i4 + 115;
            FlutterError = i5 % 128;
            z = i5 % 2 != 0;
            int i6 = i4 + 87;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.text;
        if (str != null) {
            iHashCode = str.hashCode();
            int i2 = ColorUtils + 21;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        } else {
            iHashCode = 0;
        }
        int i4 = ColorUtils + 93;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean newValueIsBiggerThanLastValue() {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.Double r1 = r9.oldValueOriginal
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L4d
            java.lang.Number r1 = (java.lang.Number) r1
            double r4 = r1.doubleValue()
            java.lang.Double r1 = r9.valueOriginal
            if (r1 == 0) goto L37
            int r6 = br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO.FlutterError
            int r6 = r6 + 123
            int r7 = r6 % 128
            br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO.ColorUtils = r7
            int r6 = r6 % r0
            if (r6 == 0) goto L2b
            double r6 = r1.doubleValue()
            int r1 = java.lang.Double.compare(r6, r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L38
        L2b:
            double r0 = r1.doubleValue()
            int r0 = java.lang.Double.compare(r0, r4)
            java.lang.Integer.valueOf(r0)
            throw r3
        L37:
            r1 = r3
        L38:
            if (r1 == 0) goto L4d
            int r1 = r1.intValue()
            int r4 = br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO.ColorUtils
            int r4 = r4 + 107
            int r5 = r4 % 128
            br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO.FlutterError = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L4e
            r4 = 3
            int r4 = r4 / 5
            goto L4e
        L4d:
            r1 = r2
        L4e:
            java.lang.Double r4 = r9.oldValueOriginal
            if (r4 == 0) goto L88
            java.lang.Number r4 = (java.lang.Number) r4
            double r4 = r4.doubleValue()
            java.lang.Double r6 = r9.valueOriginal
            if (r6 == 0) goto L80
            int r7 = br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO.ColorUtils
            int r7 = r7 + 33
            int r8 = r7 % 128
            br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO.FlutterError = r8
            int r7 = r7 % r0
            if (r7 != 0) goto L74
            double r6 = r6.doubleValue()
            int r0 = java.lang.Double.compare(r6, r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            goto L80
        L74:
            double r0 = r6.doubleValue()
            int r0 = java.lang.Double.compare(r0, r4)
            java.lang.Integer.valueOf(r0)
            throw r3
        L80:
            if (r3 == 0) goto L88
            int r0 = r3.intValue()
            if (r0 > 0) goto L8a
        L88:
            if (r1 != 0) goto L8b
        L8a:
            r2 = 1
        L8b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO.newValueIsBiggerThanLastValue():boolean");
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.text;
        String str2 = this.value;
        Double d = this.valueOriginal;
        String str3 = this.asset;
        String str4 = this.assetImageUrl;
        Double d2 = this.oldValueOriginal;
        String str5 = this.time;
        Boolean bool = this.isSale;
        String str6 = this.symbolName;
        Double d3 = this.previousClosing;
        Integer num = this.maxLength;
        Double d4 = this.valuePercentage;
        GraphVO graphVO = this.graph;
        boolean z = this.isUpdating;
        boolean z2 = this.isPositive;
        StringBuilder sb = new StringBuilder("ExchangeItemVO(text=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", valueOriginal=");
        sb.append(d);
        sb.append(", asset=");
        sb.append(str3);
        sb.append(", assetImageUrl=");
        sb.append(str4);
        sb.append(", oldValueOriginal=");
        sb.append(d2);
        sb.append(", time=");
        sb.append(str5);
        sb.append(", isSale=");
        sb.append(bool);
        sb.append(", symbolName=");
        sb.append(str6);
        sb.append(", previousClosing=");
        sb.append(d3);
        sb.append(", maxLength=");
        sb.append(num);
        sb.append(", valuePercentage=");
        sb.append(d4);
        sb.append(", graph=");
        sb.append(graphVO);
        sb.append(", isUpdating=");
        sb.append(z);
        sb.append(", isPositive=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 95 / 0;
        }
        return string;
    }

    public final void setValuePercentage(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 7;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.valuePercentage = d;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 95;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setValueOriginal(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.valueOriginal = d;
        int i5 = i2 + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setValue(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.value = str;
        int i5 = i3 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setUpdating(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.isUpdating = z;
        int i5 = i3 + 105;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setTime(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.time = str;
        int i4 = FlutterError + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setSymbolName(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.symbolName = str;
        if (i3 == 0) {
            int i4 = 39 / 0;
        }
    }

    public final void setSale(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.isSale = bool;
        if (i4 != 0) {
            int i5 = 36 / 0;
        }
        int i6 = i3 + 37;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setPreviousClosing(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.previousClosing = d;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setPositive(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 73;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.isPositive = z;
        int i5 = i2 + 9;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setOldValueOriginal(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.oldValueOriginal = d;
        int i5 = i3 + 69;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setMaxLength(Integer num) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.maxLength = num;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setGraph(GraphVO graphVO) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.graph = graphVO;
        int i5 = i2 + 27;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setAssetImageUrl(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.assetImageUrl = str;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 33;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setAsset(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.asset = str;
        int i5 = i3 + 63;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final boolean isUpdating() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 67;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isUpdating;
        int i5 = i2 + 85;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final Boolean isSale() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Boolean bool = this.isSale;
        int i5 = i3 + 107;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final boolean isPositive() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isPositive;
        int i5 = i2 + 61;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 76 / 0;
        }
        return z;
    }

    public final Double getValuePercentage() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.valuePercentage;
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        return d;
    }

    public final Double getValueOriginal() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.valueOriginal;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getValue() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.value;
            int i4 = 78 / 0;
        } else {
            str = this.value;
        }
        int i5 = i3 + 59;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 80 / 0;
        }
        return str;
    }

    public final String getTime() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 73;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.time;
        int i5 = i2 + 97;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.text;
        int i4 = i2 + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getSymbolName() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.symbolName;
        int i5 = i3 + 117;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Double getPreviousClosing() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 23;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.previousClosing;
        int i4 = i2 + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double getOldValueOriginal() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.oldValueOriginal;
        int i5 = i3 + 11;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Integer getMaxLength() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.maxLength;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final GraphVO getGraph() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        GraphVO graphVO = this.graph;
        if (i3 != 0) {
            int i4 = 85 / 0;
        }
        return graphVO;
    }

    public final String getAssetImageUrl() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.assetImageUrl;
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAsset() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.asset;
        int i5 = i3 + 91;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 45 / 0;
        }
        return str;
    }

    public final ExchangeItemVO copy(String text, String value, Double valueOriginal, String asset, String assetImageUrl, Double oldValueOriginal, String time, Boolean isSale, String symbolName, Double previousClosing, Integer maxLength, Double valuePercentage, GraphVO graph, boolean isUpdating, boolean isPositive) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(time, "");
        ExchangeItemVO exchangeItemVO = new ExchangeItemVO(text, value, valueOriginal, asset, assetImageUrl, oldValueOriginal, time, isSale, symbolName, previousClosing, maxLength, valuePercentage, graph, isUpdating, isPositive);
        int i2 = ColorUtils + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 71 / 0;
        }
        return exchangeItemVO;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.symbolName;
        int i5 = i2 + 89;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 25 / 0;
        }
        return str;
    }

    public final Boolean component8() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isSale;
        }
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.time;
        int i4 = i2 + 107;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Double component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.oldValueOriginal;
        int i5 = i3 + 13;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component5() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.assetImageUrl;
            int i4 = 92 / 0;
        } else {
            str = this.assetImageUrl;
        }
        int i5 = i3 + 95;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            str = this.asset;
            int i4 = 29 / 0;
        } else {
            str = this.asset;
        }
        int i5 = i3 + 49;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.valueOriginal;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 109;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 89;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 63 / 0;
        }
        return str;
    }

    public final boolean component15() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 11;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isPositive;
        int i5 = i2 + 5;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component14() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isUpdating;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final GraphVO component13() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        GraphVO graphVO = this.graph;
        int i4 = i3 + 81;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return graphVO;
        }
        obj.hashCode();
        throw null;
    }

    public final Double component12() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 51;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Double d = this.valuePercentage;
        int i4 = i2 + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Integer component11() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.maxLength;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component10() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 59;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.previousClosing;
        int i5 = i2 + 83;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 73;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.text;
            int i4 = 0 / 0;
        } else {
            str = this.text;
        }
        int i5 = i2 + 17;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ExchangeItemVO copy$default(ExchangeItemVO exchangeItemVO, String str, String str2, Double d, String str3, String str4, Double d2, String str5, Boolean bool, String str6, Double d3, Integer num, Double d4, GraphVO graphVO, boolean z, boolean z2, int i, Object obj) {
        String str7;
        String str8;
        Double d5;
        String str9;
        Boolean bool2;
        Integer num2;
        GraphVO graphVO2;
        GraphVO graphVO3;
        boolean z3;
        int i2 = 2 % 2;
        int i3 = FlutterError + 93;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 89;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str7 = exchangeItemVO.text;
        } else {
            str7 = str;
        }
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i8 = i4 + 81;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                String str10 = exchangeItemVO.value;
                throw null;
            }
            str8 = exchangeItemVO.value;
        } else {
            str8 = str2;
        }
        Double d6 = (i & 4) != 0 ? exchangeItemVO.valueOriginal : d;
        String str11 = (i & 8) != 0 ? exchangeItemVO.asset : str3;
        String str12 = (i & 16) != 0 ? exchangeItemVO.assetImageUrl : str4;
        if ((i & 32) != 0) {
            int i9 = i4 + 87;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                Double d7 = exchangeItemVO.oldValueOriginal;
                obj2.hashCode();
                throw null;
            }
            d5 = exchangeItemVO.oldValueOriginal;
        } else {
            d5 = d2;
        }
        if ((i & 64) != 0) {
            int i10 = FlutterError + 101;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            str9 = exchangeItemVO.time;
        } else {
            str9 = str5;
        }
        if ((i & 128) != 0) {
            int i12 = ColorUtils + 99;
            FlutterError = i12 % 128;
            if (i12 % 2 != 0) {
                Boolean bool3 = exchangeItemVO.isSale;
                throw null;
            }
            bool2 = exchangeItemVO.isSale;
        } else {
            bool2 = bool;
        }
        String str13 = (i & 256) != 0 ? exchangeItemVO.symbolName : str6;
        Double d8 = (i & 512) != 0 ? exchangeItemVO.previousClosing : d3;
        if ((i & 1024) != 0) {
            num2 = exchangeItemVO.maxLength;
            int i13 = ColorUtils + 39;
            FlutterError = i13 % 128;
            int i14 = i13 % 2;
        } else {
            num2 = num;
        }
        Double d9 = (i & 2048) != 0 ? exchangeItemVO.valuePercentage : d4;
        if ((i & 4096) != 0) {
            int i15 = FlutterError + 39;
            ColorUtils = i15 % 128;
            int i16 = i15 % 2;
            graphVO2 = exchangeItemVO.graph;
            if (i16 == 0) {
                int i17 = 67 / 0;
            }
        } else {
            graphVO2 = graphVO;
        }
        if ((i & 8192) != 0) {
            int i18 = FlutterError + 29;
            graphVO3 = graphVO2;
            ColorUtils = i18 % 128;
            int i19 = i18 % 2;
            z3 = exchangeItemVO.isUpdating;
        } else {
            graphVO3 = graphVO2;
            z3 = z;
        }
        return exchangeItemVO.copy(str7, str8, d6, str11, str12, d5, str9, bool2, str13, d8, num2, d9, graphVO3, z3, (i & 16384) != 0 ? exchangeItemVO.isPositive : z2);
    }
}
