package br.com.xp.dynamic.presentation.adapter.renderers;

import android.view.View;
import br.com.xp.dynamic.data.model.SimpleVO;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioPreviewListener;", "", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "simpleVO", "", "position", "Landroid/view/View;", Promotion.ACTION_VIEW, "", "onPortfolioPreviewClickListener", "(Lbr/com/xp/dynamic/data/model/SimpleVO;ILandroid/view/View;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PortfolioPreviewListener {
    void onPortfolioPreviewClickListener(SimpleVO simpleVO, int position, View view);
}
