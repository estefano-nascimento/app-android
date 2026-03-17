package br.com.xp.dynamic.component;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.BindingAdapter;
import br.com.xp.components.XPButton;
import br.com.xp.components.XPUnderButton;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.ButtonVO;
import br.com.xp.dynamic.databinding.ViewXpUnderlineButtonBinding;
import br.com.xp.dynamic.databinding.ViewXpbuttonBinding;
import br.com.xp.dynamic.domain.ButtonViewGroupControl;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0013"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicProductDetailButtonsViewGroup;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lbr/com/xp/dynamic/data/model/ButtonVO;", FirebaseAnalytics.Param.ITEMS, "Lbr/com/xp/dynamic/domain/ButtonViewGroupControl;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "addItems", "(Ljava/util/List;Lbr/com/xp/dynamic/domain/ButtonViewGroupControl;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/LayoutInflater;", "Ljava/util/List;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicProductDetailButtonsViewGroup extends LinearLayout {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final String FILL = "fill";
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    public static final String LOCKED = "locked";
    public static final String PRIMARY = "primary";
    public static final String SECONDARY = "secondary";
    public static final String UNDERLINE = "underline";
    private final LayoutInflater inflater;
    private List<ButtonVO> items;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicProductDetailButtonsViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.items = CollectionsKt.emptyList();
        setOrientation(0);
        setGravity(8388613);
        this.inflater = ContextExtensionKt.ColorUtils(context);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPDynamicProductDetailButtonsViewGroup(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 1;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 69;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    private static final void addItems$lambda$3$lambda$2(ButtonViewGroupControl buttonViewGroupControl, ButtonVO buttonVO, View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(buttonVO, "");
        if (buttonViewGroupControl != null) {
            int i2 = FlutterError + 11;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            buttonViewGroupControl.onButtonSelected(buttonVO);
            if (i3 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = ColorUtils + 107;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void addItems(List<ButtonVO> items, final ButtonViewGroupControl listener) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(items, "");
        if (Intrinsics.areEqual(items, this.items)) {
            return;
        }
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        removeAllViews();
        for (final ButtonVO buttonVO : items) {
            String style = buttonVO.getStyle();
            XPButton xPButton = null;
            if (style != null) {
                switch (style.hashCode()) {
                    case -1097452790:
                        if (style.equals("locked")) {
                            Context context = getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "");
                            ViewXpbuttonBinding viewXpbuttonBinding = (ViewXpbuttonBinding) ContextExtensionKt.IsEnabledMessageCompanion(context, R.layout.MediaBrowserCompatMediaBrowserImplApi23, this, false);
                            viewXpbuttonBinding.FlutterError(buttonVO);
                            XPButton xPButton2 = viewXpbuttonBinding.IsEnabledMessage;
                            xPButton2.setButtonState(3);
                            Context context2 = xPButton2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "");
                            Context context3 = xPButton2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "");
                            xPButton2.setBackgroundColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context2, Integer.valueOf(ContextExtensionKt.ColorUtils(context3, R.attr.IsEnabledMessageCompanion).resourceId)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
                            Context context4 = xPButton2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context4, "");
                            Context context5 = xPButton2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context5, "");
                            xPButton2.setButtonTextColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context4, Integer.valueOf(ContextExtensionKt.ColorUtils(context5, R.attr.WakelockPlusApi).resourceId)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
                            Context context6 = xPButton2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context6, "");
                            Context context7 = xPButton2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context7, "");
                            xPButton2.setIconColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context6, Integer.valueOf(ContextExtensionKt.ColorUtils(context7, R.attr.WakelockPlusApi).resourceId)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
                            addView(viewXpbuttonBinding.getRoot(), new LinearLayout.LayoutParams(-1, -1, 1.0f));
                            xPButton = viewXpbuttonBinding.IsEnabledMessage;
                        }
                        break;
                    case -1026963764:
                        if (style.equals("underline")) {
                            int i4 = FlutterError + 99;
                            ColorUtils = i4 % 128;
                            int i5 = i4 % 2;
                            Context context8 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context8, "");
                            ViewXpUnderlineButtonBinding viewXpUnderlineButtonBinding = (ViewXpUnderlineButtonBinding) ContextExtensionKt.IsEnabledMessageCompanion(context8, R.layout.MediaBrowserCompatMediaBrowserImplBase, this, false);
                            viewXpUnderlineButtonBinding.ColorUtilsCompanion(buttonVO);
                            XPUnderButton xPUnderButton = viewXpUnderlineButtonBinding.ColorUtils;
                            if (buttonVO.getColor() != null) {
                                int i6 = FlutterError + 83;
                                ColorUtils = i6 % 128;
                                if (i6 % 2 == 0) {
                                    Color.parseColor(buttonVO.getColor());
                                    throw null;
                                }
                                iIntValue = Color.parseColor(buttonVO.getColor());
                            } else {
                                Context context9 = getContext();
                                Intrinsics.checkNotNullExpressionValue(context9, "");
                                Context context10 = getContext();
                                Intrinsics.checkNotNullExpressionValue(context10, "");
                                iIntValue = ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context9, Integer.valueOf(ContextExtensionKt.ColorUtils(context10, R.attr.IsEnabledMessage).resourceId)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
                            }
                            xPUnderButton.setUnderbarColor(iIntValue);
                            XPUnderButton xPUnderButton2 = viewXpUnderlineButtonBinding.ColorUtils;
                            if (buttonVO.getTextColor() != null) {
                                iIntValue2 = Color.parseColor(buttonVO.getTextColor());
                            } else {
                                Context context11 = getContext();
                                Intrinsics.checkNotNullExpressionValue(context11, "");
                                Context context12 = getContext();
                                Intrinsics.checkNotNullExpressionValue(context12, "");
                                iIntValue2 = ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context11, Integer.valueOf(ContextExtensionKt.ColorUtils(context12, R.attr.IsEnabledMessage).resourceId)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
                            }
                            xPUnderButton2.setButtonTextColor(iIntValue2);
                            addView(viewXpUnderlineButtonBinding.getRoot(), new LinearLayout.LayoutParams(-1, -1, 1.0f));
                            xPButton = viewXpUnderlineButtonBinding.ColorUtils;
                        }
                        break;
                    case -817598092:
                        if (style.equals("secondary")) {
                            Context context13 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context13, "");
                            ViewXpbuttonBinding viewXpbuttonBinding2 = (ViewXpbuttonBinding) ContextExtensionKt.IsEnabledMessageCompanion(context13, R.layout.MediaBrowserCompatMediaBrowserImplApi23, this, false);
                            viewXpbuttonBinding2.FlutterError(buttonVO);
                            XPButton xPButton3 = viewXpbuttonBinding2.IsEnabledMessage;
                            Context context14 = xPButton3.getContext();
                            Intrinsics.checkNotNullExpressionValue(context14, "");
                            xPButton3.setBackgroundColor(ExtentionsKt.IsEnabledMessageCompanion(context14, R.color.WakelockPlusApiCompanionExternalSyntheticLambda1));
                            addView(viewXpbuttonBinding2.getRoot(), new LinearLayout.LayoutParams(-1, -1, 1.0f));
                            xPButton = viewXpbuttonBinding2.IsEnabledMessage;
                        }
                        break;
                    case -314765822:
                        if (style.equals("primary")) {
                            Context context15 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context15, "");
                            ViewXpbuttonBinding viewXpbuttonBinding3 = (ViewXpbuttonBinding) ContextExtensionKt.IsEnabledMessageCompanion(context15, R.layout.MediaBrowserCompatMediaBrowserImplApi23, this, false);
                            viewXpbuttonBinding3.FlutterError(buttonVO);
                            addView(viewXpbuttonBinding3.getRoot(), new LinearLayout.LayoutParams(-1, -1, 1.0f));
                            xPButton = viewXpbuttonBinding3.IsEnabledMessage;
                        }
                        break;
                    case 3143043:
                        if (style.equals("fill")) {
                            Context context16 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context16, "");
                            ViewXpbuttonBinding viewXpbuttonBinding4 = (ViewXpbuttonBinding) ContextExtensionKt.IsEnabledMessageCompanion(context16, R.layout.MediaBrowserCompatMediaBrowserImplApi23, this, false);
                            viewXpbuttonBinding4.FlutterError(buttonVO);
                            XPButton xPButton4 = viewXpbuttonBinding4.IsEnabledMessage;
                            if (buttonVO.getColor() != null) {
                                int i7 = ColorUtils + 33;
                                FlutterError = i7 % 128;
                                if (i7 % 2 != 0) {
                                    iIntValue3 = Color.parseColor(buttonVO.getColor());
                                    int i8 = 83 / 0;
                                } else {
                                    iIntValue3 = Color.parseColor(buttonVO.getColor());
                                }
                            } else {
                                Context context17 = getContext();
                                Intrinsics.checkNotNullExpressionValue(context17, "");
                                Context context18 = getContext();
                                Intrinsics.checkNotNullExpressionValue(context18, "");
                                iIntValue3 = ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context17, Integer.valueOf(ContextExtensionKt.ColorUtils(context18, R.attr.IsEnabledMessage).resourceId)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
                            }
                            xPButton4.setBackgroundColor(iIntValue3);
                            XPButton xPButton5 = viewXpbuttonBinding4.IsEnabledMessage;
                            if (buttonVO.getTextColor() != null) {
                                iIntValue4 = Color.parseColor(buttonVO.getTextColor());
                            } else {
                                Context context19 = getContext();
                                Intrinsics.checkNotNullExpressionValue(context19, "");
                                Context context20 = getContext();
                                Intrinsics.checkNotNullExpressionValue(context20, "");
                                iIntValue4 = ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context19, Integer.valueOf(ContextExtensionKt.ColorUtils(context20, R.attr.ColorUtils).resourceId)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
                            }
                            xPButton5.setButtonTextColor(iIntValue4);
                            addView(viewXpbuttonBinding4.getRoot());
                            xPButton = viewXpbuttonBinding4.IsEnabledMessage;
                        }
                        break;
                }
            }
            if (xPButton != null) {
                xPButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.component.XPDynamicProductDetailButtonsViewGroup$$ExternalSyntheticLambda0
                    private static int ColorUtils = 1;
                    private static int FlutterError;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i9 = 2 % 2;
                        int i10 = FlutterError + 61;
                        ColorUtils = i10 % 128;
                        int i11 = i10 % 2;
                        ButtonViewGroupControl buttonViewGroupControl = listener;
                        if (i11 != 0) {
                            XPDynamicProductDetailButtonsViewGroup.m157$r8$lambda$niBDJSOUkfLgEVIC2aJzAM7KKQ(buttonViewGroupControl, buttonVO, view);
                        } else {
                            XPDynamicProductDetailButtonsViewGroup.m157$r8$lambda$niBDJSOUkfLgEVIC2aJzAM7KKQ(buttonViewGroupControl, buttonVO, view);
                            throw null;
                        }
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicProductDetailButtonsViewGroup$Companion;", "", "<init>", "()V", "Lbr/com/xp/dynamic/component/XPDynamicProductDetailButtonsViewGroup;", Promotion.ACTION_VIEW, "", "Lbr/com/xp/dynamic/data/model/ButtonVO;", FirebaseAnalytics.Param.ITEMS, "Lbr/com/xp/dynamic/domain/ButtonViewGroupControl;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setButtons", "(Lbr/com/xp/dynamic/component/XPDynamicProductDetailButtonsViewGroup;Ljava/util/List;Lbr/com/xp/dynamic/domain/ButtonViewGroupControl;)V", "", "PRIMARY", "Ljava/lang/String;", "SECONDARY", "FILL", "UNDERLINE", "LOCKED"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        @BindingAdapter(requireAll = false, value = {"productDetailButtons", "productDetailButtonActionListener"})
        @JvmStatic
        public final void setButtons(XPDynamicProductDetailButtonsViewGroup view, List<ButtonVO> items, ButtonViewGroupControl listener) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(view, "");
            if (items != null) {
                int i2 = ColorUtilsCompanion + 119;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                if (!items.isEmpty()) {
                    int i4 = ColorUtilsCompanion + 105;
                    ColorUtils = i4 % 128;
                    view.setVisibility(i4 % 2 == 0 ? 1 : 0);
                    view.addItems(items, listener);
                    return;
                }
            }
            view.setVisibility(8);
            view.removeAllViews();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @BindingAdapter(requireAll = false, value = {"productDetailButtons", "productDetailButtonActionListener"})
    @JvmStatic
    public static final void setButtons(XPDynamicProductDetailButtonsViewGroup xPDynamicProductDetailButtonsViewGroup, List<ButtonVO> list, ButtonViewGroupControl buttonViewGroupControl) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            INSTANCE.setButtons(xPDynamicProductDetailButtonsViewGroup, list, buttonViewGroupControl);
            throw null;
        }
        INSTANCE.setButtons(xPDynamicProductDetailButtonsViewGroup, list, buttonViewGroupControl);
        int i3 = ColorUtils + 77;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: instrumented$0$addItems$-Ljava-util-List-Lbr-com-xp-dynamic-domain-ButtonViewGroupControl--V, reason: not valid java name */
    private static /* synthetic */ void m158x60f48ac1(ButtonViewGroupControl buttonViewGroupControl, ButtonVO buttonVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            addItems$lambda$3$lambda$2(buttonViewGroupControl, buttonVO, view);
            Callback.onClick_exit();
            int i4 = FlutterError + 27;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessage + 125;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$niBDJS-OUkfLgEVIC2aJzAM7KKQ, reason: not valid java name */
    public static /* synthetic */ void m157$r8$lambda$niBDJSOUkfLgEVIC2aJzAM7KKQ(ButtonViewGroupControl buttonViewGroupControl, ButtonVO buttonVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        m158x60f48ac1(buttonViewGroupControl, buttonVO, view);
        int i4 = ColorUtils + 47;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
