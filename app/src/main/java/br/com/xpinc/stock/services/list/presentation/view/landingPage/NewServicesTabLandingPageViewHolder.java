package br.com.xpinc.stock.services.list.presentation.view.landingPage;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageItemBinding;
import br.com.xpinc.stock.services.list.data.model.Carrousel;
import br.com.xpinc.stock.services.list.data.model.ItemLandingPage;
import br.com.xpinc.stock.services.list.data.model.LinkLandingPage;
import com.dynatrace.android.callback.Callback;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u0012R\u001b\u0010\u0010\u001a\u00020\u00148CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/services/databinding/NewServicesTabLandingPageItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/databinding/NewServicesTabLandingPageItemBinding;)V", "Lbr/com/xpinc/stock/services/list/data/model/ItemLandingPage;", "Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageListener;", "p1", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/services/list/data/model/ItemLandingPage;Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageListener;)V", "Lbr/com/xpinc/stock/services/list/data/model/Carrousel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/services/list/data/model/Carrousel;)V", "Lbr/com/xpinc/stock/services/list/data/model/LinkLandingPage;", "ColorUtils", "(Lbr/com/xpinc/stock/services/list/data/model/LinkLandingPage;Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageListener;)V", "Lbr/com/xpinc/stock/services/databinding/NewServicesTabLandingPageItemBinding;", "FlutterError", "Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageCarrouselAdapter;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageCarrouselAdapter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NewServicesTabLandingPageViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final NewServicesTabLandingPageItemBinding FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewServicesTabLandingPageViewHolder(NewServicesTabLandingPageItemBinding newServicesTabLandingPageItemBinding) {
        super(newServicesTabLandingPageItemBinding.FlutterError());
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageItemBinding, "");
        this.FlutterError = newServicesTabLandingPageItemBinding;
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageViewHolder$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 109;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                NewServicesTabLandingPageCarrouselAdapter newServicesTabLandingPageCarrouselAdapterFlutterError = NewServicesTabLandingPageViewHolder.FlutterError();
                int i4 = IsEnabledMessage + 43;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return newServicesTabLandingPageCarrouselAdapterFlutterError;
            }
        });
    }

    private final NewServicesTabLandingPageCarrouselAdapter ColorUtils() {
        NewServicesTabLandingPageCarrouselAdapter newServicesTabLandingPageCarrouselAdapter;
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            newServicesTabLandingPageCarrouselAdapter = (NewServicesTabLandingPageCarrouselAdapter) this.ColorUtils.getValue();
            int i3 = 84 / 0;
        } else {
            newServicesTabLandingPageCarrouselAdapter = (NewServicesTabLandingPageCarrouselAdapter) this.ColorUtils.getValue();
        }
        int i4 = ColorUtils + 39;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return newServicesTabLandingPageCarrouselAdapter;
    }

    private static final NewServicesTabLandingPageCarrouselAdapter ColorUtilsCompanion() {
        int i = 2 % 2;
        NewServicesTabLandingPageCarrouselAdapter newServicesTabLandingPageCarrouselAdapter = new NewServicesTabLandingPageCarrouselAdapter();
        int i2 = ColorUtils + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return newServicesTabLandingPageCarrouselAdapter;
    }

    public final void ColorUtilsCompanion(ItemLandingPage p0, NewServicesTabLandingPageListener p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (p0.getTitle() != null) {
            this.FlutterError.ColorUtils.setText(p0.getTitle());
            this.FlutterError.ColorUtils.setVisibility(0);
        }
        if (p0.getText() != null) {
            this.FlutterError.ColorUtilsCompanion.setText(p0.getText());
            this.FlutterError.ColorUtilsCompanion.setVisibility(0);
            int i2 = FlutterError + 23;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        }
        if (p0.getCarrousel() != null) {
            int i4 = ColorUtils + 25;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            IsEnabledMessageCompanion(p0.getCarrousel());
        }
        if (p0.getLink() != null) {
            ColorUtils(p0.getLink(), p1);
        }
    }

    private final void IsEnabledMessageCompanion(Carrousel p0) {
        int i = 2 % 2;
        this.FlutterError.FlutterError.setLayoutManager(new LinearLayoutManager(this.FlutterError.FlutterError.getContext(), 0, false));
        this.FlutterError.FlutterError.setAdapter(ColorUtils());
        ColorUtils().ColorUtilsCompanion(p0.getItems());
        int i2 = ColorUtils + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtils(final LinkLandingPage p0, final NewServicesTabLandingPageListener p1) {
        int i = 2 % 2;
        this.FlutterError.IsEnabledMessage.setVisibility(0);
        this.FlutterError.IsEnabledMessage.setText(p0.getText());
        this.FlutterError.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageViewHolder$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 91;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                NewServicesTabLandingPageViewHolder.ColorUtils(p1, p0, view);
                int i5 = IsEnabledMessageCompanion + 75;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = FlutterError + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(NewServicesTabLandingPageListener newServicesTabLandingPageListener, LinkLandingPage linkLandingPage) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(newServicesTabLandingPageListener, "");
            Intrinsics.checkNotNullParameter(linkLandingPage, "");
            newServicesTabLandingPageListener.IsEnabledMessage(linkLandingPage.getUrl(), linkLandingPage.getType());
        } else {
            Intrinsics.checkNotNullParameter(newServicesTabLandingPageListener, "");
            Intrinsics.checkNotNullParameter(linkLandingPage, "");
            newServicesTabLandingPageListener.IsEnabledMessage(linkLandingPage.getUrl(), linkLandingPage.getType());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(NewServicesTabLandingPageListener newServicesTabLandingPageListener, LinkLandingPage linkLandingPage, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(newServicesTabLandingPageListener, linkLandingPage);
            Callback.onClick_exit();
            int i4 = FlutterError + 99;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void ColorUtils(NewServicesTabLandingPageListener newServicesTabLandingPageListener, LinkLandingPage linkLandingPage, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(newServicesTabLandingPageListener, linkLandingPage, view);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ NewServicesTabLandingPageCarrouselAdapter FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        NewServicesTabLandingPageCarrouselAdapter newServicesTabLandingPageCarrouselAdapterColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return newServicesTabLandingPageCarrouselAdapterColorUtilsCompanion;
    }
}
