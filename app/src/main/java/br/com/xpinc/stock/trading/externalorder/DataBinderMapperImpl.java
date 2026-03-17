package br.com.xpinc.stock.trading.externalorder;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.externalorder.databinding.ActivityStockTradingExternalOrderBindingImpl;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final SparseIntArray IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 1);
        int i = ColorUtilsCompanion + 65;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 119;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            IsEnabledMessage.get(i);
            throw null;
        }
        int i4 = IsEnabledMessage.get(i);
        if (i4 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            int i5 = IsEnabledMessageCompanion + 39;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            if (i4 == 1) {
                if (!"layout/activity_stock_trading_external_order_0".equals(tag)) {
                    StringBuilder sb = new StringBuilder("The tag for activity_stock_trading_external_order is invalid. Received: ");
                    sb.append(tag);
                    throw new IllegalArgumentException(sb.toString());
                }
                ActivityStockTradingExternalOrderBindingImpl activityStockTradingExternalOrderBindingImpl = new ActivityStockTradingExternalOrderBindingImpl(dataBindingComponent, view);
                int i7 = FlutterError + 123;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                return activityStockTradingExternalOrderBindingImpl;
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr != null) {
            int i3 = IsEnabledMessageCompanion + 37;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            if (viewArr.length != 0 && IsEnabledMessage.get(i) > 0) {
                int i5 = IsEnabledMessageCompanion + 25;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0 ? viewArr[0].getTag() == null : viewArr[1].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            }
        }
        int i6 = FlutterError + 87;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 22 / 0;
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (str == null) {
            int i5 = i2 + 57;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtilsCompanion.get(str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 49;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            InnerBrLookup.IsEnabledMessageCompanion.get(i);
            throw null;
        }
        String str = InnerBrLookup.IsEnabledMessageCompanion.get(i);
        int i4 = FlutterError + 109;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(11);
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
        arrayList.add(new br.com.xpinc.stock.widget.DataBinderMapperImpl());
        int i2 = FlutterError + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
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
            int i = IsEnabledMessage + 115;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> ColorUtilsCompanion;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(1);
            ColorUtilsCompanion = map;
            map.put("layout/activity_stock_trading_external_order_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            int i = IsEnabledMessageCompanion + 29;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }
}
