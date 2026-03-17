package com.xpinc.soma.banners.expandable;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkErrorVO;", "", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "ColorUtils", "FlutterError", "Ljava/lang/Integer;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaBannerExpandableLinkErrorVO {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    String ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    Integer IsEnabledMessageCompanion;

    private SomaBannerExpandableLinkErrorVO(String str, Integer num) {
        this.ColorUtils = str;
        this.IsEnabledMessageCompanion = num;
    }

    public /* synthetic */ SomaBannerExpandableLinkErrorVO(String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num);
    }

    public final String toString() {
        String str = this.ColorUtils;
        Integer num = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("SomaBannerExpandableLinkErrorVO(ColorUtils=");
        sb.append(str);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(num);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.ColorUtils;
        int iHashCode = str == null ? 0 : str.hashCode();
        Integer num = this.IsEnabledMessageCompanion;
        return (iHashCode * 31) + (num != null ? num.hashCode() : 0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SomaBannerExpandableLinkErrorVO)) {
            return false;
        }
        SomaBannerExpandableLinkErrorVO somaBannerExpandableLinkErrorVO = (SomaBannerExpandableLinkErrorVO) p0;
        return Intrinsics.areEqual(this.ColorUtils, somaBannerExpandableLinkErrorVO.ColorUtils) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, somaBannerExpandableLinkErrorVO.IsEnabledMessageCompanion);
    }

    public SomaBannerExpandableLinkErrorVO() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
