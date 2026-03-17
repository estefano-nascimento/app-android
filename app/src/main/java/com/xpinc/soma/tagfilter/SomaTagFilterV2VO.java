package com.xpinc.soma.tagfilter;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001a\u0010\u0014R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016"}, d2 = {"Lcom/xpinc/soma/tagfilter/SomaTagFilterV2VO;", "", "", "p0", "", "p1", "p2", "p3", "p4", "p5", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtils", "Ljava/lang/Integer;", "FlutterError", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaTagFilterV2VO {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    Integer IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    Integer IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    String ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    Integer Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    String FlutterError;

    private SomaTagFilterV2VO(String str, Integer num, String str2, Integer num2, String str3, Integer num3) {
        this.ColorUtils = str;
        this.IsEnabledMessage = num;
        this.ColorUtilsCompanion = str2;
        this.IsEnabledMessageCompanion = num2;
        this.FlutterError = str3;
        this.Messages_gKt = num3;
    }

    public /* synthetic */ SomaTagFilterV2VO(String str, Integer num, String str2, Integer num2, String str3, Integer num3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : num3);
    }

    public final String toString() {
        String str = this.ColorUtils;
        Integer num = this.IsEnabledMessage;
        String str2 = this.ColorUtilsCompanion;
        Integer num2 = this.IsEnabledMessageCompanion;
        String str3 = this.FlutterError;
        Integer num3 = this.Messages_gKt;
        StringBuilder sb = new StringBuilder("SomaTagFilterV2VO(ColorUtils=");
        sb.append(str);
        sb.append(", IsEnabledMessage=");
        sb.append(num);
        sb.append(", ColorUtilsCompanion=");
        sb.append(str2);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(num2);
        sb.append(", FlutterError=");
        sb.append(str3);
        sb.append(", Messages_gKt=");
        sb.append(num3);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.ColorUtils;
        int iHashCode = str == null ? 0 : str.hashCode();
        Integer num = this.IsEnabledMessage;
        int iHashCode2 = num == null ? 0 : num.hashCode();
        String str2 = this.ColorUtilsCompanion;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        Integer num2 = this.IsEnabledMessageCompanion;
        int iHashCode4 = num2 == null ? 0 : num2.hashCode();
        String str3 = this.FlutterError;
        int iHashCode5 = str3 == null ? 0 : str3.hashCode();
        Integer num3 = this.Messages_gKt;
        return (((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + (num3 != null ? num3.hashCode() : 0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SomaTagFilterV2VO)) {
            return false;
        }
        SomaTagFilterV2VO somaTagFilterV2VO = (SomaTagFilterV2VO) p0;
        return Intrinsics.areEqual(this.ColorUtils, somaTagFilterV2VO.ColorUtils) && Intrinsics.areEqual(this.IsEnabledMessage, somaTagFilterV2VO.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtilsCompanion, somaTagFilterV2VO.ColorUtilsCompanion) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, somaTagFilterV2VO.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.FlutterError, somaTagFilterV2VO.FlutterError) && Intrinsics.areEqual(this.Messages_gKt, somaTagFilterV2VO.Messages_gKt);
    }

    public SomaTagFilterV2VO() {
        this(null, null, null, null, null, null, 63, null);
    }
}
