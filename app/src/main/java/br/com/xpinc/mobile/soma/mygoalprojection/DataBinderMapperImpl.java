package br.com.xpinc.mobile.soma.mygoalprojection;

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
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static final SparseIntArray IsEnabledMessageCompanion = new SparseIntArray(0);

    static {
        int i = IsEnabledMessage + 89;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 99;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (IsEnabledMessageCompanion.get(i) <= 0) {
            return null;
        }
        int i5 = ColorUtils + 49;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        if (view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if (viewArr != null) {
            int i6 = i3 + 19;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            if (viewArr.length != 0 && IsEnabledMessageCompanion.get(i) > 0 && viewArr[0].getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i8 = ColorUtils + 83;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int iIntValue;
        int i = 2 % 2;
        if (str == null) {
            return 0;
        }
        Integer num = InnerLayoutIdLookup.IsEnabledMessage.get(str);
        if (num != null) {
            int i2 = ColorUtilsCompanion + 11;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                num.intValue();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i3 = ColorUtils + 47;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 81 / 0;
        }
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtils.get(i);
        if (i4 != 0) {
            return str;
        }
        int i5 = 93 / 0;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = ColorUtils + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtils;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            ColorUtils = sparseArray;
            sparseArray.put(0, "_all");
            int i = ColorUtilsCompanion + 59;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        static final HashMap<String, Integer> IsEnabledMessage = new HashMap<>(0);

        private InnerLayoutIdLookup() {
        }

        static {
            int i = ColorUtils + 103;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
