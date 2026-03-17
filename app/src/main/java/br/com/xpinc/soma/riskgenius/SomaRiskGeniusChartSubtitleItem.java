package br.com.xpinc.soma.riskgenius;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.soma.riskgenius.SomaRiskGeniusSubtitleIcon;
import br.com.xpinc.soma.riskgenius.databinding.SomaRiskGeniusChartSubtitleItemBinding;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use SomaRiskGeniusSubtitleItem")
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001d\b\u0007\u0018\u0000 02\u00020\u0001:\u00010B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R*\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR*\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR*\u0010!\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010'\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R*\u0010*\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\"\u001a\u0004\b+\u0010$\"\u0004\b,\u0010&R*\u0010-\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\"\u001a\u0004\b.\u0010$\"\u0004\b/\u0010&"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusChartSubtitleItem;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusSubtitle;", "item", "", "setViewItem", "(Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusSubtitle;)V", "Lbr/com/xpinc/soma/riskgenius/databinding/SomaRiskGeniusChartSubtitleItemBinding;", "IsEnabledMessage", "Lbr/com/xpinc/soma/riskgenius/databinding/SomaRiskGeniusChartSubtitleItemBinding;", "ColorUtilsCompanion", "", "value", "chartDescription", "Ljava/lang/String;", "getChartDescription", "()Ljava/lang/String;", "setChartDescription", "(Ljava/lang/String;)V", "chartValue", "getChartValue", "setChartValue", "policyValue", "getPolicyValue", "setPolicyValue", "chartIndexIcon", "I", "getChartIndexIcon", "()I", "setChartIndexIcon", "(I)V", "chartIndexIconColor", "getChartIndexIconColor", "setChartIndexIconColor", "descriptionTextColor", "getDescriptionTextColor", "setDescriptionTextColor", "valueTextColor", "getValueTextColor", "setValueTextColor", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaRiskGeniusChartSubtitleItem extends LinearLayout {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SomaRiskGeniusChartSubtitleItemBinding ColorUtilsCompanion;
    private String chartDescription;
    private int chartIndexIcon;
    private int chartIndexIconColor;
    private String chartValue;
    private int descriptionTextColor;
    private String policyValue;
    private int valueTextColor;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaRiskGeniusChartSubtitleItem(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        attributeSet = (i2 & 2) != 0 ? null : attributeSet;
        if ((i2 & 4) != 0) {
            int i3 = ColorUtilsCompanion + 21;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                i = R.attr.FlutterError;
                int i4 = ColorUtilsCompanion + 87;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } else {
                int i7 = R.attr.FlutterError;
                throw null;
            }
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaRiskGeniusChartSubtitleItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        String str = "";
        Intrinsics.checkNotNullParameter(context, "");
        SomaRiskGeniusChartSubtitleItemBinding somaRiskGeniusChartSubtitleItemBindingIsEnabledMessageCompanion = SomaRiskGeniusChartSubtitleItemBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaRiskGeniusChartSubtitleItemBindingIsEnabledMessageCompanion, "");
        this.ColorUtilsCompanion = somaRiskGeniusChartSubtitleItemBindingIsEnabledMessageCompanion;
        this.chartDescription = "";
        this.chartValue = "";
        this.policyValue = "";
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatMediaSessionImplBaseCommand, i, 0);
        setChartIndexIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatQueueItemApi21Impl, ContextCompat.getColor(context, R.color.IsEnabledMessage)));
        setDescriptionTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatRegistrationCallback, ContextCompat.getColor(context, R.color.IsEnabledMessageCompanion)));
        setValueTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatToken, ContextCompat.getColor(context, R.color.FlutterError)));
        setChartIndexIcon(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaSessionCompatQueueItem1, this.chartIndexIcon));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatMediaSessionImplBaseMediaSessionStub);
        setChartDescription(string == null ? "" : string);
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatRegistrationCallbackHandler);
        if (string2 == null) {
            int i2 = 2 % 2;
            string2 = "";
        }
        setChartValue(string2);
        String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatQueueItem);
        if (string3 == null) {
            int i3 = ColorUtilsCompanion + 125;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        } else {
            str = string3;
        }
        setPolicyValue(str);
        typedArrayObtainStyledAttributes.recycle();
        int i5 = ColorUtilsCompanion + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusChartSubtitleItem$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setChartDescription(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.chartDescription = str;
        SomaTextView somaTextView = this.ColorUtilsCompanion.ColorUtils;
        if (somaTextView != null) {
            int i4 = FlutterError + 55;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            somaTextView.setText(str);
            if (i5 != 0) {
                throw null;
            }
        }
    }

    public final void setChartValue(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.chartValue = str;
        SomaTextView somaTextView = this.ColorUtilsCompanion.IsEnabledMessage;
        if (somaTextView != null) {
            int i4 = FlutterError + 45;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            somaTextView.setText(str);
        }
        int i6 = ColorUtilsCompanion + 19;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setPolicyValue(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.policyValue = str;
        SomaTextView somaTextView = this.ColorUtilsCompanion.ColorUtilsCompanion;
        if (somaTextView != null) {
            int i4 = ColorUtilsCompanion + 81;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            somaTextView.setText(str);
        }
    }

    public final void setChartIndexIcon(int i) {
        ImageView imageView;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 11;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            this.chartIndexIcon = i;
            throw null;
        }
        this.chartIndexIcon = i;
        if (i != 0 && (imageView = this.ColorUtilsCompanion.FlutterError) != null) {
            int i4 = ColorUtilsCompanion + 65;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            imageView.setImageResource(i);
            if (i5 == 0) {
                int i6 = 35 / 0;
            }
        }
        int i7 = ColorUtilsCompanion + 7;
        FlutterError = i7 % 128;
        if (i7 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setChartIndexIconColor(int i) {
        int i2 = 2 % 2;
        this.chartIndexIconColor = i;
        if (i != 0) {
            int i3 = ColorUtilsCompanion + 85;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                ImageView imageView = this.ColorUtilsCompanion.FlutterError;
                throw null;
            }
            ImageView imageView2 = this.ColorUtilsCompanion.FlutterError;
            if (imageView2 != null) {
                imageView2.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            }
        }
        int i4 = ColorUtilsCompanion + 115;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setDescriptionTextColor(int i) {
        SomaTextView somaTextView;
        int i2 = 2 % 2;
        this.descriptionTextColor = i;
        if (i == 0 || (somaTextView = this.ColorUtilsCompanion.ColorUtils) == null) {
            return;
        }
        int i3 = ColorUtilsCompanion + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        somaTextView.setTextColor(i);
        if (i4 == 0) {
            int i5 = 66 / 0;
        }
        int i6 = FlutterError + 61;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setValueTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 69;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.valueTextColor = i;
            int i4 = 68 / 0;
            if (i == 0) {
                return;
            }
        } else {
            this.valueTextColor = i;
            if (i == 0) {
                return;
            }
        }
        SomaTextView somaTextView = this.ColorUtilsCompanion.ColorUtilsCompanion;
        if (somaTextView != null) {
            int i5 = FlutterError + 27;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            somaTextView.setTextColor(i);
            int i7 = ColorUtilsCompanion + 39;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
        SomaTextView somaTextView2 = this.ColorUtilsCompanion.IsEnabledMessage;
        if (somaTextView2 != null) {
            int i9 = FlutterError + 15;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            somaTextView2.setTextColor(i);
        }
    }

    public final void setViewItem(SomaRiskGeniusSubtitle item) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        SomaRiskGeniusSubtitleIcon.Companion companion = SomaRiskGeniusSubtitleIcon.INSTANCE;
        Integer numIsEnabledMessage = SomaRiskGeniusSubtitleIcon.Companion.IsEnabledMessage(item.FlutterError());
        int iIntValue = 0;
        if (numIsEnabledMessage != null) {
            int i2 = ColorUtilsCompanion + 79;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 32 / 0;
                iIntValue = numIsEnabledMessage.intValue();
            } else {
                iIntValue = numIsEnabledMessage.intValue();
            }
        }
        setChartIndexIcon(iIntValue);
        Integer numColorUtils = item.ColorUtils();
        if (numColorUtils != null) {
            int i4 = ColorUtilsCompanion + 61;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            setChartIndexIconColor(numColorUtils.intValue());
            int i6 = FlutterError + 71;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        setChartDescription(item.IsEnabledMessage());
        setChartValue(item.IsEnabledMessageCompanion());
        setPolicyValue(item.ColorUtilsCompanion());
    }

    public final int getValueTextColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.valueTextColor;
        int i6 = i3 + 99;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 77 / 0;
        }
        return i5;
    }

    public final String getPolicyValue() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.policyValue;
            int i4 = 1 / 0;
        } else {
            str = this.policyValue;
        }
        int i5 = i3 + 123;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getDescriptionTextColor() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 59;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 == 0) {
            i = this.descriptionTextColor;
            int i5 = 23 / 0;
        } else {
            i = this.descriptionTextColor;
        }
        int i6 = i4 + 19;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final String getChartValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.chartValue;
        int i5 = i2 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getChartIndexIconColor() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.chartIndexIconColor;
        int i6 = i2 + 21;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getChartIndexIcon() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.chartIndexIcon;
        int i6 = i2 + 29;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getChartDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.chartDescription;
        }
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaRiskGeniusChartSubtitleItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaRiskGeniusChartSubtitleItem(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = IsEnabledMessageCompanion + 115;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
