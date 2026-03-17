package br.com.xpinc.soma.riskgenius;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.soma.riskgenius.databinding.SomaRiskGeniusSubtitleItemBinding;
import br.com.xpinc.soma.riskgenius.model.SomaRiskGeniusSubtitleIcon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 02\u00020\u0001:\u00010B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR*\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R*\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R*\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R*\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010#\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R*\u0010&\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R*\u0010)\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001e\u001a\u0004\b*\u0010 \"\u0004\b+\u0010\"R\u0014\u0010/\u001a\u00020,8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b-\u0010."}, d2 = {"Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusSubtitleItem;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusSubtitle;", "item", "", "setViewItem", "(Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusSubtitle;)V", "", "value", "chartDescription", "Ljava/lang/String;", "getChartDescription", "()Ljava/lang/String;", "setChartDescription", "(Ljava/lang/String;)V", "chartValue", "getChartValue", "setChartValue", "policyValue", "getPolicyValue", "setPolicyValue", "chartIndexIcon", "I", "getChartIndexIcon", "()I", "setChartIndexIcon", "(I)V", "chartIndexIconColor", "getChartIndexIconColor", "setChartIndexIconColor", "descriptionTextColor", "getDescriptionTextColor", "setDescriptionTextColor", "valueTextColor", "getValueTextColor", "setValueTextColor", "Lbr/com/xpinc/soma/riskgenius/databinding/SomaRiskGeniusSubtitleItemBinding;", "FlutterError", "Lbr/com/xpinc/soma/riskgenius/databinding/SomaRiskGeniusSubtitleItemBinding;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaRiskGeniusSubtitleItem extends LinearLayout {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SomaRiskGeniusSubtitleItemBinding ColorUtils;
    private String chartDescription;
    private int chartIndexIcon;
    private int chartIndexIconColor;
    private String chartValue;
    private int descriptionTextColor;
    private String policyValue;
    private int valueTextColor;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaRiskGeniusSubtitleItem(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 47;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i6 = IsEnabledMessageCompanion + 23;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            i = R.attr.FlutterError;
            int i8 = IsEnabledMessageCompanion + 17;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 2 % 2;
            }
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaRiskGeniusSubtitleItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        String str = "";
        Intrinsics.checkNotNullParameter(context, "");
        this.chartDescription = "";
        this.chartValue = "";
        this.policyValue = "";
        SomaRiskGeniusSubtitleItemBinding somaRiskGeniusSubtitleItemBindingIsEnabledMessage = SomaRiskGeniusSubtitleItemBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaRiskGeniusSubtitleItemBindingIsEnabledMessage, "");
        this.ColorUtils = somaRiskGeniusSubtitleItemBindingIsEnabledMessage;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatMediaSessionImplBaseCommand, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setChartIndexIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatQueueItemApi21Impl, ContextCompat.getColor(context, R.color.IsEnabledMessage)));
        setDescriptionTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatRegistrationCallback, ContextCompat.getColor(context, R.color.IsEnabledMessageCompanion)));
        setValueTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatToken, ContextCompat.getColor(context, R.color.FlutterError)));
        setChartIndexIcon(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaSessionCompatQueueItem1, this.chartIndexIcon));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatMediaSessionImplBaseMediaSessionStub);
        if (string == null) {
            int i2 = IsEnabledMessageCompanion + 53;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
            string = "";
        }
        setChartDescription(string);
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatRegistrationCallbackHandler);
        if (string2 == null) {
            int i4 = IsEnabledMessageCompanion + 93;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
            string2 = "";
        }
        setChartValue(string2);
        String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatQueueItem);
        if (string3 == null) {
            int i6 = ColorUtilsCompanion + 49;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                throw null;
            }
        } else {
            str = string3;
        }
        setPolicyValue(str);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusSubtitleItem$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setChartDescription(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.chartDescription = str;
        this.ColorUtils.FlutterError.setText(str);
        int i4 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setChartValue(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.chartValue = str;
        this.ColorUtils.ColorUtils.setText(str);
        int i4 = ColorUtilsCompanion + 23;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setPolicyValue(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.policyValue = str;
            this.ColorUtils.ColorUtilsCompanion.setText(str);
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            this.policyValue = str;
            this.ColorUtils.ColorUtilsCompanion.setText(str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setChartIndexIcon(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 37;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        this.chartIndexIcon = i;
        if (i != 0) {
            int i6 = i3 + 123;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                this.ColorUtils.IsEnabledMessage.setImageResource(i);
                int i7 = 52 / 0;
            } else {
                this.ColorUtils.IsEnabledMessage.setImageResource(i);
            }
        }
        int i8 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            throw null;
        }
    }

    public final void setChartIndexIconColor(int i) {
        int i2 = 2 % 2;
        this.chartIndexIconColor = i;
        if (i != 0) {
            int i3 = IsEnabledMessageCompanion + 43;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            this.ColorUtils.IsEnabledMessage.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        }
        int i5 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setDescriptionTextColor(int r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.riskgenius.SomaRiskGeniusSubtitleItem.IsEnabledMessageCompanion
            int r1 = r1 + 5
            int r2 = r1 % 128
            br.com.xpinc.soma.riskgenius.SomaRiskGeniusSubtitleItem.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            r3.descriptionTextColor = r4
            r1 = 12
            int r1 = r1 / 0
            if (r4 == 0) goto L22
            goto L1b
        L17:
            r3.descriptionTextColor = r4
            if (r4 == 0) goto L22
        L1b:
            br.com.xpinc.soma.riskgenius.databinding.SomaRiskGeniusSubtitleItemBinding r1 = r3.ColorUtils
            com.xpinc.soma.typography.SomaTextView r1 = r1.FlutterError
            r1.setTextColor(r4)
        L22:
            int r4 = br.com.xpinc.soma.riskgenius.SomaRiskGeniusSubtitleItem.ColorUtilsCompanion
            int r4 = r4 + 59
            int r1 = r4 % 128
            br.com.xpinc.soma.riskgenius.SomaRiskGeniusSubtitleItem.IsEnabledMessageCompanion = r1
            int r4 = r4 % r0
            if (r4 == 0) goto L2e
            return
        L2e:
            r4 = 0
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.riskgenius.SomaRiskGeniusSubtitleItem.setDescriptionTextColor(int):void");
    }

    public final void setValueTextColor(int i) {
        int i2 = 2 % 2;
        this.valueTextColor = i;
        if (i != 0) {
            int i3 = ColorUtilsCompanion + 53;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                this.ColorUtils.ColorUtilsCompanion.setTextColor(i);
                this.ColorUtils.ColorUtils.setTextColor(i);
                int i4 = 74 / 0;
            } else {
                this.ColorUtils.ColorUtilsCompanion.setTextColor(i);
                this.ColorUtils.ColorUtils.setTextColor(i);
            }
        }
        int i5 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setViewItem(br.com.xpinc.soma.riskgenius.model.SomaRiskGeniusSubtitle item) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        SomaRiskGeniusSubtitleIcon.Companion companion = br.com.xpinc.soma.riskgenius.model.SomaRiskGeniusSubtitleIcon.INSTANCE;
        Integer numIsEnabledMessageCompanion = SomaRiskGeniusSubtitleIcon.Companion.IsEnabledMessageCompanion(item.getIcon());
        setChartIndexIcon(numIsEnabledMessageCompanion != null ? numIsEnabledMessageCompanion.intValue() : 0);
        Integer iconColor = item.getIconColor();
        if (iconColor != null) {
            setChartIndexIconColor(iconColor.intValue());
            int i4 = IsEnabledMessageCompanion + 11;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        setChartDescription(item.getDescription());
        setChartValue(item.getValue());
        setPolicyValue(item.getPolicy());
    }

    public final int getValueTextColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.valueTextColor;
        }
        throw null;
    }

    public final String getPolicyValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.policyValue;
        int i5 = i3 + 29;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getDescriptionTextColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.descriptionTextColor;
        int i6 = i2 + 63;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getChartValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.chartValue;
        }
        throw null;
    }

    public final int getChartIndexIconColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.chartIndexIconColor;
        int i6 = i3 + 23;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final int getChartIndexIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.chartIndexIcon;
        if (i3 != 0) {
            int i5 = 92 / 0;
        }
        return i4;
    }

    public final String getChartDescription() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.chartDescription;
            int i4 = 60 / 0;
        } else {
            str = this.chartDescription;
        }
        int i5 = i3 + 31;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 28 / 0;
        }
        return str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaRiskGeniusSubtitleItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaRiskGeniusSubtitleItem(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessage + 103;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
