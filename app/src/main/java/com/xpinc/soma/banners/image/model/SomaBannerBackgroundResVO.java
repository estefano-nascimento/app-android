package com.xpinc.soma.banners.image.model;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J@\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0011"}, d2 = {"Lcom/xpinc/soma/banners/image/model/SomaBannerBackgroundResVO;", "", "", "backgroundRes", "Landroid/graphics/drawable/Drawable;", "background", "backgroundRadius", "", "backgroundRadiusFloat", "<init>", "(Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;Ljava/lang/Float;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Landroid/graphics/drawable/Drawable;", "component3", "component4", "()Ljava/lang/Float;", "copy", "(Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;Ljava/lang/Float;)Lcom/xpinc/soma/banners/image/model/SomaBannerBackgroundResVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getBackgroundRes", "Landroid/graphics/drawable/Drawable;", "getBackground", "getBackgroundRadius", "Ljava/lang/Float;", "getBackgroundRadiusFloat"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaBannerBackgroundResVO {
    private final Drawable background;
    private final Integer backgroundRadius;
    private final Float backgroundRadiusFloat;
    private final Integer backgroundRes;

    public SomaBannerBackgroundResVO(Integer num, Drawable drawable, Integer num2, Float f) {
        this.backgroundRes = num;
        this.background = drawable;
        this.backgroundRadius = num2;
        this.backgroundRadiusFloat = f;
    }

    public /* synthetic */ SomaBannerBackgroundResVO(Integer num, Drawable drawable, Integer num2, Float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : drawable, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : f);
    }

    public final String toString() {
        Integer num = this.backgroundRes;
        Drawable drawable = this.background;
        Integer num2 = this.backgroundRadius;
        Float f = this.backgroundRadiusFloat;
        StringBuilder sb = new StringBuilder("SomaBannerBackgroundResVO(backgroundRes=");
        sb.append(num);
        sb.append(", background=");
        sb.append(drawable);
        sb.append(", backgroundRadius=");
        sb.append(num2);
        sb.append(", backgroundRadiusFloat=");
        sb.append(f);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        Integer num = this.backgroundRes;
        int iHashCode = num == null ? 0 : num.hashCode();
        Drawable drawable = this.background;
        int iHashCode2 = drawable == null ? 0 : drawable.hashCode();
        Integer num2 = this.backgroundRadius;
        int iHashCode3 = num2 == null ? 0 : num2.hashCode();
        Float f = this.backgroundRadiusFloat;
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (f != null ? f.hashCode() : 0);
    }

    public final Integer getBackgroundRes() {
        return this.backgroundRes;
    }

    public final Float getBackgroundRadiusFloat() {
        return this.backgroundRadiusFloat;
    }

    public final Integer getBackgroundRadius() {
        return this.backgroundRadius;
    }

    public final Drawable getBackground() {
        return this.background;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaBannerBackgroundResVO)) {
            return false;
        }
        SomaBannerBackgroundResVO somaBannerBackgroundResVO = (SomaBannerBackgroundResVO) other;
        return Intrinsics.areEqual(this.backgroundRes, somaBannerBackgroundResVO.backgroundRes) && Intrinsics.areEqual(this.background, somaBannerBackgroundResVO.background) && Intrinsics.areEqual(this.backgroundRadius, somaBannerBackgroundResVO.backgroundRadius) && Intrinsics.areEqual((Object) this.backgroundRadiusFloat, (Object) somaBannerBackgroundResVO.backgroundRadiusFloat);
    }

    public final SomaBannerBackgroundResVO copy(Integer backgroundRes, Drawable background, Integer backgroundRadius, Float backgroundRadiusFloat) {
        return new SomaBannerBackgroundResVO(backgroundRes, background, backgroundRadius, backgroundRadiusFloat);
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getBackgroundRadiusFloat() {
        return this.backgroundRadiusFloat;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getBackgroundRadius() {
        return this.backgroundRadius;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Drawable getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getBackgroundRes() {
        return this.backgroundRes;
    }

    public static /* synthetic */ SomaBannerBackgroundResVO copy$default(SomaBannerBackgroundResVO somaBannerBackgroundResVO, Integer num, Drawable drawable, Integer num2, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            num = somaBannerBackgroundResVO.backgroundRes;
        }
        if ((i & 2) != 0) {
            drawable = somaBannerBackgroundResVO.background;
        }
        if ((i & 4) != 0) {
            num2 = somaBannerBackgroundResVO.backgroundRadius;
        }
        if ((i & 8) != 0) {
            f = somaBannerBackgroundResVO.backgroundRadiusFloat;
        }
        return somaBannerBackgroundResVO.copy(num, drawable, num2, f);
    }

    public SomaBannerBackgroundResVO() {
        this(null, null, null, null, 15, null);
    }
}
