package br.com.xp.dynamic.presentation.adapter;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer;
import com.google.android.gms.actions.SearchIntents;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0004H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0007H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H&¢\u0006\u0004\b\u001a\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\u0004H&¢\u0006\u0004\b\u001b\u0010\u0015J)\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00072\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001dH&¢\u0006\u0004\b\u001f\u0010 J#\u0010%\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\n\u0010$\u001a\u00020#\"\u00020\u0007H&¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH&¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0001H&¢\u0006\u0004\b*\u0010+J\u0017\u0010*\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0007H&¢\u0006\u0004\b*\u0010,"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/Dynamic;", "", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "renderer", "", "registerRenderer", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;)V", "", "viewType", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getRenderer", "(I)Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "vos", "", "ishHiden", "setViewObject", "(Ljava/util/List;Z)V", "setViewObjectDiff", "clear", "()V", "vo", FirebaseAnalytics.Param.INDEX, "updateSingleViewObject", "(Lbr/com/xp/dynamic/data/model/SimpleVO;I)V", "hideRenderers", "showRenderers", "position", "Lkotlin/Function0;", "callback", "notifyPositionRemoved", "(ILkotlin/jvm/functions/Function0;)V", "", SearchIntents.EXTRA_QUERY, "", "type", "filterByQuery", "(Ljava/lang/String;[I)V", "notifyChanges", "(Ljava/util/List;)V", "payload", "notifyItemChange", "(ILjava/lang/Object;)V", "(I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface Dynamic {
    void clear();

    void filterByQuery(String str, int... type);

    ViewRenderer<RecyclerView.ViewHolder> getRenderer(int viewType);

    void hideRenderers();

    void notifyChanges(List<? extends SimpleVO> vos);

    void notifyItemChange(int position);

    void notifyItemChange(int position, Object payload);

    void notifyPositionRemoved(int position, Function0<Unit> callback);

    void registerRenderer(ViewRenderer<?> renderer);

    void setViewObject(List<? extends SimpleVO> vos, boolean ishHiden);

    void setViewObjectDiff(List<? extends SimpleVO> vos, boolean ishHiden);

    void showRenderers();

    void updateSingleViewObject(SimpleVO vo, int i);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        public static /* synthetic */ void setViewObject$default(Dynamic dynamic, List list, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setViewObject");
            }
            int i3 = IsEnabledMessageCompanion + 91;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0 ? (i & 2) != 0 : (i & 2) != 0) {
                z = false;
            }
            dynamic.setViewObject(list, z);
            int i4 = IsEnabledMessageCompanion + 11;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }

        public static /* synthetic */ void setViewObjectDiff$default(Dynamic dynamic, List list, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setViewObjectDiff");
            }
            int i3 = IsEnabledMessageCompanion + 121;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            if ((i & 2) != 0) {
                z = false;
            }
            dynamic.setViewObjectDiff(list, z);
            int i5 = IsEnabledMessageCompanion + 1;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return;
            }
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void notifyPositionRemoved$default(Dynamic dynamic, int i, Function0 function0, int i2, Object obj) {
            int i3 = 2 % 2;
            int i4 = ColorUtils + 107;
            int i5 = i4 % 128;
            IsEnabledMessageCompanion = i5;
            if (i4 % 2 == 0) {
                throw null;
            }
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyPositionRemoved");
            }
            if ((i2 & 2) != 0) {
                int i6 = i5 + 51;
                int i7 = i6 % 128;
                ColorUtils = i7;
                int i8 = i6 % 2;
                int i9 = i7 + 11;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                function0 = null;
            }
            dynamic.notifyPositionRemoved(i, function0);
            int i11 = ColorUtils + 79;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
        }
    }
}
