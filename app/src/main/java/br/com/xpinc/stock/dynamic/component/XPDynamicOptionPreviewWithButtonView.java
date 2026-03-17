package br.com.xpinc.stock.dynamic.component;

import android.content.Context;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.dynamicanimation.animation.DynamicAnimation;
import br.com.xp.xpviewcomponents.databinding.ItemRadioBinding;
import br.com.xpinc.stock.commons.extensions.AnimationExtensionsKt;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commons.extensions.SpringAnimationType;
import br.com.xpinc.stock.dynamic.R;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicOptionPreviewWithButtonStockBinding;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J\u0012\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0017H\u0002J\b\u0010\u001d\u001a\u00020\u0017H\u0014R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lbr/com/xpinc/stock/dynamic/component/XPDynamicOptionPreviewWithButtonView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "needStop", "", "isLoading", "binding", "Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicOptionPreviewWithButtonStockBinding;", "getBinding", "()Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicOptionPreviewWithButtonStockBinding;", "setBinding", "(Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicOptionPreviewWithButtonStockBinding;)V", "arrowDrawable", "Landroid/graphics/drawable/AnimatedVectorDrawable;", "lineDrawable", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "showLoading", "", "removeLoading", "initRotationAnimation", "value", "", "initCloseAnimation", "onDetachedFromWindow", "dynamic_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicOptionPreviewWithButtonView extends LinearLayout {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private boolean ColorUtils;
    private AnimatedVectorDrawable ColorUtilsCompanion;
    private boolean FlutterError;
    private final CompositeDisposable IsEnabledMessage;
    private AnimatedVectorDrawable IsEnabledMessageCompanion;
    private ViewDynamicOptionPreviewWithButtonStockBinding binding;

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~(i7 | i4);
        int i9 = (~(i7 | (~i4) | i3)) | (~(i3 | i | i4));
        int i10 = ~i3;
        int i11 = (~(i4 | i)) | (~(i10 | i4)) | (~(i10 | i));
        int i12 = i3 + i + i2 + (1698977638 * i5) + (1466394737 * i6);
        int i13 = i12 * i12;
        int i14 = (((-1250291696) * i3) - 490274816) + ((-1116082190) * i) + (i8 * (-67104753)) + ((-67104753) * i9) + (67104753 * i11) + ((-1183186944) * i2) + (1553727488 * i5) + (1859780608 * i6) + (925827072 * i13);
        int i15 = ((i3 * (-1787956080)) - 1478154965) + (i * (-1787955198)) + (i8 * (-441)) + (i9 * (-441)) + (i11 * 441) + (i2 * (-1787955639)) + (i5 * 552005654) + (i6 * (-2013897159)) + (i13 * (-429457408));
        return i14 + ((i15 * i15) * (-402587648)) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicOptionPreviewWithButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = new CompositeDisposable();
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        this.binding = (ViewDynamicOptionPreviewWithButtonStockBinding) DataBindingUtil.inflate((LayoutInflater) systemService, R.layout.ToggleMessageCompanion, this, true);
        Drawable drawableFlutterError = ContextExtensionKt.FlutterError(context, R.drawable.IsEnabledMessageCompanion);
        Intrinsics.checkNotNull(drawableFlutterError, "");
        this.ColorUtilsCompanion = (AnimatedVectorDrawable) drawableFlutterError;
        Drawable drawableFlutterError2 = ContextExtensionKt.FlutterError(context, R.drawable.ColorUtils);
        Intrinsics.checkNotNull(drawableFlutterError2, "");
        this.IsEnabledMessageCompanion = (AnimatedVectorDrawable) drawableFlutterError2;
        this.binding.ColorUtilsCompanion.setImageDrawable(this.ColorUtilsCompanion);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPDynamicOptionPreviewWithButtonView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ToggleMessage;
            int i3 = i2 + 39;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            int i4 = i2 + 49;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        if (this.FlutterError) {
            return;
        }
        int i2 = ToggleMessage + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError = true;
        this.binding.ColorUtilsCompanion.setImageDrawable(this.ColorUtilsCompanion);
        AnimatedVectorDrawable animatedVectorDrawable = this.ColorUtilsCompanion;
        if (animatedVectorDrawable != null) {
            animatedVectorDrawable.start();
        }
        AnimatedVectorDrawable animatedVectorDrawable2 = this.IsEnabledMessageCompanion;
        if (animatedVectorDrawable2 != null) {
            animatedVectorDrawable2.reset();
            int i4 = ToggleMessageCompanion + 37;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        this.ColorUtils = false;
        this.IsEnabledMessage.ColorUtilsCompanion(KotlinExtensionsKt.FlutterError(this, 200L, new Function0() { // from class: br.com.xpinc.stock.dynamic.component.XPDynamicOptionPreviewWithButtonView$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 17;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                Unit unit = (Unit) XPDynamicOptionPreviewWithButtonView.IsEnabledMessage(new Object[]{this.FlutterError}, -477414465, ItemRadioBinding.IsEnabledMessage(), 477414466, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage());
                int i9 = IsEnabledMessageCompanion + 7;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    return unit;
                }
                throw null;
            }
        }));
    }

    private static final Unit FlutterError(XPDynamicOptionPreviewWithButtonView xPDynamicOptionPreviewWithButtonView) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 71;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPDynamicOptionPreviewWithButtonView, "");
            ColorUtilsCompanion(xPDynamicOptionPreviewWithButtonView);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPDynamicOptionPreviewWithButtonView, "");
        ColorUtilsCompanion(xPDynamicOptionPreviewWithButtonView);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessageCompanion + 125;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 58 / 0;
        }
        return unit2;
    }

    private static /* synthetic */ void ColorUtilsCompanion(XPDynamicOptionPreviewWithButtonView xPDynamicOptionPreviewWithButtonView) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 43;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        xPDynamicOptionPreviewWithButtonView.IsEnabledMessageCompanion(0.0f);
        int i4 = ToggleMessage + 119;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 30 / 0;
        }
    }

    private final void IsEnabledMessageCompanion(float f) {
        int i = 2 % 2;
        ImageView imageView = this.binding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        AnimationExtensionsKt.FlutterError(imageView, f + 360.0f, SpringAnimationType.FlutterError, new DynamicAnimation.OnAnimationEndListener() { // from class: br.com.xpinc.stock.dynamic.component.XPDynamicOptionPreviewWithButtonView$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f2, float f3) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                XPDynamicOptionPreviewWithButtonView.ColorUtils(this.ColorUtilsCompanion, f2);
                int i5 = IsEnabledMessageCompanion + 119;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = ToggleMessage + 39;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void FlutterError(XPDynamicOptionPreviewWithButtonView xPDynamicOptionPreviewWithButtonView, float f) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicOptionPreviewWithButtonView, "");
        if (!xPDynamicOptionPreviewWithButtonView.ColorUtils) {
            xPDynamicOptionPreviewWithButtonView.IsEnabledMessageCompanion(f);
            return;
        }
        int i4 = ToggleMessage + 123;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            xPDynamicOptionPreviewWithButtonView.ColorUtilsCompanion();
            return;
        }
        xPDynamicOptionPreviewWithButtonView.ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        if (this.FlutterError) {
            this.FlutterError = false;
            AnimatedVectorDrawable animatedVectorDrawable = this.IsEnabledMessageCompanion;
            if (animatedVectorDrawable != null) {
                int i2 = ToggleMessage + 67;
                ToggleMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    animatedVectorDrawable.reset();
                    int i3 = 17 / 0;
                } else {
                    animatedVectorDrawable.reset();
                }
            }
            this.binding.ColorUtilsCompanion.setImageDrawable(this.IsEnabledMessageCompanion);
            AnimatedVectorDrawable animatedVectorDrawable2 = this.IsEnabledMessageCompanion;
            if (animatedVectorDrawable2 != null) {
                animatedVectorDrawable2.start();
                int i4 = ToggleMessage + 11;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
            AnimatedVectorDrawable animatedVectorDrawable3 = this.ColorUtilsCompanion;
            if (animatedVectorDrawable3 != null) {
                animatedVectorDrawable3.reset();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDetachedFromWindow();
        this.IsEnabledMessage.ColorUtilsCompanion();
        int i4 = ToggleMessageCompanion + 23;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        XPDynamicOptionPreviewWithButtonView xPDynamicOptionPreviewWithButtonView = (XPDynamicOptionPreviewWithButtonView) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(xPDynamicOptionPreviewWithButtonView);
            throw null;
        }
        Unit unitFlutterError = FlutterError(xPDynamicOptionPreviewWithButtonView);
        int i3 = ToggleMessage + 65;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 52 / 0;
        }
        return unitFlutterError;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        XPDynamicOptionPreviewWithButtonView xPDynamicOptionPreviewWithButtonView = (XPDynamicOptionPreviewWithButtonView) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 1;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        if (i2 % 2 == 0) {
            xPDynamicOptionPreviewWithButtonView.ColorUtils = false;
        } else {
            xPDynamicOptionPreviewWithButtonView.ColorUtils = true;
        }
        int i4 = i3 + 83;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void setBinding(ViewDynamicOptionPreviewWithButtonStockBinding viewDynamicOptionPreviewWithButtonStockBinding) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewDynamicOptionPreviewWithButtonStockBinding, "");
        this.binding = viewDynamicOptionPreviewWithButtonStockBinding;
        int i4 = ToggleMessage + 37;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 77 / 0;
        }
    }

    public final void FlutterError() {
        IsEnabledMessage(new Object[]{this}, -957123990, ItemRadioBinding.IsEnabledMessage(), 957123990, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage());
    }

    public final ViewDynamicOptionPreviewWithButtonStockBinding getBinding() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.binding;
        }
        throw null;
    }

    public static /* synthetic */ void ColorUtils(XPDynamicOptionPreviewWithButtonView xPDynamicOptionPreviewWithButtonView, float f) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(xPDynamicOptionPreviewWithButtonView, f);
        if (i3 != 0) {
            int i4 = 38 / 0;
        }
        int i5 = ToggleMessageCompanion + 87;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(XPDynamicOptionPreviewWithButtonView xPDynamicOptionPreviewWithButtonView) {
        return (Unit) IsEnabledMessage(new Object[]{xPDynamicOptionPreviewWithButtonView}, -477414465, ItemRadioBinding.IsEnabledMessage(), 477414466, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage());
    }
}
