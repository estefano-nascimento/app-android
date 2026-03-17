package br.com.xpinc.mobile.soma.widgets;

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
    private static final SparseIntArray FlutterError = new SparseIntArray(0);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        int i = ColorUtilsCompanion + 87;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (FlutterError.get(i) > 0) {
            int i5 = IsEnabledMessage + 101;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            if (view.getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i7 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 25;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if (viewArr == null) {
            return null;
        }
        int i6 = i3 + 49;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        if (viewArr.length == 0 || FlutterError.get(i) <= 0) {
            return null;
        }
        int i8 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        if (viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int iIntValue;
        int i = 2 % 2;
        if (str == null) {
            int i2 = IsEnabledMessage + 113;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 != 0 ? 1 : 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtils.get(str);
        if (num != null) {
            iIntValue = num.intValue();
            int i3 = IsEnabledMessage + 9;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            iIntValue = 0;
        }
        int i5 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 24 / 0;
        }
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtils.get(i);
        int i5 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        int i2 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtils;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            ColorUtils = sparseArray;
            sparseArray.put(0, "_all");
            int i = IsEnabledMessageCompanion + 55;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> ColorUtils = new HashMap<>(0);
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            int i = IsEnabledMessage + 117;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
