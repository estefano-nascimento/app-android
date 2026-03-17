package br.com.xpinc.antifraud.data.models;

import com.appsflyer.AppsFlyerProperties;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b:\b\u0086\b\u0018\u00002\u00020\u0001B«\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0018J\u0010\u0010\u001e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0010\u0010\u001f\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0018J\u0010\u0010\"\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\"\u0010 J\u0012\u0010#\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u0018J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u0018J\u0012\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b)\u0010&J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u0018Jº\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010.\u001a\u00020\n2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b0\u0010\u001cJ\u0010\u00101\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b1\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u00102\u001a\u0004\b4\u0010\u0018\"\u0004\b5\u00106R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b7\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00108\u001a\u0004\b9\u0010\u001cR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u00102\u001a\u0004\b:\u0010\u0018\"\u0004\b;\u00106R\u001a\u0010\t\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00108\u001a\u0004\b<\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010=\u001a\u0004\b>\u0010 R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b?\u0010\u0018R\u001a\u0010\r\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010=\u001a\u0004\b@\u0010 R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010A\u001a\u0004\bB\u0010$R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010C\u001a\u0004\bD\u0010&R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00102\u001a\u0004\bE\u0010\u0018R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00102\u001a\u0004\bF\u0010\u0018R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010C\u001a\u0004\bG\u0010&R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00102\u001a\u0004\bH\u0010\u0018"}, d2 = {"Lbr/com/xpinc/antifraud/data/models/AntifraudObservabilityData;", "", "", "productAggregateId", "context", "subContext", "", "product", "time", AppsFlyerProperties.CHANNEL, "", FirebaseAnalytics.Param.SUCCESS, "description", "conclusion", "", "duration", "action", "osVersion", "deviceName", "flow", "mfaTransactionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IZLjava/lang/String;ZLjava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "component5", "component6", "component7", "()Z", "component8", "component9", "component10", "()Ljava/lang/Double;", "component11", "()Ljava/lang/Integer;", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IZLjava/lang/String;ZLjava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lbr/com/xpinc/antifraud/data/models/AntifraudObservabilityData;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getProductAggregateId", "getContext", "setContext", "(Ljava/lang/String;)V", "getSubContext", "I", "getProduct", "getTime", "setTime", "getChannel", "Z", "getSuccess", "getDescription", "getConclusion", "Ljava/lang/Double;", "getDuration", "Ljava/lang/Integer;", "getAction", "getOsVersion", "getDeviceName", "getFlow", "getMfaTransactionId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudObservabilityData {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Integer action;
    private final int channel;
    private final boolean conclusion;
    private String context;
    private final String description;
    private final String deviceName;
    private final Double duration;
    private final Integer flow;
    private final String mfaTransactionId;
    private final String osVersion;
    private final int product;
    private final String productAggregateId;
    private final String subContext;
    private final boolean success;
    private String time;

    public AntifraudObservabilityData(String str, String str2, String str3, int i, String str4, int i2, boolean z, String str5, boolean z2, Double d, Integer num, String str6, String str7, Integer num2, String str8) {
        Intrinsics.checkNotNullParameter(str, "");
        this.productAggregateId = str;
        this.context = str2;
        this.subContext = str3;
        this.product = i;
        this.time = str4;
        this.channel = i2;
        this.success = z;
        this.description = str5;
        this.conclusion = z2;
        this.duration = d;
        this.action = num;
        this.osVersion = str6;
        this.deviceName = str7;
        this.flow = num2;
        this.mfaTransactionId = str8;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AntifraudObservabilityData(String str, String str2, String str3, int i, String str4, int i2, boolean z, String str5, boolean z2, Double d, Integer num, String str6, String str7, Integer num2, String str8, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        String str9;
        String str10;
        String str11;
        String str12;
        boolean z3;
        String str13;
        if ((i3 & 2) != 0) {
            int i4 = FlutterError + 17;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
            str9 = null;
        } else {
            str9 = str2;
        }
        if ((i3 & 4) != 0) {
            int i6 = FlutterError + 125;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str10 = null;
        } else {
            str10 = str3;
        }
        if ((i3 & 16) != 0) {
            int i8 = FlutterError + 9;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                throw null;
            }
            int i9 = 2 % 2;
            str11 = null;
        } else {
            str11 = str4;
        }
        int i10 = (i3 & 32) != 0 ? 1 : i2;
        if ((i3 & 128) != 0) {
            int i11 = FlutterError + 75;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            int i13 = 2 % 2;
            str12 = null;
        } else {
            str12 = str5;
        }
        if ((i3 & 256) != 0) {
            int i14 = FlutterError + 111;
            ColorUtilsCompanion = i14 % 128;
            int i15 = i14 % 2;
            z3 = false;
        } else {
            z3 = z2;
        }
        Double d2 = (i3 & 512) != 0 ? null : d;
        Integer num3 = (i3 & 1024) != 0 ? null : num;
        String str14 = (i3 & 2048) != 0 ? null : str6;
        if ((i3 & 4096) != 0) {
            int i16 = ColorUtilsCompanion + 47;
            FlutterError = i16 % 128;
            if (i16 % 2 != 0) {
                throw null;
            }
            int i17 = 2 % 2;
            str13 = null;
        } else {
            str13 = str7;
        }
        this(str, str9, str10, i, str11, i10, z, str12, z3, d2, num3, str14, str13, (i3 & 8192) != 0 ? null : num2, (i3 & 16384) != 0 ? null : str8);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.productAggregateId;
        String str2 = this.context;
        String str3 = this.subContext;
        int i2 = this.product;
        String str4 = this.time;
        int i3 = this.channel;
        boolean z = this.success;
        String str5 = this.description;
        boolean z2 = this.conclusion;
        Double d = this.duration;
        Integer num = this.action;
        String str6 = this.osVersion;
        String str7 = this.deviceName;
        Integer num2 = this.flow;
        String str8 = this.mfaTransactionId;
        StringBuilder sb = new StringBuilder("AntifraudObservabilityData(productAggregateId=");
        sb.append(str);
        sb.append(", context=");
        sb.append(str2);
        sb.append(", subContext=");
        sb.append(str3);
        sb.append(", product=");
        sb.append(i2);
        sb.append(", time=");
        sb.append(str4);
        sb.append(", channel=");
        sb.append(i3);
        sb.append(", success=");
        sb.append(z);
        sb.append(", description=");
        sb.append(str5);
        sb.append(", conclusion=");
        sb.append(z2);
        sb.append(", duration=");
        sb.append(d);
        sb.append(", action=");
        sb.append(num);
        sb.append(", osVersion=");
        sb.append(str6);
        sb.append(", deviceName=");
        sb.append(str7);
        sb.append(", flow=");
        sb.append(num2);
        sb.append(", mfaTransactionId=");
        sb.append(str8);
        sb.append(")");
        String string = sb.toString();
        int i4 = ColorUtilsCompanion + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 33 / 0;
        }
        return string;
    }

    public final void setTime(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 37;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.time = str;
        if (i4 == 0) {
            int i5 = 15 / 0;
        }
        int i6 = i2 + 99;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setContext(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.context = str;
        int i5 = i3 + 97;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int i = 2 % 2;
        int iHashCode7 = this.productAggregateId.hashCode();
        String str = this.context;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i2 = ColorUtilsCompanion + 25;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        }
        String str2 = this.subContext;
        if (str2 == null) {
            int i4 = ColorUtilsCompanion + 81;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        int i6 = this.product;
        String str3 = this.time;
        if (str3 == null) {
            int i7 = FlutterError + 119;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str3.hashCode();
        }
        int i9 = this.channel;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.success);
        String str4 = this.description;
        if (str4 == null) {
            int i10 = ColorUtilsCompanion + 21;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            iHashCode4 = 0;
        } else {
            iHashCode4 = str4.hashCode();
        }
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.conclusion);
        Double d = this.duration;
        int iHashCode8 = d == null ? 0 : d.hashCode();
        Integer num = this.action;
        if (num == null) {
            int i12 = FlutterError + 121;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
            iHashCode5 = 0;
        } else {
            iHashCode5 = num.hashCode();
        }
        String str5 = this.osVersion;
        if (str5 == null) {
            int i14 = ColorUtilsCompanion + 91;
            int i15 = i14 % 128;
            FlutterError = i15;
            int i16 = i14 % 2;
            int i17 = i15 + 75;
            ColorUtilsCompanion = i17 % 128;
            int i18 = i17 % 2;
            iHashCode6 = 0;
        } else {
            iHashCode6 = str5.hashCode();
        }
        String str6 = this.deviceName;
        int iHashCode9 = str6 == null ? 0 : str6.hashCode();
        Integer num2 = this.flow;
        int iHashCode10 = num2 == null ? 0 : num2.hashCode();
        String str7 = this.mfaTransactionId;
        return (((((((((((((((((((((((((((iHashCode7 * 31) + iHashCode) * 31) + iHashCode2) * 31) + i6) * 31) + iHashCode3) * 31) + i9) * 31) + iM) * 31) + iHashCode4) * 31) + iM2) * 31) + iHashCode8) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + (str7 != null ? str7.hashCode() : 0);
    }

    public final String getTime() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.time;
        if (i3 == 0) {
            int i4 = 16 / 0;
        }
        return str;
    }

    public final boolean getSuccess() {
        boolean z;
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            z = this.success;
            int i4 = 3 / 0;
        } else {
            z = this.success;
        }
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 93 / 0;
        }
        return z;
    }

    public final String getSubContext() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.subContext;
        int i5 = i3 + 23;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 33 / 0;
        }
        return str;
    }

    public final String getProductAggregateId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.productAggregateId;
        int i5 = i2 + 23;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getProduct() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 21;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 != 0) {
            i = this.product;
            int i5 = 15 / 0;
        } else {
            i = this.product;
        }
        int i6 = i4 + 13;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i;
        }
        throw null;
    }

    public final String getOsVersion() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 61;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.osVersion;
        int i5 = i2 + 49;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getMfaTransactionId() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.mfaTransactionId;
        }
        throw null;
    }

    public final Integer getFlow() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Integer num = this.flow;
        int i4 = i3 + 105;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 70 / 0;
        }
        return num;
    }

    public final Double getDuration() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.duration;
        if (i3 == 0) {
            int i4 = 36 / 0;
        }
        return d;
    }

    public final String getDeviceName() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.deviceName;
        int i5 = i2 + 3;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 80 / 0;
        }
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 15;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getContext() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.context;
        int i5 = i2 + 45;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getConclusion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.conclusion;
        int i5 = i3 + 7;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getChannel() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 59;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.channel;
        int i6 = i2 + 63;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final Integer getAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Integer num = this.action;
        int i4 = i3 + 9;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 23 / 0;
        }
        return num;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AntifraudObservabilityData)) {
            return false;
        }
        AntifraudObservabilityData antifraudObservabilityData = (AntifraudObservabilityData) other;
        if (!Intrinsics.areEqual(this.productAggregateId, antifraudObservabilityData.productAggregateId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.context, antifraudObservabilityData.context)) {
            int i4 = FlutterError + 51;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.subContext, antifraudObservabilityData.subContext)) {
            int i5 = ColorUtilsCompanion + 53;
            FlutterError = i5 % 128;
            return i5 % 2 != 0;
        }
        if (this.product != antifraudObservabilityData.product) {
            int i6 = ColorUtilsCompanion + 115;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.time, antifraudObservabilityData.time)) {
            return false;
        }
        if (this.channel != antifraudObservabilityData.channel) {
            int i8 = FlutterError + 95;
            ColorUtilsCompanion = i8 % 128;
            return i8 % 2 == 0;
        }
        if (this.success != antifraudObservabilityData.success || !Intrinsics.areEqual(this.description, antifraudObservabilityData.description) || this.conclusion != antifraudObservabilityData.conclusion) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.duration, (Object) antifraudObservabilityData.duration)) {
            int i9 = FlutterError + 51;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.action, antifraudObservabilityData.action)) {
            int i11 = ColorUtilsCompanion + 25;
            FlutterError = i11 % 128;
            return i11 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.osVersion, antifraudObservabilityData.osVersion)) {
            int i12 = FlutterError + 117;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.deviceName, antifraudObservabilityData.deviceName)) {
            return false;
        }
        if (Intrinsics.areEqual(this.flow, antifraudObservabilityData.flow)) {
            return Intrinsics.areEqual(this.mfaTransactionId, antifraudObservabilityData.mfaTransactionId);
        }
        int i14 = FlutterError + 99;
        ColorUtilsCompanion = i14 % 128;
        int i15 = i14 % 2;
        return false;
    }

    public final AntifraudObservabilityData copy(String productAggregateId, String context, String subContext, int product, String time, int channel, boolean success, String description, boolean conclusion, Double duration, Integer action, String osVersion, String deviceName, Integer flow, String mfaTransactionId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(productAggregateId, "");
        AntifraudObservabilityData antifraudObservabilityData = new AntifraudObservabilityData(productAggregateId, context, subContext, product, time, channel, success, description, conclusion, duration, action, osVersion, deviceName, flow, mfaTransactionId);
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return antifraudObservabilityData;
        }
        throw null;
    }

    public final boolean component9() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.conclusion;
        if (i3 == 0) {
            int i4 = 54 / 0;
        }
        return z;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 67;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 1;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.success;
        int i4 = i3 + 19;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final int component6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 125;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.channel;
        int i6 = i2 + 85;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.time;
        }
        throw null;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.product;
        int i6 = i3 + 73;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.subContext;
        int i4 = i3 + 65;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 78 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 49;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.context;
        int i4 = i2 + 37;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 67 / 0;
        }
        return str;
    }

    public final String component15() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.mfaTransactionId;
        }
        throw null;
    }

    public final Integer component14() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer num = this.flow;
        if (i3 == 0) {
            int i4 = 76 / 0;
        }
        return num;
    }

    public final String component13() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.deviceName;
        int i4 = i2 + 97;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component12() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.osVersion;
        int i5 = i2 + 41;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 60 / 0;
        }
        return str;
    }

    public final Integer component11() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.action;
        int i5 = i2 + 57;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Double component10() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.duration;
        int i5 = i3 + 11;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 0 / 0;
        }
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.productAggregateId;
        int i5 = i2 + 81;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AntifraudObservabilityData copy$default(AntifraudObservabilityData antifraudObservabilityData, String str, String str2, String str3, int i, String str4, int i2, boolean z, String str5, boolean z2, Double d, Integer num, String str6, String str7, Integer num2, String str8, int i3, Object obj) {
        String str9;
        String str10;
        int i4;
        String str11;
        boolean z3;
        Double d2;
        String str12;
        String str13;
        Integer num3;
        int i5 = 2 % 2;
        String str14 = (i3 & 1) != 0 ? antifraudObservabilityData.productAggregateId : str;
        Object obj2 = null;
        if ((i3 & 2) != 0) {
            int i6 = ColorUtilsCompanion + 73;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                String str15 = antifraudObservabilityData.context;
                obj2.hashCode();
                throw null;
            }
            str9 = antifraudObservabilityData.context;
        } else {
            str9 = str2;
        }
        String str16 = (i3 & 4) != 0 ? antifraudObservabilityData.subContext : str3;
        int i7 = (i3 & 8) != 0 ? antifraudObservabilityData.product : i;
        if ((i3 & 16) != 0) {
            int i8 = ColorUtilsCompanion + 125;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str10 = antifraudObservabilityData.time;
        } else {
            str10 = str4;
        }
        if ((i3 & 32) != 0) {
            int i10 = ColorUtilsCompanion + 45;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            i4 = antifraudObservabilityData.channel;
        } else {
            i4 = i2;
        }
        boolean z4 = (i3 & 64) != 0 ? antifraudObservabilityData.success : z;
        if ((i3 & 128) != 0) {
            int i12 = ColorUtilsCompanion + 109;
            FlutterError = i12 % 128;
            if (i12 % 2 != 0) {
                String str17 = antifraudObservabilityData.description;
                obj2.hashCode();
                throw null;
            }
            str11 = antifraudObservabilityData.description;
        } else {
            str11 = str5;
        }
        if ((i3 & 256) != 0) {
            int i13 = ColorUtilsCompanion + 9;
            FlutterError = i13 % 128;
            if (i13 % 2 != 0) {
                boolean z5 = antifraudObservabilityData.conclusion;
                throw null;
            }
            z3 = antifraudObservabilityData.conclusion;
        } else {
            z3 = z2;
        }
        if ((i3 & 512) != 0) {
            int i14 = ColorUtilsCompanion + 1;
            FlutterError = i14 % 128;
            int i15 = i14 % 2;
            d2 = antifraudObservabilityData.duration;
        } else {
            d2 = d;
        }
        Integer num4 = (i3 & 1024) != 0 ? antifraudObservabilityData.action : num;
        if ((i3 & 2048) != 0) {
            int i16 = FlutterError + 81;
            ColorUtilsCompanion = i16 % 128;
            int i17 = i16 % 2;
            str12 = antifraudObservabilityData.osVersion;
        } else {
            str12 = str6;
        }
        String str18 = (i3 & 4096) != 0 ? antifraudObservabilityData.deviceName : str7;
        if ((i3 & 8192) != 0) {
            Integer num5 = antifraudObservabilityData.flow;
            int i18 = ColorUtilsCompanion + 27;
            str13 = str18;
            FlutterError = i18 % 128;
            int i19 = i18 % 2;
            num3 = num5;
        } else {
            str13 = str18;
            num3 = num2;
        }
        return antifraudObservabilityData.copy(str14, str9, str16, i7, str10, i4, z4, str11, z3, d2, num4, str12, str13, num3, (i3 & 16384) != 0 ? antifraudObservabilityData.mfaTransactionId : str8);
    }
}
