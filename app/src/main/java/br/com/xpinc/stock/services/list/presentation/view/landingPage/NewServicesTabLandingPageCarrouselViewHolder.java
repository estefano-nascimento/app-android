package br.com.xpinc.stock.services.list.presentation.view.landingPage;

import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageCarrouselBinding;
import br.com.xpinc.stock.services.list.data.model.ItemLandingPageCarroussel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageCarrouselViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/services/databinding/NewServicesTabLandingPageCarrouselBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/databinding/NewServicesTabLandingPageCarrouselBinding;)V", "Lbr/com/xpinc/stock/services/list/data/model/ItemLandingPageCarroussel;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/services/list/data/model/ItemLandingPageCarroussel;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/services/databinding/NewServicesTabLandingPageCarrouselBinding;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NewServicesTabLandingPageCarrouselViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final NewServicesTabLandingPageCarrouselBinding ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewServicesTabLandingPageCarrouselViewHolder(NewServicesTabLandingPageCarrouselBinding newServicesTabLandingPageCarrouselBinding) {
        super(newServicesTabLandingPageCarrouselBinding.ColorUtilsCompanion());
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageCarrouselBinding, "");
        this.ColorUtils = newServicesTabLandingPageCarrouselBinding;
    }

    public final void ColorUtilsCompanion(ItemLandingPageCarroussel p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.FlutterError.setTitle(p0.getTitle());
        this.ColorUtils.FlutterError.setSubtitle(p0.getDescription());
        this.ColorUtils.FlutterError.setIcon(AppCompatResources.ColorUtilsCompanion(this.ColorUtils.FlutterError.getContext(), this.ColorUtils.FlutterError.getContext().getResources().getIdentifier(p0.getIconAndroid(), "drawable", this.ColorUtils.FlutterError.getContext().getPackageName())));
        int i4 = FlutterError + 83;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
