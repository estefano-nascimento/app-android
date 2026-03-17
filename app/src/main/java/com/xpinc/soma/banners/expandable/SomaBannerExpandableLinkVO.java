package com.xpinc.soma.banners.expandable;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00058\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00078\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\t8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00058\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b \u0010\u001b"}, d2 = {"Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkVO;", "", "", "p0", "p1", "", "p2", "Landroid/graphics/Bitmap;", "p3", "Landroid/graphics/drawable/Drawable;", "p4", "p5", "p6", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Landroid/graphics/Bitmap;Landroid/graphics/drawable/Drawable;Ljava/lang/String;Ljava/lang/Integer;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "WakelockPlusApiCompanion", "Ljava/lang/String;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "WakelockPlusApi", "Ljava/lang/Integer;", "ColorUtils", "Landroid/graphics/Bitmap;", "FlutterError", "Landroid/graphics/drawable/Drawable;", "IsEnabledMessage", "ToggleMessage", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaBannerExpandableLinkVO {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    Bitmap FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    Drawable IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    String ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    Integer Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    String ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    Integer ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    String IsEnabledMessageCompanion;

    private SomaBannerExpandableLinkVO(String str, String str2, Integer num, Bitmap bitmap, Drawable drawable, String str3, Integer num2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.IsEnabledMessageCompanion = str;
        this.ColorUtilsCompanion = str2;
        this.ColorUtils = num;
        this.FlutterError = bitmap;
        this.IsEnabledMessage = drawable;
        this.ToggleMessage = str3;
        this.Messages_gKt = num2;
    }

    public /* synthetic */ SomaBannerExpandableLinkVO(String str, String str2, Integer num, Bitmap bitmap, Drawable drawable, String str3, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) == 0 ? str2 : "", (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : bitmap, (i & 16) != 0 ? null : drawable, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : num2);
    }

    public final String toString() {
        String str = this.IsEnabledMessageCompanion;
        String str2 = this.ColorUtilsCompanion;
        Integer num = this.ColorUtils;
        Bitmap bitmap = this.FlutterError;
        Drawable drawable = this.IsEnabledMessage;
        String str3 = this.ToggleMessage;
        Integer num2 = this.Messages_gKt;
        StringBuilder sb = new StringBuilder("SomaBannerExpandableLinkVO(IsEnabledMessageCompanion=");
        sb.append(str);
        sb.append(", ColorUtilsCompanion=");
        sb.append(str2);
        sb.append(", ColorUtils=");
        sb.append(num);
        sb.append(", FlutterError=");
        sb.append(bitmap);
        sb.append(", IsEnabledMessage=");
        sb.append(drawable);
        sb.append(", ToggleMessage=");
        sb.append(str3);
        sb.append(", Messages_gKt=");
        sb.append(num2);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        int iHashCode2 = this.ColorUtilsCompanion.hashCode();
        Integer num = this.ColorUtils;
        int iHashCode3 = num == null ? 0 : num.hashCode();
        Bitmap bitmap = this.FlutterError;
        int iHashCode4 = bitmap == null ? 0 : bitmap.hashCode();
        Drawable drawable = this.IsEnabledMessage;
        int iHashCode5 = drawable == null ? 0 : drawable.hashCode();
        String str = this.ToggleMessage;
        int iHashCode6 = str == null ? 0 : str.hashCode();
        Integer num2 = this.Messages_gKt;
        return (((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + (num2 != null ? num2.hashCode() : 0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SomaBannerExpandableLinkVO)) {
            return false;
        }
        SomaBannerExpandableLinkVO somaBannerExpandableLinkVO = (SomaBannerExpandableLinkVO) p0;
        return Intrinsics.areEqual(this.IsEnabledMessageCompanion, somaBannerExpandableLinkVO.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ColorUtilsCompanion, somaBannerExpandableLinkVO.ColorUtilsCompanion) && Intrinsics.areEqual(this.ColorUtils, somaBannerExpandableLinkVO.ColorUtils) && Intrinsics.areEqual(this.FlutterError, somaBannerExpandableLinkVO.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessage, somaBannerExpandableLinkVO.IsEnabledMessage) && Intrinsics.areEqual(this.ToggleMessage, somaBannerExpandableLinkVO.ToggleMessage) && Intrinsics.areEqual(this.Messages_gKt, somaBannerExpandableLinkVO.Messages_gKt);
    }

    public SomaBannerExpandableLinkVO() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}
