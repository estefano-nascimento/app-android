package br.com.xpinc.stock.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.BindingAdapter;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.dynamic.data.model.ButtonVO;
import br.com.xpinc.stock.dynamic.data.model.CardVO;
import br.com.xpinc.stock.dynamic.domain.ActionCardControl;
import br.com.xpinc.stock.dynamic.domain.ButtonViewGroupControl;
import br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.dynatrace.android.callback.Callback;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u0012\u001a\u00020\u00112\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/dynamic/component/XPDynamicButtonsViewGroupStock;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lbr/com/xpinc/stock/dynamic/data/model/ButtonVO;", "p0", "Lbr/com/xpinc/stock/dynamic/domain/ActionCardControl;", "p1", "Lbr/com/xpinc/stock/dynamic/domain/ButtonViewGroupControl;", "p2", "Lbr/com/xpinc/stock/dynamic/data/model/CardVO;", "p3", "", "IsEnabledMessage", "(Ljava/util/List;Lbr/com/xpinc/stock/dynamic/domain/ActionCardControl;Lbr/com/xpinc/stock/dynamic/domain/ButtonViewGroupControl;Lbr/com/xpinc/stock/dynamic/data/model/CardVO;)V", "Landroid/view/LayoutInflater;", "FlutterError", "Landroid/view/LayoutInflater;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Ljava/util/List;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicButtonsViewGroupStock extends LinearLayout {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApiCompanion = 1;
    private List<ButtonVO> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final LayoutInflater IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicButtonsViewGroupStock(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = CollectionsKt.emptyList();
        setOrientation(0);
        setGravity(8388613);
        this.IsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0141 A[PHI: r3 r4
      0x0141: PHI (r3v17 br.com.xpinc.stock.dynamic.databinding.ViewXpUnderlineButtonStockBinding) = 
      (r3v16 br.com.xpinc.stock.dynamic.databinding.ViewXpUnderlineButtonStockBinding)
      (r3v24 br.com.xpinc.stock.dynamic.databinding.ViewXpUnderlineButtonStockBinding)
     binds: [B:37:0x013f, B:34:0x0121] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r4v10 br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock) = 
      (r4v9 br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock)
      (r4v19 br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock)
     binds: [B:37:0x013f, B:34:0x0121] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x014a A[PHI: r3 r4
      0x014a: PHI (r3v21 br.com.xpinc.stock.dynamic.databinding.ViewXpUnderlineButtonStockBinding) = 
      (r3v16 br.com.xpinc.stock.dynamic.databinding.ViewXpUnderlineButtonStockBinding)
      (r3v24 br.com.xpinc.stock.dynamic.databinding.ViewXpUnderlineButtonStockBinding)
     binds: [B:37:0x013f, B:34:0x0121] A[DONT_GENERATE, DONT_INLINE]
      0x014a: PHI (r4v17 br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock) = 
      (r4v9 br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock)
      (r4v19 br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock)
     binds: [B:37:0x013f, B:34:0x0121] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(java.util.List<br.com.xpinc.stock.dynamic.data.model.ButtonVO> r10, final br.com.xpinc.stock.dynamic.domain.ActionCardControl r11, final br.com.xpinc.stock.dynamic.domain.ButtonViewGroupControl r12, final br.com.xpinc.stock.dynamic.data.model.CardVO r13) {
        /*
            Method dump skipped, instruction units count: 546
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.dynamic.component.XPDynamicButtonsViewGroupStock.IsEnabledMessage(java.util.List, br.com.xpinc.stock.dynamic.domain.ActionCardControl, br.com.xpinc.stock.dynamic.domain.ButtonViewGroupControl, br.com.xpinc.stock.dynamic.data.model.CardVO):void");
    }

    private static final void IsEnabledMessageCompanion(ButtonVO buttonVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(buttonVO, "");
        int i4 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 91 / 0;
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00122\b\u0010\b\u001a\u0004\u0018\u00010\u00132\b\u0010\n\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/stock/dynamic/component/XPDynamicButtonsViewGroupStock$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/dynamic/component/XPDynamicButtonsViewGroupStock;", "p0", "", "Lbr/com/xpinc/stock/dynamic/data/model/ButtonVO;", "p1", "Lbr/com/xpinc/stock/dynamic/domain/ActionCardControl;", "p2", "Lbr/com/xpinc/stock/dynamic/domain/ButtonViewGroupControl;", "p3", "Lbr/com/xpinc/stock/dynamic/data/model/CardVO;", "p4", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/dynamic/component/XPDynamicButtonsViewGroupStock;Ljava/util/List;Lbr/com/xpinc/stock/dynamic/domain/ActionCardControl;Lbr/com/xpinc/stock/dynamic/domain/ButtonViewGroupControl;Lbr/com/xpinc/stock/dynamic/data/model/CardVO;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPButtonStock;", "", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/XPButtonStock;Ljava/lang/Boolean;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        @BindingAdapter(requireAll = false, value = {MessagingConstants.ContentCard.UIKeys.BUTTONS, "buttonCardActionListener", "buttonActionListener", "cardVo"})
        @JvmStatic
        public static void IsEnabledMessage(XPDynamicButtonsViewGroupStock p0, List<ButtonVO> p1, ActionCardControl p2, ButtonViewGroupControl p3, CardVO p4) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 41;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i4 = ColorUtils + 81;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                if (!p1.isEmpty()) {
                    p0.setVisibility(0);
                    p0.IsEnabledMessage(p1, p2, p3, p4);
                    int i6 = ColorUtils + 89;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    return;
                }
            }
            p0.setVisibility(8);
            p0.removeAllViews();
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r4, java.lang.Boolean.TRUE) != false) goto L11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
        
            r3.ColorUtilsCompanion(android.graphics.Color.parseColor(r5));
            r3 = br.com.xpinc.stock.dynamic.component.XPDynamicButtonsViewGroupStock.Companion.ColorUtils + 29;
            br.com.xpinc.stock.dynamic.component.XPDynamicButtonsViewGroupStock.Companion.ColorUtilsCompanion = r3 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
        
            if ((r3 % 2) != 0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
        
            r3 = 59 / 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r4, java.lang.Boolean.FALSE) == false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
        
            r3.ColorUtils();
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x001f, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r4, java.lang.Boolean.TRUE) != false) goto L11;
         */
        @androidx.databinding.BindingAdapter(requireAll = true, value = {"showLoading", "loadingColor"})
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void ColorUtilsCompanion(br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock r3, java.lang.Boolean r4, java.lang.String r5) {
            /*
                r0 = 2
                int r1 = r0 % r0
                java.lang.String r1 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
                if (r5 == 0) goto L4c
                int r1 = br.com.xpinc.stock.dynamic.component.XPDynamicButtonsViewGroupStock.Companion.ColorUtilsCompanion
                int r1 = r1 + 109
                int r2 = r1 % 128
                br.com.xpinc.stock.dynamic.component.XPDynamicButtonsViewGroupStock.Companion.ColorUtils = r2
                int r1 = r1 % r0
                if (r1 == 0) goto L22
                java.lang.Boolean r1 = java.lang.Boolean.TRUE
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
                r2 = 54
                int r2 = r2 / 0
                if (r1 == 0) goto L41
                goto L2a
            L22:
                java.lang.Boolean r1 = java.lang.Boolean.TRUE
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
                if (r1 == 0) goto L41
            L2a:
                int r4 = android.graphics.Color.parseColor(r5)
                r3.ColorUtilsCompanion(r4)
                int r3 = br.com.xpinc.stock.dynamic.component.XPDynamicButtonsViewGroupStock.Companion.ColorUtils
                int r3 = r3 + 29
                int r4 = r3 % 128
                br.com.xpinc.stock.dynamic.component.XPDynamicButtonsViewGroupStock.Companion.ColorUtilsCompanion = r4
                int r3 = r3 % r0
                if (r3 != 0) goto L40
                r3 = 59
                int r3 = r3 / 0
            L40:
                return
            L41:
                java.lang.Boolean r5 = java.lang.Boolean.FALSE
                boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
                if (r4 == 0) goto L4c
                r3.ColorUtils()
            L4c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.dynamic.component.XPDynamicButtonsViewGroupStock.Companion.ColorUtilsCompanion(br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock, java.lang.Boolean, java.lang.String):void");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @BindingAdapter(requireAll = true, value = {"showLoading", "loadingColor"})
    @JvmStatic
    public static final void IsEnabledMessage(XPButtonStock xPButtonStock, Boolean bool, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtilsCompanion(xPButtonStock, bool, str);
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter(requireAll = false, value = {MessagingConstants.ContentCard.UIKeys.BUTTONS, "buttonCardActionListener", "buttonActionListener", "cardVo"})
    @JvmStatic
    public static final void setButtons(XPDynamicButtonsViewGroupStock xPDynamicButtonsViewGroupStock, List<ButtonVO> list, ActionCardControl actionCardControl, ButtonViewGroupControl buttonViewGroupControl, CardVO cardVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessage(xPDynamicButtonsViewGroupStock, list, actionCardControl, buttonViewGroupControl, cardVO);
        int i4 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void IsEnabledMessage(CardVO cardVO, ButtonViewGroupControl buttonViewGroupControl, ButtonVO buttonVO, ActionCardControl actionCardControl, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessageCompanion(buttonVO);
                Callback.onClick_exit();
                int i4 = 46 / 0;
            } else {
                IsEnabledMessageCompanion(buttonVO);
                Callback.onClick_exit();
            }
            int i5 = IsEnabledMessageCompanion + 21;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = WakelockPlusApiCompanion + 17;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void FlutterError(CardVO cardVO, ButtonViewGroupControl buttonViewGroupControl, ButtonVO buttonVO, ActionCardControl actionCardControl, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(cardVO, buttonViewGroupControl, buttonVO, actionCardControl, view);
        if (i3 != 0) {
            int i4 = 61 / 0;
        }
        int i5 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }
}
