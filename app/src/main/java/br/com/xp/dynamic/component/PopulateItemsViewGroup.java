package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.BindingAdapter;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.FooterItemVO;
import br.com.xp.dynamic.databinding.ViewFooterItemBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xp/dynamic/component/PopulateItemsViewGroup;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lbr/com/xp/dynamic/data/model/FooterItemVO;", FirebaseAnalytics.Param.ITEMS, "", "addItems", "(Ljava/util/List;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PopulateItemsViewGroup extends LinearLayout {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopulateItemsViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        setOrientation(1);
        setGravity(8388611);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PopulateItemsViewGroup(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage + 63;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 61;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final void addItems(List<FooterItemVO> items) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(items, "");
            removeAllViews();
            items.iterator();
            throw null;
        }
        Intrinsics.checkNotNullParameter(items, "");
        removeAllViews();
        for (FooterItemVO footerItemVO : items) {
            int i3 = IsEnabledMessage + 43;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            ViewFooterItemBinding viewFooterItemBinding = (ViewFooterItemBinding) ContextExtensionKt.IsEnabledMessageCompanion(context, R.layout.MediaBrowserCompatItemReceiver, this, false);
            viewFooterItemBinding.ColorUtils(footerItemVO);
            addView(viewFooterItemBinding.getRoot());
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xp/dynamic/component/PopulateItemsViewGroup$Companion;", "", "<init>", "()V", "Lbr/com/xp/dynamic/component/PopulateItemsViewGroup;", Promotion.ACTION_VIEW, "", "Lbr/com/xp/dynamic/data/model/FooterItemVO;", FirebaseAnalytics.Param.ITEMS, "", "setItems", "(Lbr/com/xp/dynamic/component/PopulateItemsViewGroup;Ljava/util/List;)V", "Landroid/widget/TextView;", "", "textColor", "setTextColor", "(Landroid/widget/TextView;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        @BindingAdapter({FirebaseAnalytics.Param.ITEMS})
        @JvmStatic
        public final void setItems(PopulateItemsViewGroup view, List<FooterItemVO> items) {
            int i = 2 % 2;
            int i2 = ColorUtils + 125;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(view, "");
            Intrinsics.checkNotNullParameter(items, "");
            view.addItems(items);
            int i4 = ColorUtils + 49;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0025 A[PHI: r1
          0x0025: PHI (r1v6 java.lang.String) = (r1v5 java.lang.String), (r1v10 java.lang.String) binds: [B:8:0x0023, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
        @androidx.databinding.BindingAdapter({"textByColor"})
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void setTextColor(android.widget.TextView r4, java.lang.String r5) {
            /*
                r3 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xp.dynamic.component.PopulateItemsViewGroup.Companion.ColorUtilsCompanion
                int r1 = r1 + 57
                int r2 = r1 % 128
                br.com.xp.dynamic.component.PopulateItemsViewGroup.Companion.ColorUtils = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                if (r1 == 0) goto L1d
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
                r1 = r5
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                r2 = 37
                int r2 = r2 / 0
                if (r1 == 0) goto L3e
                goto L25
            L1d:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
                r1 = r5
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                if (r1 == 0) goto L3e
            L25:
                boolean r1 = kotlin.text.StringsKt.isBlank(r1)
                r2 = 1
                r1 = r1 ^ r2
                if (r1 == r2) goto L2e
                goto L3e
            L2e:
                int r5 = android.graphics.Color.parseColor(r5)
                r4.setTextColor(r5)
                int r4 = br.com.xp.dynamic.component.PopulateItemsViewGroup.Companion.ColorUtils
                int r4 = r4 + 115
                int r5 = r4 % 128
                br.com.xp.dynamic.component.PopulateItemsViewGroup.Companion.ColorUtilsCompanion = r5
                int r4 = r4 % r0
            L3e:
                int r4 = br.com.xp.dynamic.component.PopulateItemsViewGroup.Companion.ColorUtils
                int r4 = r4 + 87
                int r5 = r4 % 128
                br.com.xp.dynamic.component.PopulateItemsViewGroup.Companion.ColorUtilsCompanion = r5
                int r4 = r4 % r0
                if (r4 == 0) goto L4a
                return
            L4a:
                r4 = 0
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.component.PopulateItemsViewGroup.Companion.setTextColor(android.widget.TextView, java.lang.String):void");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @BindingAdapter({"textByColor"})
    @JvmStatic
    public static final void setTextColor(TextView textView, String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        INSTANCE.setTextColor(textView, str);
        if (i3 != 0) {
            int i4 = 97 / 0;
        }
    }

    @BindingAdapter({FirebaseAnalytics.Param.ITEMS})
    @JvmStatic
    public static final void setItems(PopulateItemsViewGroup populateItemsViewGroup, List<FooterItemVO> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        INSTANCE.setItems(populateItemsViewGroup, list);
        if (i3 == 0) {
            throw null;
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
