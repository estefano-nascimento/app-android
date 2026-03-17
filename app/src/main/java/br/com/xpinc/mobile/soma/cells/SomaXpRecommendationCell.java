package br.com.xpinc.mobile.soma.cells;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.base.Style;
import br.com.xpinc.mobile.soma.base.StyleTextExtensionKt;
import br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpRecommendationCellBinding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0010\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R.\u0010\u0016\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR6\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R.\u0010$\u001a\u0004\u0018\u00010\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R.\u0010*\u001a\u0004\u0018\u00010\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/SomaXpRecommendationCell;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtilsCompanion", "(Landroid/util/AttributeSet;)V", "ColorUtils", "I", "IsEnabledMessage", "Lbr/com/xpinc/mobile/soma/cells/databinding/ViewSomaXpRecommendationCellBinding;", "FlutterError", "Lbr/com/xpinc/mobile/soma/cells/databinding/ViewSomaXpRecommendationCellBinding;", "", "value", "description", "Ljava/lang/String;", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "", "Lbr/com/xpinc/mobile/soma/base/Style;", "textStyles", "Ljava/util/List;", "getTextStyles", "()Ljava/util/List;", "setTextStyles", "(Ljava/util/List;)V", "icon", "Ljava/lang/Integer;", "getIcon", "()Ljava/lang/Integer;", "setIcon", "(Ljava/lang/Integer;)V", "iconColor", "getIconColor", "setIconColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpRecommendationCell extends LinearLayout {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ViewSomaXpRecommendationCellBinding IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int ColorUtils;
    private String description;
    private Integer icon;
    private Integer iconColor;
    private List<? extends Style> textStyles;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpRecommendationCell(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ColorUtilsCompanion + 19;
            int i5 = i4 % 128;
            IsEnabledMessageCompanion = i5;
            if (i4 % 2 != 0) {
                int i6 = 47 / 0;
            }
            int i7 = i5 + 13;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i10 = ColorUtilsCompanion + 119;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            i = R.attr.IsEnabledMessageCompanion;
        }
        this(context, attributeSet, i, (i3 & 8) != 0 ? R.style.ToggleMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpRecommendationCell(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = i;
        this.ColorUtils = i2;
        ViewSomaXpRecommendationCellBinding viewSomaXpRecommendationCellBindingIsEnabledMessageCompanion = ViewSomaXpRecommendationCellBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpRecommendationCellBindingIsEnabledMessageCompanion, "");
        this.IsEnabledMessage = viewSomaXpRecommendationCellBindingIsEnabledMessageCompanion;
        ColorUtilsCompanion(attributeSet);
        this.textStyles = CollectionsKt.emptyList();
        this.icon = 0;
        this.iconColor = Integer.valueOf(ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ColorUtils));
    }

    public final void setDescription(String str) {
        SpannableStringBuilder spannableStringBuilderIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.description = str;
        SomaTextView somaTextView = this.IsEnabledMessage.ColorUtils;
        String str2 = this.description;
        if (str2 != null) {
            Style[] styleArr = (Style[]) this.textStyles.toArray(new Style[0]);
            spannableStringBuilderIsEnabledMessage = StyleTextExtensionKt.IsEnabledMessage(str2, (Style[]) Arrays.copyOf(styleArr, styleArr.length));
        } else {
            spannableStringBuilderIsEnabledMessage = null;
        }
        somaTextView.setText(spannableStringBuilderIsEnabledMessage);
        int i4 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setTextStyles(List<? extends Style> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.textStyles = list;
        setDescription(this.description);
        int i4 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 2 / 0;
        }
    }

    public final void setIcon(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        Drawable drawable = null;
        if (i2 % 2 == 0) {
            this.icon = num;
            ImageView imageView = this.IsEnabledMessage.FlutterError;
            drawable.hashCode();
            throw null;
        }
        this.icon = num;
        ImageView imageView2 = this.IsEnabledMessage.FlutterError;
        Integer num2 = this.icon;
        if (num2 != null) {
            drawable = ContextCompat.getDrawable(getContext(), num2.intValue());
            int i3 = ColorUtilsCompanion + 9;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 4 % 2;
            }
        }
        imageView2.setImageDrawable(drawable);
    }

    public final void setIconColor(Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.iconColor = num;
        if (num != null) {
            int i5 = i3 + 21;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int iIntValue = num.intValue();
            if (i6 == 0) {
                ImageView imageView = this.IsEnabledMessage.FlutterError;
                Intrinsics.checkNotNullExpressionValue(imageView, "");
                ExtentionsKt.ColorUtils(imageView, iIntValue);
                throw null;
            }
            ImageView imageView2 = this.IsEnabledMessage.FlutterError;
            Intrinsics.checkNotNullExpressionValue(imageView2, "");
            ExtentionsKt.ColorUtils(imageView2, iIntValue);
            int i7 = IsEnabledMessageCompanion + 79;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    private final void ColorUtilsCompanion(AttributeSet p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        Integer numValueOf = null;
        if (i2 % 2 == 0) {
            getContext().getTheme().obtainStyledAttributes(p0, R.styleable.addOnContextAvailableListener, this.ColorUtilsCompanion, this.ColorUtils);
            numValueOf.hashCode();
            throw null;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable.addOnContextAvailableListener, this.ColorUtilsCompanion, this.ColorUtils);
        Integer num = this.iconColor;
        if (num != null) {
            numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.addOnMultiWindowModeChangedListener, num.intValue()));
            int i3 = ColorUtilsCompanion + 37;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        setIconColor(numValueOf);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final List<Style> getTextStyles() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 111;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List list = this.textStyles;
        int i5 = i2 + 19;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 9 / 0;
        }
        return list;
    }

    public final Integer getIconColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 89;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.iconColor;
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.icon;
        int i5 = i3 + 63;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 11;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 81;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpRecommendationCell(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpRecommendationCell(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpRecommendationCell(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
