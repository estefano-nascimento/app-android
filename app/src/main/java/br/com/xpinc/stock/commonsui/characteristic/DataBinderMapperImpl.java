package br.com.xpinc.stock.commonsui.characteristic;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.commonsui.characteristic.databinding.StockCharacteristicFragmentBindingImpl;
import br.com.xpinc.stock.commonsui.characteristic.databinding.StockCharacteristicItemBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final SparseIntArray FlutterError;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(2);
        FlutterError = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 1);
        sparseIntArray.put(R.layout.IsEnabledMessageCompanion, 2);
        int i = IsEnabledMessageCompanion + 69;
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
        int i3 = FlutterError.get(i);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i3 == 1) {
                if (!"layout/stock_characteristic_fragment_0".equals(tag)) {
                    StringBuilder sb = new StringBuilder("The tag for stock_characteristic_fragment is invalid. Received: ");
                    sb.append(tag);
                    throw new IllegalArgumentException(sb.toString());
                }
                StockCharacteristicFragmentBindingImpl stockCharacteristicFragmentBindingImpl = new StockCharacteristicFragmentBindingImpl(dataBindingComponent, view);
                int i4 = IsEnabledMessage + 63;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return stockCharacteristicFragmentBindingImpl;
            }
            int i6 = ColorUtilsCompanion + 53;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            if (i3 == 2) {
                if ("layout/stock_characteristic_item_0".equals(tag)) {
                    return new StockCharacteristicItemBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb2 = new StringBuilder("The tag for stock_characteristic_item is invalid. Received: ");
                sb2.append(tag);
                throw new IllegalArgumentException(sb2.toString());
            }
        }
        int i8 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr != null) {
            int i3 = ColorUtilsCompanion + 23;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            if (viewArr.length != 0) {
                int i6 = i4 + 111;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    FlutterError.get(i);
                    throw null;
                }
                if (FlutterError.get(i) > 0) {
                    int i7 = IsEnabledMessage + 109;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    if (viewArr[0].getTag() == null) {
                        throw new RuntimeException("view must have a tag");
                    }
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str != null) {
            Integer num = InnerLayoutIdLookup.ColorUtils.get(str);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }
        int i2 = IsEnabledMessage;
        int i3 = i2 + 59;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 65;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.IsEnabledMessage.get(i);
        int i5 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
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
        int i2 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return arrayList;
        }
        throw null;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int ColorUtilsCompanion = 0;
        static final SparseArray<String> IsEnabledMessage;
        private static int IsEnabledMessageCompanion = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            IsEnabledMessage = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "viewmodel");
            int i = ColorUtilsCompanion + 3;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 80 / 0;
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> ColorUtils;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(2);
            ColorUtils = map;
            map.put("layout/stock_characteristic_fragment_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            map.put("layout/stock_characteristic_item_0", Integer.valueOf(R.layout.IsEnabledMessageCompanion));
            int i = FlutterError + 39;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
