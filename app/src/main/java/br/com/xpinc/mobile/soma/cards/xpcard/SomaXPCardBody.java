package br.com.xpinc.mobile.soma.cards.xpcard;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.cards.R;
import br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBodyItemBinding;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\f\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\f\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001aR*\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010!\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R*\u0010$\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R*\u0010'\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001a\u001a\u0004\b(\u0010\u001e\"\u0004\b)\u0010 R*\u0010*\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001a\u001a\u0004\b+\u0010\u001e\"\u0004\b,\u0010 R*\u0010-\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\u001a\u001a\u0004\b.\u0010\u001e\"\u0004\b/\u0010 R*\u00100\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010\u001a\u001a\u0004\b1\u0010\u001e\"\u0004\b2\u0010 R\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u0014038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u00104"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardBody;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessage", "(Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardBodyContent;", "bodyContent", "setItems", "(Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardBodyContent;)V", "()V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardBodyItemContent;", "Landroid/graphics/drawable/Drawable;", "(Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardBodyItemContent;)Landroid/graphics/drawable/Drawable;", "ColorUtils", "(Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardBodyItemContent;)I", "ColorUtilsCompanion", "I", "value", "bodyTextPrimaryColor", "getBodyTextPrimaryColor", "()I", "setBodyTextPrimaryColor", "(I)V", "bodyTextSecondaryColor", "getBodyTextSecondaryColor", "setBodyTextSecondaryColor", "marginSeparator", "getMarginSeparator", "setMarginSeparator", "leftIconPadding", "getLeftIconPadding", "setLeftIconPadding", "leftIconIdleColor", "getLeftIconIdleColor", "setLeftIconIdleColor", "leftIconWidth", "getLeftIconWidth", "setLeftIconWidth", "leftIconHeight", "getLeftIconHeight", "setLeftIconHeight", "", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXPCardBody extends LinearLayout {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private List<SomaXPCardBodyItemContent> IsEnabledMessageCompanion;
    private final int ColorUtilsCompanion;
    private final int IsEnabledMessage;
    private int bodyTextPrimaryColor;
    private int bodyTextSecondaryColor;
    private int leftIconHeight;
    private int leftIconIdleColor;
    private int leftIconPadding;
    private int leftIconWidth;
    private int marginSeparator;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXPCardBody(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 45;
            FlutterError = i4 % 128;
            Object obj = null;
            if (i4 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            attributeSet = null;
        }
        i = (i3 & 4) != 0 ? R.attr.FlutterError : i;
        if ((i3 & 8) != 0) {
            int i5 = IsEnabledMessageCompanion + 65;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            i2 = R.style.ColorUtilsCompanion;
            int i7 = IsEnabledMessageCompanion + 65;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXPCardBody(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessage = i2;
        this.bodyTextPrimaryColor = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.WakelockPlusApiCodec);
        this.bodyTextSecondaryColor = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ArtificialStackFrames);
        this.marginSeparator = (int) ContextExtensionKt.ColorUtils(context, R.attr._BOUNDARY);
        this.IsEnabledMessageCompanion = CollectionsKt.emptyList();
        setOrientation(1);
        IsEnabledMessage(attributeSet);
    }

    public final void setBodyTextPrimaryColor(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.bodyTextPrimaryColor = i;
        IsEnabledMessage();
        int i5 = IsEnabledMessageCompanion + 97;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBodyTextSecondaryColor(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.bodyTextSecondaryColor = i;
        IsEnabledMessage();
        int i5 = FlutterError + 59;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setMarginSeparator(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 119;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.marginSeparator = i;
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.marginSeparator = i;
        IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 95;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 25 / 0;
        }
    }

    public final void setLeftIconPadding(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.leftIconPadding = i;
        IsEnabledMessage();
        int i5 = FlutterError + 83;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setLeftIconIdleColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 97;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            this.leftIconIdleColor = i;
            IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        this.leftIconIdleColor = i;
        IsEnabledMessage();
        int i4 = FlutterError + 73;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setLeftIconWidth(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.leftIconWidth = i;
        IsEnabledMessage();
        int i5 = FlutterError + 91;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setLeftIconHeight(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 15;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.leftIconHeight = i;
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.leftIconHeight = i;
        IsEnabledMessage();
        int i4 = FlutterError + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setItems(SomaXPCardBodyContent bodyContent) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bodyContent, "");
            this.IsEnabledMessageCompanion = bodyContent.IsEnabledMessage();
            IsEnabledMessage();
            IsEnabledMessageCompanion();
            return;
        }
        Intrinsics.checkNotNullParameter(bodyContent, "");
        this.IsEnabledMessageCompanion = bodyContent.IsEnabledMessage();
        IsEnabledMessage();
        IsEnabledMessageCompanion();
        throw null;
    }

    private final void IsEnabledMessage() {
        LinearLayout.LayoutParams layoutParams;
        int i = 2 % 2;
        removeAllViews();
        int i2 = 0;
        for (Object obj : this.IsEnabledMessageCompanion) {
            if (i2 < 0) {
                int i3 = FlutterError + 67;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                CollectionsKt.throwIndexOverflow();
            }
            SomaXPCardBodyItemContent somaXPCardBodyItemContent = (SomaXPCardBodyItemContent) obj;
            SomaXpCardBodyItemBinding somaXpCardBodyItemBindingColorUtilsCompanion = SomaXpCardBodyItemBinding.ColorUtilsCompanion(LayoutInflater.from(getContext()), this);
            SomaTextView somaTextView = somaXpCardBodyItemBindingColorUtilsCompanion.ColorUtilsCompanion;
            somaTextView.setText(somaXPCardBodyItemContent.ColorUtils());
            somaTextView.setTextColor(this.bodyTextSecondaryColor);
            SomaTextView somaTextView2 = somaXpCardBodyItemBindingColorUtilsCompanion.IsEnabledMessage;
            somaTextView2.setText(somaXPCardBodyItemContent.FlutterError());
            somaTextView2.setTextColor(this.bodyTextPrimaryColor);
            Drawable drawableIsEnabledMessage = IsEnabledMessage(somaXPCardBodyItemContent);
            if (drawableIsEnabledMessage != null) {
                int i5 = IsEnabledMessageCompanion + 101;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    somaTextView2.setCompoundDrawables(drawableIsEnabledMessage, null, null, null);
                    somaTextView2.setCompoundDrawablePadding(this.leftIconPadding);
                    int i6 = 32 / 0;
                } else {
                    somaTextView2.setCompoundDrawables(drawableIsEnabledMessage, null, null, null);
                    somaTextView2.setCompoundDrawablePadding(this.leftIconPadding);
                }
            }
            String strIsEnabledMessage = somaXPCardBodyItemContent.IsEnabledMessage();
            if (strIsEnabledMessage != null) {
                String str = StringsKt.isBlank(strIsEnabledMessage) ^ true ? strIsEnabledMessage : null;
                if (str != null) {
                    somaXpCardBodyItemBindingColorUtilsCompanion.IsEnabledMessage.setTextColor(Color.parseColor(str));
                }
            }
            if (i2 != CollectionsKt.getLastIndex(this.IsEnabledMessageCompanion)) {
                LinearLayout linearLayoutFlutterError = somaXpCardBodyItemBindingColorUtilsCompanion.FlutterError();
                Intrinsics.checkNotNullExpressionValue(linearLayoutFlutterError, "");
                LinearLayout linearLayout = linearLayoutFlutterError;
                ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                }
                int i7 = IsEnabledMessageCompanion + 101;
                FlutterError = i7 % 128;
                if (i7 % 2 == 0) {
                    layoutParams = (LinearLayout.LayoutParams) layoutParams2;
                    layoutParams.setMargins(1, 1, 1, this.marginSeparator);
                } else {
                    layoutParams = (LinearLayout.LayoutParams) layoutParams2;
                    layoutParams.setMargins(0, 0, 0, this.marginSeparator);
                }
                linearLayout.setLayoutParams(layoutParams);
            }
            addView(somaXpCardBodyItemBindingColorUtilsCompanion.FlutterError());
            i2++;
            int i8 = IsEnabledMessageCompanion + 103;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
        }
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        setWeightSum(getChildCount());
        int i4 = FlutterError + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final Drawable IsEnabledMessage(SomaXPCardBodyItemContent p0) {
        int iIsEnabledMessage;
        int i = 2 % 2;
        Integer numToggleMessageCompanion = p0.ToggleMessageCompanion();
        if (numToggleMessageCompanion != null) {
            iIsEnabledMessage = numToggleMessageCompanion.intValue();
        } else {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            String strColorUtilsCompanion = p0.ColorUtilsCompanion();
            iIsEnabledMessage = ExtentionsKt.IsEnabledMessage(context, strColorUtilsCompanion != null ? strColorUtilsCompanion : "");
        }
        if (iIsEnabledMessage != 0) {
            Drawable drawable = getContext().getDrawable(iIsEnabledMessage);
            if (drawable != null) {
                drawable.setTintList(ColorStateList.valueOf(ColorUtils(p0)));
            }
            if (drawable != null) {
                ExtentionsKt.IsEnabledMessage(drawable, this.leftIconWidth, this.leftIconHeight);
            }
            int i2 = FlutterError + 49;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return drawable;
        }
        int i4 = IsEnabledMessageCompanion + 39;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private final int ColorUtils(SomaXPCardBodyItemContent p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion();
        if (strIsEnabledMessageCompanion != null) {
            int i4 = FlutterError + 115;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                StringsKt.isBlank(strIsEnabledMessageCompanion);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (!StringsKt.isBlank(strIsEnabledMessageCompanion)) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                int iIntValue = ((Integer) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context, p0.IsEnabledMessageCompanion()}, -1496407392, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1496407393)).intValue();
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                int iIsEnabledMessageCompanion = ExtentionsKt.IsEnabledMessageCompanion(context2, iIntValue);
                int i5 = FlutterError + 45;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 73 / 0;
                }
                return iIsEnabledMessageCompanion;
            }
        }
        return this.leftIconIdleColor;
    }

    private final void IsEnabledMessage(AttributeSet p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable.onBackPressed, this.ColorUtilsCompanion, this.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setBodyTextPrimaryColor(typedArrayObtainStyledAttributes.getColor(R.styleable.onCreatePanelMenu, this.bodyTextPrimaryColor));
        setBodyTextSecondaryColor(typedArrayObtainStyledAttributes.getColor(R.styleable.onMultiWindowModeChanged, this.bodyTextSecondaryColor));
        int i4 = R.styleable.onMenuItemSelected;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        setMarginSeparator((int) typedArrayObtainStyledAttributes.getDimension(i4, ContextExtensionKt.ColorUtils(context, R.attr._BOUNDARY)));
        setLeftIconPadding((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.initializeViewTreeOwners, 0.0f));
        setLeftIconIdleColor(typedArrayObtainStyledAttributes.getColor(R.styleable.onActivityResult, this.leftIconIdleColor));
        setLeftIconWidth((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.invalidateMenu, 0.0f));
        setLeftIconHeight((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.getViewModelStore, 0.0f));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        int i5 = IsEnabledMessageCompanion + 113;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getMarginSeparator() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.marginSeparator;
        int i6 = i3 + 35;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 91 / 0;
        }
        return i5;
    }

    public final int getLeftIconWidth() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 5;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.leftIconWidth;
        int i5 = i2 + 73;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int getLeftIconPadding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.leftIconPadding;
        int i6 = i2 + 117;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getLeftIconIdleColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.leftIconIdleColor;
        if (i3 != 0) {
            int i5 = 12 / 0;
        }
        return i4;
    }

    public final int getLeftIconHeight() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.leftIconHeight;
        }
        throw null;
    }

    public final int getBodyTextSecondaryColor() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 5;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.bodyTextSecondaryColor;
            int i5 = 85 / 0;
        } else {
            i = this.bodyTextSecondaryColor;
        }
        int i6 = i3 + 101;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final int getBodyTextPrimaryColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.bodyTextPrimaryColor;
        int i6 = i3 + 53;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXPCardBody(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXPCardBody(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXPCardBody(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
