package com.xpinc.soma.cards.services.vo;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0017\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0007¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0007¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016"}, d2 = {"Lcom/xpinc/soma/cards/services/vo/SomaCardServiceVO;", "", "", "p0", "", "p1", "p2", "p3", "p4", "", "p5", "p6", "<init>", "(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ToggleMessage", "Ljava/lang/String;", "IsEnabledMessageCompanion", "ColorUtils", "Ljava/lang/CharSequence;", "ColorUtilsCompanion", "WakelockPlusApi", "IsEnabledMessage", "FlutterError", "Ljava/lang/Integer;", "WakelockPlusApiCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaCardServiceVO {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final CharSequence ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final String WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final Integer WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final String ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final String FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    public final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    public final String IsEnabledMessage;

    public SomaCardServiceVO(String str, CharSequence charSequence, String str2, String str3, String str4, Integer num, String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = str;
        this.ColorUtilsCompanion = charSequence;
        this.IsEnabledMessage = str2;
        this.ColorUtils = str3;
        this.FlutterError = str4;
        this.WakelockPlusApiCompanion = num;
        this.WakelockPlusApi = str5;
    }

    public /* synthetic */ SomaCardServiceVO(String str, CharSequence charSequence, String str2, String str3, String str4, Integer num, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, charSequence, str2, str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : str5);
    }

    public final String toString() {
        String str = this.IsEnabledMessageCompanion;
        CharSequence charSequence = this.ColorUtilsCompanion;
        String str2 = this.IsEnabledMessage;
        String str3 = this.ColorUtils;
        String str4 = this.FlutterError;
        Integer num = this.WakelockPlusApiCompanion;
        String str5 = this.WakelockPlusApi;
        StringBuilder sb = new StringBuilder("SomaCardServiceVO(IsEnabledMessageCompanion=");
        sb.append(str);
        sb.append(", ColorUtilsCompanion=");
        sb.append((Object) charSequence);
        sb.append(", IsEnabledMessage=");
        sb.append(str2);
        sb.append(", ColorUtils=");
        sb.append(str3);
        sb.append(", FlutterError=");
        sb.append(str4);
        sb.append(", WakelockPlusApiCompanion=");
        sb.append(num);
        sb.append(", WakelockPlusApi=");
        sb.append(str5);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        CharSequence charSequence = this.ColorUtilsCompanion;
        int iHashCode2 = charSequence == null ? 0 : charSequence.hashCode();
        String str = this.IsEnabledMessage;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        String str2 = this.ColorUtils;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.FlutterError;
        int iHashCode5 = str3 == null ? 0 : str3.hashCode();
        Integer num = this.WakelockPlusApiCompanion;
        int iHashCode6 = num == null ? 0 : num.hashCode();
        String str4 = this.WakelockPlusApi;
        return (((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SomaCardServiceVO)) {
            return false;
        }
        SomaCardServiceVO somaCardServiceVO = (SomaCardServiceVO) p0;
        return Intrinsics.areEqual(this.IsEnabledMessageCompanion, somaCardServiceVO.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ColorUtilsCompanion, somaCardServiceVO.ColorUtilsCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, somaCardServiceVO.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtils, somaCardServiceVO.ColorUtils) && Intrinsics.areEqual(this.FlutterError, somaCardServiceVO.FlutterError) && Intrinsics.areEqual(this.WakelockPlusApiCompanion, somaCardServiceVO.WakelockPlusApiCompanion) && Intrinsics.areEqual(this.WakelockPlusApi, somaCardServiceVO.WakelockPlusApi);
    }
}
