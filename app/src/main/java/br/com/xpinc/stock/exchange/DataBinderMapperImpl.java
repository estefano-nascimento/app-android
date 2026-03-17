package br.com.xpinc.stock.exchange;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static final SparseIntArray IsEnabledMessageCompanion = new SparseIntArray(0);

    static {
        int i = FlutterError + 49;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 25;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        if (IsEnabledMessageCompanion.get(i) > 0) {
            int i5 = ColorUtilsCompanion + 3;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                view.getTag();
                throw null;
            }
            if (view.getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i6 = ColorUtils + 87;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 47;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        if (viewArr != null) {
            int i5 = i3 + 75;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                if (viewArr.length != 0 && IsEnabledMessageCompanion.get(i) > 0 && viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            } else {
                int length = viewArr.length;
                throw null;
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 47;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtils.get(str);
        int iIntValue = num != null ? num.intValue() : 0;
        int i4 = ColorUtils + 95;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iIntValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 83;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            InnerBrLookup.ColorUtilsCompanion.get(i);
            throw null;
        }
        String str = InnerBrLookup.ColorUtilsCompanion.get(i);
        int i4 = ColorUtils + 117;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.shared.DataBinderMapperImpl());
        int i2 = ColorUtils + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtilsCompanion;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            ColorUtilsCompanion = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "viewmodel");
            int i = FlutterError + 37;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> ColorUtils = new HashMap<>(0);
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private InnerLayoutIdLookup() {
        }

        static {
            int i = ColorUtilsCompanion + 47;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }
}
