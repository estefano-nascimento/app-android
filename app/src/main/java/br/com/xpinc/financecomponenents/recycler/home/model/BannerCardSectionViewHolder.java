package br.com.xpinc.financecomponenents.recycler.home.model;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.patterns.IActionClickListener;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.xpinc.soma.banners.image.SomaBannerImage;
import com.xpinc.soma.banners.image.model.SomaBannerBackgroundResVO;
import com.xpinc.soma.banners.image.model.SomaBannerImageResVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/BannerCardSectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xpinc/soma/banners/image/SomaBannerImage;", Promotion.ACTION_VIEW, "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "actionClickListener", "<init>", "(Lcom/xpinc/soma/banners/image/SomaBannerImage;Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;)V", "Lbr/com/xpinc/financecomponenents/recycler/home/model/BannerCardSection;", "item", "", "bind", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/BannerCardSection;)V", "Lcom/xpinc/soma/banners/image/SomaBannerImage;", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BannerCardSectionViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final IActionClickListener actionClickListener;
    private final SomaBannerImage view;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/BannerCardSectionViewHolder$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "p1", "Lbr/com/xpinc/financecomponenents/recycler/home/model/BannerCardSectionViewHolder;", "ColorUtilsCompanion", "(Landroid/content/Context;Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;)Lbr/com/xpinc/financecomponenents/recycler/home/model/BannerCardSectionViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static BannerCardSectionViewHolder ColorUtilsCompanion(Context p0, IActionClickListener p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            BannerCardSectionViewHolder bannerCardSectionViewHolder = new BannerCardSectionViewHolder(new SomaBannerImage(p0, null, 0, 0, 14, null), p1);
            int i2 = FlutterError + 107;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 93 / 0;
            }
            return bannerCardSectionViewHolder;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerCardSectionViewHolder(SomaBannerImage somaBannerImage, IActionClickListener iActionClickListener) {
        super(somaBannerImage);
        Intrinsics.checkNotNullParameter(somaBannerImage, "");
        Intrinsics.checkNotNullParameter(iActionClickListener, "");
        this.view = somaBannerImage;
        this.actionClickListener = iActionClickListener;
    }

    private static final Unit bind$lambda$2$lambda$1(BannerCardSectionViewHolder bannerCardSectionViewHolder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bannerCardSectionViewHolder, "");
        bannerCardSectionViewHolder.actionClickListener.ColorUtilsCompanion(BannerCardAction.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 9;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void bind(BannerCardSection item) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        SomaBannerImage somaBannerImage = this.view;
        somaBannerImage.setSomaBannerImageResVO(new SomaBannerImageResVO(null, null, item.getTitle(), null, item.getButtonText(), new SomaBannerBackgroundResVO(Integer.valueOf(item.getImage()), null, Integer.valueOf(R.dimen.ColorUtils), null, 10, null), null, null, false, 459, null));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.setMargins(somaBannerImage.getResources().getDimensionPixelOffset(R.dimen.FlutterError), 0, somaBannerImage.getResources().getDimensionPixelOffset(R.dimen.FlutterError), 0);
        somaBannerImage.setLayoutParams(marginLayoutParams);
        somaBannerImage.setCallToActionListener(new Function0() { // from class: br.com.xpinc.financecomponenents.recycler.home.model.BannerCardSectionViewHolder$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 27;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM454$r8$lambda$KbkGn1YYe0zndYnYwVcGuehaTA = BannerCardSectionViewHolder.m454$r8$lambda$KbkGn1YYe0zndYnYwVcGuehaTA(this.f$0);
                int i5 = IsEnabledMessageCompanion + 13;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitM454$r8$lambda$KbkGn1YYe0zndYnYwVcGuehaTA;
            }
        });
        int i2 = ColorUtilsCompanion + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    static {
        int i = IsEnabledMessageCompanion + 45;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$KbkGn1YYe0zndYnYwVcGuehaT-A, reason: not valid java name */
    public static /* synthetic */ Unit m454$r8$lambda$KbkGn1YYe0zndYnYwVcGuehaTA(BannerCardSectionViewHolder bannerCardSectionViewHolder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitBind$lambda$2$lambda$1 = bind$lambda$2$lambda$1(bannerCardSectionViewHolder);
        int i4 = ColorUtils + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitBind$lambda$2$lambda$1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
