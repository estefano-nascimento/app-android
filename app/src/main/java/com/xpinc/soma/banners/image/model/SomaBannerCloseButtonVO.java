package com.xpinc.soma.banners.image.model;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ2\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000eJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u000e"}, d2 = {"Lcom/xpinc/soma/banners/image/model/SomaBannerCloseButtonVO;", "", "", "iconRes", "Landroid/graphics/drawable/Drawable;", "icon", "iconTint", "<init>", "(Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;I)V", "component1", "()Ljava/lang/Integer;", "component2", "()Landroid/graphics/drawable/Drawable;", "component3", "()I", "copy", "(Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;I)Lcom/xpinc/soma/banners/image/model/SomaBannerCloseButtonVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getIconRes", "Landroid/graphics/drawable/Drawable;", "getIcon", "I", "getIconTint"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaBannerCloseButtonVO {
    private final Drawable icon;
    private final Integer iconRes;
    private final int iconTint;

    public SomaBannerCloseButtonVO(Integer num, Drawable drawable, int i) {
        this.iconRes = num;
        this.icon = drawable;
        this.iconTint = i;
    }

    public /* synthetic */ SomaBannerCloseButtonVO(Integer num, Drawable drawable, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : drawable, i);
    }

    public final String toString() {
        Integer num = this.iconRes;
        Drawable drawable = this.icon;
        int i = this.iconTint;
        StringBuilder sb = new StringBuilder("SomaBannerCloseButtonVO(iconRes=");
        sb.append(num);
        sb.append(", icon=");
        sb.append(drawable);
        sb.append(", iconTint=");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        Integer num = this.iconRes;
        int iHashCode = num == null ? 0 : num.hashCode();
        Drawable drawable = this.icon;
        return (((iHashCode * 31) + (drawable != null ? drawable.hashCode() : 0)) * 31) + this.iconTint;
    }

    public final int getIconTint() {
        return this.iconTint;
    }

    public final Integer getIconRes() {
        return this.iconRes;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaBannerCloseButtonVO)) {
            return false;
        }
        SomaBannerCloseButtonVO somaBannerCloseButtonVO = (SomaBannerCloseButtonVO) other;
        return Intrinsics.areEqual(this.iconRes, somaBannerCloseButtonVO.iconRes) && Intrinsics.areEqual(this.icon, somaBannerCloseButtonVO.icon) && this.iconTint == somaBannerCloseButtonVO.iconTint;
    }

    public final SomaBannerCloseButtonVO copy(Integer iconRes, Drawable icon, int iconTint) {
        return new SomaBannerCloseButtonVO(iconRes, icon, iconTint);
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIconTint() {
        return this.iconTint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Drawable getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getIconRes() {
        return this.iconRes;
    }

    public static /* synthetic */ SomaBannerCloseButtonVO copy$default(SomaBannerCloseButtonVO somaBannerCloseButtonVO, Integer num, Drawable drawable, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = somaBannerCloseButtonVO.iconRes;
        }
        if ((i2 & 2) != 0) {
            drawable = somaBannerCloseButtonVO.icon;
        }
        if ((i2 & 4) != 0) {
            i = somaBannerCloseButtonVO.iconTint;
        }
        return somaBannerCloseButtonVO.copy(num, drawable, i);
    }
}
