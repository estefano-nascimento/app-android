package br.com.xpinc.finance.transference.commons.model;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ^\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b\u0007\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b\b\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b)\u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010\u0018R\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010\u001a"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;", "", "", "amount", "", "schedulingDate", "", "isDateToggleEnabled", "isPerformingOperationInOutsideWindow", "closestDate", "Lbr/com/xpinc/finance/transference/commons/model/OverdraftData;", "overdraftData", "consumedValue", "<init>", "(Ljava/lang/Double;Ljava/lang/String;ZZLjava/lang/String;Lbr/com/xpinc/finance/transference/commons/model/OverdraftData;D)V", "component1", "()Ljava/lang/Double;", "component2", "()Ljava/lang/String;", "component3", "()Z", "component4", "component5", "component6", "()Lbr/com/xpinc/finance/transference/commons/model/OverdraftData;", "component7", "()D", "copy", "(Ljava/lang/Double;Ljava/lang/String;ZZLjava/lang/String;Lbr/com/xpinc/finance/transference/commons/model/OverdraftData;D)Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/Double;", "getAmount", "Ljava/lang/String;", "getSchedulingDate", "Z", "getClosestDate", "Lbr/com/xpinc/finance/transference/commons/model/OverdraftData;", "getOverdraftData", "D", "getConsumedValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InputTransferenceValue {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Double amount;
    private final String closestDate;
    private final double consumedValue;
    private final boolean isDateToggleEnabled;
    private final boolean isPerformingOperationInOutsideWindow;
    private final OverdraftData overdraftData;
    private final String schedulingDate;

    public InputTransferenceValue(Double d, String str, boolean z, boolean z2, String str2, OverdraftData overdraftData, double d2) {
        this.amount = d;
        this.schedulingDate = str;
        this.isDateToggleEnabled = z;
        this.isPerformingOperationInOutsideWindow = z2;
        this.closestDate = str2;
        this.overdraftData = overdraftData;
        this.consumedValue = d2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InputTransferenceValue(Double d, String str, boolean z, boolean z2, String str2, OverdraftData overdraftData, double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Double d3;
        String str3;
        boolean z3;
        String str4;
        double d4;
        OverdraftData overdraftData2 = null;
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 91;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                overdraftData2.hashCode();
                throw null;
            }
            d3 = null;
        } else {
            d3 = d;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 3;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            str3 = null;
        } else {
            str3 = str;
        }
        if ((i & 4) != 0) {
            int i4 = ColorUtilsCompanion + 21;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 5 / 5;
            } else {
                int i6 = 2 % 2;
            }
            z3 = false;
        } else {
            z3 = z;
        }
        boolean z4 = (i & 8) == 0 ? z2 : false;
        if ((i & 16) != 0) {
            int i7 = ColorUtilsCompanion + 91;
            int i8 = i7 % 128;
            FlutterError = i8;
            int i9 = i7 % 2;
            int i10 = i8 + 69;
            ColorUtilsCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 2 % 2;
            }
            str4 = null;
        } else {
            str4 = str2;
        }
        if ((i & 32) != 0) {
            int i12 = 2 % 2;
        } else {
            overdraftData2 = overdraftData;
        }
        if ((i & 64) != 0) {
            int i13 = 2 % 2;
            d4 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            d4 = d2;
        }
        this(d3, str3, z3, z4, str4, overdraftData2, d4);
    }

    public final String toString() {
        int i = 2 % 2;
        Double d = this.amount;
        String str = this.schedulingDate;
        boolean z = this.isDateToggleEnabled;
        boolean z2 = this.isPerformingOperationInOutsideWindow;
        String str2 = this.closestDate;
        OverdraftData overdraftData = this.overdraftData;
        double d2 = this.consumedValue;
        StringBuilder sb = new StringBuilder("InputTransferenceValue(amount=");
        sb.append(d);
        sb.append(", schedulingDate=");
        sb.append(str);
        sb.append(", isDateToggleEnabled=");
        sb.append(z);
        sb.append(", isPerformingOperationInOutsideWindow=");
        sb.append(z2);
        sb.append(", closestDate=");
        sb.append(str2);
        sb.append(", overdraftData=");
        sb.append(overdraftData);
        sb.append(", consumedValue=");
        sb.append(d2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isPerformingOperationInOutsideWindow() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.isPerformingOperationInOutsideWindow;
        int i4 = i3 + 125;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final boolean isDateToggleEnabled() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.isDateToggleEnabled;
        int i4 = i3 + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c A[PHI: r1 r3
      0x001c: PHI (r1v19 java.lang.Double) = (r1v4 java.lang.Double), (r1v21 java.lang.Double) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]
      0x001c: PHI (r3v8 int) = (r3v0 int), (r3v9 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a A[PHI: r3
      0x001a: PHI (r3v1 int) = (r3v0 int), (r3v9 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.commons.model.InputTransferenceValue.FlutterError
            int r1 = r1 + 3
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.commons.model.InputTransferenceValue.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L15
            java.lang.Double r1 = r10.amount
            r3 = 1
            if (r1 != 0) goto L1c
            goto L1a
        L15:
            java.lang.Double r1 = r10.amount
            r3 = r2
            if (r1 != 0) goto L1c
        L1a:
            r1 = r2
            goto L20
        L1c:
            int r1 = r1.hashCode()
        L20:
            java.lang.String r4 = r10.schedulingDate
            if (r4 != 0) goto L2f
            int r4 = br.com.xpinc.finance.transference.commons.model.InputTransferenceValue.FlutterError
            int r4 = r4 + 47
            int r5 = r4 % 128
            br.com.xpinc.finance.transference.commons.model.InputTransferenceValue.ColorUtilsCompanion = r5
            int r4 = r4 % r0
            r4 = r2
            goto L33
        L2f:
            int r4 = r4.hashCode()
        L33:
            boolean r5 = r10.isDateToggleEnabled
            int r5 = kotlin.UByte$$ExternalSyntheticBackport0.m(r5)
            boolean r6 = r10.isPerformingOperationInOutsideWindow
            int r6 = kotlin.UByte$$ExternalSyntheticBackport0.m(r6)
            java.lang.String r7 = r10.closestDate
            if (r7 != 0) goto L54
            int r7 = br.com.xpinc.finance.transference.commons.model.InputTransferenceValue.ColorUtilsCompanion
            int r8 = r7 + 3
            int r9 = r8 % 128
            br.com.xpinc.finance.transference.commons.model.InputTransferenceValue.FlutterError = r9
            int r8 = r8 % r0
            int r7 = r7 + 101
            int r8 = r7 % 128
            br.com.xpinc.finance.transference.commons.model.InputTransferenceValue.FlutterError = r8
            int r7 = r7 % r0
            goto L58
        L54:
            int r2 = r7.hashCode()
        L58:
            br.com.xpinc.finance.transference.commons.model.OverdraftData r7 = r10.overdraftData
            if (r7 == 0) goto L69
            int r3 = br.com.xpinc.finance.transference.commons.model.InputTransferenceValue.FlutterError
            int r3 = r3 + 105
            int r8 = r3 % 128
            br.com.xpinc.finance.transference.commons.model.InputTransferenceValue.ColorUtilsCompanion = r8
            int r3 = r3 % r0
            int r3 = r7.hashCode()
        L69:
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r5
            int r1 = r1 * 31
            int r1 = r1 + r6
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            double r2 = r10.consumedValue
            int r0 = kotlin.UByte$$ExternalSyntheticBackport0.m(r2)
            int r1 = r1 + r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.commons.model.InputTransferenceValue.hashCode():int");
    }

    public final String getSchedulingDate() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.schedulingDate;
        }
        throw null;
    }

    public final OverdraftData getOverdraftData() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        OverdraftData overdraftData = this.overdraftData;
        int i5 = i2 + 41;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 96 / 0;
        }
        return overdraftData;
    }

    public final double getConsumedValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.consumedValue;
        int i5 = i3 + 65;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getClosestDate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.closestDate;
        int i5 = i3 + 109;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 43 / 0;
        }
        return str;
    }

    public final Double getAmount() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.amount;
        int i4 = i3 + 117;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof InputTransferenceValue)) {
            return false;
        }
        InputTransferenceValue inputTransferenceValue = (InputTransferenceValue) other;
        if (!Intrinsics.areEqual((Object) this.amount, (Object) inputTransferenceValue.amount)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.schedulingDate, inputTransferenceValue.schedulingDate)) {
            int i4 = ColorUtilsCompanion + 89;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.isDateToggleEnabled != inputTransferenceValue.isDateToggleEnabled) {
            int i6 = ColorUtilsCompanion + 83;
            FlutterError = i6 % 128;
            return i6 % 2 == 0;
        }
        if (this.isPerformingOperationInOutsideWindow != inputTransferenceValue.isPerformingOperationInOutsideWindow) {
            int i7 = ColorUtilsCompanion + 33;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.closestDate, inputTransferenceValue.closestDate) || !Intrinsics.areEqual(this.overdraftData, inputTransferenceValue.overdraftData)) {
            return false;
        }
        if (Double.compare(this.consumedValue, inputTransferenceValue.consumedValue) == 0) {
            return true;
        }
        int i9 = FlutterError + 1;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final InputTransferenceValue copy(Double amount, String schedulingDate, boolean isDateToggleEnabled, boolean isPerformingOperationInOutsideWindow, String closestDate, OverdraftData overdraftData, double consumedValue) {
        int i = 2 % 2;
        InputTransferenceValue inputTransferenceValue = new InputTransferenceValue(amount, schedulingDate, isDateToggleEnabled, isPerformingOperationInOutsideWindow, closestDate, overdraftData, consumedValue);
        int i2 = FlutterError + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 54 / 0;
        }
        return inputTransferenceValue;
    }

    public final double component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        double d = this.consumedValue;
        int i5 = i3 + 111;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final OverdraftData component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.overdraftData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.closestDate;
        int i5 = i3 + 119;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isPerformingOperationInOutsideWindow;
        if (i3 == 0) {
            int i4 = 26 / 0;
        }
        return z;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 45;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isDateToggleEnabled;
        int i5 = i2 + 81;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.schedulingDate;
        int i4 = i3 + 23;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Double component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.amount;
        int i4 = i3 + 47;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public static /* synthetic */ InputTransferenceValue copy$default(InputTransferenceValue inputTransferenceValue, Double d, String str, boolean z, boolean z2, String str2, OverdraftData overdraftData, double d2, int i, Object obj) {
        Double d3;
        String str3;
        boolean z3;
        String str4;
        OverdraftData overdraftData2;
        double d4;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            d3 = inputTransferenceValue.amount;
            int i3 = ColorUtilsCompanion + 21;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        } else {
            d3 = d;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 47;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                String str5 = inputTransferenceValue.schedulingDate;
                throw null;
            }
            str3 = inputTransferenceValue.schedulingDate;
        } else {
            str3 = str;
        }
        boolean z4 = (i & 4) != 0 ? inputTransferenceValue.isDateToggleEnabled : z;
        if ((i & 8) != 0) {
            int i6 = ColorUtilsCompanion + 73;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            z3 = inputTransferenceValue.isPerformingOperationInOutsideWindow;
        } else {
            z3 = z2;
        }
        if ((i & 16) != 0) {
            int i8 = ColorUtilsCompanion + 119;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                str4 = inputTransferenceValue.closestDate;
                int i9 = 73 / 0;
            } else {
                str4 = inputTransferenceValue.closestDate;
            }
        } else {
            str4 = str2;
        }
        if ((i & 32) != 0) {
            int i10 = FlutterError + 93;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            overdraftData2 = inputTransferenceValue.overdraftData;
        } else {
            overdraftData2 = overdraftData;
        }
        if ((i & 64) != 0) {
            int i12 = FlutterError + 93;
            ColorUtilsCompanion = i12 % 128;
            if (i12 % 2 != 0) {
                d4 = inputTransferenceValue.consumedValue;
                int i13 = 77 / 0;
            } else {
                d4 = inputTransferenceValue.consumedValue;
            }
        } else {
            d4 = d2;
        }
        InputTransferenceValue inputTransferenceValueCopy = inputTransferenceValue.copy(d3, str3, z4, z3, str4, overdraftData2, d4);
        int i14 = ColorUtilsCompanion + 87;
        FlutterError = i14 % 128;
        if (i14 % 2 == 0) {
            int i15 = 10 / 0;
        }
        return inputTransferenceValueCopy;
    }

    public InputTransferenceValue() {
        this(null, null, false, false, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 127, null);
    }
}
