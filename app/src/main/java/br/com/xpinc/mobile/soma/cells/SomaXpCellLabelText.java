package br.com.xpinc.mobile.soma.cells;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpCellLabelTextBinding;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\rR*\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R*\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010 \u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR.\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u0010\u001a\u0004\u0018\u00010#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u0010*\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001b\u001a\u0004\b+\u0010\u001d\"\u0004\b,\u0010\u001fR*\u0010-\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\u001b\u001a\u0004\b.\u0010\u001d\"\u0004\b/\u0010\u001f"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/SomaXpCellLabelText;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lbr/com/xpinc/mobile/soma/cells/databinding/ViewSomaXpCellLabelTextBinding;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/soma/cells/databinding/ViewSomaXpCellLabelTextBinding;", "ColorUtilsCompanion", "", "value", "label", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "title", "getTitle", "setTitle", "cellBackgroundColor", "I", "getCellBackgroundColor", "()I", "setCellBackgroundColor", "(I)V", "iconColor", "getIconColor", "setIconColor", "Landroid/graphics/drawable/Drawable;", "cellIcon", "Landroid/graphics/drawable/Drawable;", "getCellIcon", "()Landroid/graphics/drawable/Drawable;", "setCellIcon", "(Landroid/graphics/drawable/Drawable;)V", "labelColor", "getLabelColor", "setLabelColor", "titleTextColor", "getTitleTextColor", "setTitleTextColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpCellLabelText extends ConstraintLayout {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private ViewSomaXpCellLabelTextBinding ColorUtilsCompanion;
    private int cellBackgroundColor;
    private Drawable cellIcon;
    private int iconColor;
    private String label;
    private int labelColor;
    private String title;
    private int titleTextColor;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCellLabelText(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 15;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i6 = IsEnabledMessageCompanion + 29;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            i = R.attr.IsEnabledMessage;
        }
        if ((i3 & 8) != 0) {
            i2 = R.style.FlutterError;
            int i8 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpCellLabelText(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.label = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        this.ColorUtilsCompanion = ViewSomaXpCellLabelTextBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PlaybackStateCompat1, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatShuffleMode);
        if (string != null) {
            setTitle(string);
            int i3 = ColorUtilsCompanion + 7;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatCustomActionBuilder);
        if (string2 != null) {
            setLabel(string2);
            int i6 = ColorUtilsCompanion + 49;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.PlaybackStateCompatApi22Impl);
        if (drawable != null) {
            int i9 = ColorUtilsCompanion + 77;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                setCellIcon(drawable);
                int i10 = 12 / 0;
            } else {
                setCellIcon(drawable);
            }
        }
        setIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatCustomAction, 0));
        setCellBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatActions, 0));
        setTitleTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatCustomAction1, 0));
        setLabelColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatBuilder, 0));
        typedArrayObtainStyledAttributes.recycle();
        int i11 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
    }

    public final void setLabel(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i2 % 128;
        ViewSomaXpCellLabelTextBinding viewSomaXpCellLabelTextBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.label = str;
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        this.label = str;
        ViewSomaXpCellLabelTextBinding viewSomaXpCellLabelTextBinding2 = this.ColorUtilsCompanion;
        if (viewSomaXpCellLabelTextBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            viewSomaXpCellLabelTextBinding = viewSomaXpCellLabelTextBinding2;
        }
        viewSomaXpCellLabelTextBinding.ColorUtilsCompanion.setText(str);
        int i3 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 15;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.title = str;
        ViewSomaXpCellLabelTextBinding viewSomaXpCellLabelTextBinding = this.ColorUtilsCompanion;
        if (viewSomaXpCellLabelTextBinding == null) {
            int i5 = i2 + 97;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpCellLabelTextBinding = null;
        }
        viewSomaXpCellLabelTextBinding.IsEnabledMessage.setText(str);
    }

    public final void setCellBackgroundColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 5;
        ColorUtilsCompanion = i3 % 128;
        ViewSomaXpCellLabelTextBinding viewSomaXpCellLabelTextBinding = null;
        if (i3 % 2 == 0) {
            this.cellBackgroundColor = i;
            throw null;
        }
        this.cellBackgroundColor = i;
        ViewSomaXpCellLabelTextBinding viewSomaXpCellLabelTextBinding2 = this.ColorUtilsCompanion;
        if (viewSomaXpCellLabelTextBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            viewSomaXpCellLabelTextBinding = viewSomaXpCellLabelTextBinding2;
        }
        viewSomaXpCellLabelTextBinding.ColorUtils.setBackgroundColor(i);
        int i4 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setIconColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i3 % 128;
        ViewSomaXpCellLabelTextBinding viewSomaXpCellLabelTextBinding = null;
        if (i3 % 2 != 0) {
            this.iconColor = i;
            throw null;
        }
        this.iconColor = i;
        ViewSomaXpCellLabelTextBinding viewSomaXpCellLabelTextBinding2 = this.ColorUtilsCompanion;
        if (viewSomaXpCellLabelTextBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ColorUtilsCompanion + 57;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            viewSomaXpCellLabelTextBinding = viewSomaXpCellLabelTextBinding2;
        }
        viewSomaXpCellLabelTextBinding.FlutterError.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        int i6 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setCellIcon(Drawable drawable) {
        int i = 2 % 2;
        ViewSomaXpCellLabelTextBinding viewSomaXpCellLabelTextBinding = null;
        if (drawable == null) {
            ViewSomaXpCellLabelTextBinding viewSomaXpCellLabelTextBinding2 = this.ColorUtilsCompanion;
            if (viewSomaXpCellLabelTextBinding2 == null) {
                int i2 = IsEnabledMessageCompanion + 109;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                if (i3 == 0) {
                    viewSomaXpCellLabelTextBinding.hashCode();
                    throw null;
                }
                viewSomaXpCellLabelTextBinding2 = null;
            }
            viewSomaXpCellLabelTextBinding2.FlutterError.setVisibility(8);
            int i4 = IsEnabledMessageCompanion + 41;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            return;
        }
        int i5 = ColorUtilsCompanion;
        int i6 = i5 + 21;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            this.cellIcon = drawable;
            viewSomaXpCellLabelTextBinding.hashCode();
            throw null;
        }
        this.cellIcon = drawable;
        ViewSomaXpCellLabelTextBinding viewSomaXpCellLabelTextBinding3 = this.ColorUtilsCompanion;
        if (viewSomaXpCellLabelTextBinding3 == null) {
            int i7 = i5 + 45;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpCellLabelTextBinding3 = null;
        }
        viewSomaXpCellLabelTextBinding3.FlutterError.setVisibility(0);
        ViewSomaXpCellLabelTextBinding viewSomaXpCellLabelTextBinding4 = this.ColorUtilsCompanion;
        if (viewSomaXpCellLabelTextBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            viewSomaXpCellLabelTextBinding = viewSomaXpCellLabelTextBinding4;
        }
        viewSomaXpCellLabelTextBinding.FlutterError.setImageDrawable(drawable);
    }

    public final void setLabelColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.labelColor = i;
        ViewSomaXpCellLabelTextBinding viewSomaXpCellLabelTextBinding = this.ColorUtilsCompanion;
        if (viewSomaXpCellLabelTextBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpCellLabelTextBinding = null;
        }
        viewSomaXpCellLabelTextBinding.ColorUtilsCompanion.setTextColor(this.labelColor);
        int i5 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setTitleTextColor(int i) {
        int i2 = 2 % 2;
        this.titleTextColor = i;
        ViewSomaXpCellLabelTextBinding viewSomaXpCellLabelTextBinding = this.ColorUtilsCompanion;
        if (viewSomaXpCellLabelTextBinding == null) {
            int i3 = ColorUtilsCompanion + 65;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Object obj = null;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i4 != 0) {
                obj.hashCode();
                throw null;
            }
            viewSomaXpCellLabelTextBinding = null;
        }
        viewSomaXpCellLabelTextBinding.IsEnabledMessage.setTextColor(this.titleTextColor);
        int i5 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 54 / 0;
        }
    }

    public final int getTitleTextColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.titleTextColor;
        int i6 = i3 + 119;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 91 / 0;
        }
        return i5;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getLabelColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 71;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.labelColor;
        int i6 = i2 + 77;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.label;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getIconColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.iconColor;
        }
        throw null;
    }

    public final Drawable getCellIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.cellIcon;
        }
        throw null;
    }

    public final int getCellBackgroundColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.cellBackgroundColor;
        }
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCellLabelText(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCellLabelText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCellLabelText(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
