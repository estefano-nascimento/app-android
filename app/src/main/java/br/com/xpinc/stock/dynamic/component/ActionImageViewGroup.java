package br.com.xpinc.stock.dynamic.component;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.BindingAdapter;
import br.com.xpinc.stock.dynamic.R;
import br.com.xpinc.stock.dynamic.data.model.IconVO;
import br.com.xpinc.stock.dynamic.databinding.ViewImageRiskBinding;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/dynamic/component/ActionImageViewGroup;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lbr/com/xpinc/stock/dynamic/data/model/IconVO;", "p0", "", "ColorUtilsCompanion", "(Ljava/util/List;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ActionImageViewGroup extends LinearLayout {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionImageViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        setOrientation(0);
        setGravity(8388611);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12, types: [android.view.View, android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void ColorUtilsCompanion(List<IconVO> p0) {
        ?? imageView;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        removeAllViews();
        int dimension = (int) getResources().getDimension(R.dimen.IsEnabledMessage);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        int iColorUtils = (int) ContextExtensionKt.ColorUtils(context, R.attr.FlutterError);
        for (IconVO iconVO : p0) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimension, dimension);
            layoutParams.setMarginEnd(iColorUtils);
            if (!Intrinsics.areEqual(iconVO.getType(), "string")) {
                imageView = new ImageView(getContext());
                imageView.setLayoutParams(layoutParams);
                imageView.setImageResource(imageView.getResources().getIdentifier(iconVO.getIcon(), "drawable", imageView.getContext().getPackageName()));
            } else {
                int i4 = ColorUtilsCompanion + 39;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                ViewImageRiskBinding viewImageRiskBindingIsEnabledMessageCompanion = ViewImageRiskBinding.IsEnabledMessageCompanion(LayoutInflater.from(getContext()), this);
                setLayoutParams(layoutParams);
                viewImageRiskBindingIsEnabledMessageCompanion.IsEnabledMessage.getBackground().setColorFilter(Color.parseColor(iconVO.getColor()), PorterDuff.Mode.SRC_ATOP);
                viewImageRiskBindingIsEnabledMessageCompanion.FlutterError.setText(iconVO.getIcon());
                ConstraintLayout constraintLayoutColorUtils = viewImageRiskBindingIsEnabledMessageCompanion.ColorUtils();
                Intrinsics.checkNotNull(constraintLayoutColorUtils);
                imageView = constraintLayoutColorUtils;
            }
            addView((View) imageView);
            int i6 = IsEnabledMessage + 29;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/dynamic/component/ActionImageViewGroup$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/dynamic/component/ActionImageViewGroup;", "p0", "", "Lbr/com/xpinc/stock/dynamic/data/model/IconVO;", "p1", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/dynamic/component/ActionImageViewGroup;Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
        
            if ((r4 % 2) != 0) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        
            r4 = 24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
        
            r3.setVisibility(r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
        
            r4 = 8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
        
            r3.ColorUtilsCompanion(r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x001e, code lost:
        
            if (r4.isEmpty() != false) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
        
            if (r4.isEmpty() != false) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
        
            r4 = br.com.xpinc.stock.dynamic.component.ActionImageViewGroup.Companion.IsEnabledMessage + 51;
            br.com.xpinc.stock.dynamic.component.ActionImageViewGroup.Companion.IsEnabledMessageCompanion = r4 % 128;
         */
        @androidx.databinding.BindingAdapter({"images"})
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void IsEnabledMessageCompanion(br.com.xpinc.stock.dynamic.component.ActionImageViewGroup r3, java.util.List<br.com.xpinc.stock.dynamic.data.model.IconVO> r4) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.dynamic.component.ActionImageViewGroup.Companion.IsEnabledMessage
                int r1 = r1 + 29
                int r2 = r1 % 128
                br.com.xpinc.stock.dynamic.component.ActionImageViewGroup.Companion.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                if (r1 != 0) goto L21
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
                boolean r1 = r4.isEmpty()
                r2 = 60
                int r2 = r2 / 0
                if (r1 == 0) goto L41
                goto L2d
            L21:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
                boolean r1 = r4.isEmpty()
                if (r1 == 0) goto L41
            L2d:
                int r4 = br.com.xpinc.stock.dynamic.component.ActionImageViewGroup.Companion.IsEnabledMessage
                int r4 = r4 + 51
                int r1 = r4 % 128
                br.com.xpinc.stock.dynamic.component.ActionImageViewGroup.Companion.IsEnabledMessageCompanion = r1
                int r4 = r4 % r0
                if (r4 != 0) goto L3e
                r4 = 24
            L3a:
                r3.setVisibility(r4)
                return
            L3e:
                r4 = 8
                goto L3a
            L41:
                r3.ColorUtilsCompanion(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.dynamic.component.ActionImageViewGroup.Companion.IsEnabledMessageCompanion(br.com.xpinc.stock.dynamic.component.ActionImageViewGroup, java.util.List):void");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @BindingAdapter({"images"})
    @JvmStatic
    public static final void setImages(ActionImageViewGroup actionImageViewGroup, List<IconVO> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Companion.IsEnabledMessageCompanion(actionImageViewGroup, list);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 115;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
