package br.com.xpinc.financecomponenents;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import br.com.xpinc.financecomponenents.databinding.CardShareOptionViewBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\u0006\n\u0004\b\f\u0010\rR*\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xpinc/financecomponenents/CardDescriptionIconView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lbr/com/xpinc/financecomponenents/databinding/CardShareOptionViewBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/financecomponenents/databinding/CardShareOptionViewBinding;", "IsEnabledMessageCompanion", "", "value", "label", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", "icon", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CardDescriptionIconView extends LinearLayout {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CardShareOptionViewBinding IsEnabledMessageCompanion;
    private Drawable icon;
    private String label;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CardDescriptionIconView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        attributeSet = (i3 & 2) != 0 ? null : attributeSet;
        if ((i3 & 4) != 0) {
            int i4 = IsEnabledMessageCompanion + 79;
            int i5 = i4 % 128;
            IsEnabledMessage = i5;
            i = (i4 % 2 == 0 ? 0 : 1) ^ 1;
            int i6 = i5 + 83;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 2 % 3;
            } else {
                int i8 = 2 % 2;
            }
        }
        if ((i3 & 8) != 0) {
            int i9 = IsEnabledMessageCompanion + 123;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            i2 = 0;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private CardDescriptionIconView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "");
        CardShareOptionViewBinding cardShareOptionViewBindingColorUtils = CardShareOptionViewBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(cardShareOptionViewBindingColorUtils, "");
        this.IsEnabledMessageCompanion = cardShareOptionViewBindingColorUtils;
        this.label = "";
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IEngagementSignalsCallbackStub, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.IEngagementSignalsCallbackStubProxy);
        if (string != null) {
            setLabel(string);
            int i3 = 2 % 2;
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.IEngagementSignalsCallback_Parcel);
        if (drawable != null) {
            int i4 = IsEnabledMessage + 97;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                setIcon(drawable);
                throw null;
            }
            setIcon(drawable);
            int i5 = 2 % 2;
        }
        typedArrayObtainStyledAttributes.recycle();
        int i6 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    public final void setLabel(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.label = str;
            this.IsEnabledMessageCompanion.ColorUtilsCompanion.setText(str);
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            this.label = str;
            this.IsEnabledMessageCompanion.ColorUtilsCompanion.setText(str);
            throw null;
        }
    }

    public final void setIcon(Drawable drawable) {
        int i = 2 % 2;
        this.icon = drawable;
        if (drawable != null) {
            int i2 = IsEnabledMessageCompanion + 63;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setImageDrawable(drawable);
            int i4 = IsEnabledMessage + 27;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.label;
        if (i3 != 0) {
            int i4 = 52 / 0;
        }
        return str;
    }

    public final Drawable getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Drawable drawable = this.icon;
        int i5 = i2 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return drawable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CardDescriptionIconView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CardDescriptionIconView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CardDescriptionIconView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
