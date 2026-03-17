package br.com.xpinc.mobile.soma.cards.xpcard;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.mobile.soma.cards.R;
import br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardIconBinding;
import com.dynatrace.android.callback.Callback;
import com.tencent.could.component.common.ai.log.AiLogConfig;
import com.xpinc.soma.tooltip.SomaTooltip;
import com.xpinc.soma.tooltip.SomaTooltipKt;
import com.xpinc.soma.tooltip.TooltipTextEncoding;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u0000 92\u00020\u0001:\u00019B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\f\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00172\b\u0010\u0005\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\f\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010 R\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010!R\u0014\u0010#\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010$R*\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u0010+\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010!\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R*\u0010.\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010!\u001a\u0004\b/\u0010(\"\u0004\b0\u0010*R*\u00101\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010!\u001a\u0004\b2\u0010(\"\u0004\b3\u0010*R\"\u00104\u001a\u00020\u00138\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u0010\u0016"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPIconView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessage", "(Landroid/util/AttributeSet;)V", "", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardIconContent;", "images", "setIcons", "(Ljava/util/List;)V", "Lcom/xpinc/soma/tooltip/TooltipTextEncoding;", "encoding", "setTooltipEncoding", "(Lcom/xpinc/soma/tooltip/TooltipTextEncoding;)V", "", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "IsEnabledMessageCompanion", "(ILbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardIconContent;)Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/ImageView;", "ColorUtilsCompanion", "(ILbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardIconContent;)Landroid/widget/ImageView;", "Landroid/view/View;", "(Landroid/view/View;Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardIconContent;)V", "I", "ColorUtils", "FlutterError", "Ljava/util/List;", "value", "iconTextColor", "getIconTextColor", "()I", "setIconTextColor", "(I)V", "marginSeparator", "getMarginSeparator", "setMarginSeparator", "componentMarginEnd", "getComponentMarginEnd", "setComponentMarginEnd", "iconSize", "getIconSize", "setIconSize", "tooltipTextEncoding", "Lcom/xpinc/soma/tooltip/TooltipTextEncoding;", "getTooltipTextEncoding", "()Lcom/xpinc/soma/tooltip/TooltipTextEncoding;", "setTooltipTextEncoding", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXPIconView extends LinearLayout {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 1;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private List<SomaXPCardIconContent> IsEnabledMessage;
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int ColorUtils;
    private int componentMarginEnd;
    private int iconSize;
    private int iconTextColor;
    private int marginSeparator;
    private TooltipTextEncoding tooltipTextEncoding;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i4;
        int i8 = ~i;
        int i9 = (~(i7 | i8)) | (~(i7 | i3));
        int i10 = ~(i4 | i3);
        int i11 = ~i3;
        int i12 = (~(i | i7 | i11)) | i10;
        int i13 = i7 | (~(i8 | i11));
        int i14 = i4 + i3 + i5 + ((-1570926368) * i2) + ((-1409401439) * i6);
        int i15 = i14 * i14;
        int i16 = (((-543990125) * i4) - 657981440) + (821186744 * i3) + ((-1953193618) * i9) + ((-976596809) * i12) + (976596809 * i13) + (1797783552 * i5) + (1124073472 * i2) + ((-332922880) * i6) + ((-1182662656) * i15);
        int i17 = (i4 * 1410161459) + 847508490 + (i3 * 1410159032) + (i9 * (-1618)) + (i12 * (-809)) + (i13 * 809) + (i5 * 1410159841) + (i2 * 1126552800) + (i6 * (-1948647807)) + (i15 * (-1287520256));
        if (i16 + (i17 * i17 * (-1577189376)) != 1) {
            return ColorUtilsCompanion(objArr);
        }
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        int i18 = 2 % 2;
        if (str2 != null) {
            int i19 = IsEnabledMessageCompanion + 71;
            ColorUtilsCompanion = i19 % 128;
            if (i19 % 2 == 0 ? (!StringsKt.isBlank(str2)) : (!StringsKt.isBlank(str2))) {
                int i20 = ColorUtilsCompanion + 9;
                IsEnabledMessageCompanion = i20 % 128;
                int i21 = i20 % 2;
                return str2;
            }
        }
        return str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXPIconView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 1;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 28 / 0;
            }
            int i6 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i7 = IsEnabledMessageCompanion + 121;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                i = R.attr.IsEnabledMessage;
                int i8 = 86 / 0;
            } else {
                i = R.attr.IsEnabledMessage;
            }
            int i9 = 2 % 2;
        }
        this(context, attributeSet, i, (i3 & 8) != 0 ? R.style.WakelockPlusApi : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXPIconView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = i;
        this.FlutterError = i2;
        this.IsEnabledMessage = CollectionsKt.emptyList();
        this.iconTextColor = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ArtificialStackFrames);
        this.marginSeparator = (int) ContextExtensionKt.ColorUtils(context, R.attr._BOUNDARY);
        this.componentMarginEnd = (int) ContextExtensionKt.ColorUtils(context, R.attr.ICustomTabsCallbackDefault);
        this.iconSize = (int) ContextExtensionKt.ColorUtils(context, R.attr.ICustomTabsCallbackStub);
        this.tooltipTextEncoding = TooltipTextEncoding.FlutterError;
        setOrientation(0);
        setGravity(8388611);
        IsEnabledMessage(attributeSet);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPIconView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setIconTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.iconTextColor = i;
        setIcons(this.IsEnabledMessage);
        int i5 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setMarginSeparator(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.marginSeparator = i;
        setIcons(this.IsEnabledMessage);
        int i5 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setComponentMarginEnd(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.componentMarginEnd = i;
            setIcons(this.IsEnabledMessage);
            throw null;
        }
        this.componentMarginEnd = i;
        setIcons(this.IsEnabledMessage);
        int i4 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setIconSize(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            this.iconSize = i;
            setIcons(this.IsEnabledMessage);
        } else {
            this.iconSize = i;
            setIcons(this.IsEnabledMessage);
            throw null;
        }
    }

    private final void IsEnabledMessage(AttributeSet p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable.onPictureInPictureModeChanged, this.ColorUtils, this.FlutterError);
        setIconTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.onSaveInstanceState, this.iconTextColor));
        int i4 = R.styleable.onRetainNonConfigurationInstance;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        setMarginSeparator((int) typedArrayObtainStyledAttributes.getDimension(i4, ContextExtensionKt.ColorUtils(context, R.attr._BOUNDARY)));
        int i5 = R.styleable.onRetainCustomNonConfigurationInstance;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        setComponentMarginEnd((int) typedArrayObtainStyledAttributes.getDimension(i5, ContextExtensionKt.ColorUtils(context2, R.attr.ICustomTabsCallbackDefault)));
        int i6 = R.styleable.onTrimMemory;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "");
        setIconSize((int) typedArrayObtainStyledAttributes.getDimension(i6, ContextExtensionKt.ColorUtils(context3, R.attr.ICustomTabsCallbackStub)));
        typedArrayObtainStyledAttributes.recycle();
        int i7 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 97 / 0;
        }
    }

    public final void setIcons(List<SomaXPCardIconContent> images) {
        ImageView imageViewColorUtilsCompanion;
        String icon;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(images, "");
        this.IsEnabledMessage = images;
        removeAllViews();
        int i2 = 0;
        for (Object obj : images) {
            int i3 = IsEnabledMessageCompanion + 75;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (i2 < 0) {
                int i5 = IsEnabledMessageCompanion + 41;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                CollectionsKt.throwIndexOverflow();
            }
            SomaXPCardIconContent somaXPCardIconContent = (SomaXPCardIconContent) obj;
            if (Intrinsics.areEqual(somaXPCardIconContent.getType(), "string")) {
                icon = somaXPCardIconContent.getIcon();
                imageViewColorUtilsCompanion = IsEnabledMessageCompanion(i2, somaXPCardIconContent);
                int i6 = ColorUtilsCompanion + 15;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            } else {
                imageViewColorUtilsCompanion = ColorUtilsCompanion(i2, somaXPCardIconContent);
                icon = "";
            }
            ColorUtilsCompanion(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), -363307892, 363307892, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{this, imageViewColorUtilsCompanion, somaXPCardIconContent});
            String str = (String) ColorUtilsCompanion(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), -1369420366, 1369420367, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{icon, somaXPCardIconContent.getIconContentDescription()});
            imageViewColorUtilsCompanion.setImportantForAccessibility(1);
            AccessibilityExtensionsKt.IsEnabledMessageCompanion(imageViewColorUtilsCompanion, false, false, str, 3);
            addView(imageViewColorUtilsCompanion);
            i2++;
        }
    }

    private final ConstraintLayout IsEnabledMessageCompanion(int p0, SomaXPCardIconContent p1) {
        int i = 2 % 2;
        SomaXpCardIconBinding somaXpCardIconBindingColorUtils = SomaXpCardIconBinding.ColorUtils(LayoutInflater.from(getContext()), this);
        ConstraintLayout constraintLayoutFlutterError = somaXpCardIconBindingColorUtils.FlutterError();
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, this.iconSize);
        if (p0 != CollectionsKt.getLastIndex(this.IsEnabledMessage)) {
            layoutParams.setMarginEnd(this.marginSeparator);
        } else {
            layoutParams.setMarginEnd(this.componentMarginEnd);
        }
        constraintLayoutFlutterError.setLayoutParams(layoutParams);
        String color = p1.getColor();
        if (color != null) {
            int i2 = ColorUtilsCompanion + 81;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (!(!StringsKt.isBlank(color))) {
                color = null;
            }
            if (color != null) {
                int i4 = ColorUtilsCompanion + 109;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    somaXpCardIconBindingColorUtils.FlutterError.getBackground().setColorFilter(BlendModeColorFilterCompat.ColorUtilsCompanion(Color.parseColor(color), BlendModeCompat.SRC_ATOP));
                    throw null;
                }
                somaXpCardIconBindingColorUtils.FlutterError.getBackground().setColorFilter(BlendModeColorFilterCompat.ColorUtilsCompanion(Color.parseColor(color), BlendModeCompat.SRC_ATOP));
            }
        }
        somaXpCardIconBindingColorUtils.IsEnabledMessage.setText(p1.getIcon());
        somaXpCardIconBindingColorUtils.IsEnabledMessage.setTextColor(this.iconTextColor);
        ConstraintLayout constraintLayoutFlutterError2 = somaXpCardIconBindingColorUtils.FlutterError();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFlutterError2, "");
        int i5 = IsEnabledMessageCompanion + 37;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 6 / 0;
        }
        return constraintLayoutFlutterError2;
    }

    private final ImageView ColorUtilsCompanion(int p0, SomaXPCardIconContent p1) {
        int i = 2 % 2;
        ImageView imageView = new ImageView(getContext());
        int i2 = this.iconSize;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i2);
        if (p0 != CollectionsKt.getLastIndex(this.IsEnabledMessage)) {
            layoutParams.setMarginEnd(this.marginSeparator);
        } else {
            layoutParams.setMarginEnd(this.componentMarginEnd);
        }
        imageView.setLayoutParams(layoutParams);
        String tintColor = p1.getTintColor();
        Object obj = null;
        if (tintColor != null) {
            int i3 = ColorUtilsCompanion + 47;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (!(!StringsKt.isBlank(tintColor))) {
                tintColor = null;
            }
            if (tintColor != null) {
                int i5 = ColorUtilsCompanion + 33;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                ImageViewExtensionsKt.IsEnabledMessage(imageView, Color.parseColor(tintColor));
            }
        }
        imageView.setImageResource(imageView.getResources().getIdentifier(p1.getIcon(), "drawable", imageView.getContext().getPackageName()));
        int i7 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return imageView;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final SomaXPIconView somaXPIconView = (SomaXPIconView) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        final String tooltip = ((SomaXPCardIconContent) objArr[2]).getTooltip();
        if (tooltip != null) {
            int i2 = ColorUtilsCompanion + 15;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0 ? !(true ^ StringsKt.isBlank(tooltip)) : StringsKt.isBlank(tooltip)) {
                int i3 = IsEnabledMessageCompanion + 101;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                tooltip = null;
            }
            if (tooltip != null) {
                view.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.cards.xpcard.SomaXPIconView$$ExternalSyntheticLambda0
                    private static int FlutterError = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i5 = 2 % 2;
                        int i6 = IsEnabledMessageCompanion + 95;
                        FlutterError = i6 % 128;
                        int i7 = i6 % 2;
                        SomaXPIconView.ColorUtilsCompanion(this.ColorUtilsCompanion, tooltip, view2);
                        int i8 = FlutterError + 95;
                        IsEnabledMessageCompanion = i8 % 128;
                        int i9 = i8 % 2;
                    }
                });
            }
        }
        return null;
    }

    private static final Unit ColorUtils(String str, SomaXPIconView somaXPIconView, View view, SomaTooltip somaTooltip) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(somaXPIconView, "");
        Intrinsics.checkNotNullParameter(somaTooltip, "");
        somaTooltip.IsEnabledMessage(str);
        TooltipTextEncoding tooltipTextEncoding = somaXPIconView.tooltipTextEncoding;
        Intrinsics.checkNotNullParameter(tooltipTextEncoding, "");
        somaTooltip.ToggleMessageCompanion = tooltipTextEncoding;
        Intrinsics.checkNotNull(view);
        float fCenterX = ViewExtentionKt.ColorUtils(view).centerX();
        float f = ViewExtentionKt.ColorUtils(view).top;
        somaTooltip.ICustomTabsCallbackDefault = Float.valueOf(fCenterX);
        somaTooltip._BOUNDARY = Float.valueOf(f);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IsEnabledMessageCompanion(final SomaXPIconView somaXPIconView, final String str, final View view) {
        FragmentManager supportFragmentManager;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaXPIconView, "");
        Intrinsics.checkNotNullParameter(str, "");
        if (!(somaXPIconView.getContext() instanceof AppCompatActivity)) {
            Context context = somaXPIconView.getContext();
            Intrinsics.checkNotNull(context, "");
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNull(baseContext, "");
            supportFragmentManager = ((AppCompatActivity) baseContext).getSupportFragmentManager();
        } else {
            int i2 = ColorUtilsCompanion + 13;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Context context2 = somaXPIconView.getContext();
                Intrinsics.checkNotNull(context2, "");
                ((AppCompatActivity) context2).getSupportFragmentManager();
                throw null;
            }
            Context context3 = somaXPIconView.getContext();
            Intrinsics.checkNotNull(context3, "");
            supportFragmentManager = ((AppCompatActivity) context3).getSupportFragmentManager();
        }
        Intrinsics.checkNotNull(supportFragmentManager);
        SomaTooltip somaTooltipIsEnabledMessage = SomaTooltipKt.IsEnabledMessage(new Function1() { // from class: br.com.xpinc.mobile.soma.cards.xpcard.SomaXPIconView$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 69;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                Unit unitColorUtilsCompanion = SomaXPIconView.ColorUtilsCompanion(str, somaXPIconView, view, (SomaTooltip) obj);
                int i6 = ColorUtilsCompanion + 23;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return unitColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullParameter(supportFragmentManager, "");
        somaTooltipIsEnabledMessage.show(supportFragmentManager, "SomaTooltip");
        int i3 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setTooltipTextEncoding(TooltipTextEncoding tooltipTextEncoding) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tooltipTextEncoding, "");
        this.tooltipTextEncoding = tooltipTextEncoding;
        int i4 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 57 / 0;
        }
    }

    public final void setTooltipEncoding(TooltipTextEncoding encoding) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(encoding, "");
        this.tooltipTextEncoding = encoding;
        if (i3 == 0) {
            throw null;
        }
    }

    public final TooltipTextEncoding getTooltipTextEncoding() {
        TooltipTextEncoding tooltipTextEncoding;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            tooltipTextEncoding = this.tooltipTextEncoding;
            int i4 = 6 / 0;
        } else {
            tooltipTextEncoding = this.tooltipTextEncoding;
        }
        int i5 = i2 + 63;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 10 / 0;
        }
        return tooltipTextEncoding;
    }

    public final int getMarginSeparator() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 103;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.marginSeparator;
            int i5 = 19 / 0;
        } else {
            i = this.marginSeparator;
        }
        int i6 = i3 + 101;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final int getIconTextColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.iconTextColor;
        int i5 = i3 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int getIconSize() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.iconSize;
        int i5 = i3 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int getComponentMarginEnd() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 35;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.componentMarginEnd;
            int i5 = 32 / 0;
        } else {
            i = this.componentMarginEnd;
        }
        int i6 = i3 + 93;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i;
        }
        throw null;
    }

    private final void ColorUtilsCompanion(View p0, SomaXPCardIconContent p1) {
        ColorUtilsCompanion(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), -363307892, 363307892, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{this, p0, p1});
    }

    private static /* synthetic */ void IsEnabledMessage(SomaXPIconView somaXPIconView, String str, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessageCompanion(somaXPIconView, str, view);
                Callback.onClick_exit();
                int i4 = 97 / 0;
            } else {
                IsEnabledMessageCompanion(somaXPIconView, str, view);
                Callback.onClick_exit();
            }
            int i5 = ColorUtilsCompanion + 121;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static String IsEnabledMessage(String p0, String p1) {
        return (String) ColorUtilsCompanion(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), -1369420366, 1369420367, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{p0, p1});
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXPIconView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXPIconView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXPIconView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = Messages_gKt + 63;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 22 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(String str, SomaXPIconView somaXPIconView, View view, SomaTooltip somaTooltip) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(str, somaXPIconView, view, somaTooltip);
        int i4 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaXPIconView somaXPIconView, String str, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(somaXPIconView, str, view);
        int i4 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
