package br.com.xp.dynamic.data.model;

import br.com.xp.dynamic.domain.DynamicComparable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b?\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001a\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010 J\u0012\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010 J\u0012\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b)\u0010#J\u0012\u0010*\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b,\u0010#J\u0012\u0010-\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b/\u0010\u001eJ\u0010\u00100\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b0\u0010\u001eJ¦\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b3\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010 R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u00104\u001a\u0004\b6\u0010 \"\u0004\b7\u00108R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u00109\u001a\u0004\b:\u0010#\"\u0004\b;\u0010<R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u00109\u001a\u0004\b=\u0010#\"\u0004\b>\u0010<R\"\u0010\b\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u00104\u001a\u0004\b?\u0010 \"\u0004\b@\u00108R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010A\u001a\u0004\b\n\u0010'\"\u0004\bB\u0010CR$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u00104\u001a\u0004\bD\u0010 \"\u0004\bE\u00108R$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u00109\u001a\u0004\bF\u0010#\"\u0004\bG\u0010<R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010H\u001a\u0004\bI\u0010+\"\u0004\bJ\u0010KR$\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u00109\u001a\u0004\bL\u0010#\"\u0004\bM\u0010<R$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010N\u001a\u0004\bO\u0010.\"\u0004\bP\u0010QR\"\u0010\u0012\u001a\u00020\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010R\u001a\u0004\b\u0012\u0010\u001e\"\u0004\bS\u0010TR\"\u0010\u0013\u001a\u00020\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010R\u001a\u0004\b\u0013\u0010\u001e\"\u0004\bU\u0010T"}, d2 = {"Lbr/com/xp/dynamic/data/model/ExchangeItemVO;", "Lbr/com/xp/dynamic/domain/DynamicComparable;", "", "text", "value", "", "valueOriginal", "oldValueOriginal", "time", "", "isSale", "symbolName", "previousClosing", "", "maxLength", "valuePercentage", "Lbr/com/xp/dynamic/data/model/GraphVO;", "graph", "isUpdating", "isPositive", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Lbr/com/xp/dynamic/data/model/GraphVO;ZZ)V", "", "other", "contentEquals", "(Ljava/lang/Object;)Z", "equals", "hashCode", "()I", "newValueIsBiggerThanLastValue", "()Z", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Double;", "component4", "component5", "component6", "()Ljava/lang/Boolean;", "component7", "component8", "component9", "()Ljava/lang/Integer;", "component10", "component11", "()Lbr/com/xp/dynamic/data/model/GraphVO;", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Lbr/com/xp/dynamic/data/model/GraphVO;ZZ)Lbr/com/xp/dynamic/data/model/ExchangeItemVO;", "toString", "Ljava/lang/String;", "getText", "getValue", "setValue", "(Ljava/lang/String;)V", "Ljava/lang/Double;", "getValueOriginal", "setValueOriginal", "(Ljava/lang/Double;)V", "getOldValueOriginal", "setOldValueOriginal", "getTime", "setTime", "Ljava/lang/Boolean;", "setSale", "(Ljava/lang/Boolean;)V", "getSymbolName", "setSymbolName", "getPreviousClosing", "setPreviousClosing", "Ljava/lang/Integer;", "getMaxLength", "setMaxLength", "(Ljava/lang/Integer;)V", "getValuePercentage", "setValuePercentage", "Lbr/com/xp/dynamic/data/model/GraphVO;", "getGraph", "setGraph", "(Lbr/com/xp/dynamic/data/model/GraphVO;)V", "Z", "setUpdating", "(Z)V", "setPositive"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ExchangeItemVO implements DynamicComparable {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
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
        GraphVO graphVO2;
        boolean z3;
        boolean z4;
        if ((i & 8) != 0) {
            int i2 = IsEnabledMessage + 25;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        } else {
            dValueOf = d2;
        }
        Boolean bool2 = (i & 32) != 0 ? null : bool;
        if ((i & 1024) != 0) {
            int i4 = 2 % 2;
            graphVO2 = null;
        } else {
            graphVO2 = graphVO;
        }
        if ((i & 2048) != 0) {
            int i5 = 2 % 2;
            z3 = false;
        } else {
            int i6 = FlutterError + 115;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            z3 = z;
        }
        if ((i & 4096) != 0) {
            z4 = (d4 != null ? d4.doubleValue() : 0.0d) >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            z4 = z2;
        }
        this(str, str2, d, dValueOf, str3, bool2, str4, d3, num, d4, graphVO2, z3, z4);
    }

    @Override // br.com.xp.dynamic.domain.DynamicComparable
    public final boolean contentEquals(Object other) {
        boolean z;
        int i = 2 % 2;
        if (!Intrinsics.areEqual(this, other)) {
            int i2 = IsEnabledMessage + 93;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        Intrinsics.checkNotNull(other, "");
        ExchangeItemVO exchangeItemVO = (ExchangeItemVO) other;
        Object obj = null;
        if (exchangeItemVO.value == null) {
            int i4 = FlutterError + 91;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                exchangeItemVO.value = this.value;
                obj.hashCode();
                throw null;
            }
            exchangeItemVO.value = this.value;
        }
        if (exchangeItemVO.valuePercentage == null) {
            int i5 = IsEnabledMessage + 77;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            Double d = this.valuePercentage;
            exchangeItemVO.valuePercentage = d;
            if ((d != null ? d.doubleValue() : 0.0d) >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                int i7 = IsEnabledMessage + 71;
                int i8 = i7 % 128;
                FlutterError = i8;
                int i9 = i7 % 2;
                int i10 = i8 + 3;
                IsEnabledMessage = i10 % 128;
                int i11 = i10 % 2;
                z = true;
            } else {
                z = false;
            }
            exchangeItemVO.isPositive = z;
        }
        if (exchangeItemVO.previousClosing == null) {
            int i12 = FlutterError + 65;
            IsEnabledMessage = i12 % 128;
            int i13 = i12 % 2;
            exchangeItemVO.previousClosing = this.previousClosing;
        }
        if (exchangeItemVO.graph == null) {
            exchangeItemVO.graph = this.graph;
        }
        if (exchangeItemVO.symbolName == null) {
            exchangeItemVO.symbolName = this.symbolName;
        }
        if (exchangeItemVO.isSale == null) {
            exchangeItemVO.isSale = this.isSale;
        }
        if (Intrinsics.areEqual(this.isSale, exchangeItemVO.isSale) && Intrinsics.areEqual(this.value, exchangeItemVO.value)) {
            int i14 = IsEnabledMessage + 41;
            FlutterError = i14 % 128;
            if (i14 % 2 == 0) {
                Intrinsics.areEqual(this.valuePercentage, exchangeItemVO.valuePercentage);
                throw null;
            }
            if (Intrinsics.areEqual(this.valuePercentage, exchangeItemVO.valuePercentage) && Intrinsics.areEqual(this.graph, exchangeItemVO.graph)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        Class<?> cls = null;
        if (this == other) {
            int i2 = FlutterError + 57;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 45;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return true;
            }
            cls.hashCode();
            throw null;
        }
        Class<?> cls2 = getClass();
        if (other != null) {
            int i6 = IsEnabledMessage + 57;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                other.getClass();
                throw null;
            }
            cls = other.getClass();
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "");
        if (Intrinsics.areEqual(this.text, ((ExchangeItemVO) other).text)) {
            return true;
        }
        int i7 = IsEnabledMessage + 23;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final int hashCode() {
        int i = 2 % 2;
        String str = this.text;
        if (str == null) {
            return 0;
        }
        int i2 = FlutterError + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = str.hashCode();
        int i4 = FlutterError + 7;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c A[PHI: r1 r4
      0x002c: PHI (r1v10 java.lang.Double) = (r1v9 java.lang.Double), (r1v16 java.lang.Double) binds: [B:10:0x002a, B:7:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x002c: PHI (r4v5 double) = (r4v4 double), (r4v12 double) binds: [B:10:0x002a, B:7:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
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
            if (r1 == 0) goto L53
            int r4 = br.com.xp.dynamic.data.model.ExchangeItemVO.FlutterError
            int r4 = r4 + 47
            int r5 = r4 % 128
            br.com.xp.dynamic.data.model.ExchangeItemVO.IsEnabledMessage = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L22
            java.lang.Number r1 = (java.lang.Number) r1
            double r4 = r1.doubleValue()
            java.lang.Double r1 = r8.valueOriginal
            r6 = 26
            int r6 = r6 / r3
            if (r1 == 0) goto L42
            goto L2c
        L22:
            java.lang.Number r1 = (java.lang.Number) r1
            double r4 = r1.doubleValue()
            java.lang.Double r1 = r8.valueOriginal
            if (r1 == 0) goto L42
        L2c:
            double r6 = r1.doubleValue()
            int r1 = java.lang.Double.compare(r6, r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r4 = br.com.xp.dynamic.data.model.ExchangeItemVO.IsEnabledMessage
            int r4 = r4 + 35
            int r5 = r4 % 128
            br.com.xp.dynamic.data.model.ExchangeItemVO.FlutterError = r5
            int r4 = r4 % r0
            goto L43
        L42:
            r1 = r2
        L43:
            if (r1 == 0) goto L53
            int r4 = br.com.xp.dynamic.data.model.ExchangeItemVO.IsEnabledMessage
            int r4 = r4 + 31
            int r5 = r4 % 128
            br.com.xp.dynamic.data.model.ExchangeItemVO.FlutterError = r5
            int r4 = r4 % r0
            int r0 = r1.intValue()
            goto L54
        L53:
            r0 = r3
        L54:
            java.lang.Double r1 = r8.oldValueOriginal
            if (r1 == 0) goto L76
            java.lang.Number r1 = (java.lang.Number) r1
            double r4 = r1.doubleValue()
            java.lang.Double r1 = r8.valueOriginal
            if (r1 == 0) goto L6e
            double r1 = r1.doubleValue()
            int r1 = java.lang.Double.compare(r1, r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
        L6e:
            if (r2 == 0) goto L76
            int r1 = r2.intValue()
            if (r1 > 0) goto L78
        L76:
            if (r0 != 0) goto L79
        L78:
            r3 = 1
        L79:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.data.model.ExchangeItemVO.newValueIsBiggerThanLastValue():boolean");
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
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setValuePercentage(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 11;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.valuePercentage = d;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setValueOriginal(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.valueOriginal = d;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setValue(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.value = str;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 15;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 96 / 0;
        }
    }

    public final void setUpdating(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 115;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.isUpdating = z;
        int i5 = i2 + 53;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setTime(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.time = str;
        int i4 = IsEnabledMessage + 61;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setSymbolName(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.symbolName = str;
        if (i4 != 0) {
            int i5 = 89 / 0;
        }
        int i6 = i2 + 77;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setSale(Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.isSale = bool;
        int i5 = i2 + 47;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setPreviousClosing(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.previousClosing = d;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 69;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 52 / 0;
        }
    }

    public final void setPositive(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.isPositive = z;
        int i5 = i2 + 51;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setOldValueOriginal(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 103;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.oldValueOriginal = d;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 101;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setMaxLength(Integer num) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.maxLength = num;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setGraph(GraphVO graphVO) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.graph = graphVO;
        if (i4 != 0) {
            int i5 = 84 / 0;
        }
        int i6 = i2 + 35;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final boolean isUpdating() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isUpdating;
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
        return z;
    }

    public final Boolean isSale() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isSale;
        }
        throw null;
    }

    public final boolean isPositive() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 5;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        boolean z = this.isPositive;
        int i4 = i2 + 41;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    public final Double getValuePercentage() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.valuePercentage;
        int i5 = i3 + 3;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getValueOriginal() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.valueOriginal;
        int i5 = i3 + 69;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 7 / 0;
        }
        return d;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 15;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getTime() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.time;
        if (i3 != 0) {
            int i4 = 40 / 0;
        }
        return str;
    }

    public final String getText() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.text;
            int i4 = 58 / 0;
        } else {
            str = this.text;
        }
        int i5 = i3 + 125;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getSymbolName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.symbolName;
        int i4 = i2 + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 5 / 0;
        }
        return str;
    }

    public final Double getPreviousClosing() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.previousClosing;
        int i5 = i2 + 119;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getOldValueOriginal() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.oldValueOriginal;
        if (i3 == 0) {
            int i4 = 8 / 0;
        }
        return d;
    }

    public final Integer getMaxLength() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Integer num = this.maxLength;
        int i5 = i3 + 117;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final GraphVO getGraph() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        GraphVO graphVO = this.graph;
        int i5 = i2 + 37;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return graphVO;
        }
        throw null;
    }

    public final ExchangeItemVO copy(String text, String value, Double valueOriginal, Double oldValueOriginal, String time, Boolean isSale, String symbolName, Double previousClosing, Integer maxLength, Double valuePercentage, GraphVO graph, boolean isUpdating, boolean isPositive) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(time, "");
        ExchangeItemVO exchangeItemVO = new ExchangeItemVO(text, value, valueOriginal, oldValueOriginal, time, isSale, symbolName, previousClosing, maxLength, valuePercentage, graph, isUpdating, isPositive);
        int i2 = IsEnabledMessage + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return exchangeItemVO;
    }

    public final Integer component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.maxLength;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component8() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 31;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.previousClosing;
        int i5 = i2 + 101;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 76 / 0;
        }
        return d;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 25;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.symbolName;
        int i5 = i2 + 77;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Boolean component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isSale;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.time;
        int i4 = i3 + 75;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 76 / 0;
        }
        return str;
    }

    public final Double component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.oldValueOriginal;
        int i5 = i3 + 41;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.valueOriginal;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 99;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean component13() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.isPositive;
        int i5 = i3 + 39;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.isUpdating;
        int i5 = i3 + 23;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final GraphVO component11() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        GraphVO graphVO = this.graph;
        if (i3 != 0) {
            int i4 = 90 / 0;
        }
        return graphVO;
    }

    public final Double component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Double d = this.valuePercentage;
        int i4 = i3 + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.text;
        int i4 = i3 + 83;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ ExchangeItemVO copy$default(ExchangeItemVO exchangeItemVO, String str, String str2, Double d, Double d2, String str3, Boolean bool, String str4, Double d3, Integer num, Double d4, GraphVO graphVO, boolean z, boolean z2, int i, Object obj) {
        String str5;
        String str6;
        Double d5;
        GraphVO graphVO2;
        boolean z3;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 63;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                str5 = exchangeItemVO.text;
                int i4 = 28 / 0;
            } else {
                str5 = exchangeItemVO.text;
            }
        } else {
            str5 = str;
        }
        String str7 = (i & 2) != 0 ? exchangeItemVO.value : str2;
        Double d6 = (i & 4) != 0 ? exchangeItemVO.valueOriginal : d;
        Double d7 = (i & 8) != 0 ? exchangeItemVO.oldValueOriginal : d2;
        if ((i & 16) != 0) {
            str6 = exchangeItemVO.time;
            int i5 = IsEnabledMessage + 35;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        } else {
            str6 = str3;
        }
        Boolean bool2 = (i & 32) != 0 ? exchangeItemVO.isSale : bool;
        String str8 = (i & 64) != 0 ? exchangeItemVO.symbolName : str4;
        if ((i & 128) != 0) {
            int i7 = FlutterError + 13;
            int i8 = i7 % 128;
            IsEnabledMessage = i8;
            int i9 = i7 % 2;
            d5 = exchangeItemVO.previousClosing;
            int i10 = i8 + 59;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
        } else {
            d5 = d3;
        }
        Integer num2 = (i & 256) != 0 ? exchangeItemVO.maxLength : num;
        Double d8 = (i & 512) != 0 ? exchangeItemVO.valuePercentage : d4;
        Object obj2 = null;
        if ((i & 1024) != 0) {
            int i12 = IsEnabledMessage + 55;
            FlutterError = i12 % 128;
            if (i12 % 2 == 0) {
                GraphVO graphVO3 = exchangeItemVO.graph;
                obj2.hashCode();
                throw null;
            }
            graphVO2 = exchangeItemVO.graph;
        } else {
            graphVO2 = graphVO;
        }
        boolean z4 = (i & 2048) != 0 ? exchangeItemVO.isUpdating : z;
        if ((i & 4096) != 0) {
            int i13 = IsEnabledMessage + 107;
            FlutterError = i13 % 128;
            if (i13 % 2 == 0) {
                boolean z5 = exchangeItemVO.isPositive;
                throw null;
            }
            z3 = exchangeItemVO.isPositive;
        } else {
            z3 = z2;
        }
        return exchangeItemVO.copy(str5, str7, d6, d7, str6, bool2, str8, d5, num2, d8, graphVO2, z4, z3);
    }
}
