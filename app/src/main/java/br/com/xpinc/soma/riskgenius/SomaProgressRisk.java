package br.com.xpinc.soma.riskgenius;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR*\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R*\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/SomaProgressRisk;", "Landroid/widget/ProgressBar;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "value", "progressColor", "I", "getProgressColor", "()I", "setProgressColor", "(I)V", "progressBackgroundColor", "getProgressBackgroundColor", "setProgressBackgroundColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaProgressRisk extends ProgressBar {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private int progressBackgroundColor;
    private int progressColor;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaProgressRisk(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        attributeSet = (i3 & 2) != 0 ? null : attributeSet;
        if ((i3 & 4) != 0) {
            int i4 = ColorUtils;
            int i5 = i4 + 19;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 65 / 0;
            }
            int i7 = i4 + 53;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 2 % 2;
            }
            i = android.R.attr.progressBarStyleHorizontal;
        }
        this(context, attributeSet, i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaProgressRisk(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatMediaSessionImplApi28, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplBaseMessageHandler, 0));
        Integer num = null;
        numValueOf = numValueOf.intValue() == 0 ? null : numValueOf;
        if (numValueOf != null) {
            setProgressColor(numValueOf.intValue());
        }
        Integer numValueOf2 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi22, 0));
        if (numValueOf2.intValue() != 0) {
            int i3 = ColorUtils + 23;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                num.hashCode();
                throw null;
            }
            int i4 = 2 % 2;
            num = numValueOf2;
        }
        if (num != null) {
            int i5 = IsEnabledMessageCompanion + 109;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            setProgressBackgroundColor(num.intValue());
            Unit unit = Unit.INSTANCE;
            int i7 = 2 % 2;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setProgressColor(int i) {
        int i2 = 2 % 2;
        this.progressColor = i;
        Drawable progressDrawable = getProgressDrawable();
        Intrinsics.checkNotNull(progressDrawable, "");
        ((LayerDrawable) progressDrawable).findDrawableByLayerId(android.R.id.progress).setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        int i3 = IsEnabledMessageCompanion + 125;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 93 / 0;
        }
    }

    public final void setProgressBackgroundColor(int i) {
        int i2 = 2 % 2;
        this.progressBackgroundColor = i;
        Drawable progressDrawable = getProgressDrawable();
        Intrinsics.checkNotNull(progressDrawable, "");
        ((LayerDrawable) progressDrawable).findDrawableByLayerId(android.R.id.background).setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        int i3 = IsEnabledMessageCompanion + 51;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public final int getProgressColor() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.progressColor;
        int i6 = i2 + 79;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getProgressBackgroundColor() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 23;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.progressBackgroundColor;
        int i6 = i2 + 73;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaProgressRisk(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaProgressRisk(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaProgressRisk(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
