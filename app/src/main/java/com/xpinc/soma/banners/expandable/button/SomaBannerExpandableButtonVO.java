package com.xpinc.soma.banners.expandable.button;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00058\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00078\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016"}, d2 = {"Lcom/xpinc/soma/banners/expandable/button/SomaBannerExpandableButtonVO;", "", "", "p0", "p1", "", "p2", "Landroid/graphics/Bitmap;", "p3", "Landroid/graphics/drawable/Drawable;", "p4", "p5", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Landroid/graphics/Bitmap;Landroid/graphics/drawable/Drawable;Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ToggleMessageCompanion", "Ljava/lang/String;", "ColorUtils", "ColorUtilsCompanion", "Ljava/lang/Integer;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Landroid/graphics/Bitmap;", "FlutterError", "Landroid/graphics/drawable/Drawable;", "ToggleMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaBannerExpandableButtonVO {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    Integer IsEnabledMessageCompanion;
    String ColorUtilsCompanion;
    Drawable FlutterError;
    Bitmap IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    String ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    String ColorUtils;

    private SomaBannerExpandableButtonVO(String str, String str2, Integer num, Bitmap bitmap, Drawable drawable, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.ColorUtils = str;
        this.ColorUtilsCompanion = str2;
        this.IsEnabledMessageCompanion = num;
        this.IsEnabledMessage = bitmap;
        this.FlutterError = drawable;
        this.ToggleMessage = str3;
    }

    public /* synthetic */ SomaBannerExpandableButtonVO(String str, String str2, Integer num, Bitmap bitmap, Drawable drawable, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) == 0 ? str2 : "", (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : bitmap, (i & 16) != 0 ? null : drawable, (i & 32) != 0 ? null : str3);
    }

    public final String toString() {
        String str = this.ColorUtils;
        String str2 = this.ColorUtilsCompanion;
        Integer num = this.IsEnabledMessageCompanion;
        Bitmap bitmap = this.IsEnabledMessage;
        Drawable drawable = this.FlutterError;
        String str3 = this.ToggleMessage;
        StringBuilder sb = new StringBuilder("SomaBannerExpandableButtonVO(ColorUtils=");
        sb.append(str);
        sb.append(", ColorUtilsCompanion=");
        sb.append(str2);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(num);
        sb.append(", IsEnabledMessage=");
        sb.append(bitmap);
        sb.append(", FlutterError=");
        sb.append(drawable);
        sb.append(", ToggleMessage=");
        sb.append(str3);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtils.hashCode();
        int iHashCode2 = this.ColorUtilsCompanion.hashCode();
        Integer num = this.IsEnabledMessageCompanion;
        int iHashCode3 = num == null ? 0 : num.hashCode();
        Bitmap bitmap = this.IsEnabledMessage;
        int iHashCode4 = bitmap == null ? 0 : bitmap.hashCode();
        Drawable drawable = this.FlutterError;
        int iHashCode5 = drawable == null ? 0 : drawable.hashCode();
        String str = this.ToggleMessage;
        return (((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + (str != null ? str.hashCode() : 0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SomaBannerExpandableButtonVO)) {
            return false;
        }
        SomaBannerExpandableButtonVO somaBannerExpandableButtonVO = (SomaBannerExpandableButtonVO) p0;
        return Intrinsics.areEqual(this.ColorUtils, somaBannerExpandableButtonVO.ColorUtils) && Intrinsics.areEqual(this.ColorUtilsCompanion, somaBannerExpandableButtonVO.ColorUtilsCompanion) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, somaBannerExpandableButtonVO.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, somaBannerExpandableButtonVO.IsEnabledMessage) && Intrinsics.areEqual(this.FlutterError, somaBannerExpandableButtonVO.FlutterError) && Intrinsics.areEqual(this.ToggleMessage, somaBannerExpandableButtonVO.ToggleMessage);
    }

    public SomaBannerExpandableButtonVO() {
        this(null, null, null, null, null, null, 63, null);
    }
}
