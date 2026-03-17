package com.xpinc.soma.controllers;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0014\u0018\u0000 22\u00020\u0001:\u000223B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R*\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\rR*\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\rR*\u0010 \u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u001f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010&\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u001f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R*\u0010)\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u001f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010!\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R*\u0010,\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0018\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010\rR*\u0010/\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0018\u001a\u0004\b0\u0010\u001a\"\u0004\b1\u0010\r"}, d2 = {"Lcom/xpinc/soma/controllers/SomaPageControl;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessageCompanion", "(I)V", "()V", "ColorUtils", "Landroid/widget/LinearLayout$LayoutParams;", "IsEnabledMessage", "()Landroid/widget/LinearLayout$LayoutParams;", "", "Lcom/xpinc/soma/controllers/SomaPageControl$ViewHolder;", "Ljava/util/List;", "value", "dotColor", "I", "getDotColor", "()I", "setDotColor", "dotColorSelected", "getDotColorSelected", "setDotColorSelected", "", "dotHeight", CoreConstants.Wrapper.Type.FLUTTER, "getDotHeight", "()F", "setDotHeight", "(F)V", "dotWidth", "getDotWidth", "setDotWidth", "dotMargin", "getDotMargin", "setDotMargin", "dotsLength", "getDotsLength", "setDotsLength", "dotSelectedIndex", "getDotSelectedIndex", "setDotSelectedIndex", "Companion", "ViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaPageControl extends LinearLayout {
    private final List<ViewHolder> ColorUtils;
    private int dotColor;
    private int dotColorSelected;
    private float dotHeight;
    private float dotMargin;
    private int dotSelectedIndex;
    private float dotWidth;
    private int dotsLength;

    public /* synthetic */ SomaPageControl(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessageCompanion : i, (i3 & 8) != 0 ? R.style.ColorUtils : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaPageControl(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = new ArrayList();
        this.dotsLength = 4;
        setOrientation(0);
        setGravity(17);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaMetadataCompatBuilder, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setDotColor(typedArrayObtainStyledAttributes.getColor(R.styleable.RatingCompat1, 0));
        setDotColorSelected(typedArrayObtainStyledAttributes.getColor(R.styleable.RatingCompatStarStyle, 0));
        setDotsLength(typedArrayObtainStyledAttributes.getInt(R.styleable.RatingCompatStyle, 4));
        setDotSelectedIndex(typedArrayObtainStyledAttributes.getInt(R.styleable.RatingCompat, 0));
        setDotWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaControllerCallbackStub, 0.0f));
        setDotHeight(typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaControllerCallback, 0.0f));
        setDotMargin(typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaControllerCallbackDefault, 0.0f));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lcom/xpinc/soma/controllers/SomaPageControl$ViewHolder;", "", "Landroid/view/View;", "p0", "", "p1", "<init>", "(Landroid/view/View;I)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Landroid/view/View;", "ColorUtils", "I", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final /* data */ class ViewHolder {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        View ColorUtils;

        public ViewHolder(View view, int i) {
            Intrinsics.checkNotNullParameter(view, "");
            this.ColorUtils = view;
            this.IsEnabledMessageCompanion = i;
        }

        public final String toString() {
            View view = this.ColorUtils;
            int i = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("ViewHolder(ColorUtils=");
            sb.append(view);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(i);
            sb.append(")");
            return sb.toString();
        }

        public final int hashCode() {
            return (this.ColorUtils.hashCode() * 31) + this.IsEnabledMessageCompanion;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof ViewHolder)) {
                return false;
            }
            ViewHolder viewHolder = (ViewHolder) p0;
            return Intrinsics.areEqual(this.ColorUtils, viewHolder.ColorUtils) && this.IsEnabledMessageCompanion == viewHolder.IsEnabledMessageCompanion;
        }
    }

    public final void setDotColor(int i) {
        this.dotColor = i;
        IsEnabledMessageCompanion();
    }

    public final void setDotColorSelected(int i) {
        this.dotColorSelected = i;
        IsEnabledMessageCompanion();
    }

    public final void setDotHeight(float f) {
        this.dotHeight = f;
        ColorUtils();
    }

    public final void setDotWidth(float f) {
        this.dotWidth = f;
        ColorUtils();
    }

    public final void setDotMargin(float f) {
        this.dotMargin = f;
        ColorUtils();
    }

    public final void setDotsLength(int i) {
        if (2 > i || i >= 8) {
            i = 8;
        }
        this.dotsLength = i;
        if (!(!this.ColorUtils.isEmpty())) {
            Iterator<Integer> it = RangesKt.until(0, this.dotsLength).iterator();
            while (it.hasNext()) {
                IsEnabledMessageCompanion(((IntIterator) it).nextInt());
            }
        } else {
            int size = this.ColorUtils.size();
            int i2 = this.dotsLength;
            if (size <= i2) {
                Iterator<Integer> it2 = RangesKt.until(this.ColorUtils.size(), this.dotsLength).iterator();
                while (it2.hasNext()) {
                    IsEnabledMessageCompanion(((IntIterator) it2).nextInt());
                }
            } else {
                for (ViewHolder viewHolder : CollectionsKt.drop(this.ColorUtils, i2)) {
                    removeView(viewHolder.ColorUtils);
                    this.ColorUtils.remove(viewHolder);
                }
            }
        }
        invalidate();
    }

    private final void IsEnabledMessageCompanion(int p0) {
        View view = new View(getContext());
        view.setLayoutParams(IsEnabledMessage());
        this.ColorUtils.add(new ViewHolder(view, p0));
        addView(view);
    }

    private final void IsEnabledMessageCompanion() {
        int i = 0;
        for (Object obj : this.ColorUtils) {
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ViewHolder viewHolder = (ViewHolder) obj;
            if (i == this.dotSelectedIndex) {
                View view = viewHolder.ColorUtils;
                int i2 = this.dotColorSelected;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(1);
                gradientDrawable.setColor(i2);
                view.setBackground(gradientDrawable);
            } else {
                View view2 = viewHolder.ColorUtils;
                int i3 = this.dotColor;
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(1);
                gradientDrawable2.setColor(i3);
                view2.setBackground(gradientDrawable2);
            }
            viewHolder.ColorUtils.invalidate();
            i++;
        }
    }

    private final void ColorUtils() {
        LinearLayout.LayoutParams layoutParamsIsEnabledMessage = IsEnabledMessage();
        Iterator<T> it = this.ColorUtils.iterator();
        while (it.hasNext()) {
            ((ViewHolder) it.next()).ColorUtils.setLayoutParams(layoutParamsIsEnabledMessage);
        }
    }

    private final LinearLayout.LayoutParams IsEnabledMessage() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) this.dotWidth, (int) this.dotHeight);
        int i = (int) this.dotMargin;
        layoutParams.setMargins(i, i, i, i);
        return layoutParams;
    }

    public final void setDotSelectedIndex(int i) {
        if (i >= 8) {
            i = 7;
        } else {
            int i2 = this.dotsLength;
            if (i >= i2) {
                i = i2 - 1;
            }
        }
        this.dotSelectedIndex = i;
        ViewHolder viewHolder = this.ColorUtils.get(i);
        View view = viewHolder.ColorUtils;
        int i3 = this.dotColorSelected;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i3);
        view.setBackground(gradientDrawable);
        viewHolder.ColorUtils.invalidate();
        IsEnabledMessageCompanion();
    }

    public final int getDotsLength() {
        return this.dotsLength;
    }

    public final float getDotWidth() {
        return this.dotWidth;
    }

    public final int getDotSelectedIndex() {
        return this.dotSelectedIndex;
    }

    public final float getDotMargin() {
        return this.dotMargin;
    }

    public final float getDotHeight() {
        return this.dotHeight;
    }

    public final int getDotColorSelected() {
        return this.dotColorSelected;
    }

    public final int getDotColor() {
        return this.dotColor;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaPageControl(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaPageControl(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaPageControl(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
