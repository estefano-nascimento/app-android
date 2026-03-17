package br.com.xpinc.acquisition.base.model;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0014J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0014J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0014J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0014J\u0012\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b!\u0010\u001bJ \u0001\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b*\u0010\u001fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b-\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b.\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b/\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b0\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b1\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b3\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b4\u0010\u0014R\u001c\u0010\f\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b5\u0010\u001bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00106\u001a\u0004\b7\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010+\u001a\u0004\b8\u0010\u0014R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00102\u001a\u0004\b\u0010\u0010\u001b"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "", "", "minimumValue", "maximumValue", "minimumValueDiscounted", "minimumQuantity", "maximumQuantity", "unitPrice", "", "waitValidation", "balance", "replaceMaximumValue", "", "maskFormatter", "stepQuantity", "isChecked", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/Double;", "component2", "component3", "component4", "component5", "component6", "component7", "()Ljava/lang/Boolean;", "component8", "component9", "component10", "()Ljava/lang/String;", "component11", "component12", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;)Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/Double;", "getMinimumValue", "getMaximumValue", "getMinimumValueDiscounted", "getMinimumQuantity", "getMaximumQuantity", "getUnitPrice", "Ljava/lang/Boolean;", "getWaitValidation", "getBalance", "getReplaceMaximumValue", "Ljava/lang/String;", "getMaskFormatter", "getStepQuantity"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionRulesResponse {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Double balance;
    private final Boolean isChecked;
    private final String maskFormatter;
    private final Double maximumQuantity;
    private final Double maximumValue;
    private final Double minimumQuantity;
    private final Double minimumValue;
    private final Double minimumValueDiscounted;
    private final Boolean replaceMaximumValue;
    private final Double stepQuantity;
    private final Double unitPrice;
    private final Boolean waitValidation;

    public AcquisitionRulesResponse(Double d, Double d2, Double d3, Double d4, Double d5, Double d6, Boolean bool, Double d7, Boolean bool2, String str, Double d8, Boolean bool3) {
        this.minimumValue = d;
        this.maximumValue = d2;
        this.minimumValueDiscounted = d3;
        this.minimumQuantity = d4;
        this.maximumQuantity = d5;
        this.unitPrice = d6;
        this.waitValidation = bool;
        this.balance = d7;
        this.replaceMaximumValue = bool2;
        this.maskFormatter = str;
        this.stepQuantity = d8;
        this.isChecked = bool3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionRulesResponse(Double d, Double d2, Double d3, Double d4, Double d5, Double d6, Boolean bool, Double d7, Boolean bool2, String str, Double d8, Boolean bool3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Double d9;
        Double d10;
        Double d11;
        Double d12;
        Double d13;
        Boolean bool4;
        Double d14;
        Boolean bool5 = null;
        Double d15 = (i & 1) != 0 ? null : d;
        if ((i & 2) != 0) {
            int i2 = 2 % 2;
            d9 = null;
        } else {
            d9 = d2;
        }
        if ((i & 4) != 0) {
            int i3 = FlutterError + 25;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 2 % 2;
            }
            d10 = null;
        } else {
            d10 = d3;
        }
        if ((i & 8) != 0) {
            int i5 = FlutterError + 79;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
            d11 = null;
        } else {
            d11 = d4;
        }
        Double d16 = (i & 16) != 0 ? null : d5;
        if ((i & 32) != 0) {
            int i6 = ColorUtils + 49;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                bool5.hashCode();
                throw null;
            }
            int i7 = 2 % 2;
            d12 = null;
        } else {
            d12 = d6;
        }
        Boolean bool6 = (i & 64) != 0 ? null : bool;
        if ((i & 128) != 0) {
            int i8 = FlutterError + 115;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                bool5.hashCode();
                throw null;
            }
            d13 = null;
        } else {
            d13 = d7;
        }
        if ((i & 256) != 0) {
            int i9 = ColorUtils + 37;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            bool4 = null;
        } else {
            bool4 = bool2;
        }
        String str2 = (i & 512) != 0 ? null : str;
        if ((i & 1024) != 0) {
            int i11 = ColorUtils + 109;
            FlutterError = i11 % 128;
            if (i11 % 2 != 0) {
                throw null;
            }
            d14 = null;
        } else {
            d14 = d8;
        }
        if ((i & 2048) != 0) {
            int i12 = FlutterError + 73;
            ColorUtils = i12 % 128;
            if (i12 % 2 != 0) {
                int i13 = 2 % 2;
            }
        } else {
            bool5 = bool3;
        }
        this(d15, d9, d10, d11, d16, d12, bool6, d13, bool4, str2, d14, bool5);
    }

    public final String toString() {
        int i = 2 % 2;
        Double d = this.minimumValue;
        Double d2 = this.maximumValue;
        Double d3 = this.minimumValueDiscounted;
        Double d4 = this.minimumQuantity;
        Double d5 = this.maximumQuantity;
        Double d6 = this.unitPrice;
        Boolean bool = this.waitValidation;
        Double d7 = this.balance;
        Boolean bool2 = this.replaceMaximumValue;
        String str = this.maskFormatter;
        Double d8 = this.stepQuantity;
        Boolean bool3 = this.isChecked;
        StringBuilder sb = new StringBuilder("AcquisitionRulesResponse(minimumValue=");
        sb.append(d);
        sb.append(", maximumValue=");
        sb.append(d2);
        sb.append(", minimumValueDiscounted=");
        sb.append(d3);
        sb.append(", minimumQuantity=");
        sb.append(d4);
        sb.append(", maximumQuantity=");
        sb.append(d5);
        sb.append(", unitPrice=");
        sb.append(d6);
        sb.append(", waitValidation=");
        sb.append(bool);
        sb.append(", balance=");
        sb.append(d7);
        sb.append(", replaceMaximumValue=");
        sb.append(bool2);
        sb.append(", maskFormatter=");
        sb.append(str);
        sb.append(", stepQuantity=");
        sb.append(d8);
        sb.append(", isChecked=");
        sb.append(bool3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 80 / 0;
        }
        return string;
    }

    public final Boolean isChecked() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Boolean bool = this.isChecked;
        int i5 = i3 + 49;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return bool;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i = 2 % 2;
        Double d = this.minimumValue;
        if (d == null) {
            int i2 = ColorUtils + 97;
            FlutterError = i2 % 128;
            iHashCode = i2 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = d.hashCode();
        }
        Double d2 = this.maximumValue;
        int iHashCode6 = d2 == null ? 0 : d2.hashCode();
        Double d3 = this.minimumValueDiscounted;
        int iHashCode7 = d3 == null ? 0 : d3.hashCode();
        Double d4 = this.minimumQuantity;
        int iHashCode8 = d4 == null ? 0 : d4.hashCode();
        Double d5 = this.maximumQuantity;
        if (d5 == null) {
            int i3 = ColorUtils + 113;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = d5.hashCode();
        }
        Double d6 = this.unitPrice;
        if (d6 == null) {
            int i5 = ColorUtils + 13;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = d6.hashCode();
        }
        Boolean bool = this.waitValidation;
        if (bool == null) {
            int i7 = FlutterError + 37;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            iHashCode4 = 0;
        } else {
            iHashCode4 = bool.hashCode();
        }
        Double d7 = this.balance;
        int iHashCode9 = d7 == null ? 0 : d7.hashCode();
        Boolean bool2 = this.replaceMaximumValue;
        int iHashCode10 = bool2 == null ? 0 : bool2.hashCode();
        String str = this.maskFormatter;
        int iHashCode11 = str == null ? 0 : str.hashCode();
        Double d8 = this.stepQuantity;
        if (d8 == null) {
            int i9 = ColorUtils + 59;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            iHashCode5 = 0;
        } else {
            iHashCode5 = d8.hashCode();
        }
        Boolean bool3 = this.isChecked;
        return (((((((((((((((((((((iHashCode * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode5) * 31) + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final Boolean getWaitValidation() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Boolean bool = this.waitValidation;
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return bool;
        }
        throw null;
    }

    public final Double getUnitPrice() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 65;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.unitPrice;
        int i5 = i2 + 117;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Double getStepQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.stepQuantity;
        }
        throw null;
    }

    public final Boolean getReplaceMaximumValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Boolean bool = this.replaceMaximumValue;
        int i5 = i3 + 5;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return bool;
        }
        throw null;
    }

    public final Double getMinimumValueDiscounted() {
        Double d;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 29;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.minimumValueDiscounted;
            int i4 = 16 / 0;
        } else {
            d = this.minimumValueDiscounted;
        }
        int i5 = i2 + 81;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getMinimumValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Double d = this.minimumValue;
        int i4 = i3 + 55;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final Double getMinimumQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.minimumQuantity;
        int i5 = i2 + 55;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getMaximumValue() {
        Double d;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            d = this.maximumValue;
            int i4 = 49 / 0;
        } else {
            d = this.maximumValue;
        }
        int i5 = i2 + 117;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 30 / 0;
        }
        return d;
    }

    public final Double getMaximumQuantity() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        Double d = this.maximumQuantity;
        int i4 = i3 + 121;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final String getMaskFormatter() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.maskFormatter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getBalance() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.balance;
        if (i3 != 0) {
            int i4 = 1 / 0;
        }
        return d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r6 instanceof br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r5.minimumValue, (java.lang.Object) r6.minimumValue) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r5.maximumValue, (java.lang.Object) r6.maximumValue) == true) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r5.minimumValueDiscounted, (java.lang.Object) r6.minimumValueDiscounted) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r5.minimumQuantity, (java.lang.Object) r6.minimumQuantity) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r5.maximumQuantity, (java.lang.Object) r6.maximumQuantity)) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0067, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r5.unitPrice, (java.lang.Object) r6.unitPrice) != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0069, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0072, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.waitValidation, r6.waitValidation) != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0074, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r5.balance, (java.lang.Object) r6.balance) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0088, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.replaceMaximumValue, r6.replaceMaximumValue) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0093, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.maskFormatter, r6.maskFormatter) != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0095, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009f, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r5.stepQuantity, (java.lang.Object) r6.stepQuantity)) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a1, code lost:
    
        r6 = br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse.FlutterError + 13;
        br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00aa, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b3, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.isChecked, r6.isChecked) != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b5, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b6, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r2 = r2 + 13;
        br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse.ColorUtils = r2 % 128;
        r2 = r2 % 2;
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
            int r1 = br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse.ColorUtils
            int r1 = r1 + 109
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse.FlutterError = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L16
            r1 = 87
            int r1 = r1 / r4
            if (r5 != r6) goto L20
            goto L18
        L16:
            if (r5 != r6) goto L20
        L18:
            int r2 = r2 + 13
            int r6 = r2 % 128
            br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse.ColorUtils = r6
            int r2 = r2 % r0
            return r3
        L20:
            boolean r1 = r6 instanceof br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse
            if (r1 != 0) goto L25
            return r4
        L25:
            br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse r6 = (br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse) r6
            java.lang.Double r1 = r5.minimumValue
            java.lang.Double r2 = r6.minimumValue
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L32
            return r4
        L32:
            java.lang.Double r1 = r5.maximumValue
            java.lang.Double r2 = r6.maximumValue
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == r3) goto L3d
            return r4
        L3d:
            java.lang.Double r1 = r5.minimumValueDiscounted
            java.lang.Double r2 = r6.minimumValueDiscounted
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L48
            return r4
        L48:
            java.lang.Double r1 = r5.minimumQuantity
            java.lang.Double r2 = r6.minimumQuantity
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L53
            return r4
        L53:
            java.lang.Double r1 = r5.maximumQuantity
            java.lang.Double r2 = r6.maximumQuantity
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r1 = r1 ^ r3
            if (r1 == 0) goto L5f
            return r4
        L5f:
            java.lang.Double r1 = r5.unitPrice
            java.lang.Double r2 = r6.unitPrice
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L6a
            return r4
        L6a:
            java.lang.Boolean r1 = r5.waitValidation
            java.lang.Boolean r2 = r6.waitValidation
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L75
            return r4
        L75:
            java.lang.Double r1 = r5.balance
            java.lang.Double r2 = r6.balance
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L80
            return r4
        L80:
            java.lang.Boolean r1 = r5.replaceMaximumValue
            java.lang.Boolean r2 = r6.replaceMaximumValue
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L8b
            return r4
        L8b:
            java.lang.String r1 = r5.maskFormatter
            java.lang.String r2 = r6.maskFormatter
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L96
            return r4
        L96:
            java.lang.Double r1 = r5.stepQuantity
            java.lang.Double r2 = r6.stepQuantity
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r1 = r1 ^ r3
            if (r1 == 0) goto Lab
            int r6 = br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse.FlutterError
            int r6 = r6 + 13
            int r1 = r6 % 128
            br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse.ColorUtils = r1
            int r6 = r6 % r0
            return r4
        Lab:
            java.lang.Boolean r0 = r5.isChecked
            java.lang.Boolean r6 = r6.isChecked
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto Lb6
            return r4
        Lb6:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse.equals(java.lang.Object):boolean");
    }

    public final AcquisitionRulesResponse copy(Double minimumValue, Double maximumValue, Double minimumValueDiscounted, Double minimumQuantity, Double maximumQuantity, Double unitPrice, Boolean waitValidation, Double balance, Boolean replaceMaximumValue, String maskFormatter, Double stepQuantity, Boolean isChecked) {
        int i = 2 % 2;
        AcquisitionRulesResponse acquisitionRulesResponse = new AcquisitionRulesResponse(minimumValue, maximumValue, minimumValueDiscounted, minimumQuantity, maximumQuantity, unitPrice, waitValidation, balance, replaceMaximumValue, maskFormatter, stepQuantity, isChecked);
        int i2 = FlutterError + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionRulesResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean component9() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = this.replaceMaximumValue;
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
        return bool;
    }

    public final Double component8() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        Double d = this.balance;
        int i4 = i3 + 1;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final Boolean component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 103;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.waitValidation;
        int i5 = i2 + 37;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final Double component6() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 1;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.unitPrice;
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.maximumQuantity;
        int i4 = i2 + 123;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double component4() {
        Double d;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.minimumQuantity;
            int i4 = 83 / 0;
        } else {
            d = this.minimumQuantity;
        }
        int i5 = i2 + 33;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.minimumValueDiscounted;
        if (i3 != 0) {
            int i4 = 76 / 0;
        }
        return d;
    }

    public final Double component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.maximumValue;
        int i5 = i3 + 27;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Boolean component12() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isChecked;
        }
        throw null;
    }

    public final Double component11() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.stepQuantity;
        int i5 = i3 + 75;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.maskFormatter;
        int i5 = i3 + 59;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.minimumValue;
        int i4 = i2 + 17;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 10 / 0;
        }
        return d;
    }

    public static /* synthetic */ AcquisitionRulesResponse copy$default(AcquisitionRulesResponse acquisitionRulesResponse, Double d, Double d2, Double d3, Double d4, Double d5, Double d6, Boolean bool, Double d7, Boolean bool2, String str, Double d8, Boolean bool3, int i, Object obj) {
        Double d9;
        Double d10;
        Double d11;
        Boolean bool4;
        Boolean bool5;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 55;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            d9 = acquisitionRulesResponse.minimumValue;
        } else {
            d9 = d;
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 103;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            d10 = acquisitionRulesResponse.maximumValue;
        } else {
            d10 = d2;
        }
        Double d12 = (i & 4) != 0 ? acquisitionRulesResponse.minimumValueDiscounted : d3;
        if ((i & 8) != 0) {
            int i7 = ColorUtils + 41;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            d11 = acquisitionRulesResponse.minimumQuantity;
        } else {
            d11 = d4;
        }
        Double d13 = (i & 16) != 0 ? acquisitionRulesResponse.maximumQuantity : d5;
        Double d14 = (i & 32) != 0 ? acquisitionRulesResponse.unitPrice : d6;
        if ((i & 64) != 0) {
            bool4 = acquisitionRulesResponse.waitValidation;
            int i9 = ColorUtils + 125;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
        } else {
            bool4 = bool;
        }
        Double d15 = (i & 128) != 0 ? acquisitionRulesResponse.balance : d7;
        Boolean bool6 = (i & 256) != 0 ? acquisitionRulesResponse.replaceMaximumValue : bool2;
        String str2 = (i & 512) != 0 ? acquisitionRulesResponse.maskFormatter : str;
        Double d16 = (i & 1024) != 0 ? acquisitionRulesResponse.stepQuantity : d8;
        if ((i & 2048) != 0) {
            bool5 = acquisitionRulesResponse.isChecked;
            int i11 = ColorUtils + 125;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
        } else {
            bool5 = bool3;
        }
        return acquisitionRulesResponse.copy(d9, d10, d12, d11, d13, d14, bool4, d15, bool6, str2, d16, bool5);
    }

    public AcquisitionRulesResponse() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }
}
