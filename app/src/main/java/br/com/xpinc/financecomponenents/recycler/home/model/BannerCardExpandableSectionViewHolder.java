package br.com.xpinc.financecomponenents.recycler.home.model;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.patterns.IActionClickListener;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.xpinc.soma.banners.expandable.button.SomaBannerExpandableButton;
import com.xpinc.soma.banners.expandable.button.SomaBannerExpandableButtonVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/BannerCardExpandableSectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xpinc/soma/banners/expandable/button/SomaBannerExpandableButton;", Promotion.ACTION_VIEW, "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "actionClickListener", "<init>", "(Lcom/xpinc/soma/banners/expandable/button/SomaBannerExpandableButton;Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;)V", "Lbr/com/xpinc/financecomponenents/recycler/home/model/BannerCardExpandableSection;", "item", "", "bind", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/BannerCardExpandableSection;)V", "Lcom/xpinc/soma/banners/expandable/button/SomaBannerExpandableButton;", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BannerCardExpandableSectionViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final IActionClickListener actionClickListener;
    private final SomaBannerExpandableButton view;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/BannerCardExpandableSectionViewHolder$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "p1", "Lbr/com/xpinc/financecomponenents/recycler/home/model/BannerCardExpandableSectionViewHolder;", "IsEnabledMessage", "(Landroid/content/Context;Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;)Lbr/com/xpinc/financecomponenents/recycler/home/model/BannerCardExpandableSectionViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static BannerCardExpandableSectionViewHolder IsEnabledMessage(Context p0, IActionClickListener p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            BannerCardExpandableSectionViewHolder bannerCardExpandableSectionViewHolder = new BannerCardExpandableSectionViewHolder(new SomaBannerExpandableButton(p0, null, 0, 0, 14, null), p1);
            int i2 = IsEnabledMessage + 9;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return bannerCardExpandableSectionViewHolder;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerCardExpandableSectionViewHolder(SomaBannerExpandableButton somaBannerExpandableButton, IActionClickListener iActionClickListener) {
        super(somaBannerExpandableButton);
        Intrinsics.checkNotNullParameter(somaBannerExpandableButton, "");
        Intrinsics.checkNotNullParameter(iActionClickListener, "");
        this.view = somaBannerExpandableButton;
        this.actionClickListener = iActionClickListener;
    }

    private static final void bind$lambda$2$lambda$0(BannerCardExpandableSectionViewHolder bannerCardExpandableSectionViewHolder, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bannerCardExpandableSectionViewHolder, "");
        bannerCardExpandableSectionViewHolder.actionClickListener.ColorUtilsCompanion(BannerCardExpandableAction.INSTANCE);
        int i4 = FlutterError + 95;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void bind(BannerCardExpandableSection item) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        SomaBannerExpandableButton somaBannerExpandableButton = this.view;
        somaBannerExpandableButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.recycler.home.model.BannerCardExpandableSectionViewHolder$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 53;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                BannerCardExpandableSectionViewHolder.m452$r8$lambda$uv9picoW_bbp0U1IEOFv6UyvE(this.f$0, view);
                int i5 = ColorUtils + 101;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        String title = item.getTitle();
        String description = item.getDescription();
        int image = item.getImage();
        somaBannerExpandableButton.setSomaBannerExpandableButtonVO(new SomaBannerExpandableButtonVO(title, description, Integer.valueOf(image), null, null, item.getButtonText(), 24, null));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.setMargins(somaBannerExpandableButton.getResources().getDimensionPixelOffset(R.dimen.FlutterError), 0, somaBannerExpandableButton.getResources().getDimensionPixelOffset(R.dimen.FlutterError), somaBannerExpandableButton.getResources().getDimensionPixelOffset(R.dimen.FlutterError));
        somaBannerExpandableButton.setLayoutParams(marginLayoutParams);
        int i2 = ColorUtils + 119;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 66 / 0;
        }
    }

    /* JADX INFO: renamed from: instrumented$0$bind$-Lbr-com-xpinc-financecomponenents-recycler-home-model-BannerCardExpandableSection--V, reason: not valid java name */
    private static /* synthetic */ void m453xc7b59a95(BannerCardExpandableSectionViewHolder bannerCardExpandableSectionViewHolder, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            bind$lambda$2$lambda$0(bannerCardExpandableSectionViewHolder, view);
            Callback.onClick_exit();
            int i4 = FlutterError + 3;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = IsEnabledMessage + 119;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$uv9pi-coW_bbp0-U1IEOFv6UyvE, reason: not valid java name */
    public static /* synthetic */ void m452$r8$lambda$uv9picoW_bbp0U1IEOFv6UyvE(BannerCardExpandableSectionViewHolder bannerCardExpandableSectionViewHolder, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        m453xc7b59a95(bannerCardExpandableSectionViewHolder, view);
        int i4 = FlutterError + 105;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
