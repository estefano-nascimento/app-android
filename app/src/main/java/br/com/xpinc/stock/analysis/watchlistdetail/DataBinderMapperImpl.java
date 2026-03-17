package br.com.xpinc.stock.analysis.watchlistdetail;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl;
import br.com.xpinc.stock.analysis.watchlistdetail.databinding.FragmentDetailWatchlistTabBindingImpl;
import br.com.xpinc.stock.analysis.watchlistdetail.databinding.IncludeDetailHeaderWatchlistBindingImpl;
import br.com.xpinc.stock.analysis.watchlistdetail.databinding.InsightsFragmentBindingImpl;
import br.com.xpinc.stock.analysis.watchlistdetail.databinding.LayoutDescriptionChartBindingImpl;
import br.com.xpinc.stock.analysis.watchlistdetail.databinding.LayoutLineDescriptionChartBindingImpl;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 0;
    private static final SparseIntArray ColorUtilsCompanion;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(6);
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.layout.IsEnabledMessage, 1);
        sparseIntArray.put(R.layout.FlutterError, 2);
        sparseIntArray.put(R.layout.ColorUtils, 3);
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 4);
        sparseIntArray.put(R.layout.ToggleMessage, 5);
        sparseIntArray.put(R.layout.ToggleMessageCompanion, 6);
        int i = IsEnabledMessage + 53;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion.get(i);
        if (i3 > 0) {
            int i4 = FlutterError + 113;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            switch (i3) {
                case 1:
                    if ("layout/activity_watchlist_detail_0".equals(tag)) {
                        return new ActivityWatchlistDetailBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb = new StringBuilder("The tag for activity_watchlist_detail is invalid. Received: ");
                    sb.append(tag);
                    throw new IllegalArgumentException(sb.toString());
                case 2:
                    if ("layout/fragment_detail_watchlist_tab_0".equals(tag)) {
                        return new FragmentDetailWatchlistTabBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb2 = new StringBuilder("The tag for fragment_detail_watchlist_tab is invalid. Received: ");
                    sb2.append(tag);
                    throw new IllegalArgumentException(sb2.toString());
                case 3:
                    if ("layout/include_detail_header_watchlist_0".equals(tag)) {
                        return new IncludeDetailHeaderWatchlistBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb3 = new StringBuilder("The tag for include_detail_header_watchlist is invalid. Received: ");
                    sb3.append(tag);
                    throw new IllegalArgumentException(sb3.toString());
                case 4:
                    if ("layout/insights_fragment_0".equals(tag)) {
                        return new InsightsFragmentBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb4 = new StringBuilder("The tag for insights_fragment is invalid. Received: ");
                    sb4.append(tag);
                    throw new IllegalArgumentException(sb4.toString());
                case 5:
                    if (!"layout/layout_description_chart_0".equals(tag)) {
                        StringBuilder sb5 = new StringBuilder("The tag for layout_description_chart is invalid. Received: ");
                        sb5.append(tag);
                        throw new IllegalArgumentException(sb5.toString());
                    }
                    LayoutDescriptionChartBindingImpl layoutDescriptionChartBindingImpl = new LayoutDescriptionChartBindingImpl(dataBindingComponent, view);
                    int i6 = IsEnabledMessageCompanion + 83;
                    FlutterError = i6 % 128;
                    if (i6 % 2 == 0) {
                        return layoutDescriptionChartBindingImpl;
                    }
                    throw null;
                case 6:
                    if (!"layout/layout_line_description_chart_0".equals(tag)) {
                        StringBuilder sb6 = new StringBuilder("The tag for layout_line_description_chart is invalid. Received: ");
                        sb6.append(tag);
                        throw new IllegalArgumentException(sb6.toString());
                    }
                    LayoutLineDescriptionChartBindingImpl layoutLineDescriptionChartBindingImpl = new LayoutLineDescriptionChartBindingImpl(dataBindingComponent, view);
                    int i7 = IsEnabledMessageCompanion + 77;
                    FlutterError = i7 % 128;
                    if (i7 % 2 != 0) {
                        int i8 = 11 / 0;
                    }
                    return layoutLineDescriptionChartBindingImpl;
            }
        }
        int i9 = FlutterError + 99;
        IsEnabledMessageCompanion = i9 % 128;
        if (i9 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 37;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if (viewArr == null) {
            return null;
        }
        int i6 = i4 + 15;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        if (viewArr.length == 0) {
            return null;
        }
        int i8 = i4 + 107;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        if (ColorUtilsCompanion.get(i) <= 0) {
            return null;
        }
        int i10 = FlutterError + 5;
        IsEnabledMessageCompanion = i10 % 128;
        if (i10 % 2 == 0) {
            if (viewArr[1].getTag() != null) {
                return null;
            }
        } else if (viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str == null) {
            int i2 = IsEnabledMessageCompanion + 113;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtilsCompanion.get(str);
        int iIntValue = num != null ? num.intValue() : 0;
        int i4 = FlutterError + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 33;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.IsEnabledMessageCompanion.get(i);
        int i5 = IsEnabledMessageCompanion + 15;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(29);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.analysis.insight.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.booking.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.characteristic.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.header.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.onboarding.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.dynamic.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.exchange.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.custody.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.data.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.externalorder.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.order.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.pretrading.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.settings.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.simpletrading.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.stoptrading.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.suitabilityterm.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.termtrading.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.tradinginformation.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.turbotrading.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.warranty.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.widget.DataBinderMapperImpl());
        int i2 = IsEnabledMessageCompanion + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        static final SparseArray<String> IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(15);
            IsEnabledMessageCompanion = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "actionCardControl");
            sparseArray.put(2, "adapter");
            sparseArray.put(3, "candle");
            sparseArray.put(4, "clickCardControl");
            sparseArray.put(5, "contract");
            sparseArray.put(6, "control");
            sparseArray.put(7, TtmlNode.END);
            sparseArray.put(8, "indexListener");
            sparseArray.put(9, "isContainerVisible");
            sparseArray.put(10, "start");
            sparseArray.put(11, "viewmodel");
            sparseArray.put(12, "vm");
            sparseArray.put(13, "vo");
            sparseArray.put(14, "wd");
            int i = ColorUtilsCompanion + 13;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 0;
        static final HashMap<String, Integer> ColorUtilsCompanion;
        private static int IsEnabledMessage = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(6);
            ColorUtilsCompanion = map;
            map.put("layout/activity_watchlist_detail_0", Integer.valueOf(R.layout.IsEnabledMessage));
            map.put("layout/fragment_detail_watchlist_tab_0", Integer.valueOf(R.layout.FlutterError));
            map.put("layout/include_detail_header_watchlist_0", Integer.valueOf(R.layout.ColorUtils));
            map.put("layout/insights_fragment_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            map.put("layout/layout_description_chart_0", Integer.valueOf(R.layout.ToggleMessage));
            map.put("layout/layout_line_description_chart_0", Integer.valueOf(R.layout.ToggleMessageCompanion));
            int i = ColorUtils + 25;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                int i2 = 31 / 0;
            }
        }
    }
}
