package br.com.xpinc.stock.dynamic.component;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.BindingAdapter;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.commons.dynamiclink.domain.SelectedDynamicLinkEnvironmentImpl_Factory;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.dynamic.R;
import br.com.xpinc.stock.dynamic.data.model.ButtonVO;
import br.com.xpinc.stock.dynamic.data.model.CardVO;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicCardSwipeStockBinding;
import br.com.xpinc.stock.dynamic.domain.ActionCardControl;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.daimajia.swipe.SwipeLayout;
import com.dynatrace.android.callback.Callback;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\bR\u0017\u0010\u000f\u001a\u00020\n8\u0007¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/dynamic/component/XPDynamicCardStock;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "IsEnabledMessageCompanion", "()V", "onDetachedFromWindow", "Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicCardSwipeStockBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicCardSwipeStockBinding;", "FlutterError", "()Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicCardSwipeStockBinding;", "IsEnabledMessage", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicCardStock extends LinearLayout {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ViewDynamicCardSwipeStockBinding IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CompositeDisposable ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicCardStock(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDataBinding viewDataBindingIsEnabledMessage = ContextExtensionKt.IsEnabledMessage(context, R.layout.IsEnabledMessage, this, true);
        Intrinsics.checkNotNullExpressionValue(viewDataBindingIsEnabledMessage, "");
        ViewDynamicCardSwipeStockBinding viewDynamicCardSwipeStockBinding = (ViewDynamicCardSwipeStockBinding) viewDataBindingIsEnabledMessage;
        this.IsEnabledMessage = viewDynamicCardSwipeStockBinding;
        this.ColorUtils = new CompositeDisposable();
        viewDynamicCardSwipeStockBinding.WakelockPlusApiCodec.setDragEdges(new SwipeLayout.DragEdge[0]);
        viewDynamicCardSwipeStockBinding.WakelockPlusApiCodec.setSwipeEnabled(false);
    }

    private static final Unit IsEnabledMessageCompanion(XPDynamicCardStock xPDynamicCardStock) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xPDynamicCardStock, "");
            xPDynamicCardStock.IsEnabledMessage.WakelockPlusApiCodec.ToggleMessageCompanion();
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPDynamicCardStock, "");
        xPDynamicCardStock.IsEnabledMessage.WakelockPlusApiCodec.ToggleMessageCompanion();
        Unit unit2 = Unit.INSTANCE;
        int i3 = ColorUtils + 27;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        this.ColorUtils.ColorUtilsCompanion(KotlinExtensionsKt.FlutterError(this, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, new Function0() { // from class: br.com.xpinc.stock.dynamic.component.XPDynamicCardStock$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 19;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = XPDynamicCardStock.IsEnabledMessage(this.IsEnabledMessage);
                int i5 = ColorUtilsCompanion + 83;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }));
        this.ColorUtils.ColorUtilsCompanion(KotlinExtensionsKt.FlutterError(this, 4000L, new Function0() { // from class: br.com.xpinc.stock.dynamic.component.XPDynamicCardStock$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 55;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = XPDynamicCardStock.ColorUtils(this.IsEnabledMessageCompanion);
                int i5 = ColorUtils + 73;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        }));
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(XPDynamicCardStock xPDynamicCardStock) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicCardStock, "");
        xPDynamicCardStock.IsEnabledMessage.WakelockPlusApiCodec.ColorUtils();
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            super.onDetachedFromWindow();
            this.ColorUtils.dispose();
            int i3 = 40 / 0;
        } else {
            super.onDetachedFromWindow();
            this.ColorUtils.dispose();
        }
        int i4 = ColorUtils + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0010J!\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/dynamic/component/XPDynamicCardStock$Companion;", "", "<init>", "()V", "Lcom/daimajia/swipe/SwipeLayout;", "p0", "Lbr/com/xpinc/stock/dynamic/domain/ActionCardControl;", "p1", "Lbr/com/xpinc/stock/dynamic/data/model/CardVO;", "p2", "", "IsEnabledMessageCompanion", "(Lcom/daimajia/swipe/SwipeLayout;Lbr/com/xpinc/stock/dynamic/domain/ActionCardControl;Lbr/com/xpinc/stock/dynamic/data/model/CardVO;)V", "Landroid/widget/TextView;", "", "FlutterError", "(Landroid/widget/TextView;Ljava/lang/String;)V", "IsEnabledMessage", "Landroid/view/View;", "ColorUtilsCompanion", "(Landroid/view/View;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
            int i7 = ~((~i5) | i3);
            int i8 = ~((~i6) | i3);
            int i9 = i7 | i8;
            int i10 = i8 | (~((~i3) | i5)) | i7;
            int i11 = i3 + i5 + i2 + ((-1814252664) * i) + (2073254503 * i4);
            int i12 = i11 * i11;
            int i13 = ((-223937157) * i3) + 1943797760 + (1745420935 * i5) + (i9 * 1162804602) + (1162804602 * i7) + ((-1162804602) * i10) + ((-1386741760) * i2) + ((-1631584256) * i) + ((-1368915968) * i4) + ((-1053032448) * i12);
            int i14 = (i3 * (-1919122223)) + 1408767311 + (i5 * (-1919121035)) + (i9 * (-594)) + (i7 * (-594)) + (i10 * 594) + (i2 * (-1919121629)) + (i * (-390511720)) + (i4 * 1804971285) + (i12 * 255066112);
            return i13 + ((i14 * i14) * 379846656) != 1 ? IsEnabledMessage(objArr) : FlutterError(objArr);
        }

        private Companion() {
        }

        private static final void ColorUtils(CardVO cardVO, ButtonVO buttonVO) {
            int i = 2 % 2;
            int i2 = ColorUtils + 31;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(cardVO, "");
            Intrinsics.checkNotNullParameter(buttonVO, "");
            int i4 = ColorUtils + 107;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 60 / 0;
            }
        }

        private static final void IsEnabledMessage(CardVO cardVO, ButtonVO buttonVO) {
            int i = 2 % 2;
            int i2 = FlutterError + 77;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(cardVO, "");
                Intrinsics.checkNotNullParameter(buttonVO, "");
            } else {
                Intrinsics.checkNotNullParameter(cardVO, "");
                Intrinsics.checkNotNullParameter(buttonVO, "");
                int i3 = 14 / 0;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:74:0x00cb, code lost:
        
            if (r9.isEmpty() == false) goto L78;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x00d2, code lost:
        
            if (r9.isEmpty() != true) goto L78;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x00d4, code lost:
        
            r8.setDragEdges(com.daimajia.swipe.SwipeLayout.DragEdge.Left, com.daimajia.swipe.SwipeLayout.DragEdge.Right);
            r8.setSwipeEnabled(true);
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x00e4, code lost:
        
            return;
         */
        @androidx.databinding.BindingAdapter(requireAll = true, value = {"actionCardControl", "cardVo"})
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void IsEnabledMessageCompanion(com.daimajia.swipe.SwipeLayout r8, final br.com.xpinc.stock.dynamic.domain.ActionCardControl r9, final br.com.xpinc.stock.dynamic.data.model.CardVO r10) {
            /*
                Method dump skipped, instruction units count: 309
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.dynamic.component.XPDynamicCardStock.Companion.IsEnabledMessageCompanion(com.daimajia.swipe.SwipeLayout, br.com.xpinc.stock.dynamic.domain.ActionCardControl, br.com.xpinc.stock.dynamic.data.model.CardVO):void");
        }

        @BindingAdapter({"textViewHeader"})
        @JvmStatic
        public static void FlutterError(TextView p0, String p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 45;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                StringsKt.isBlank(p1);
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            String str = p1;
            if (StringsKt.isBlank(str)) {
                p0.setVisibility(8);
                return;
            }
            p0.setVisibility(0);
            p0.setText(str);
            int i3 = ColorUtils + 31;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }

        @BindingAdapter({"textViewFooter"})
        @JvmStatic
        public static void IsEnabledMessage(TextView p0, String p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 29;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                StringsKt.isBlank(p1);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            String str = p1;
            if (!StringsKt.isBlank(str)) {
                p0.setVisibility(0);
                p0.setText(str);
            } else {
                int i3 = ColorUtils + 89;
                FlutterError = i3 % 128;
                p0.setVisibility(i3 % 2 == 0 ? 83 : 8);
            }
        }

        private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
            View view = (View) objArr[0];
            String str = (String) objArr[1];
            int i = 2 % 2;
            int i2 = ColorUtils + 109;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(view, "");
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                KotlinExtensionsKt.IsEnabledMessageCompanion(view);
                int i4 = FlutterError + 27;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 29 / 0;
                }
                return null;
            }
            int i6 = FlutterError + 9;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            KotlinExtensionsKt.ColorUtilsCompanion(view);
            if (i7 != 0) {
                int i8 = 10 / 0;
            }
            return null;
        }

        private static /* synthetic */ Object FlutterError(Object[] objArr) {
            ActionCardControl actionCardControl = (ActionCardControl) objArr[0];
            CardVO cardVO = (CardVO) objArr[1];
            ButtonVO buttonVO = (ButtonVO) objArr[2];
            View view = (View) objArr[3];
            int i = 2 % 2;
            int i2 = ColorUtils + 57;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            ColorUtils(actionCardControl, cardVO, buttonVO, view);
            if (i3 != 0) {
                return null;
            }
            throw null;
        }

        @BindingAdapter({"showFavoriteContent"})
        @JvmStatic
        public static void ColorUtilsCompanion(View p0, String p1) {
            int iIsEnabledMessage = SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage();
            FlutterError(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 948100263, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), new Object[]{p0, p1}, -948100263, iIsEnabledMessage);
        }

        /* JADX WARN: Finally extract failed */
        private static /* synthetic */ void ColorUtils(ActionCardControl actionCardControl, CardVO cardVO, ButtonVO buttonVO, View view) {
            int i = 2 % 2;
            int i2 = FlutterError + 41;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                if (i3 != 0) {
                    IsEnabledMessage(cardVO, buttonVO);
                    Callback.onClick_exit();
                    throw null;
                }
                IsEnabledMessage(cardVO, buttonVO);
                Callback.onClick_exit();
                int i4 = ColorUtils + 47;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 69 / 0;
                }
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        private static /* synthetic */ void ColorUtilsCompanion(ActionCardControl actionCardControl, CardVO cardVO, ButtonVO buttonVO, View view) {
            int i = 2 % 2;
            int i2 = ColorUtils + 13;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                if (i3 == 0) {
                    ColorUtils(cardVO, buttonVO);
                    Callback.onClick_exit();
                    int i4 = 45 / 0;
                } else {
                    ColorUtils(cardVO, buttonVO);
                    Callback.onClick_exit();
                }
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void IsEnabledMessageCompanion(ActionCardControl actionCardControl, CardVO cardVO, ButtonVO buttonVO, View view) {
            int iIsEnabledMessage = SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage();
            FlutterError(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -1221084255, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), new Object[]{actionCardControl, cardVO, buttonVO, view}, 1221084256, iIsEnabledMessage);
        }

        public static /* synthetic */ void FlutterError(ActionCardControl actionCardControl, CardVO cardVO, ButtonVO buttonVO, View view) {
            int i = 2 % 2;
            int i2 = ColorUtils + 67;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            ColorUtilsCompanion(actionCardControl, cardVO, buttonVO, view);
            int i4 = ColorUtils + 111;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 57 / 0;
            }
        }
    }

    public final ViewDynamicCardSwipeStockBinding FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicCardSwipeStockBinding viewDynamicCardSwipeStockBinding = this.IsEnabledMessage;
        if (i3 == 0) {
            int i4 = 93 / 0;
        }
        return viewDynamicCardSwipeStockBinding;
    }

    @BindingAdapter({"showFavoriteContent"})
    @JvmStatic
    public static final void ColorUtilsCompanion(View view, String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage();
        Companion.FlutterError(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 948100263, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), new Object[]{view, str}, -948100263, iIsEnabledMessage);
        int i4 = ColorUtils + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @BindingAdapter({"textViewHeader"})
    @JvmStatic
    public static final void setTextViewHeader(TextView textView, String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(textView, str);
        if (i3 == 0) {
            int i4 = 33 / 0;
        }
    }

    @BindingAdapter({"textViewFooter"})
    @JvmStatic
    public static final void setTextViewFooter(TextView textView, String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessage(textView, str);
        if (i3 == 0) {
            int i4 = 4 / 0;
        }
    }

    @BindingAdapter(requireAll = true, value = {"actionCardControl", "cardVo"})
    @JvmStatic
    public static final void setActions(SwipeLayout swipeLayout, ActionCardControl actionCardControl, CardVO cardVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessageCompanion(swipeLayout, actionCardControl, cardVO);
        int i4 = ColorUtils + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    static {
        int i = Messages_gKt + 3;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 8 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(XPDynamicCardStock xPDynamicCardStock) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(xPDynamicCardStock);
        int i4 = IsEnabledMessage + 121;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(XPDynamicCardStock xPDynamicCardStock) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(xPDynamicCardStock);
        if (i3 == 0) {
            int i4 = 59 / 0;
        }
        return unitColorUtilsCompanion;
    }
}
