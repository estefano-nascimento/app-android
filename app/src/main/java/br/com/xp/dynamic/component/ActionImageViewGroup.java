package br.com.xp.dynamic.component;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.BindingAdapter;
import androidx.fragment.app.FragmentManager;
import br.com.xp.components.XPTooltipView;
import br.com.xp.components.XPTooltipViewKt;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.IconVO;
import br.com.xp.dynamic.data.model.TooltipVO;
import br.com.xp.dynamic.databinding.ViewImageRiskBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import com.appsamurai.storyly.storylypresenter.storylylayer.x;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xp/dynamic/component/ActionImageViewGroup;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lbr/com/xp/dynamic/data/model/IconVO;", "images", "", "addImages", "(Ljava/util/List;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ActionImageViewGroup extends LinearLayout {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    public static final String STRING_TYPE = "string";

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ActionImageViewGroup(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion + 49;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 117;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionImageViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        setOrientation(0);
        setGravity(8388611);
    }

    private static final Unit addImages$lambda$7$lambda$6$lambda$5$lambda$4(TooltipVO tooltipVO, View view, XPTooltipView xPTooltipView) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tooltipVO, "");
        Intrinsics.checkNotNullParameter(xPTooltipView, "");
        XPTooltipView.FlutterError(-877479785, x.b.ColorUtilsCompanion(), 877479785, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), new Object[]{xPTooltipView, tooltipVO.getText()}, x.b.ColorUtilsCompanion());
        Intrinsics.checkNotNull(view);
        xPTooltipView.FlutterError(KotlinExtensionsKt.IsEnabledMessageCompanion(view).centerX(), KotlinExtensionsKt.IsEnabledMessageCompanion(view).top);
        XPTooltipView.FlutterError(118865505, x.b.ColorUtilsCompanion(), -118865504, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), new Object[]{xPTooltipView, Integer.valueOf(view.getRootView().getMeasuredHeight())}, x.b.ColorUtilsCompanion());
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 97;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void addImages$lambda$7$lambda$6(IconVO iconVO, FragmentManager fragmentManager, final View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iconVO, "");
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        final TooltipVO tooltip = iconVO.getTooltip();
        if (tooltip != null) {
            XPTooltipView.FlutterError(-545947890, x.b.ColorUtilsCompanion(), 545947892, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), new Object[]{XPTooltipViewKt.ColorUtils(new Function1() { // from class: br.com.xp.dynamic.component.ActionImageViewGroup$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 21;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unit$r8$lambda$tFwpDml8TSOigt6jsXMdDhmiPVI = ActionImageViewGroup.$r8$lambda$tFwpDml8TSOigt6jsXMdDhmiPVI(tooltip, view, (XPTooltipView) obj);
                    int i7 = ColorUtilsCompanion + 65;
                    FlutterError = i7 % 128;
                    if (i7 % 2 == 0) {
                        return unit$r8$lambda$tFwpDml8TSOigt6jsXMdDhmiPVI;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            }), fragmentManager}, x.b.ColorUtilsCompanion());
            int i4 = IsEnabledMessageCompanion + 25;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void addImages(List<IconVO> images) {
        ImageView imageViewFlutterError;
        final FragmentManager supportFragmentManager;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(images, "");
        removeAllViews();
        int dimension = (int) getResources().getDimension(R.dimen.FlutterError);
        int dimension2 = (int) getResources().getDimension(R.dimen.ColorUtilsCompanion);
        ViewImageRiskBinding viewImageRiskBindingIsEnabledMessage = ViewImageRiskBinding.IsEnabledMessage(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(viewImageRiskBindingIsEnabledMessage, "");
        for (final IconVO iconVO : images) {
            if (Intrinsics.areEqual(iconVO.getType(), "string")) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                imageViewFlutterError = ContextExtensionKt.FlutterError(context, R.layout.MediaBrowserCompatMediaBrowserImpl, this, false);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, dimension);
                layoutParams.setMarginEnd(dimension2);
                imageViewFlutterError.setLayoutParams(layoutParams);
                viewImageRiskBindingIsEnabledMessage.IsEnabledMessageCompanion.getBackground().setColorFilter(Color.parseColor(iconVO.getColor()), PorterDuff.Mode.SRC_ATOP);
                viewImageRiskBindingIsEnabledMessage.ColorUtilsCompanion.setText(iconVO.getIcon());
                int i2 = FlutterError + 29;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
            } else {
                ImageView imageView = new ImageView(getContext());
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dimension, dimension);
                layoutParams2.setMarginEnd(dimension2);
                imageView.setLayoutParams(layoutParams2);
                imageView.setImageResource(imageView.getResources().getIdentifier(iconVO.getIcon(), "drawable", imageView.getContext().getPackageName()));
                imageViewFlutterError = imageView;
            }
            if (getContext() instanceof ContextThemeWrapper) {
                int i4 = IsEnabledMessageCompanion + 33;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                Context context2 = getContext();
                Intrinsics.checkNotNull(context2, "");
                Context baseContext = ((ContextThemeWrapper) context2).getBaseContext();
                Intrinsics.checkNotNull(baseContext, "");
                supportFragmentManager = ((AppCompatActivity) baseContext).getSupportFragmentManager();
            } else {
                Context context3 = getContext();
                Intrinsics.checkNotNull(context3, "");
                supportFragmentManager = ((AppCompatActivity) context3).getSupportFragmentManager();
            }
            Intrinsics.checkNotNull(supportFragmentManager);
            imageViewFlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.component.ActionImageViewGroup$$ExternalSyntheticLambda1
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6 = 2 % 2;
                    int i7 = IsEnabledMessageCompanion + 119;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                    ActionImageViewGroup.$r8$lambda$FVFGAyklaokxK2WUADdf7dYZLN0(iconVO, supportFragmentManager, view);
                    int i9 = IsEnabledMessage + 51;
                    IsEnabledMessageCompanion = i9 % 128;
                    int i10 = i9 % 2;
                }
            });
            addView(imageViewFlutterError);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xp/dynamic/component/ActionImageViewGroup$Companion;", "", "<init>", "()V", "Lbr/com/xp/dynamic/component/ActionImageViewGroup;", Promotion.ACTION_VIEW, "", "Lbr/com/xp/dynamic/data/model/IconVO;", "images", "", "setImages", "(Lbr/com/xp/dynamic/component/ActionImageViewGroup;Ljava/util/List;)V", "", "STRING_TYPE", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        @BindingAdapter({"images"})
        @JvmStatic
        public final void setImages(ActionImageViewGroup view, List<IconVO> images) {
            List<IconVO> list;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(view, "");
            if (images != null) {
                Object obj = null;
                if (!images.isEmpty()) {
                    list = images;
                } else {
                    int i2 = FlutterError + 69;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    list = null;
                }
                if (list != null) {
                    view.setVisibility(0);
                    view.addImages(images);
                    int i4 = FlutterError + 17;
                    ColorUtilsCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        return;
                    }
                    obj.hashCode();
                    throw null;
                }
            }
            view.setVisibility(8);
            view.removeAllViews();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @BindingAdapter({"images"})
    @JvmStatic
    public static final void setImages(ActionImageViewGroup actionImageViewGroup, List<IconVO> list) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        INSTANCE.setImages(actionImageViewGroup, list);
        int i4 = FlutterError + 87;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 94 / 0;
        }
    }

    /* JADX INFO: renamed from: instrumented$0$addImages$-Ljava-util-List--V, reason: not valid java name */
    private static /* synthetic */ void m131instrumented$0$addImages$LjavautilListV(IconVO iconVO, FragmentManager fragmentManager, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                addImages$lambda$7$lambda$6(iconVO, fragmentManager, view);
                Callback.onClick_exit();
                int i4 = 68 / 0;
            } else {
                addImages$lambda$7$lambda$6(iconVO, fragmentManager, view);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = IsEnabledMessage + 107;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$tFwpDml8TSOigt6jsXMdDhmiPVI(TooltipVO tooltipVO, View view, XPTooltipView xPTooltipView) {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitAddImages$lambda$7$lambda$6$lambda$5$lambda$4 = addImages$lambda$7$lambda$6$lambda$5$lambda$4(tooltipVO, view, xPTooltipView);
        int i4 = IsEnabledMessageCompanion + 13;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
        return unitAddImages$lambda$7$lambda$6$lambda$5$lambda$4;
    }

    public static /* synthetic */ void $r8$lambda$FVFGAyklaokxK2WUADdf7dYZLN0(IconVO iconVO, FragmentManager fragmentManager, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        m131instrumented$0$addImages$LjavautilListV(iconVO, fragmentManager, view);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
