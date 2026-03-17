package br.com.xpinc.stock.trading.order;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.order.databinding.StockTradingOrderFragmentBindingImpl;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 0;
    private static final SparseIntArray ColorUtilsCompanion;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 1);
        int i = FlutterError + 119;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion.get(i);
        if (i3 <= 0) {
            return null;
        }
        int i4 = ColorUtils + 95;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        if (i3 != 1) {
            return null;
        }
        int i6 = IsEnabledMessage + 21;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        if ("layout/stock_trading_order_fragment_0".equals(tag)) {
            return new StockTradingOrderFragmentBindingImpl(dataBindingComponent, view);
        }
        StringBuilder sb = new StringBuilder("The tag for stock_trading_order_fragment is invalid. Received: ");
        sb.append(tag);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 93;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if (viewArr == null) {
            return null;
        }
        int i6 = i3 + 61;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 10 / 0;
            if (viewArr.length == 0) {
                return null;
            }
        } else if (viewArr.length == 0) {
            return null;
        }
        if (ColorUtilsCompanion.get(i) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int iIntValue = 0;
        if (str == null) {
            return 0;
        }
        Integer num = InnerLayoutIdLookup.IsEnabledMessageCompanion.get(str);
        if (num != null) {
            int i2 = ColorUtils + 63;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iIntValue = num.intValue();
            int i4 = IsEnabledMessage + 53;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 4 / 2;
            }
        }
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        String str;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 15;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = InnerBrLookup.IsEnabledMessageCompanion.get(i);
            int i4 = 90 / 0;
        } else {
            str = InnerBrLookup.IsEnabledMessageCompanion.get(i);
        }
        int i5 = IsEnabledMessage + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 96 / 0;
        }
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(12);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.header.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.dynamic.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.exchange.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.data.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.externalorder.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.widget.DataBinderMapperImpl());
        int i2 = ColorUtils + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        static final SparseArray<String> IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(12);
            IsEnabledMessageCompanion = sparseArray;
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
            int i = ColorUtilsCompanion + 83;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        private static int FlutterError;
        static final HashMap<String, Integer> IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(1);
            IsEnabledMessageCompanion = map;
            map.put("layout/stock_trading_order_fragment_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            int i = FlutterError + 51;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }
}
