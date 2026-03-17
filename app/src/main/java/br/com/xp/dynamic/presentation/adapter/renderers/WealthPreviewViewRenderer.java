package br.com.xp.dynamic.presentation.adapter.renderers;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.OptionFilterVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.data.model.WealthPreviewVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00118\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R&\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\f0\u00188\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/WealthPreviewViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioPreviewViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioPreviewListener;", "clickListener", "<init>", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioPreviewListener;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioPreviewViewHolder;", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioPreviewViewHolder;ZI)V", "Ljava/util/ArrayList;", "models", "Ljava/util/ArrayList;", "getModels", "()Ljava/util/ArrayList;", "setModels", "(Ljava/util/ArrayList;)V", "Ljava/util/HashMap;", "", "map", "Ljava/util/HashMap;", "getMap", "()Ljava/util/HashMap;", "selectedFilter", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WealthPreviewViewRenderer extends PortfolioPreviewViewRenderer {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final HashMap<String, Integer> map;
    private ArrayList<SimpleVO> models;
    private int selectedFilter;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WealthPreviewViewRenderer(PortfolioPreviewListener portfolioPreviewListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 115;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 84 / 0;
            }
            int i4 = 2 % 2;
            portfolioPreviewListener = null;
        }
        this(portfolioPreviewListener);
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.PortfolioPreviewViewRenderer, br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 85;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (PortfolioPreviewViewHolder) viewHolder, z, i);
        int i5 = FlutterError + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public WealthPreviewViewRenderer(PortfolioPreviewListener portfolioPreviewListener) {
        super(DynamicComponent.OPTIONPREVIEW, portfolioPreviewListener);
        this.models = new ArrayList<>();
        this.map = new HashMap<>();
    }

    private static final void bindView$lambda$2$lambda$1(WealthPreviewViewRenderer wealthPreviewViewRenderer, SimpleVO simpleVO, WealthPreviewVO wealthPreviewVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(wealthPreviewViewRenderer, "");
        Intrinsics.checkNotNullParameter(simpleVO, "");
        Intrinsics.checkNotNullParameter(wealthPreviewVO, "");
        PortfolioPreviewListener clickListener = wealthPreviewViewRenderer.getClickListener();
        if (clickListener != null) {
            Integer num = wealthPreviewViewRenderer.map.get(wealthPreviewVO.getAction());
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            Intrinsics.checkNotNull(view);
            clickListener.onPortfolioPreviewClickListener(simpleVO, iIntValue, view);
        }
        int i4 = FlutterError + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.PortfolioPreviewViewRenderer
    public final void bindView(final SimpleVO model, PortfolioPreviewViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) WealthPreviewVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.WealthPreviewVO");
        }
        final WealthPreviewVO wealthPreviewVO = (WealthPreviewVO) objConvertValue;
        ArrayList<OptionFilterVO> filters = wealthPreviewVO.getFilters();
        ArrayList arrayList = new ArrayList();
        if (filters != null) {
            int i2 = FlutterError + 107;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Iterator<T> it = filters.iterator();
            while (it.hasNext()) {
                arrayList.add(new ObjectMapper().convertValue(it.next(), OptionFilterVO.class));
            }
        }
        HashMap<String, Integer> map = this.map;
        String action = wealthPreviewVO.getAction();
        Intrinsics.checkNotNull(action);
        map.put(action, Integer.valueOf(this.selectedFilter));
        holder.getBinding().ColorUtilsCompanion.setText(wealthPreviewVO.getTitle());
        arrayList.isEmpty();
        holder.getBinding().ColorUtils().setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.WealthPreviewViewRenderer$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 37;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                WealthPreviewViewRenderer.m198$r8$lambda$eOIg51_zeXMDcYJRyxlf9P94s8(this.f$0, model, wealthPreviewVO, view);
                int i7 = ColorUtils + 75;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
        });
        TextView textView = holder.getBinding().IsEnabledMessage;
        Integer num = this.map.get(wealthPreviewVO.getAction());
        Intrinsics.checkNotNull(num);
        textView.setText(((OptionFilterVO) arrayList.get(num.intValue())).getTitle());
        holder.getBinding().ColorUtils.setVisibility(0);
        WealthPreviewViewRenderer wealthPreviewViewRenderer = this;
        if (!(!isHidden)) {
            int i4 = FlutterError + 99;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                wealthPreviewViewRenderer.hide();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            wealthPreviewViewRenderer.hide();
        } else {
            wealthPreviewViewRenderer.show();
        }
        this.models.add(model);
        int i5 = FlutterError + 105;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setModels(ArrayList<SimpleVO> arrayList) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(arrayList, "");
        this.models = arrayList;
        if (i3 == 0) {
            int i4 = 60 / 0;
        }
        int i5 = FlutterError + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final ArrayList<SimpleVO> getModels() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ArrayList<SimpleVO> arrayList = this.models;
        if (i3 == 0) {
            int i4 = 28 / 0;
        }
        return arrayList;
    }

    public final HashMap<String, Integer> getMap() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        HashMap<String, Integer> map = this.map;
        int i4 = i3 + 61;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return map;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-PortfolioPreviewViewHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m199x3e245308(WealthPreviewViewRenderer wealthPreviewViewRenderer, SimpleVO simpleVO, WealthPreviewVO wealthPreviewVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                bindView$lambda$2$lambda$1(wealthPreviewViewRenderer, simpleVO, wealthPreviewVO, view);
                Callback.onClick_exit();
                throw null;
            }
            bindView$lambda$2$lambda$1(wealthPreviewViewRenderer, simpleVO, wealthPreviewVO, view);
            Callback.onClick_exit();
            int i4 = FlutterError + 69;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public WealthPreviewViewRenderer() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: $r8$lambda$eOIg51_-zeXMDcYJRyxlf9P94s8, reason: not valid java name */
    public static /* synthetic */ void m198$r8$lambda$eOIg51_zeXMDcYJRyxlf9P94s8(WealthPreviewViewRenderer wealthPreviewViewRenderer, SimpleVO simpleVO, WealthPreviewVO wealthPreviewVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        m199x3e245308(wealthPreviewViewRenderer, simpleVO, wealthPreviewVO, view);
        int i4 = FlutterError + 69;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
