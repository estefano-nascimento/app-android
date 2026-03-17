package br.com.xpinc.stock.dynamic.presentation.adapter;

import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer;
import com.google.android.gms.actions.SearchIntents;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H&J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\tH&J \u0010\n\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH&J \u0010\u0010\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0011\u001a\u00020\u0003H&J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\tH&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\"\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\t2\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001aH&J\u001c\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001d2\n\u0010\u001e\u001a\u00020\u001f\"\u00020\tH&J\u0016\u0010 \u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH&J\u0018\u0010!\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0001H&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\tH&¨\u0006#"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/Dynamic;", "", "registerRenderer", "", "renderer", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/ViewRenderer;", "getRenderer", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewType", "", "setViewObject", "vos", "", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "ishHiden", "", "setViewObjectDiff", "clear", "updateSingleViewObject", "vo", FirebaseAnalytics.Param.INDEX, "hideRenderers", "showRenderers", "notifyPositionRemoved", "position", "callback", "Lkotlin/Function0;", "filterByQuery", SearchIntents.EXTRA_QUERY, "", "type", "", "notifyChanges", "notifyItemChange", "payload", "dynamic_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface Dynamic {
    void ColorUtils(List<? extends SimpleVO> list);

    void ColorUtils(List<? extends SimpleVO> list, boolean z);

    void FlutterError(ViewRenderer<?> viewRenderer);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        public static /* synthetic */ void IsEnabledMessageCompanion(Dynamic dynamic, List list) {
            int i = 2 % 2;
            int i2 = FlutterError + 59;
            IsEnabledMessage = i2 % 128;
            dynamic.ColorUtils(list, i2 % 2 == 0);
        }
    }
}
