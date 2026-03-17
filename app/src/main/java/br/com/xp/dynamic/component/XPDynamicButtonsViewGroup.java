package br.com.xp.dynamic.component;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.BindingAdapter;
import br.com.xp.components.XPButton;
import br.com.xp.dynamic.data.model.ButtonVO;
import br.com.xp.dynamic.data.model.CardVO;
import br.com.xp.dynamic.domain.ActionCardControl;
import br.com.xp.dynamic.domain.ButtonViewGroupControl;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u0012\u001a\u00020\u00112\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0017"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicButtonsViewGroup;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lbr/com/xp/dynamic/data/model/ButtonVO;", FirebaseAnalytics.Param.ITEMS, "Lbr/com/xp/dynamic/domain/ActionCardControl;", "cardListener", "Lbr/com/xp/dynamic/domain/ButtonViewGroupControl;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lbr/com/xp/dynamic/data/model/CardVO;", "cardVO", "", "addItems", "(Ljava/util/List;Lbr/com/xp/dynamic/domain/ActionCardControl;Lbr/com/xp/dynamic/domain/ButtonViewGroupControl;Lbr/com/xp/dynamic/data/model/CardVO;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/LayoutInflater;", "Ljava/util/List;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicButtonsViewGroup extends LinearLayout {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String FILL = "fill";
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    public static final String LOCKED = "locked";
    public static final String PRIMARY = "primary";
    public static final String SECONDARY = "secondary";
    public static final String UNDERLINE = "underline";
    private final LayoutInflater inflater;
    private List<ButtonVO> items;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicButtonsViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.items = CollectionsKt.emptyList();
        setOrientation(0);
        setGravity(8388613);
        this.inflater = ContextExtensionKt.ColorUtils(context);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPDynamicButtonsViewGroup(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 35;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            int i4 = i2 + 53;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:28:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01ad A[PHI: r6 r8
      0x01ad: PHI (r6v15 br.com.xp.dynamic.databinding.ViewXpUnderlineButtonBinding) = 
      (r6v14 br.com.xp.dynamic.databinding.ViewXpUnderlineButtonBinding)
      (r6v21 br.com.xp.dynamic.databinding.ViewXpUnderlineButtonBinding)
     binds: [B:37:0x01ab, B:34:0x018d] A[DONT_GENERATE, DONT_INLINE]
      0x01ad: PHI (r8v18 br.com.xp.components.XPUnderButton) = (r8v17 br.com.xp.components.XPUnderButton), (r8v25 br.com.xp.components.XPUnderButton) binds: [B:37:0x01ab, B:34:0x018d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01b6 A[PHI: r6 r8
      0x01b6: PHI (r6v18 br.com.xp.dynamic.databinding.ViewXpUnderlineButtonBinding) = 
      (r6v14 br.com.xp.dynamic.databinding.ViewXpUnderlineButtonBinding)
      (r6v21 br.com.xp.dynamic.databinding.ViewXpUnderlineButtonBinding)
     binds: [B:37:0x01ab, B:34:0x018d] A[DONT_GENERATE, DONT_INLINE]
      0x01b6: PHI (r8v23 br.com.xp.components.XPUnderButton) = (r8v17 br.com.xp.components.XPUnderButton), (r8v25 br.com.xp.components.XPUnderButton) binds: [B:37:0x01ab, B:34:0x018d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void addItems(java.util.List<br.com.xp.dynamic.data.model.ButtonVO> r27, final br.com.xp.dynamic.domain.ActionCardControl r28, final br.com.xp.dynamic.domain.ButtonViewGroupControl r29, final br.com.xp.dynamic.data.model.CardVO r30) {
        /*
            Method dump skipped, instruction units count: 936
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.component.XPDynamicButtonsViewGroup.addItems(java.util.List, br.com.xp.dynamic.domain.ActionCardControl, br.com.xp.dynamic.domain.ButtonViewGroupControl, br.com.xp.dynamic.data.model.CardVO):void");
    }

    private static final void addItems$lambda$3$lambda$2(CardVO cardVO, ButtonViewGroupControl buttonViewGroupControl, ButtonVO buttonVO, ActionCardControl actionCardControl, View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(buttonVO, "");
        if (cardVO != null && actionCardControl != null) {
            int i2 = ColorUtilsCompanion + 9;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            actionCardControl.onCardActionSelected(cardVO, buttonVO);
            int i4 = ColorUtilsCompanion + 11;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        if (buttonViewGroupControl != null) {
            buttonViewGroupControl.onButtonSelected(buttonVO);
            int i6 = FlutterError + 1;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001a"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicButtonsViewGroup$Companion;", "", "<init>", "()V", "Lbr/com/xp/dynamic/component/XPDynamicButtonsViewGroup;", Promotion.ACTION_VIEW, "", "Lbr/com/xp/dynamic/data/model/ButtonVO;", FirebaseAnalytics.Param.ITEMS, "Lbr/com/xp/dynamic/domain/ActionCardControl;", "cardlistener", "Lbr/com/xp/dynamic/domain/ButtonViewGroupControl;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lbr/com/xp/dynamic/data/model/CardVO;", "cardVO", "", "setButtons", "(Lbr/com/xp/dynamic/component/XPDynamicButtonsViewGroup;Ljava/util/List;Lbr/com/xp/dynamic/domain/ActionCardControl;Lbr/com/xp/dynamic/domain/ButtonViewGroupControl;Lbr/com/xp/dynamic/data/model/CardVO;)V", "Lbr/com/xp/components/XPButton;", "", "isLoading", "", "loadingColor", "showButtonLoading", "(Lbr/com/xp/components/XPButton;Ljava/lang/Boolean;Ljava/lang/String;)V", "PRIMARY", "Ljava/lang/String;", "SECONDARY", "FILL", "UNDERLINE", "LOCKED"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @BindingAdapter(requireAll = false, value = {MessagingConstants.ContentCard.UIKeys.BUTTONS, "buttonCardActionListener", "buttonActionListener", "cardVo"})
        @JvmStatic
        public final void setButtons(XPDynamicButtonsViewGroup view, List<ButtonVO> items, ActionCardControl cardlistener, ButtonViewGroupControl listener, CardVO cardVO) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(view, "");
            if (items != null) {
                int i2 = ColorUtils + 3;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                if (!items.isEmpty()) {
                    view.setVisibility(0);
                    view.addItems(items, cardlistener, listener, cardVO);
                    int i4 = IsEnabledMessageCompanion + 109;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    return;
                }
            }
            view.setVisibility(8);
            view.removeAllViews();
        }

        @BindingAdapter(requireAll = true, value = {"showLoading", "loadingColor"})
        @JvmStatic
        public final void showButtonLoading(XPButton view, Boolean isLoading, String loadingColor) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 15;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(view, "");
            if (loadingColor != null) {
                int i4 = ColorUtils + 11;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                if (!Intrinsics.areEqual(isLoading, Boolean.TRUE)) {
                    if (!Intrinsics.areEqual(isLoading, Boolean.FALSE)) {
                        return;
                    }
                    view.IsEnabledMessageCompanion();
                } else {
                    int i6 = IsEnabledMessageCompanion + 69;
                    ColorUtils = i6 % 128;
                    if (i6 % 2 != 0) {
                        view.FlutterError(Color.parseColor(loadingColor));
                    } else {
                        view.FlutterError(Color.parseColor(loadingColor));
                        throw null;
                    }
                }
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @BindingAdapter(requireAll = true, value = {"showLoading", "loadingColor"})
    @JvmStatic
    public static final void showButtonLoading(XPButton xPButton, Boolean bool, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        INSTANCE.showButtonLoading(xPButton, bool, str);
        int i4 = ColorUtilsCompanion + 99;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @BindingAdapter(requireAll = false, value = {MessagingConstants.ContentCard.UIKeys.BUTTONS, "buttonCardActionListener", "buttonActionListener", "cardVo"})
    @JvmStatic
    public static final void setButtons(XPDynamicButtonsViewGroup xPDynamicButtonsViewGroup, List<ButtonVO> list, ActionCardControl actionCardControl, ButtonViewGroupControl buttonViewGroupControl, CardVO cardVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        INSTANCE.setButtons(xPDynamicButtonsViewGroup, list, actionCardControl, buttonViewGroupControl, cardVO);
        int i4 = ColorUtilsCompanion + 73;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: instrumented$0$addItems$-Ljava-util-List-Lbr-com-xp-dynamic-domain-ActionCardControl-Lbr-com-xp-dynamic-domain-ButtonViewGroupControl-Lbr-com-xp-dynamic-data-model-CardVO--V, reason: not valid java name */
    private static /* synthetic */ void m136x6c9d246d(CardVO cardVO, ButtonViewGroupControl buttonViewGroupControl, ButtonVO buttonVO, ActionCardControl actionCardControl, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                addItems$lambda$3$lambda$2(cardVO, buttonViewGroupControl, buttonVO, actionCardControl, view);
                Callback.onClick_exit();
                int i4 = 21 / 0;
            } else {
                addItems$lambda$3$lambda$2(cardVO, buttonViewGroupControl, buttonVO, actionCardControl, view);
                Callback.onClick_exit();
            }
            int i5 = FlutterError + 99;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$x-CHPXTb_uPG_AXqIrY9QAIjbJk, reason: not valid java name */
    public static /* synthetic */ void m135$r8$lambda$xCHPXTb_uPG_AXqIrY9QAIjbJk(CardVO cardVO, ButtonViewGroupControl buttonViewGroupControl, ButtonVO buttonVO, ActionCardControl actionCardControl, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        m136x6c9d246d(cardVO, buttonViewGroupControl, buttonVO, actionCardControl, view);
        int i4 = ColorUtilsCompanion + 59;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
