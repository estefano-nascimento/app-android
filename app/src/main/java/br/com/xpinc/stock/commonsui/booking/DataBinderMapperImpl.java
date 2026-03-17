package br.com.xpinc.stock.commonsui.booking;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.commonsui.booking.databinding.StockBookingFragmentBindingImpl;
import br.com.xpinc.stock.commonsui.booking.databinding.StockBookingItemBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static final SparseIntArray IsEnabledMessage;
    private static int IsEnabledMessageCompanion = 1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(2);
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtils, 1);
        sparseIntArray.put(R.layout.IsEnabledMessageCompanion, 2);
        int i = IsEnabledMessageCompanion + 49;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage.get(i);
        if (i3 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i4 = ColorUtilsCompanion;
        int i5 = i4 + 55;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0 ? i3 == 1 : i3 == 0) {
            if (!"layout/stock_booking_fragment_0".equals(tag)) {
                StringBuilder sb = new StringBuilder("The tag for stock_booking_fragment is invalid. Received: ");
                sb.append(tag);
                throw new IllegalArgumentException(sb.toString());
            }
            StockBookingFragmentBindingImpl stockBookingFragmentBindingImpl = new StockBookingFragmentBindingImpl(dataBindingComponent, view);
            int i6 = ColorUtils + 33;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 30 / 0;
            }
            return stockBookingFragmentBindingImpl;
        }
        if (i3 != 2) {
            return null;
        }
        int i8 = i4 + 53;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        if ("layout/stock_booking_item_0".equals(tag)) {
            return new StockBookingItemBindingImpl(dataBindingComponent, view);
        }
        StringBuilder sb2 = new StringBuilder("The tag for stock_booking_item is invalid. Received: ");
        sb2.append(tag);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr != null) {
            int i3 = ColorUtils;
            int i4 = i3 + 105;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (viewArr.length != 0) {
                int i6 = i3 + 7;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                if (IsEnabledMessage.get(i) > 0 && viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            }
        }
        int i8 = ColorUtils + 41;
        ColorUtilsCompanion = i8 % 128;
        Object obj = null;
        if (i8 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 103;
            ColorUtils = i2 % 128;
            return i2 % 2 != 0 ? 1 : 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtils.get(str);
        if (num == null) {
            return 0;
        }
        int i3 = ColorUtilsCompanion + 95;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int iIntValue = num.intValue();
        if (i4 != 0) {
            int i5 = 77 / 0;
        }
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 95;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            InnerBrLookup.ColorUtils.get(i);
            throw null;
        }
        String str = InnerBrLookup.ColorUtils.get(i);
        int i4 = ColorUtilsCompanion + 51;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.exchange.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.widget.DataBinderMapperImpl());
        int i2 = ColorUtilsCompanion + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 18 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtils;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            ColorUtils = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "viewmodel");
            int i = IsEnabledMessage + 125;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                int i2 = 81 / 0;
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> ColorUtils;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(2);
            ColorUtils = map;
            map.put("layout/stock_booking_fragment_0", Integer.valueOf(R.layout.ColorUtils));
            map.put("layout/stock_booking_item_0", Integer.valueOf(R.layout.IsEnabledMessageCompanion));
            int i = ColorUtilsCompanion + 15;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }
}
