package br.com.xpinc.mobile.soma.sliders;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.recyclerview.widget.RecyclerView;
import br.com.topaz.heartbeat.sensors.a;
import br.com.xpinc.mobile.soma.sliders.PresentationVO;
import br.com.xpinc.mobile.soma.sliders.SomaXpPresentationAdapter;
import br.com.xpinc.mobile.soma.sliders.databinding.ViewSomaXpPresentationAdapterBinding;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ#\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\t\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0011\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R0\u0010\u0011\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\b0\u00178\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u0014\u0010\u001a\"\u0004\b\u0016\u0010\u001bR\"\u0010\t\u001a\u00020\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0011\u0010\u001d"}, d2 = {"Lbr/com/xpinc/mobile/soma/sliders/SomaXpPresentationAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/mobile/soma/sliders/SomaXpPresentationAdapter$ViewHolder;", "<init>", "()V", "", "Lbr/com/xpinc/mobile/soma/sliders/PresentationVO;", "p0", "", "FlutterError", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "", "p1", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/mobile/soma/sliders/SomaXpPresentationAdapter$ViewHolder;", "getItemCount", "()I", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/soma/sliders/SomaXpPresentationAdapter$ViewHolder;I)V", "", "ColorUtils", "Ljava/util/List;", "IsEnabledMessage", "Lkotlin/Function1;", "", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "I", "(I)V", "ViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpPresentationAdapter extends RecyclerView.Adapter<ViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<PresentationVO> IsEnabledMessage = new ArrayList();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Function1<Object, Unit> IsEnabledMessageCompanion = new Function1() { // from class: br.com.xpinc.mobile.soma.sliders.SomaXpPresentationAdapter$$ExternalSyntheticLambda0
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            int i = 2 % 2;
            int i2 = ColorUtils + 123;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int iIsEnabledMessageCompanion = a.IsEnabledMessageCompanion();
                return (Unit) SomaXpPresentationAdapter.IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, 1931543390, a.IsEnabledMessageCompanion(), -1931543389, new Object[0]);
            }
            int iIsEnabledMessageCompanion2 = a.IsEnabledMessageCompanion();
            int i3 = 58 / 0;
            return (Unit) SomaXpPresentationAdapter.IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion2, 1931543390, a.IsEnabledMessageCompanion(), -1931543389, new Object[0]);
        }
    };

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int FlutterError = -1;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i4;
        int i8 = ~(i7 | i6);
        int i9 = (~(i7 | i3)) | i8 | (~(i6 | i3));
        int i10 = (~(i7 | (~i3))) | i8;
        int i11 = (~(i3 | i4)) | (~((~i6) | i4));
        int i12 = i4 + i6 + i + (929125522 * i2) + (1849324972 * i5);
        int i13 = i12 * i12;
        int i14 = (1419820811 * i4) + 1146290176 + ((-1462591364) * i6) + (i9 * 470851707) + (470851707 * i10) + ((-470851707) * i11) + ((-1933443072) * i) + ((-291241984) * i2) + (1012400128 * i5) + ((-1810169856) * i13);
        int i15 = ((i4 * (-2058557531)) - 518432259) + (i6 * (-2058559676)) + (i9 * (-715)) + (i10 * (-715)) + (i11 * 715) + (i * (-2058558961)) + (i2 * 548722830) + (i5 * 1549712660) + (i13 * (-2087387136));
        if (i14 + (i15 * i15 * (-343605248)) == 1) {
            return IsEnabledMessage(objArr);
        }
        SomaXpPresentationAdapter somaXpPresentationAdapter = (SomaXpPresentationAdapter) objArr[0];
        ViewGroup viewGroup = (ViewGroup) objArr[1];
        ((Number) objArr[2]).intValue();
        int i16 = 2 % 2;
        int i17 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i17 % 128;
        int i18 = i17 % 2;
        ViewHolder viewHolderFlutterError = somaXpPresentationAdapter.FlutterError(viewGroup);
        int i19 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i19 % 128;
        int i20 = i19 % 2;
        return viewHolderFlutterError;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion((ViewHolder) viewHolder, i);
        if (i4 == 0) {
            int i5 = 83 / 0;
        }
        int i6 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void FlutterError(List<PresentationVO> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.clear();
        this.IsEnabledMessage.addAll(p0);
        notifyDataSetChanged();
        int i4 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private ViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "");
        ViewHolder viewHolder = new ViewHolder(this, viewInflate);
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return viewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int size = this.IsEnabledMessage.size();
        int i4 = ColorUtilsCompanion + 39;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 67 / 0;
        }
        return size;
    }

    private void IsEnabledMessageCompanion(ViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Object[] objArr = {p0, this.IsEnabledMessage.get(p1)};
            int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
            ViewHolder.ColorUtilsCompanion(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), objArr, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -1903834004, 1903834005, iIsEnabledMessageCompanion);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Object[] objArr2 = {p0, this.IsEnabledMessage.get(p1)};
        int iIsEnabledMessageCompanion2 = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        ViewHolder.ColorUtilsCompanion(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), objArr2, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -1903834004, 1903834005, iIsEnabledMessageCompanion2);
        int i3 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J0\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0012H\u0002J\u0018\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002¨\u0006\u0015"}, d2 = {"Lbr/com/xpinc/mobile/soma/sliders/SomaXpPresentationAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lbr/com/xpinc/mobile/soma/sliders/SomaXpPresentationAdapter;Landroid/view/View;)V", "bind", "", "vo", "Lbr/com/xpinc/mobile/soma/sliders/PresentationVO;", "alignImageToBottom", "contraintLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "image", "Landroid/widget/ImageView;", "alignImageToBottomParent", "alignImageToCenter", "applyMargin", "Lkotlin/Function1;", "Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;", "alignImageToCenterNoMargin", "sliders_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        final /* synthetic */ SomaXpPresentationAdapter IsEnabledMessage;

        public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
            int i7 = ~i4;
            int i8 = ~i5;
            int i9 = (~(i8 | i6)) | i7;
            int i10 = (~(i7 | (~i6) | i5)) | (~(i8 | i7 | i6));
            int i11 = (~(i6 | i5)) | (~(i4 | i5));
            int i12 = i4 + i5 + i3 + ((-1520811122) * i2) + (1880343047 * i);
            int i13 = i12 * i12;
            int i14 = (((-88056299) * i4) - 1254686720) + (875799021 * i5) + ((-481927660) * i9) + (i10 * 481927660) + (481927660 * i11) + (393871360 * i3) + ((-206831616) * i2) + (408289280 * i) + ((-683737088) * i13);
            int i15 = ((i4 * (-660833811)) - 1995073173) + (i5 * (-660833531)) + (i9 * (-140)) + (i10 * 140) + (i11 * 140) + (i3 * (-660833671)) + (i2 * 644061726) + (i * (-2012083377)) + (i13 * (-1027145728));
            return i14 + ((i15 * i15) * 814809088) != 1 ? ColorUtils(objArr) : IsEnabledMessage(objArr);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(SomaXpPresentationAdapter somaXpPresentationAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "");
            this.IsEnabledMessage = somaXpPresentationAdapter;
        }

        private static final void IsEnabledMessageCompanion(SomaXpPresentationAdapter somaXpPresentationAdapter, PresentationVO presentationVO) {
            int i = 2 % 2;
            int i2 = ColorUtils + 77;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(somaXpPresentationAdapter, "");
            Intrinsics.checkNotNullParameter(presentationVO, "");
            somaXpPresentationAdapter.ColorUtils().invoke(presentationVO.getButtonAction());
            int i4 = ColorUtils + 111;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }

        private static void IsEnabledMessageCompanion(ConstraintLayout constraintLayout, ImageView imageView) {
            int i = 2 % 2;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.ColorUtils(constraintLayout);
            constraintSet.FlutterError(R.id.Messages_gKt, 4, R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 3);
            constraintSet.IsEnabledMessageCompanion(constraintLayout);
            layoutParams2.MediaBrowserCompat = 1.0f;
            layoutParams2.bottomMargin = 0;
            int i2 = FlutterError + 3;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        }

        private static void FlutterError(ConstraintLayout constraintLayout, ImageView imageView) {
            int i = 2 % 2;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.ColorUtils(constraintLayout);
            constraintSet.FlutterError(R.id.Messages_gKt, 4, 0, 4);
            constraintSet.IsEnabledMessageCompanion(constraintLayout);
            layoutParams2.MediaBrowserCompat = 1.0f;
            layoutParams2.bottomMargin = 0;
            int i2 = FlutterError + 17;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        }

        private static /* synthetic */ Object ColorUtils(Object[] objArr) {
            ViewHolder viewHolder = (ViewHolder) objArr[0];
            ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
            ImageView imageView = (ImageView) objArr[2];
            int i = 2 % 2;
            int i2 = ColorUtils + 113;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            viewHolder.IsEnabledMessage(constraintLayout, imageView, (Function1<? super ConstraintLayout.LayoutParams, Unit>) null);
            int i4 = FlutterError + 73;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 8 / 0;
            }
            return null;
        }

        private final void IsEnabledMessage(ConstraintLayout constraintLayout, ImageView imageView, Function1<? super ConstraintLayout.LayoutParams, Unit> function1) {
            int i = 2 % 2;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.ColorUtils(constraintLayout);
            constraintSet.FlutterError(R.id.Messages_gKt, 4, R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 3);
            constraintSet.IsEnabledMessageCompanion(constraintLayout);
            layoutParams2.MediaBrowserCompat = 1.0f;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            layoutParams2.bottomMargin = (int) ContextExtensionKt.ColorUtils(context, R.attr.ColorUtilsCompanion);
            if (function1 != null) {
                int i2 = FlutterError + 107;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                function1.invoke(layoutParams2);
                if (i3 != 0) {
                    int i4 = 95 / 0;
                }
                int i5 = ColorUtils + 85;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 4 / 2;
                }
            }
        }

        private final void ColorUtilsCompanion(ConstraintLayout constraintLayout, ImageView imageView) {
            int i = 2 % 2;
            IsEnabledMessage(constraintLayout, imageView, new Function1() { // from class: br.com.xpinc.mobile.soma.sliders.SomaXpPresentationAdapter$ViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 101;
                    IsEnabledMessageCompanion = i3 % 128;
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) obj;
                    if (i3 % 2 == 0) {
                        return SomaXpPresentationAdapter.ViewHolder.IsEnabledMessageCompanion(layoutParams);
                    }
                    SomaXpPresentationAdapter.ViewHolder.IsEnabledMessageCompanion(layoutParams);
                    throw null;
                }
            });
            int i2 = FlutterError + 51;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 7 / 0;
            }
        }

        private static final Unit FlutterError(ConstraintLayout.LayoutParams layoutParams) {
            int i = 2 % 2;
            int i2 = FlutterError + 31;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(layoutParams, "");
                layoutParams.leftMargin = 0;
            } else {
                Intrinsics.checkNotNullParameter(layoutParams, "");
                layoutParams.leftMargin = 0;
            }
            layoutParams.rightMargin = 0;
            Unit unit = Unit.INSTANCE;
            int i3 = ColorUtils + 65;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return unit;
        }

        private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
            ViewHolder viewHolder = (ViewHolder) objArr[0];
            final PresentationVO presentationVO = (PresentationVO) objArr[1];
            int i = 2 % 2;
            int i2 = FlutterError + 125;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(presentationVO, "");
            ViewSomaXpPresentationAdapterBinding viewSomaXpPresentationAdapterBindingIsEnabledMessage = ViewSomaXpPresentationAdapterBinding.IsEnabledMessage(viewHolder.itemView);
            Intrinsics.checkNotNullExpressionValue(viewSomaXpPresentationAdapterBindingIsEnabledMessage, "");
            final SomaXpPresentationAdapter somaXpPresentationAdapter = viewHolder.IsEnabledMessage;
            viewSomaXpPresentationAdapterBindingIsEnabledMessage.ToggleMessage.setText(presentationVO.getTitle());
            viewSomaXpPresentationAdapterBindingIsEnabledMessage.IsEnabledMessage.setText(presentationVO.getDescription());
            int i4 = 8;
            if (presentationVO.getImage() > 0) {
                viewSomaXpPresentationAdapterBindingIsEnabledMessage.FlutterError.setImageResource(presentationVO.getImage());
                int i5 = ColorUtils + 5;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            } else {
                viewSomaXpPresentationAdapterBindingIsEnabledMessage.WakelockPlusApi.setVisibility(8);
            }
            Object obj = null;
            if (presentationVO.getBackground() > 0) {
                int i7 = ColorUtils + 29;
                FlutterError = i7 % 128;
                if (i7 % 2 == 0) {
                    viewSomaXpPresentationAdapterBindingIsEnabledMessage.IsEnabledMessageCompanion.setImageDrawable(AppCompatResources.ColorUtilsCompanion(viewSomaXpPresentationAdapterBindingIsEnabledMessage.IsEnabledMessageCompanion().getContext(), presentationVO.getBackground()));
                    viewSomaXpPresentationAdapterBindingIsEnabledMessage.IsEnabledMessageCompanion.setScaleType(presentationVO.getBackgroundScaleType());
                    throw null;
                }
                viewSomaXpPresentationAdapterBindingIsEnabledMessage.IsEnabledMessageCompanion.setImageDrawable(AppCompatResources.ColorUtilsCompanion(viewSomaXpPresentationAdapterBindingIsEnabledMessage.IsEnabledMessageCompanion().getContext(), presentationVO.getBackground()));
                viewSomaXpPresentationAdapterBindingIsEnabledMessage.IsEnabledMessageCompanion.setScaleType(presentationVO.getBackgroundScaleType());
            } else {
                viewSomaXpPresentationAdapterBindingIsEnabledMessage.IsEnabledMessageCompanion.setImageDrawable(null);
            }
            if (presentationVO.getAnimationBackground() > 0) {
                viewSomaXpPresentationAdapterBindingIsEnabledMessage.FlutterError.setVisibility(8);
                viewSomaXpPresentationAdapterBindingIsEnabledMessage.IsEnabledMessageCompanion.setVisibility(8);
                LottieAnimationView lottieAnimationView = viewSomaXpPresentationAdapterBindingIsEnabledMessage.WakelockPlusApi;
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.setAnimation(presentationVO.getAnimationBackground());
                Intrinsics.checkNotNull(lottieAnimationView);
            } else {
                viewSomaXpPresentationAdapterBindingIsEnabledMessage.FlutterError.setVisibility(0);
                viewSomaXpPresentationAdapterBindingIsEnabledMessage.IsEnabledMessageCompanion.setVisibility(0);
                LottieAnimationView lottieAnimationView2 = viewSomaXpPresentationAdapterBindingIsEnabledMessage.WakelockPlusApi;
                lottieAnimationView2.setVisibility(8);
                if (lottieAnimationView2.IsEnabledMessageCompanion.ColorUtilsCompanion.isRunning()) {
                    int i8 = FlutterError + 43;
                    ColorUtils = i8 % 128;
                    int i9 = i8 % 2;
                    lottieAnimationView2.IsEnabledMessage = false;
                    LottieDrawable lottieDrawable = lottieAnimationView2.IsEnabledMessageCompanion;
                    lottieDrawable.WakelockPlusApiCompanioncodec2.clear();
                    lottieDrawable.ColorUtilsCompanion.cancel();
                    lottieAnimationView2.ColorUtilsCompanion();
                }
            }
            SomaButton somaButton = viewSomaXpPresentationAdapterBindingIsEnabledMessage.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaButton, "");
            SomaButton somaButton2 = somaButton;
            if (presentationVO.isButtonActionVisible()) {
                int i10 = FlutterError + 121;
                ColorUtils = i10 % 128;
                int i11 = i10 % 2;
                i4 = 0;
            }
            somaButton2.setVisibility(i4);
            viewSomaXpPresentationAdapterBindingIsEnabledMessage.ColorUtils.setText(presentationVO.getButtonText());
            viewSomaXpPresentationAdapterBindingIsEnabledMessage.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.sliders.SomaXpPresentationAdapter$ViewHolder$$ExternalSyntheticLambda1
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i12 = 2 % 2;
                    int i13 = FlutterError + 5;
                    ColorUtils = i13 % 128;
                    int i14 = i13 % 2;
                    SomaXpPresentationAdapter somaXpPresentationAdapter2 = somaXpPresentationAdapter;
                    if (i14 != 0) {
                        SomaXpPresentationAdapter.ViewHolder.ColorUtilsCompanion(somaXpPresentationAdapter2, presentationVO, view);
                        return;
                    }
                    SomaXpPresentationAdapter.ViewHolder.ColorUtilsCompanion(somaXpPresentationAdapter2, presentationVO, view);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            if (somaXpPresentationAdapter.IsEnabledMessage() != -1) {
                int i12 = FlutterError + 35;
                ColorUtils = i12 % 128;
                int i13 = i12 % 2;
                viewSomaXpPresentationAdapterBindingIsEnabledMessage.ColorUtilsCompanion.setBackgroundColor(somaXpPresentationAdapter.IsEnabledMessage());
            }
            int i14 = WhenMappings.$EnumSwitchMapping$0[presentationVO.getImagePosition().ordinal()];
            if (i14 == 1) {
                ConstraintLayout constraintLayout = viewSomaXpPresentationAdapterBindingIsEnabledMessage.ColorUtilsCompanion;
                Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
                ImageView imageView = viewSomaXpPresentationAdapterBindingIsEnabledMessage.FlutterError;
                Intrinsics.checkNotNullExpressionValue(imageView, "");
                FlutterError(constraintLayout, imageView);
            } else if (i14 == 2) {
                ConstraintLayout constraintLayout2 = viewSomaXpPresentationAdapterBindingIsEnabledMessage.ColorUtilsCompanion;
                Intrinsics.checkNotNullExpressionValue(constraintLayout2, "");
                ImageView imageView2 = viewSomaXpPresentationAdapterBindingIsEnabledMessage.FlutterError;
                Intrinsics.checkNotNullExpressionValue(imageView2, "");
                IsEnabledMessageCompanion(constraintLayout2, imageView2);
            } else if (i14 != 3) {
                int i15 = ColorUtils;
                int i16 = i15 + 71;
                FlutterError = i16 % 128;
                int i17 = i16 % 2;
                if (i14 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                int i18 = i15 + 81;
                FlutterError = i18 % 128;
                if (i18 % 2 == 0) {
                    ConstraintLayout constraintLayout3 = viewSomaXpPresentationAdapterBindingIsEnabledMessage.ColorUtilsCompanion;
                    Intrinsics.checkNotNullExpressionValue(constraintLayout3, "");
                    ImageView imageView3 = viewSomaXpPresentationAdapterBindingIsEnabledMessage.FlutterError;
                    Intrinsics.checkNotNullExpressionValue(imageView3, "");
                    viewHolder.ColorUtilsCompanion(constraintLayout3, imageView3);
                    obj.hashCode();
                    throw null;
                }
                ConstraintLayout constraintLayout4 = viewSomaXpPresentationAdapterBindingIsEnabledMessage.ColorUtilsCompanion;
                Intrinsics.checkNotNullExpressionValue(constraintLayout4, "");
                ImageView imageView4 = viewSomaXpPresentationAdapterBindingIsEnabledMessage.FlutterError;
                Intrinsics.checkNotNullExpressionValue(imageView4, "");
                viewHolder.ColorUtilsCompanion(constraintLayout4, imageView4);
            } else {
                ConstraintLayout constraintLayout5 = viewSomaXpPresentationAdapterBindingIsEnabledMessage.ColorUtilsCompanion;
                Intrinsics.checkNotNullExpressionValue(constraintLayout5, "");
                ImageView imageView5 = viewSomaXpPresentationAdapterBindingIsEnabledMessage.FlutterError;
                Intrinsics.checkNotNullExpressionValue(imageView5, "");
                int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
                ColorUtilsCompanion(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{viewHolder, constraintLayout5, imageView5}, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 1910015141, -1910015141, iIsEnabledMessageCompanion);
            }
            viewSomaXpPresentationAdapterBindingIsEnabledMessage.FlutterError.setScaleType(presentationVO.getImageScaleType());
            MarginsVO imageCustomMargins = presentationVO.getImageCustomMargins();
            if (imageCustomMargins == null) {
                return null;
            }
            int i19 = FlutterError + 101;
            ColorUtils = i19 % 128;
            int i20 = i19 % 2;
            ImageView imageView6 = viewSomaXpPresentationAdapterBindingIsEnabledMessage.FlutterError;
            Intrinsics.checkNotNullExpressionValue(imageView6, "");
            ImageView imageView7 = imageView6;
            ViewGroup.LayoutParams layoutParams = imageView7.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
            int start = imageCustomMargins.getStart();
            int top = imageCustomMargins.getTop();
            int end = imageCustomMargins.getEnd();
            int bottom = imageCustomMargins.getBottom();
            marginLayoutParams2.setMarginStart(start);
            marginLayoutParams2.topMargin = top;
            marginLayoutParams2.setMarginEnd(end);
            marginLayoutParams2.bottomMargin = bottom;
            imageView7.setLayoutParams(marginLayoutParams);
            return null;
        }

        public final void ColorUtils(PresentationVO presentationVO) {
            int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
            int iIsEnabledMessageCompanion2 = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
            ColorUtilsCompanion(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{this, presentationVO}, iIsEnabledMessageCompanion2, -1903834004, 1903834005, iIsEnabledMessageCompanion);
        }

        private static /* synthetic */ void IsEnabledMessage(SomaXpPresentationAdapter somaXpPresentationAdapter, PresentationVO presentationVO, View view) {
            int i = 2 % 2;
            int i2 = ColorUtils + 125;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                if (i3 == 0) {
                    IsEnabledMessageCompanion(somaXpPresentationAdapter, presentationVO);
                    Callback.onClick_exit();
                    int i4 = 38 / 0;
                } else {
                    IsEnabledMessageCompanion(somaXpPresentationAdapter, presentationVO);
                    Callback.onClick_exit();
                }
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        private static /* synthetic */ void FlutterError(ViewHolder viewHolder, ConstraintLayout constraintLayout, ImageView imageView) {
            int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
            int iIsEnabledMessageCompanion2 = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
            ColorUtilsCompanion(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{viewHolder, constraintLayout, imageView}, iIsEnabledMessageCompanion2, 1910015141, -1910015141, iIsEnabledMessageCompanion);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            static {
                int[] iArr = new int[PresentationVO.ImagePosition.values().length];
                try {
                    iArr[PresentationVO.ImagePosition.IsEnabledMessageCompanion.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PresentationVO.ImagePosition.ColorUtils.ordinal()] = 2;
                    int i = ColorUtilsCompanion + 57;
                    IsEnabledMessageCompanion = i % 128;
                    if (i % 2 != 0) {
                        int i2 = 2 % 2;
                    }
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PresentationVO.ImagePosition.ColorUtilsCompanion.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[PresentationVO.ImagePosition.IsEnabledMessage.ordinal()] = 4;
                    int i3 = ColorUtilsCompanion + 21;
                    IsEnabledMessageCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        int i4 = 2 % 2;
                    }
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public static /* synthetic */ void ColorUtilsCompanion(SomaXpPresentationAdapter somaXpPresentationAdapter, PresentationVO presentationVO, View view) {
            int i = 2 % 2;
            int i2 = ColorUtils + 121;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessage(somaXpPresentationAdapter, presentationVO, view);
            if (i3 == 0) {
                int i4 = 6 / 0;
            }
            int i5 = ColorUtils + 65;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
        }

        public static /* synthetic */ Unit IsEnabledMessageCompanion(ConstraintLayout.LayoutParams layoutParams) {
            int i = 2 % 2;
            int i2 = ColorUtils + 35;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Unit unitFlutterError = FlutterError(layoutParams);
            int i4 = ColorUtils + 59;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return unitFlutterError;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 != 0) {
            int i4 = 75 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public final void IsEnabledMessage(Function1<Object, Unit> function1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessageCompanion = function1;
        int i4 = ColorUtilsCompanion + 39;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 95 / 0;
        }
    }

    public final void IsEnabledMessageCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 111;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        this.FlutterError = i;
        if (i5 == 0) {
            throw null;
        }
        int i6 = i4 + 25;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (RecyclerView.ViewHolder) IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -155928198, a.IsEnabledMessageCompanion(), 155928198, new Object[]{this, viewGroup, Integer.valueOf(i)});
    }

    public final Function1<Object, Unit> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Function1<Object, Unit> function1 = this.IsEnabledMessageCompanion;
        int i4 = i3 + 5;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return function1;
    }

    public final int IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.FlutterError;
        int i6 = i3 + 9;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion() {
        int iIsEnabledMessageCompanion = a.IsEnabledMessageCompanion();
        return (Unit) IsEnabledMessageCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, 1931543390, a.IsEnabledMessageCompanion(), -1931543389, new Object[0]);
    }
}
