package br.com.xpinc.soma.assetcard.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import br.com.xpinc.soma.assetcard.R;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssetCardSimpleHeaderVO;
import br.com.xpinc.soma.assetcard.databinding.SomaAssetCardSimpleHeaderViewBinding;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 -2\u00020\u0001:\u0001-B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R*\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00118\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR:\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R.\u0010'\u001a\u0004\u0018\u00010&2\b\u0010\u0012\u001a\u0004\u0018\u00010&8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/SomaAssetCardSimpleHeaderView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessageCompanion", "()V", "Lbr/com/xpinc/soma/assetcard/databinding/SomaAssetCardSimpleHeaderViewBinding;", "ColorUtils", "Lbr/com/xpinc/soma/assetcard/databinding/SomaAssetCardSimpleHeaderViewBinding;", "", "value", "label", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "labelTextColor", "I", "getLabelTextColor", "()I", "setLabelTextColor", "(I)V", "Lkotlin/Function0;", "onSharedClick", "Lkotlin/jvm/functions/Function0;", "getOnSharedClick", "()Lkotlin/jvm/functions/Function0;", "setOnSharedClick", "(Lkotlin/jvm/functions/Function0;)V", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardSimpleHeaderVO;", "headerVO", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardSimpleHeaderVO;", "getHeaderVO", "()Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardSimpleHeaderVO;", "setHeaderVO", "(Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardSimpleHeaderVO;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAssetCardSimpleHeaderView extends LinearLayout {
    private static int ColorUtilsCompanion = 1;
    private static final Companion Companion = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SomaAssetCardSimpleHeaderViewBinding IsEnabledMessageCompanion;
    private SomaAssetCardSimpleHeaderVO headerVO;
    private String label;
    private int labelTextColor;
    private Function0<Unit> onSharedClick;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaAssetCardSimpleHeaderView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i3 & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 23;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            i = R.attr.ColorUtilsCompanion;
            int i5 = 2 % 2;
        }
        if ((i3 & 8) != 0) {
            int i6 = IsEnabledMessageCompanion + 103;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = R.style.ColorUtilsCompanion;
                obj.hashCode();
                throw null;
            }
            i2 = R.style.ColorUtilsCompanion;
            int i8 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaAssetCardSimpleHeaderView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaAssetCardSimpleHeaderViewBinding somaAssetCardSimpleHeaderViewBindingColorUtilsCompanion = SomaAssetCardSimpleHeaderViewBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaAssetCardSimpleHeaderViewBindingColorUtilsCompanion, "");
        this.IsEnabledMessageCompanion = somaAssetCardSimpleHeaderViewBindingColorUtilsCompanion;
        this.label = "";
        IsEnabledMessageCompanion();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaControllerCompatCallbackStubCompat, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatMediaControllerImplApi21);
        if (string == null) {
            string = this.label;
            int i3 = IsEnabledMessageCompanion + 1;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 4 % 2;
            } else {
                int i5 = 2 % 2;
            }
        }
        setLabel(string);
        setLabelTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImpl, this.labelTextColor));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        int i6 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setLabel(String str) {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.label = str;
            Intrinsics.checkNotNull(this.IsEnabledMessageCompanion.FlutterError);
            str.length();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        this.label = str;
        SomaTextView somaTextView = this.IsEnabledMessageCompanion.FlutterError;
        Intrinsics.checkNotNull(somaTextView);
        SomaTextView somaTextView2 = somaTextView;
        String str2 = str;
        if (str2.length() > 0) {
            int i4 = IsEnabledMessageCompanion + 77;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            i = 0;
        } else {
            i = 8;
        }
        somaTextView2.setVisibility(i);
        somaTextView.setText(str2);
    }

    public final void setLabelTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.labelTextColor = i;
            this.IsEnabledMessageCompanion.FlutterError.setTextColor(i);
        } else {
            this.labelTextColor = i;
            this.IsEnabledMessageCompanion.FlutterError.setTextColor(i);
            int i4 = 58 / 0;
        }
    }

    public final void setOnSharedClick(final Function0<Unit> function0) {
        int i = 2 % 2;
        this.onSharedClick = function0;
        this.IsEnabledMessageCompanion.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.soma.assetcard.components.SomaAssetCardSimpleHeaderView$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 85;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SomaAssetCardSimpleHeaderView.ColorUtils(function0, view);
                int i5 = ColorUtils + 121;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessageCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        if (function0 != null) {
            function0.invoke();
            int i3 = IsEnabledMessage + 107;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setHeaderVO(SomaAssetCardSimpleHeaderVO somaAssetCardSimpleHeaderVO) {
        int i;
        int i2 = 2 % 2;
        this.headerVO = somaAssetCardSimpleHeaderVO;
        if (somaAssetCardSimpleHeaderVO != null) {
            AppCompatImageView appCompatImageView = this.IsEnabledMessageCompanion.ColorUtils;
            String str = "";
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            AppCompatImageView appCompatImageView2 = appCompatImageView;
            if (somaAssetCardSimpleHeaderVO.isShareableAsset()) {
                int i3 = IsEnabledMessageCompanion + 109;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                i = 0;
            } else {
                i = 8;
            }
            appCompatImageView2.setVisibility(i);
            String label = somaAssetCardSimpleHeaderVO.getLabel();
            if (label == null) {
                int i5 = IsEnabledMessage + 77;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                label = "";
            }
            setLabel(label);
            Integer labelTextColor = somaAssetCardSimpleHeaderVO.getLabelTextColor();
            if (labelTextColor != null) {
                int i7 = IsEnabledMessage + 55;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    setLabelTextColor(labelTextColor.intValue());
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                setLabelTextColor(labelTextColor.intValue());
            }
            SomaAssetCardTitleView somaAssetCardTitleView = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
            somaAssetCardTitleView.setTitle(somaAssetCardSimpleHeaderVO.getTitle().getTitle());
            somaAssetCardTitleView.setSubtitle(somaAssetCardSimpleHeaderVO.getTitle().getSubtitle());
            String value = somaAssetCardSimpleHeaderVO.getTitle().getValue();
            if (value == null) {
                int i8 = IsEnabledMessageCompanion + 73;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
            } else {
                str = value;
            }
            somaAssetCardTitleView.setValue(str);
            Integer titleTextColor = somaAssetCardSimpleHeaderVO.getTitle().getTitleTextColor();
            if (titleTextColor != null) {
                somaAssetCardTitleView.setTitleTextColor(titleTextColor.intValue());
            }
            Integer subtitleTextColor = somaAssetCardSimpleHeaderVO.getTitle().getSubtitleTextColor();
            if (subtitleTextColor != null) {
                somaAssetCardTitleView.setSubtitleTextColor(subtitleTextColor.intValue());
            }
            Integer valueTextColor = somaAssetCardSimpleHeaderVO.getTitle().getValueTextColor();
            if (valueTextColor != null) {
                somaAssetCardTitleView.setValueTextColor(valueTextColor.intValue());
            }
            Boolean boolIsSubtitleSingleLine = somaAssetCardSimpleHeaderVO.getTitle().isSubtitleSingleLine();
            if (boolIsSubtitleSingleLine != null) {
                somaAssetCardTitleView.setSubtitleSingleLine(boolIsSubtitleSingleLine.booleanValue());
            }
            Integer titleMinLine = somaAssetCardSimpleHeaderVO.getTitle().getTitleMinLine();
            if (titleMinLine != null) {
                somaAssetCardTitleView.setTitleMinLines(titleMinLine.intValue());
            }
        }
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setOrientation(1);
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/SomaAssetCardSimpleHeaderView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final Function0<Unit> getOnSharedClick() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 53;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Function0<Unit> function0 = this.onSharedClick;
        int i5 = i2 + 81;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    public final int getLabelTextColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.labelTextColor;
        int i6 = i3 + 21;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getLabel() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.label;
            int i4 = 40 / 0;
        } else {
            str = this.label;
        }
        int i5 = i3 + 123;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final SomaAssetCardSimpleHeaderVO getHeaderVO() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 7;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        SomaAssetCardSimpleHeaderVO somaAssetCardSimpleHeaderVO = this.headerVO;
        int i5 = i2 + 109;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 38 / 0;
        }
        return somaAssetCardSimpleHeaderVO;
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void IsEnabledMessageCompanion(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessageCompanion(function0);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            IsEnabledMessageCompanion(function0);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 83;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 91 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetCardSimpleHeaderView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetCardSimpleHeaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetCardSimpleHeaderView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = FlutterError + 59;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void ColorUtils(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function0, view);
        int i4 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
