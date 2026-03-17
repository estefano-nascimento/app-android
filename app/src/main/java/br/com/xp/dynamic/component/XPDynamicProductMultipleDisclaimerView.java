package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.BindingAdapter;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentManager;
import br.com.xp.components.XPTooltipView;
import br.com.xp.components.XPTooltipViewKt;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.component.XPDynamicProductMultipleDisclaimerView;
import br.com.xp.dynamic.data.model.ProductDetailDisclaimerVO;
import br.com.xp.dynamic.databinding.ViewDynamicProductMultipleDisclaimerBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import com.appsamurai.storyly.storylypresenter.storylylayer.x;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicProductMultipleDisclaimerView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicProductMultipleDisclaimerBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicProductMultipleDisclaimerBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewDynamicProductMultipleDisclaimerBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicProductMultipleDisclaimerView extends LinearLayout {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final ViewDynamicProductMultipleDisclaimerBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicProductMultipleDisclaimerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDataBinding viewDataBindingIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.layout.INotificationSideChannelDefault, this, true);
        Intrinsics.checkNotNullExpressionValue(viewDataBindingIsEnabledMessageCompanion, "");
        this.binding = (ViewDynamicProductMultipleDisclaimerBinding) viewDataBindingIsEnabledMessageCompanion;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPDynamicProductMultipleDisclaimerView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage + 67;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 107;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicProductMultipleDisclaimerView$Companion;", "", "<init>", "()V", "Landroid/widget/LinearLayout;", Promotion.ACTION_VIEW, "", "Lbr/com/xp/dynamic/data/model/ProductDetailDisclaimerVO;", "disclaimers", "", "addItems$dynamic_ricoRelease", "(Landroid/widget/LinearLayout;Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        private static final Unit addItems$lambda$2$lambda$1$lambda$0(ProductDetailDisclaimerVO productDetailDisclaimerVO, View view, XPTooltipView xPTooltipView) {
            int i = 2 % 2;
            int i2 = FlutterError + 51;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(productDetailDisclaimerVO, "");
            Intrinsics.checkNotNullParameter(xPTooltipView, "");
            XPTooltipView.FlutterError(-877479785, x.b.ColorUtilsCompanion(), 877479785, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), new Object[]{xPTooltipView, productDetailDisclaimerVO.getBody()}, x.b.ColorUtilsCompanion());
            Intrinsics.checkNotNull(view);
            xPTooltipView.FlutterError(KotlinExtensionsKt.IsEnabledMessageCompanion(view).centerX(), KotlinExtensionsKt.IsEnabledMessageCompanion(view).top);
            XPTooltipView.FlutterError(118865505, x.b.ColorUtilsCompanion(), -118865504, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), new Object[]{xPTooltipView, Integer.valueOf(view.getRootView().getMeasuredHeight())}, x.b.ColorUtilsCompanion());
            Unit unit = Unit.INSTANCE;
            int i4 = ColorUtilsCompanion + 51;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return unit;
        }

        private static final void addItems$lambda$2$lambda$1(final ProductDetailDisclaimerVO productDetailDisclaimerVO, final View view) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(productDetailDisclaimerVO, "");
            XPTooltipView xPTooltipViewColorUtils = XPTooltipViewKt.ColorUtils(new Function1() { // from class: br.com.xp.dynamic.component.XPDynamicProductMultipleDisclaimerView$Companion$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 97;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unit$r8$lambda$tkFRxluteONaGTSDiVSlhZTEthk = XPDynamicProductMultipleDisclaimerView.Companion.$r8$lambda$tkFRxluteONaGTSDiVSlhZTEthk(productDetailDisclaimerVO, view, (XPTooltipView) obj);
                    int i5 = ColorUtils + 25;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return unit$r8$lambda$tkFRxluteONaGTSDiVSlhZTEthk;
                }
            });
            Context context = view.getContext();
            Intrinsics.checkNotNull(context, "");
            FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
            XPTooltipView.FlutterError(-545947890, x.b.ColorUtilsCompanion(), 545947892, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), new Object[]{xPTooltipViewColorUtils, supportFragmentManager}, x.b.ColorUtilsCompanion());
            int i2 = FlutterError + 111;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }

        @BindingAdapter({"multipleDisclaimerItems"})
        @JvmStatic
        public final void addItems$dynamic_ricoRelease(LinearLayout view, List<ProductDetailDisclaimerVO> disclaimers) {
            Iterator it;
            int i = 2 % 2;
            int i2 = FlutterError + 105;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(view, "");
                Intrinsics.checkNotNullParameter(disclaimers, "");
                view.removeAllViews();
                it = disclaimers.iterator();
                int i3 = 0 / 0;
            } else {
                Intrinsics.checkNotNullParameter(view, "");
                Intrinsics.checkNotNullParameter(disclaimers, "");
                view.removeAllViews();
                it = disclaimers.iterator();
            }
            while (it.hasNext()) {
                final ProductDetailDisclaimerVO productDetailDisclaimerVO = (ProductDetailDisclaimerVO) it.next();
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                ItemProductMultipleDisclaimerView itemProductMultipleDisclaimerView = new ItemProductMultipleDisclaimerView(context, null, 2, null);
                itemProductMultipleDisclaimerView.getBinding().ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.component.XPDynamicProductMultipleDisclaimerView$Companion$$ExternalSyntheticLambda1
                    private static int FlutterError = 1;
                    private static int IsEnabledMessage;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i4 = 2 % 2;
                        int i5 = IsEnabledMessage + 7;
                        FlutterError = i5 % 128;
                        int i6 = i5 % 2;
                        XPDynamicProductMultipleDisclaimerView.Companion.$r8$lambda$8AQId_oGxqc2XwmcA3AEyiTbkbE(productDetailDisclaimerVO, view2);
                        if (i6 != 0) {
                            return;
                        }
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                });
                itemProductMultipleDisclaimerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
                itemProductMultipleDisclaimerView.getBinding().FlutterError(productDetailDisclaimerVO);
                view.addView(itemProductMultipleDisclaimerView);
                int i4 = ColorUtilsCompanion + 89;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        }

        /* JADX INFO: renamed from: instrumented$0$addItems$dynamic_ricoRelease$-Landroid-widget-LinearLayout-Ljava-util-List--V, reason: not valid java name */
        private static /* synthetic */ void m159x7ed80fd1(ProductDetailDisclaimerVO productDetailDisclaimerVO, View view) {
            int i = 2 % 2;
            int i2 = FlutterError + 35;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                addItems$lambda$2$lambda$1(productDetailDisclaimerVO, view);
                Callback.onClick_exit();
                int i4 = ColorUtilsCompanion + 17;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 44 / 0;
                }
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Unit $r8$lambda$tkFRxluteONaGTSDiVSlhZTEthk(ProductDetailDisclaimerVO productDetailDisclaimerVO, View view, XPTooltipView xPTooltipView) {
            int i = 2 % 2;
            int i2 = FlutterError + 81;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return addItems$lambda$2$lambda$1$lambda$0(productDetailDisclaimerVO, view, xPTooltipView);
            }
            addItems$lambda$2$lambda$1$lambda$0(productDetailDisclaimerVO, view, xPTooltipView);
            throw null;
        }

        public static /* synthetic */ void $r8$lambda$8AQId_oGxqc2XwmcA3AEyiTbkbE(ProductDetailDisclaimerVO productDetailDisclaimerVO, View view) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            m159x7ed80fd1(productDetailDisclaimerVO, view);
            int i4 = FlutterError + 123;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final ViewDynamicProductMultipleDisclaimerBinding getBinding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 111;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ViewDynamicProductMultipleDisclaimerBinding viewDynamicProductMultipleDisclaimerBinding = this.binding;
        int i5 = i2 + 57;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return viewDynamicProductMultipleDisclaimerBinding;
    }

    @BindingAdapter({"multipleDisclaimerItems"})
    @JvmStatic
    public static final void addItems$dynamic_ricoRelease(LinearLayout linearLayout, List<ProductDetailDisclaimerVO> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        INSTANCE.addItems$dynamic_ricoRelease(linearLayout, list);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 27;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
