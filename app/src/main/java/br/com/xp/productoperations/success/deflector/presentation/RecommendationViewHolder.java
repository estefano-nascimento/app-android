package br.com.xp.productoperations.success.deflector.presentation;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.productoperations.databinding.ViewDeflectorAssetRecommendationItemBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xp/productoperations/success/deflector/presentation/RecommendationViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xp/productoperations/databinding/ViewDeflectorAssetRecommendationItemBinding;", "p0", "<init>", "(Lbr/com/xp/productoperations/databinding/ViewDeflectorAssetRecommendationItemBinding;)V", "ColorUtilsCompanion", "Lbr/com/xp/productoperations/databinding/ViewDeflectorAssetRecommendationItemBinding;", "FlutterError", "()Lbr/com/xp/productoperations/databinding/ViewDeflectorAssetRecommendationItemBinding;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RecommendationViewHolder extends RecyclerView.ViewHolder {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ViewDeflectorAssetRecommendationItemBinding IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationViewHolder(ViewDeflectorAssetRecommendationItemBinding viewDeflectorAssetRecommendationItemBinding) {
        super(viewDeflectorAssetRecommendationItemBinding.FlutterError());
        Intrinsics.checkNotNullParameter(viewDeflectorAssetRecommendationItemBinding, "");
        this.IsEnabledMessageCompanion = viewDeflectorAssetRecommendationItemBinding;
    }

    public final ViewDeflectorAssetRecommendationItemBinding FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ViewDeflectorAssetRecommendationItemBinding viewDeflectorAssetRecommendationItemBinding = this.IsEnabledMessageCompanion;
        int i5 = i2 + 97;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 38 / 0;
        }
        return viewDeflectorAssetRecommendationItemBinding;
    }
}
