package br.com.xpinc.stock.services.list.presentation.view;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.services.databinding.NewServicesTabItemBinding;
import br.com.xpinc.stock.services.list.data.model.Item;
import br.com.xpinc.stock.services.list.data.model.NewServicesTabAnalyticsItem;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.cards.SomaCardRecommendation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\n\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/view/NewServicesTabViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/services/databinding/NewServicesTabItemBinding;", "p0", "Lbr/com/xpinc/stock/services/list/presentation/view/NewServicesTabListener;", "p1", "<init>", "(Lbr/com/xpinc/stock/services/databinding/NewServicesTabItemBinding;Lbr/com/xpinc/stock/services/list/presentation/view/NewServicesTabListener;)V", "Lbr/com/xpinc/stock/services/list/data/model/Item;", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/services/list/data/model/Item;)V", "FlutterError", "Lbr/com/xpinc/stock/services/databinding/NewServicesTabItemBinding;", "ColorUtils", "Lbr/com/xpinc/stock/services/list/presentation/view/NewServicesTabListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NewServicesTabViewHolder extends RecyclerView.ViewHolder {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final NewServicesTabListener FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final NewServicesTabItemBinding IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewServicesTabViewHolder(NewServicesTabItemBinding newServicesTabItemBinding, NewServicesTabListener newServicesTabListener) {
        super(newServicesTabItemBinding.IsEnabledMessageCompanion());
        Intrinsics.checkNotNullParameter(newServicesTabItemBinding, "");
        Intrinsics.checkNotNullParameter(newServicesTabListener, "");
        this.IsEnabledMessage = newServicesTabItemBinding;
        this.FlutterError = newServicesTabListener;
    }

    public final void IsEnabledMessage(final Item p0) {
        String serviceDescription;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SomaCardRecommendation somaCardRecommendation = this.IsEnabledMessage.ColorUtilsCompanion;
        int i4 = 0;
        if (!p0.getClickable() || (((serviceDescription = p0.getServiceDescription()) == null || serviceDescription.length() == 0) && p0.getTitle().length() == 0)) {
            somaCardRecommendation.setShowArrow(false);
        }
        if (!p0.getVisible()) {
            int i5 = IsEnabledMessageCompanion + 65;
            int i6 = i5 % 128;
            IsEnabledMessage = i6;
            int i7 = i5 % 2 == 0 ? 83 : 8;
            int i8 = i6 + 101;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            i4 = i7;
        }
        somaCardRecommendation.setVisibility(i4);
        somaCardRecommendation.setClickable(p0.getClickable());
        somaCardRecommendation.setCaption(p0.getServiceDescription());
        somaCardRecommendation.setTitle(p0.getTitle());
        somaCardRecommendation.setDescription(p0.getDescription());
        if (p0.getClickable()) {
            this.IsEnabledMessage.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.services.list.presentation.view.NewServicesTabViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i10 = 2 % 2;
                    int i11 = ColorUtils + 85;
                    ColorUtilsCompanion = i11 % 128;
                    int i12 = i11 % 2;
                    NewServicesTabViewHolder.ColorUtils(this.FlutterError, p0, view);
                    int i13 = ColorUtilsCompanion + 97;
                    ColorUtils = i13 % 128;
                    if (i13 % 2 != 0) {
                        int i14 = 86 / 0;
                    }
                }
            });
        }
    }

    private static final void IsEnabledMessageCompanion(NewServicesTabViewHolder newServicesTabViewHolder, Item item) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabViewHolder, "");
        Intrinsics.checkNotNullParameter(item, "");
        newServicesTabViewHolder.FlutterError.ColorUtils(new NewServicesTabAnalyticsItem(null, item.getTagAnalyticsClick(), 1, null), item.getTitle());
        if (item.getWebview() != null) {
            int i2 = IsEnabledMessageCompanion + 49;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                newServicesTabViewHolder.FlutterError.IsEnabledMessage(item.getWebview().getLink());
                return;
            } else {
                newServicesTabViewHolder.FlutterError.IsEnabledMessage(item.getWebview().getLink());
                throw null;
            }
        }
        newServicesTabViewHolder.FlutterError.IsEnabledMessage(item.getId(), item.getStatus(), item.getTitle(), new NewServicesTabAnalyticsItem(null, item.getTagAnalyticsError(), 1, null));
        int i3 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 94 / 0;
        }
    }

    private static /* synthetic */ void IsEnabledMessage(NewServicesTabViewHolder newServicesTabViewHolder, Item item, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessageCompanion(newServicesTabViewHolder, item);
            } else {
                IsEnabledMessageCompanion(newServicesTabViewHolder, item);
                Callback.onClick_exit();
                throw null;
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void ColorUtils(NewServicesTabViewHolder newServicesTabViewHolder, Item item, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(newServicesTabViewHolder, item, view);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
