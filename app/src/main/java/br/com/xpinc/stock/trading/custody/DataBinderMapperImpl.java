package br.com.xpinc.stock.trading.custody;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.custody.databinding.StockTradingCustodyFragmentBindingImpl;
import br.com.xpinc.stock.trading.custody.databinding.StockTradingCustodyItemBindingImpl;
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
        SparseIntArray sparseIntArray = new SparseIntArray(2);
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.layout.FlutterError, 1);
        sparseIntArray.put(R.layout.ColorUtils, 2);
        int i = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 51;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            ColorUtilsCompanion.get(i);
            throw null;
        }
        int i4 = ColorUtilsCompanion.get(i);
        if (i4 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i4 == 1) {
                if ("layout/stock_trading_custody_fragment_0".equals(tag)) {
                    return new StockTradingCustodyFragmentBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb = new StringBuilder("The tag for stock_trading_custody_fragment is invalid. Received: ");
                sb.append(tag);
                throw new IllegalArgumentException(sb.toString());
            }
            int i5 = FlutterError + 19;
            int i6 = i5 % 128;
            ColorUtils = i6;
            if (i5 % 2 == 0 ? i4 == 2 : i4 == 5) {
                int i7 = i6 + 11;
                FlutterError = i7 % 128;
                if (i7 % 2 == 0) {
                    "layout/stock_trading_custody_item_0".equals(tag);
                    obj.hashCode();
                    throw null;
                }
                if (!"layout/stock_trading_custody_item_0".equals(tag)) {
                    StringBuilder sb2 = new StringBuilder("The tag for stock_trading_custody_item is invalid. Received: ");
                    sb2.append(tag);
                    throw new IllegalArgumentException(sb2.toString());
                }
                StockTradingCustodyItemBindingImpl stockTradingCustodyItemBindingImpl = new StockTradingCustodyItemBindingImpl(dataBindingComponent, view);
                int i8 = ColorUtils + 71;
                FlutterError = i8 % 128;
                if (i8 % 2 != 0) {
                    return stockTradingCustodyItemBindingImpl;
                }
                obj.hashCode();
                throw null;
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (viewArr != null && viewArr.length != 0 && ColorUtilsCompanion.get(i) > 0) {
            int i5 = FlutterError + 105;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0 ? viewArr[0].getTag() == null : viewArr[1].getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i6 = FlutterError + 23;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int iIntValue = 0;
        if (str == null) {
            return 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtilsCompanion.get(str);
        if (num != null) {
            iIntValue = num.intValue();
            int i2 = FlutterError + 91;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = FlutterError + 113;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 23;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtils.get(i);
        if (i4 == 0) {
            return str;
        }
        int i5 = 97 / 0;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.header.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.exchange.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.widget.DataBinderMapperImpl());
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtils;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            ColorUtils = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "viewmodel");
            int i = ColorUtilsCompanion + 75;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                int i2 = 60 / 0;
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 0;
        static final HashMap<String, Integer> ColorUtilsCompanion;
        private static int FlutterError = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(2);
            ColorUtilsCompanion = map;
            map.put("layout/stock_trading_custody_fragment_0", Integer.valueOf(R.layout.FlutterError));
            map.put("layout/stock_trading_custody_item_0", Integer.valueOf(R.layout.ColorUtils));
            int i = ColorUtils + 101;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                int i2 = 4 / 0;
            }
        }
    }
}
