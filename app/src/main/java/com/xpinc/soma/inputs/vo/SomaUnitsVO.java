package com.xpinc.soma.inputs.vo;

import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0013\u0010 \u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00058\u0007¢\u0006\u0006\n\u0004\b!\u0010\"R\u0013\u0010#\u001a\u0004\u0018\u00010\u00058\u0007¢\u0006\u0006\n\u0004\b#\u0010\"R\u0013\u0010%\u001a\u0004\u0018\u00010\u00058\u0007¢\u0006\u0006\n\u0004\b$\u0010\"R\u0011\u0010!\u001a\u00020\t8\u0007¢\u0006\u0006\n\u0004\b \u0010&R\u0011\u0010\u001f\u001a\u00020\t8\u0007¢\u0006\u0006\n\u0004\b'\u0010&R\u0011\u0010)\u001a\u00020\t8\u0007¢\u0006\u0006\n\u0004\b(\u0010&R\u0011\u0010+\u001a\u00020\t8\u0007¢\u0006\u0006\n\u0004\b*\u0010&R\u0011\u0010$\u001a\u00020\u00058\u0007¢\u0006\u0006\n\u0004\b)\u0010\"R\u0011\u0010'\u001a\u00020\u00058\u0007¢\u0006\u0006\n\u0004\b+\u0010\"R\u0011\u0010,\u001a\u00020\u00058\u0007¢\u0006\u0006\n\u0004\b%\u0010\"R\u0011\u0010-\u001a\u00020\u00118\u0007¢\u0006\u0006\n\u0004\b-\u0010.R\u0011\u0010(\u001a\u00020\u00118\u0007¢\u0006\u0006\n\u0004\b\u001e\u0010."}, d2 = {"Lcom/xpinc/soma/inputs/vo/SomaUnitsVO;", "", "", "p0", "p1", "", "p2", "p3", "p4", "", "p5", "p6", "p7", "p8", "p9", "p10", "p11", "", "p12", "p13", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDDDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/Integer;", "ColorUtils", "Messages_gKt", "IsEnabledMessage", "WakelockPlusApi", "Ljava/lang/String;", "IsEnabledMessageCompanion", "ToggleMessageCompanion", "FlutterError", "D", "WakelockPlusApiCodec", "ArtificialStackFrames", "ToggleMessage", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaUnitsVO {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    public final double ToggleMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final boolean ArtificialStackFrames;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final Integer ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final String WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final double WakelockPlusApi;
    public final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    public final Integer IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    public final String ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public final String FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    public final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    public final double Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public final String WakelockPlusApiCodec;
    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    public final double WakelockPlusApiCompanion;

    private SomaUnitsVO(Integer num, Integer num2, String str, String str2, String str3, double d, double d2, double d3, double d4, String str4, String str5, String str6, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        this.ColorUtils = num;
        this.IsEnabledMessage = num2;
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessageCompanion = str2;
        this.FlutterError = str3;
        this.WakelockPlusApi = d;
        this.Messages_gKt = d2;
        this.ToggleMessage = d3;
        this.WakelockPlusApiCompanion = d4;
        this.ToggleMessageCompanion = str4;
        this.WakelockPlusApiCodec = str5;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = str6;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = z;
        this.ArtificialStackFrames = z2;
    }

    public /* synthetic */ SomaUnitsVO(Integer num, Integer num2, String str, String str2, String str3, double d, double d2, double d3, double d4, String str4, String str5, String str6, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) == 0 ? str3 : null, (i & 32) != 0 ? 0.0d : d, (i & 64) != 0 ? 0.0d : d2, (i & 128) == 0 ? d3 : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, (i & 256) != 0 ? 1.0d : d4, (i & 512) != 0 ? "%,.0f" : str4, (i & 1024) != 0 ? DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT : str5, (i & 2048) != 0 ? "BR" : str6, (i & 4096) != 0 ? false : z, (i & 8192) == 0 ? z2 : false);
    }

    public static /* synthetic */ SomaUnitsVO IsEnabledMessageCompanion(SomaUnitsVO somaUnitsVO, double d) {
        Integer num = somaUnitsVO.ColorUtils;
        Integer num2 = somaUnitsVO.IsEnabledMessage;
        String str = somaUnitsVO.ColorUtilsCompanion;
        String str2 = somaUnitsVO.IsEnabledMessageCompanion;
        String str3 = somaUnitsVO.FlutterError;
        double d2 = somaUnitsVO.Messages_gKt;
        double d3 = somaUnitsVO.ToggleMessage;
        double d4 = somaUnitsVO.WakelockPlusApiCompanion;
        String str4 = somaUnitsVO.ToggleMessageCompanion;
        String str5 = somaUnitsVO.WakelockPlusApiCodec;
        String str6 = somaUnitsVO.WakelockPlusApiCompanionExternalSyntheticLambda0;
        boolean z = somaUnitsVO.WakelockPlusApiCompanionExternalSyntheticLambda1;
        boolean z2 = somaUnitsVO.ArtificialStackFrames;
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        return new SomaUnitsVO(num, num2, str, str2, str3, d, d2, d3, d4, str4, str5, str6, z, z2);
    }

    public final String toString() {
        Integer num = this.ColorUtils;
        Integer num2 = this.IsEnabledMessage;
        String str = this.ColorUtilsCompanion;
        String str2 = this.IsEnabledMessageCompanion;
        String str3 = this.FlutterError;
        double d = this.WakelockPlusApi;
        double d2 = this.Messages_gKt;
        double d3 = this.ToggleMessage;
        double d4 = this.WakelockPlusApiCompanion;
        String str4 = this.ToggleMessageCompanion;
        String str5 = this.WakelockPlusApiCodec;
        String str6 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        boolean z = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        boolean z2 = this.ArtificialStackFrames;
        StringBuilder sb = new StringBuilder("SomaUnitsVO(ColorUtils=");
        sb.append(num);
        sb.append(", IsEnabledMessage=");
        sb.append(num2);
        sb.append(", ColorUtilsCompanion=");
        sb.append(str);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(str2);
        sb.append(", FlutterError=");
        sb.append(str3);
        sb.append(", WakelockPlusApi=");
        sb.append(d);
        sb.append(", Messages_gKt=");
        sb.append(d2);
        sb.append(", ToggleMessage=");
        sb.append(d3);
        sb.append(", WakelockPlusApiCompanion=");
        sb.append(d4);
        sb.append(", ToggleMessageCompanion=");
        sb.append(str4);
        sb.append(", WakelockPlusApiCodec=");
        sb.append(str5);
        sb.append(", WakelockPlusApiCompanionExternalSyntheticLambda0=");
        sb.append(str6);
        sb.append(", WakelockPlusApiCompanionExternalSyntheticLambda1=");
        sb.append(z);
        sb.append(", ArtificialStackFrames=");
        sb.append(z2);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        Integer num = this.ColorUtils;
        int iHashCode = num == null ? 0 : num.hashCode();
        Integer num2 = this.IsEnabledMessage;
        int iHashCode2 = num2 == null ? 0 : num2.hashCode();
        String str = this.ColorUtilsCompanion;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        String str2 = this.IsEnabledMessageCompanion;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.FlutterError;
        return (((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + (str3 != null ? str3.hashCode() : 0)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.WakelockPlusApi)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.Messages_gKt)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ToggleMessage)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.WakelockPlusApiCompanion)) * 31) + this.ToggleMessageCompanion.hashCode()) * 31) + this.WakelockPlusApiCodec.hashCode()) * 31) + this.WakelockPlusApiCompanionExternalSyntheticLambda0.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.WakelockPlusApiCompanionExternalSyntheticLambda1)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ArtificialStackFrames);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SomaUnitsVO)) {
            return false;
        }
        SomaUnitsVO somaUnitsVO = (SomaUnitsVO) p0;
        return Intrinsics.areEqual(this.ColorUtils, somaUnitsVO.ColorUtils) && Intrinsics.areEqual(this.IsEnabledMessage, somaUnitsVO.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtilsCompanion, somaUnitsVO.ColorUtilsCompanion) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, somaUnitsVO.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.FlutterError, somaUnitsVO.FlutterError) && Double.compare(this.WakelockPlusApi, somaUnitsVO.WakelockPlusApi) == 0 && Double.compare(this.Messages_gKt, somaUnitsVO.Messages_gKt) == 0 && Double.compare(this.ToggleMessage, somaUnitsVO.ToggleMessage) == 0 && Double.compare(this.WakelockPlusApiCompanion, somaUnitsVO.WakelockPlusApiCompanion) == 0 && Intrinsics.areEqual(this.ToggleMessageCompanion, somaUnitsVO.ToggleMessageCompanion) && Intrinsics.areEqual(this.WakelockPlusApiCodec, somaUnitsVO.WakelockPlusApiCodec) && Intrinsics.areEqual(this.WakelockPlusApiCompanionExternalSyntheticLambda0, somaUnitsVO.WakelockPlusApiCompanionExternalSyntheticLambda0) && this.WakelockPlusApiCompanionExternalSyntheticLambda1 == somaUnitsVO.WakelockPlusApiCompanionExternalSyntheticLambda1 && this.ArtificialStackFrames == somaUnitsVO.ArtificialStackFrames;
    }

    public SomaUnitsVO() {
        this(null, null, null, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, null, false, false, 16383, null);
    }
}
