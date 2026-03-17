package br.com.xpinc.stock.trading.termtrading;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.termtrading.databinding.StockTradingTermTradeFragmentBindingImpl;
import br.com.xpinc.stock.trading.termtrading.databinding.StockTradingTermTradeItemBindingImpl;
import br.com.xpinc.stock.trading.termtrading.databinding.StockTradingTermTradeListLoadingItemBindingImpl;
import br.com.xpinc.stock.trading.termtrading.databinding.StockTradingTermTradeListLoadingStateBindingImpl;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static final SparseIntArray IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(4);
        IsEnabledMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.layout.IsEnabledMessageCompanion, 1);
        sparseIntArray.put(R.layout.ColorUtils, 2);
        sparseIntArray.put(R.layout.FlutterError, 3);
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 4);
        int i = ColorUtilsCompanion + 13;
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
        int i3 = IsEnabledMessageCompanion.get(i);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i3 == 1) {
                if ("layout/stock_trading_term_trade_fragment_0".equals(tag)) {
                    return new StockTradingTermTradeFragmentBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb = new StringBuilder("The tag for stock_trading_term_trade_fragment is invalid. Received: ");
                sb.append(tag);
                throw new IllegalArgumentException(sb.toString());
            }
            int i4 = FlutterError;
            int i5 = i4 + 53;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            if (i3 == 2) {
                if ("layout/stock_trading_term_trade_item_0".equals(tag)) {
                    return new StockTradingTermTradeItemBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb2 = new StringBuilder("The tag for stock_trading_term_trade_item is invalid. Received: ");
                sb2.append(tag);
                throw new IllegalArgumentException(sb2.toString());
            }
            if (i3 == 3) {
                if ("layout/stock_trading_term_trade_list_loading_item_0".equals(tag)) {
                    return new StockTradingTermTradeListLoadingItemBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb3 = new StringBuilder("The tag for stock_trading_term_trade_list_loading_item is invalid. Received: ");
                sb3.append(tag);
                throw new IllegalArgumentException(sb3.toString());
            }
            int i7 = i4 + 1;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 == 0 ? i3 == 4 : i3 == 5) {
                if ("layout/stock_trading_term_trade_list_loading_state_0".equals(tag)) {
                    return new StockTradingTermTradeListLoadingStateBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb4 = new StringBuilder("The tag for stock_trading_term_trade_list_loading_state is invalid. Received: ");
                sb4.append(tag);
                throw new IllegalArgumentException(sb4.toString());
            }
        }
        int i8 = FlutterError + 97;
        IsEnabledMessage = i8 % 128;
        if (i8 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 73;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        if (viewArr != null) {
            int i5 = i3 + 103;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            if (viewArr.length != 0 && IsEnabledMessageCompanion.get(i) > 0 && viewArr[0].getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str == null) {
            int i2 = FlutterError + 11;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 != 0 ? 1 : 0;
        }
        Integer num = InnerLayoutIdLookup.FlutterError.get(str);
        if (num == null) {
            return 0;
        }
        int i3 = IsEnabledMessage + 101;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int iIntValue = num.intValue();
        if (i4 == 0) {
            int i5 = 25 / 0;
        }
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtils.get(i);
        int i5 = FlutterError + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(10);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.header.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.dynamic.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.exchange.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.widget.DataBinderMapperImpl());
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtils;
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(12);
            ColorUtils = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "actionCardControl");
            sparseArray.put(2, "adapter");
            sparseArray.put(3, "clickCardControl");
            sparseArray.put(4, "contract");
            sparseArray.put(5, "control");
            sparseArray.put(6, TtmlNode.END);
            sparseArray.put(7, "indexListener");
            sparseArray.put(8, "start");
            sparseArray.put(9, "viewmodel");
            sparseArray.put(10, "vm");
            sparseArray.put(11, "vo");
            int i = IsEnabledMessageCompanion + 117;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtilsCompanion = 1;
        static final HashMap<String, Integer> FlutterError;
        private static int IsEnabledMessage;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(4);
            FlutterError = map;
            map.put("layout/stock_trading_term_trade_fragment_0", Integer.valueOf(R.layout.IsEnabledMessageCompanion));
            map.put("layout/stock_trading_term_trade_item_0", Integer.valueOf(R.layout.ColorUtils));
            map.put("layout/stock_trading_term_trade_list_loading_item_0", Integer.valueOf(R.layout.FlutterError));
            map.put("layout/stock_trading_term_trade_list_loading_state_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            int i = IsEnabledMessage + 15;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }
}
