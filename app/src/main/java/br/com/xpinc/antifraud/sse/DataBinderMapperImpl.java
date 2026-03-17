package br.com.xpinc.antifraud.sse;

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
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final SparseIntArray FlutterError = new SparseIntArray(0);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        int i = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        if (FlutterError.get(i) > 0) {
            int i3 = ColorUtils + 21;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (view.getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i5 = ColorUtilsCompanion + 89;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 89;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if (viewArr != null) {
            int i6 = i4 + 63;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            if (viewArr.length != 0 && FlutterError.get(i) > 0) {
                int i8 = ColorUtils + 101;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                if (viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            }
        }
        int i10 = ColorUtilsCompanion + 57;
        ColorUtils = i10 % 128;
        int i11 = i10 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str == null) {
            int i2 = ColorUtils + 77;
            ColorUtilsCompanion = i2 % 128;
            return (i2 % 2 != 0 ? 1 : 0) ^ 1;
        }
        Integer num = InnerLayoutIdLookup.FlutterError.get(str);
        if (num == null) {
            return 0;
        }
        int iIntValue = num.intValue();
        int i3 = ColorUtils + 95;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 119;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            InnerBrLookup.ColorUtilsCompanion.get(i);
            throw null;
        }
        String str = InnerBrLookup.ColorUtilsCompanion.get(i);
        int i4 = ColorUtilsCompanion + 125;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 1;
        static final SparseArray<String> ColorUtilsCompanion;
        private static int IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            ColorUtilsCompanion = sparseArray;
            sparseArray.put(0, "_all");
            int i = IsEnabledMessageCompanion + 25;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> FlutterError = new HashMap<>(0);
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            int i = IsEnabledMessage + 109;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
