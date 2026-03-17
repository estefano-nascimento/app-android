package br.com.xpinc.stock.trading.tradinginformation;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.tradinginformation.databinding.StockTradingInformationFragmentBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray ColorUtils;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        ColorUtils = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtils, 1);
        int i = IsEnabledMessage + 57;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils.get(i);
        if (i3 <= 0) {
            return null;
        }
        int i4 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i6 = IsEnabledMessageCompanion;
        int i7 = i6 + 109;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        if (i3 != 1) {
            return null;
        }
        int i9 = i6 + 23;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        if ("layout/stock_trading_information_fragment_0".equals(tag)) {
            return new StockTradingInformationFragmentBindingImpl(dataBindingComponent, view);
        }
        StringBuilder sb = new StringBuilder("The tag for stock_trading_information_fragment is invalid. Received: ");
        sb.append(tag);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr != null) {
            int i3 = ColorUtilsCompanion + 11;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (viewArr.length != 0 && ColorUtils.get(i) > 0) {
                int i5 = IsEnabledMessageCompanion + 5;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0 ? viewArr[0].getTag() == null : viewArr[1].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            }
        }
        int i6 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 66 / 0;
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (str == null) {
            int i5 = i2 + 53;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.FlutterError.get(str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtilsCompanion.get(i);
        if (i4 == 0) {
            int i5 = 92 / 0;
        }
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.exchange.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.widget.DataBinderMapperImpl());
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 27 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 1;
        static final SparseArray<String> ColorUtilsCompanion;
        private static int IsEnabledMessage;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            ColorUtilsCompanion = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "viewmodel");
            int i = IsEnabledMessage + 35;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 0;
        static final HashMap<String, Integer> FlutterError;
        private static int IsEnabledMessage = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(1);
            FlutterError = map;
            map.put("layout/stock_trading_information_fragment_0", Integer.valueOf(R.layout.ColorUtils));
            int i = IsEnabledMessage + 25;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                int i2 = 94 / 0;
            }
        }
    }
}
