package br.com.xpinc.stock.dynamic.data.model;

import br.com.xpinc.stock.dynamic.domain.DynamicComparable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b?\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001a\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010 J\u0012\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010 J\u0012\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b)\u0010#J\u0012\u0010*\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b,\u0010#J\u0012\u0010-\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b/\u0010\u001eJ\u0010\u00100\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b0\u0010\u001eJ¦\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b3\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010 R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u00104\u001a\u0004\b6\u0010 \"\u0004\b7\u00108R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u00109\u001a\u0004\b:\u0010#\"\u0004\b;\u0010<R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u00109\u001a\u0004\b=\u0010#\"\u0004\b>\u0010<R\"\u0010\b\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u00104\u001a\u0004\b?\u0010 \"\u0004\b@\u00108R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010A\u001a\u0004\b\n\u0010'\"\u0004\bB\u0010CR$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u00104\u001a\u0004\bD\u0010 \"\u0004\bE\u00108R$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u00109\u001a\u0004\bF\u0010#\"\u0004\bG\u0010<R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010H\u001a\u0004\bI\u0010+\"\u0004\bJ\u0010KR$\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u00109\u001a\u0004\bL\u0010#\"\u0004\bM\u0010<R$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010N\u001a\u0004\bO\u0010.\"\u0004\bP\u0010QR\"\u0010\u0012\u001a\u00020\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010R\u001a\u0004\b\u0012\u0010\u001e\"\u0004\bS\u0010TR\"\u0010\u0013\u001a\u00020\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010R\u001a\u0004\b\u0013\u0010\u001e\"\u0004\bU\u0010T"}, d2 = {"Lbr/com/xpinc/stock/dynamic/data/model/ExchangeItemVO;", "Lbr/com/xpinc/stock/dynamic/domain/DynamicComparable;", "", "text", "value", "", "valueOriginal", "oldValueOriginal", "time", "", "isSale", "symbolName", "previousClosing", "", "maxLength", "valuePercentage", "Lbr/com/xpinc/stock/dynamic/data/model/GraphVO;", "graph", "isUpdating", "isPositive", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Lbr/com/xpinc/stock/dynamic/data/model/GraphVO;ZZ)V", "", "other", "contentEquals", "(Ljava/lang/Object;)Z", "equals", "hashCode", "()I", "newValueIsBiggerThanLastValue", "()Z", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Double;", "component4", "component5", "component6", "()Ljava/lang/Boolean;", "component7", "component8", "component9", "()Ljava/lang/Integer;", "component10", "component11", "()Lbr/com/xpinc/stock/dynamic/data/model/GraphVO;", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Lbr/com/xpinc/stock/dynamic/data/model/GraphVO;ZZ)Lbr/com/xpinc/stock/dynamic/data/model/ExchangeItemVO;", "toString", "Ljava/lang/String;", "getText", "getValue", "setValue", "(Ljava/lang/String;)V", "Ljava/lang/Double;", "getValueOriginal", "setValueOriginal", "(Ljava/lang/Double;)V", "getOldValueOriginal", "setOldValueOriginal", "getTime", "setTime", "Ljava/lang/Boolean;", "setSale", "(Ljava/lang/Boolean;)V", "getSymbolName", "setSymbolName", "getPreviousClosing", "setPreviousClosing", "Ljava/lang/Integer;", "getMaxLength", "setMaxLength", "(Ljava/lang/Integer;)V", "getValuePercentage", "setValuePercentage", "Lbr/com/xpinc/stock/dynamic/data/model/GraphVO;", "getGraph", "setGraph", "(Lbr/com/xpinc/stock/dynamic/data/model/GraphVO;)V", "Z", "setUpdating", "(Z)V", "setPositive"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ExchangeItemVO implements DynamicComparable {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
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

    public ExchangeItemVO(String str, String str2, Double d, Double d2, String str3, Boolean bool, String str4, Double d3, Integer num, Double d4, GraphVO graphVO, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str3, "");
        this.text = str;
        this.value = str2;
        this.valueOriginal = d;
        this.oldValueOriginal = d2;
        this.time = str3;
        this.isSale = bool;
        this.symbolName = str4;
        this.previousClosing = d3;
        this.maxLength = num;
        this.valuePercentage = d4;
        this.graph = graphVO;
        this.isUpdating = z;
        this.isPositive = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ExchangeItemVO(String str, String str2, Double d, Double d2, String str3, Boolean bool, String str4, Double d3, Integer num, Double d4, GraphVO graphVO, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Double dValueOf;
        Boolean bool2;
        GraphVO graphVO2;
        boolean z3;
        boolean z4;
        double dDoubleValue;
        if ((i & 8) != 0) {
            int i2 = FlutterError + 101;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        } else {
            dValueOf = d2;
        }
        Object obj = null;
        if ((i & 32) != 0) {
            int i4 = FlutterError + 59;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            bool2 = null;
        } else {
            bool2 = bool;
        }
        if ((i & 1024) != 0) {
            int i5 = IsEnabledMessage + 15;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 48 / 0;
            }
            int i7 = 2 % 2;
            graphVO2 = null;
        } else {
            graphVO2 = graphVO;
        }
        if ((i & 2048) != 0) {
            int i8 = IsEnabledMessage + 29;
            FlutterError = i8 % 128;
            z3 = i8 % 2 != 0;
        } else {
            z3 = z;
        }
        if ((i & 4096) != 0) {
            int i9 = IsEnabledMessage + 17;
            int i10 = i9 % 128;
            FlutterError = i10;
            if (i9 % 2 != 0) {
                throw null;
            }
            if (d4 == null) {
                int i11 = 2 % 2;
                dDoubleValue = 0.0d;
            } else {
                int i12 = i10 + 85;
                IsEnabledMessage = i12 % 128;
                int i13 = i12 % 2;
                dDoubleValue = d4.doubleValue();
            }
            if (dDoubleValue >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                z4 = true;
            } else {
                int i14 = FlutterError + 79;
                IsEnabledMessage = i14 % 128;
                if (i14 % 2 == 0) {
                    int i15 = 5 % 2;
                } else {
                    int i16 = 2 % 2;
                }
                z4 = false;
            }
        } else {
            z4 = z2;
        }
        this(str, str2, d, dValueOf, str3, bool2, str4, d3, num, d4, graphVO2, z3, z4);
    }

    @Override // br.com.xpinc.stock.dynamic.domain.DynamicComparable
    public final boolean contentEquals(Object other) {
        boolean z;
        int i = 2 % 2;
        if (!Intrinsics.areEqual(this, other)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "");
        ExchangeItemVO exchangeItemVO = (ExchangeItemVO) other;
        if (exchangeItemVO.value == null) {
            exchangeItemVO.value = this.value;
        }
        if (exchangeItemVO.valuePercentage == null) {
            Double d = this.valuePercentage;
            exchangeItemVO.valuePercentage = d;
            if ((d != null ? d.doubleValue() : 0.0d) >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                int i2 = IsEnabledMessage;
                int i3 = i2 + 53;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 119;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                z = true;
            } else {
                z = false;
            }
            exchangeItemVO.isPositive = z;
        }
        if (exchangeItemVO.previousClosing == null) {
            int i7 = FlutterError + 57;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            exchangeItemVO.previousClosing = this.previousClosing;
        }
        if (exchangeItemVO.graph == null) {
            int i9 = FlutterError + 125;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            exchangeItemVO.graph = this.graph;
        }
        if (exchangeItemVO.symbolName == null) {
            exchangeItemVO.symbolName = this.symbolName;
        }
        if (exchangeItemVO.isSale == null) {
            exchangeItemVO.isSale = this.isSale;
        }
        if (Intrinsics.areEqual(this.isSale, exchangeItemVO.isSale)) {
            int i11 = FlutterError + 59;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            if (!(!Intrinsics.areEqual(this.value, exchangeItemVO.value)) && Intrinsics.areEqual(this.valuePercentage, exchangeItemVO.valuePercentage) && Intrinsics.areEqual(this.graph, exchangeItemVO.graph)) {
                int i13 = IsEnabledMessage + 55;
                FlutterError = i13 % 128;
                return i13 % 2 == 0;
            }
        }
        return false;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 115;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            Intrinsics.checkNotNull(other, "");
            if (Intrinsics.areEqual(this.text, ((ExchangeItemVO) other).text)) {
                return true;
            }
            int i7 = FlutterError + 107;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        int i9 = IsEnabledMessage + 41;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.text;
        if (str == null) {
            return 0;
        }
        int i5 = i3 + 65;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        int iHashCode = str.hashCode();
        if (i6 != 0) {
            int i7 = 76 / 0;
        }
        return iHashCode;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean newValueIsBiggerThanLastValue() {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.Double r1 = r8.oldValueOriginal
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L43
            java.lang.Number r1 = (java.lang.Number) r1
            double r4 = r1.doubleValue()
            java.lang.Double r1 = r8.valueOriginal
            if (r1 == 0) goto L29
            int r6 = br.com.xpinc.stock.dynamic.data.model.ExchangeItemVO.IsEnabledMessage
            int r6 = r6 + 123
            int r7 = r6 % 128
            br.com.xpinc.stock.dynamic.data.model.ExchangeItemVO.FlutterError = r7
            int r6 = r6 % r0
            double r6 = r1.doubleValue()
            int r1 = java.lang.Double.compare(r6, r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L33
        L29:
            int r1 = br.com.xpinc.stock.dynamic.data.model.ExchangeItemVO.IsEnabledMessage
            int r1 = r1 + 105
            int r4 = r1 % 128
            br.com.xpinc.stock.dynamic.data.model.ExchangeItemVO.FlutterError = r4
            int r1 = r1 % r0
            r1 = r2
        L33:
            if (r1 == 0) goto L43
            int r4 = br.com.xpinc.stock.dynamic.data.model.ExchangeItemVO.IsEnabledMessage
            int r4 = r4 + 9
            int r5 = r4 % 128
            br.com.xpinc.stock.dynamic.data.model.ExchangeItemVO.FlutterError = r5
            int r4 = r4 % r0
            int r1 = r1.intValue()
            goto L44
        L43:
            r1 = r3
        L44:
            java.lang.Double r4 = r8.oldValueOriginal
            if (r4 == 0) goto L6f
            java.lang.Number r4 = (java.lang.Number) r4
            double r4 = r4.doubleValue()
            java.lang.Double r6 = r8.valueOriginal
            if (r6 == 0) goto L67
            double r6 = r6.doubleValue()
            int r2 = java.lang.Double.compare(r6, r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r4 = br.com.xpinc.stock.dynamic.data.model.ExchangeItemVO.IsEnabledMessage
            int r4 = r4 + 31
            int r5 = r4 % 128
            br.com.xpinc.stock.dynamic.data.model.ExchangeItemVO.FlutterError = r5
            int r4 = r4 % r0
        L67:
            if (r2 == 0) goto L6f
            int r0 = r2.intValue()
            if (r0 > 0) goto L71
        L6f:
            if (r1 != 0) goto L72
        L71:
            r3 = 1
        L72:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.dynamic.data.model.ExchangeItemVO.newValueIsBiggerThanLastValue():boolean");
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.text;
        String str2 = this.value;
        Double d = this.valueOriginal;
        Double d2 = this.oldValueOriginal;
        String str3 = this.time;
        Boolean bool = this.isSale;
        String str4 = this.symbolName;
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
        sb.append(", oldValueOriginal=");
        sb.append(d2);
        sb.append(", time=");
        sb.append(str3);
        sb.append(", isSale=");
        sb.append(bool);
        sb.append(", symbolName=");
        sb.append(str4);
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
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setValuePercentage(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.valuePercentage = d;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 7;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 19 / 0;
        }
    }

    public final void setValueOriginal(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.valueOriginal = d;
        int i5 = i3 + 55;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 41 / 0;
        }
    }

    public final void setValue(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.value = str;
        int i5 = i3 + 73;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setUpdating(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 37;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.isUpdating = z;
        if (i4 == 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 89;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setTime(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.time = str;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setSymbolName(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.symbolName = str;
        int i5 = i3 + 5;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setSale(Boolean bool) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.isSale = bool;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setPreviousClosing(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.previousClosing = d;
        int i5 = i3 + 107;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setPositive(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.isPositive = z;
        if (i3 != 0) {
            int i4 = 39 / 0;
        }
    }

    public final void setOldValueOriginal(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.oldValueOriginal = d;
        if (i3 == 0) {
            int i4 = 32 / 0;
        }
    }

    public final void setMaxLength(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.maxLength = num;
        if (i3 != 0) {
            int i4 = 59 / 0;
        }
    }

    public final void setGraph(GraphVO graphVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.graph = graphVO;
        int i5 = i3 + 49;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 86 / 0;
        }
    }

    public final boolean isUpdating() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.isUpdating;
        int i5 = i3 + 123;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final Boolean isSale() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.isSale;
        int i4 = i3 + 111;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return bool;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean isPositive() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isPositive;
        if (i3 != 0) {
            int i4 = 25 / 0;
        }
        return z;
    }

    public final Double getValuePercentage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 35;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.valuePercentage;
        int i5 = i2 + 35;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 52 / 0;
        }
        return d;
    }

    public final Double getValueOriginal() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.valueOriginal;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        throw null;
    }

    public final String getTime() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.time;
        int i4 = i2 + 31;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 119;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSymbolName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.symbolName;
        if (i3 != 0) {
            int i4 = 34 / 0;
        }
        return str;
    }

    public final Double getPreviousClosing() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.previousClosing;
        int i5 = i2 + 109;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 49 / 0;
        }
        return d;
    }

    public final Double getOldValueOriginal() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.oldValueOriginal;
        }
        throw null;
    }

    public final Integer getMaxLength() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.maxLength;
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final GraphVO getGraph() {
        GraphVO graphVO;
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            graphVO = this.graph;
            int i4 = 97 / 0;
        } else {
            graphVO = this.graph;
        }
        int i5 = i3 + 89;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 43 / 0;
        }
        return graphVO;
    }

    public final ExchangeItemVO copy(String text, String value, Double valueOriginal, Double oldValueOriginal, String time, Boolean isSale, String symbolName, Double previousClosing, Integer maxLength, Double valuePercentage, GraphVO graph, boolean isUpdating, boolean isPositive) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(time, "");
        ExchangeItemVO exchangeItemVO = new ExchangeItemVO(text, value, valueOriginal, oldValueOriginal, time, isSale, symbolName, previousClosing, maxLength, valuePercentage, graph, isUpdating, isPositive);
        int i2 = FlutterError + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return exchangeItemVO;
    }

    public final Integer component9() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Integer num = this.maxLength;
        int i5 = i3 + 55;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component8() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.previousClosing;
        int i5 = i3 + 7;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.symbolName;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean component6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 75;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        Boolean bool = this.isSale;
        int i4 = i2 + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return bool;
        }
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.time;
        int i4 = i3 + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
        return str;
    }

    public final Double component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.oldValueOriginal;
        if (i3 != 0) {
            int i4 = 81 / 0;
        }
        return d;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 53;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.valueOriginal;
        int i5 = i2 + 45;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 105;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 125;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean component13() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.isPositive;
        int i5 = i3 + 19;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 97 / 0;
        }
        return z;
    }

    public final boolean component12() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isUpdating;
        }
        throw null;
    }

    public final GraphVO component11() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.graph;
        }
        throw null;
    }

    public final Double component10() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.valuePercentage;
        int i5 = i2 + 21;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 60 / 0;
        }
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.text;
        int i5 = i2 + 9;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ExchangeItemVO copy$default(ExchangeItemVO exchangeItemVO, String str, String str2, Double d, Double d2, String str3, Boolean bool, String str4, Double d3, Integer num, Double d4, GraphVO graphVO, boolean z, boolean z2, int i, Object obj) {
        Double d5;
        String str5;
        String str6;
        Integer num2;
        Double d6;
        boolean z3;
        boolean z4;
        boolean z5;
        int i2 = 2 % 2;
        String str7 = (i & 1) != 0 ? exchangeItemVO.text : str;
        String str8 = (i & 2) != 0 ? exchangeItemVO.value : str2;
        if ((i & 4) != 0) {
            d5 = exchangeItemVO.valueOriginal;
            int i3 = IsEnabledMessage + 11;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 3 / 4;
            }
        } else {
            d5 = d;
        }
        Double d7 = (i & 8) != 0 ? exchangeItemVO.oldValueOriginal : d2;
        if ((i & 16) != 0) {
            int i5 = IsEnabledMessage + 71;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str5 = exchangeItemVO.time;
        } else {
            str5 = str3;
        }
        Boolean bool2 = (i & 32) != 0 ? exchangeItemVO.isSale : bool;
        if ((i & 64) != 0) {
            int i7 = FlutterError + 39;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str6 = exchangeItemVO.symbolName;
        } else {
            str6 = str4;
        }
        Double d8 = (i & 128) != 0 ? exchangeItemVO.previousClosing : d3;
        if ((i & 256) != 0) {
            int i9 = IsEnabledMessage + 71;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                Integer num3 = exchangeItemVO.maxLength;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            num2 = exchangeItemVO.maxLength;
        } else {
            num2 = num;
        }
        if ((i & 512) != 0) {
            int i10 = FlutterError;
            int i11 = i10 + 83;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            d6 = exchangeItemVO.valuePercentage;
            int i13 = i10 + 73;
            IsEnabledMessage = i13 % 128;
            if (i13 % 2 == 0) {
                int i14 = 3 / 5;
            }
        } else {
            d6 = d4;
        }
        GraphVO graphVO2 = (i & 1024) != 0 ? exchangeItemVO.graph : graphVO;
        if ((i & 2048) != 0) {
            int i15 = IsEnabledMessage + 23;
            FlutterError = i15 % 128;
            int i16 = i15 % 2;
            z3 = exchangeItemVO.isUpdating;
        } else {
            z3 = z;
        }
        if ((i & 4096) != 0) {
            int i17 = FlutterError;
            int i18 = i17 + 49;
            z4 = z3;
            IsEnabledMessage = i18 % 128;
            int i19 = i18 % 2;
            z5 = exchangeItemVO.isPositive;
            int i20 = i17 + 69;
            IsEnabledMessage = i20 % 128;
            int i21 = i20 % 2;
        } else {
            z4 = z3;
            z5 = z2;
        }
        return exchangeItemVO.copy(str7, str8, d5, d7, str5, bool2, str6, d8, num2, d6, graphVO2, z4, z5);
    }
}
