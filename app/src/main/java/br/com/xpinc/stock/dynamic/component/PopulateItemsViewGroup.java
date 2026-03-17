package br.com.xpinc.stock.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.BindingAdapter;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.dynamic.R;
import br.com.xpinc.stock.dynamic.data.model.FooterItemVO;
import br.com.xpinc.stock.dynamic.databinding.ViewFooterItemStockBinding;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/dynamic/component/PopulateItemsViewGroup;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lbr/com/xpinc/stock/dynamic/data/model/FooterItemVO;", "p0", "", "ColorUtils", "(Ljava/util/List;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PopulateItemsViewGroup extends LinearLayout {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopulateItemsViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        setOrientation(1);
        setGravity(8388611);
    }

    public final void ColorUtils(List<FooterItemVO> p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        removeAllViews();
        for (FooterItemVO footerItemVO : p0) {
            int i4 = ColorUtils + 77;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            ViewFooterItemStockBinding viewFooterItemStockBinding = (ViewFooterItemStockBinding) ContextExtensionKt.IsEnabledMessage(context, R.layout.ArtificialStackFrames, this, false);
            viewFooterItemStockBinding.IsEnabledMessageCompanion(footerItemVO);
            addView(viewFooterItemStockBinding.getRoot());
            int i6 = ColorUtils + 21;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/dynamic/component/PopulateItemsViewGroup$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/dynamic/component/PopulateItemsViewGroup;", "p0", "", "Lbr/com/xpinc/stock/dynamic/data/model/FooterItemVO;", "p1", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/dynamic/component/PopulateItemsViewGroup;Ljava/util/List;)V", "Landroid/widget/TextView;", "", "IsEnabledMessageCompanion", "(Landroid/widget/TextView;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        @BindingAdapter({FirebaseAnalytics.Param.ITEMS})
        @JvmStatic
        public static void IsEnabledMessage(PopulateItemsViewGroup p0, List<FooterItemVO> p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 71;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                p0.ColorUtils(p1);
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                p0.ColorUtils(p1);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0025 A[PHI: r1
          0x0025: PHI (r1v6 java.lang.String) = (r1v5 java.lang.String), (r1v13 java.lang.String) binds: [B:8:0x0023, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
        @androidx.databinding.BindingAdapter({"textByColor"})
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void IsEnabledMessageCompanion(android.widget.TextView r3, java.lang.String r4) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.dynamic.component.PopulateItemsViewGroup.Companion.ColorUtilsCompanion
                int r1 = r1 + 73
                int r2 = r1 % 128
                br.com.xpinc.stock.dynamic.component.PopulateItemsViewGroup.Companion.FlutterError = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                if (r1 != 0) goto L1d
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
                r1 = r4
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                r2 = 51
                int r2 = r2 / 0
                if (r1 == 0) goto L3d
                goto L25
            L1d:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
                r1 = r4
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                if (r1 == 0) goto L3d
            L25:
                boolean r1 = kotlin.text.StringsKt.isBlank(r1)
                r1 = r1 ^ 1
                if (r1 == 0) goto L3d
                int r1 = br.com.xpinc.stock.dynamic.component.PopulateItemsViewGroup.Companion.ColorUtilsCompanion
                int r1 = r1 + 65
                int r2 = r1 % 128
                br.com.xpinc.stock.dynamic.component.PopulateItemsViewGroup.Companion.FlutterError = r2
                int r1 = r1 % r0
                int r4 = android.graphics.Color.parseColor(r4)
                r3.setTextColor(r4)
            L3d:
                int r3 = br.com.xpinc.stock.dynamic.component.PopulateItemsViewGroup.Companion.ColorUtilsCompanion
                int r3 = r3 + 37
                int r4 = r3 % 128
                br.com.xpinc.stock.dynamic.component.PopulateItemsViewGroup.Companion.FlutterError = r4
                int r3 = r3 % r0
                if (r3 == 0) goto L49
                return
            L49:
                r3 = 0
                r3.hashCode()
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.dynamic.component.PopulateItemsViewGroup.Companion.IsEnabledMessageCompanion(android.widget.TextView, java.lang.String):void");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @BindingAdapter({"textByColor"})
    @JvmStatic
    public static final void setTextColor(TextView textView, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessageCompanion(textView, str);
        if (i3 == 0) {
            int i4 = 47 / 0;
        }
    }

    @BindingAdapter({FirebaseAnalytics.Param.ITEMS})
    @JvmStatic
    public static final void setItems(PopulateItemsViewGroup populateItemsViewGroup, List<FooterItemVO> list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessage(populateItemsViewGroup, list);
        if (i3 == 0) {
            int i4 = 28 / 0;
        }
        int i5 = ColorUtils + 19;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 45;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 19 / 0;
        }
    }
}
