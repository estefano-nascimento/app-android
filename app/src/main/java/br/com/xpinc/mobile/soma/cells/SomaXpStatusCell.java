package br.com.xpinc.mobile.soma.cells;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.mobile.soma.cells.databinding.SomaCellStatusBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R.\u0010\u0016\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR.\u0010\u001c\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR*\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R.\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u0015\u001a\u0004\u0018\u00010%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/SomaXpStatusCell;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/view/View$OnClickListener;", "l", "", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "Lbr/com/xpinc/mobile/soma/cells/databinding/SomaCellStatusBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/soma/cells/databinding/SomaCellStatusBinding;", "ColorUtilsCompanion", "", "value", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "description", "getDescription", "setDescription", "icon", "I", "getIcon", "()I", "setIcon", "(I)V", "", "showActionIcon", "Ljava/lang/Boolean;", "getShowActionIcon", "()Ljava/lang/Boolean;", "setShowActionIcon", "(Ljava/lang/Boolean;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpStatusCell extends ConstraintLayout {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private SomaCellStatusBinding ColorUtilsCompanion;
    private String description;
    private int icon;
    private Boolean showActionIcon;
    private String title;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpStatusCell(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ColorUtilsCompanion;
            int i5 = i4 + 91;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 105;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i9 = IsEnabledMessage + 37;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            i = 0;
        }
        this(context, attributeSet, i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpStatusCell(Context context, AttributeSet attributeSet, int i, int i2) {
        SomaXpStatusCell somaXpStatusCell;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaCellStatusBinding somaCellStatusBindingColorUtilsCompanion = SomaCellStatusBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaCellStatusBindingColorUtilsCompanion, "");
        this.ColorUtilsCompanion = somaCellStatusBindingColorUtilsCompanion;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IResultReceiver_Parcel, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ResultReceiver);
        if (string != null) {
            setTitle(string);
            int i3 = 2 % 2;
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.IResultReceiverDefault);
        if (string2 != null) {
            setDescription(string2);
        }
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiverStub, 0);
        if ((color != 0 ? this : null) != null) {
            this.ColorUtilsCompanion.IsEnabledMessage.setTextColor(color);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.IResultReceiver2Stub, 0);
        if (resourceId != 0) {
            int i4 = IsEnabledMessage + 107;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 99 / 0;
            }
            somaXpStatusCell = this;
        } else {
            int i6 = ColorUtilsCompanion + 55;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 2 % 2;
            }
            somaXpStatusCell = null;
        }
        if (somaXpStatusCell != null) {
            int i8 = IsEnabledMessage + 61;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                setIcon(resourceId);
                int i9 = 92 / 0;
            } else {
                setIcon(resourceId);
            }
            int i10 = 2 % 2;
        }
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiver2, 0);
        if ((color2 != 0 ? this : null) != null) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion.setColorFilter(new PorterDuffColorFilter(color2, PorterDuff.Mode.SRC_IN));
            int i11 = 2 % 2;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.title = str;
        this.ColorUtilsCompanion.ColorUtilsCompanion.setText(str);
        int i4 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 99 / 0;
        }
    }

    public final void setDescription(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.description = str;
        this.ColorUtilsCompanion.IsEnabledMessage.setText(str);
        int i4 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setIcon(int i) {
        AppCompatImageView appCompatImageView;
        int i2;
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            this.icon = i;
            this.ColorUtilsCompanion.IsEnabledMessageCompanion.setImageResource(i);
            appCompatImageView = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
            i2 = 1;
        } else {
            this.icon = i;
            this.ColorUtilsCompanion.IsEnabledMessageCompanion.setImageResource(i);
            appCompatImageView = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
            i2 = 0;
        }
        appCompatImageView.setVisibility(i2);
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener l) {
        SomaCellStatusBinding somaCellStatusBinding;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            super.setOnClickListener(l);
            somaCellStatusBinding = this.ColorUtilsCompanion;
        } else {
            super.setOnClickListener(l);
            somaCellStatusBinding = this.ColorUtilsCompanion;
        }
        somaCellStatusBinding.FlutterError.setVisibility(0);
    }

    public final void setShowActionIcon(Boolean bool) {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.showActionIcon = bool;
            throw null;
        }
        this.showActionIcon = bool;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            AppCompatImageView appCompatImageView = this.ColorUtilsCompanion.FlutterError;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            AppCompatImageView appCompatImageView2 = appCompatImageView;
            if (zBooleanValue) {
                int i4 = IsEnabledMessage + 81;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                i = 0;
            } else {
                i = 8;
            }
            appCompatImageView2.setVisibility(i);
        }
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 15;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Boolean getShowActionIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 125;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.showActionIcon;
        int i5 = i2 + 37;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.icon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 31;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 119;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 43 / 0;
        }
        return str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpStatusCell(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpStatusCell(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpStatusCell(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
