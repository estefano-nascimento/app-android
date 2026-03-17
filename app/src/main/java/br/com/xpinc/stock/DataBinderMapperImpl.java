package br.com.xpinc.stock;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.databinding.FragmentStockMarketTabBindingImpl;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static final SparseIntArray ColorUtilsCompanion;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.layout.FlutterError, 1);
        int i = IsEnabledMessage + 43;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion.get(i);
        Object obj = null;
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            int i4 = IsEnabledMessageCompanion;
            int i5 = i4 + 101;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            if (i3 == 1) {
                int i7 = i4 + 37;
                FlutterError = i7 % 128;
                if (i7 % 2 == 0) {
                    "layout/fragment_stock_market_tab_0".equals(tag);
                    obj.hashCode();
                    throw null;
                }
                if (!"layout/fragment_stock_market_tab_0".equals(tag)) {
                    StringBuilder sb = new StringBuilder("The tag for fragment_stock_market_tab is invalid. Received: ");
                    sb.append(tag);
                    throw new IllegalArgumentException(sb.toString());
                }
                FragmentStockMarketTabBindingImpl fragmentStockMarketTabBindingImpl = new FragmentStockMarketTabBindingImpl(dataBindingComponent, view);
                int i8 = FlutterError + 33;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    return fragmentStockMarketTabBindingImpl;
                }
                throw null;
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if (viewArr != null) {
            int i6 = i3 + 45;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                if (viewArr.length != 0 && ColorUtilsCompanion.get(i) > 0 && viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            } else {
                int length = viewArr.length;
                throw null;
            }
        }
        int i7 = IsEnabledMessageCompanion + 121;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        FlutterError = i2 % 128;
        int iIntValue = 0;
        if (i2 % 2 != 0 ? str == null : str == null) {
            return 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtilsCompanion.get(str);
        if (num != null) {
            int i3 = IsEnabledMessageCompanion + 115;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            iIntValue = num.intValue();
        }
        int i5 = IsEnabledMessageCompanion + 89;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return iIntValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 13;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.FlutterError.get(i);
        int i5 = FlutterError + 59;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(35);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.analysis.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.analysis.assetlist.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.analysis.insight.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.analysis.watchlistdetail.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.booking.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.characteristic.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.header.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.onboarding.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.dynamic.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.exchange.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.home.investment.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.management.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.searchasset.DataBinderMapperImpl());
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
        int i2 = FlutterError + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        static final SparseArray<String> FlutterError;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(18);
            FlutterError = sparseArray;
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
            sparseArray.put(11, "text");
            sparseArray.put(12, "title");
            sparseArray.put(13, "viewmodel");
            sparseArray.put(14, "vm");
            sparseArray.put(15, "vmMain");
            sparseArray.put(16, "vo");
            sparseArray.put(17, "wd");
            int i = IsEnabledMessage + 3;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 83 / 0;
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> ColorUtilsCompanion;
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(1);
            ColorUtilsCompanion = map;
            map.put("layout/fragment_stock_market_tab_0", Integer.valueOf(R.layout.FlutterError));
            int i = IsEnabledMessageCompanion + 105;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }
}
