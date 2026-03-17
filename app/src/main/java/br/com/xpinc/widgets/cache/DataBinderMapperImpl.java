package br.com.xpinc.widgets.cache;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static final SparseIntArray IsEnabledMessageCompanion = new SparseIntArray(0);

    static {
        int i = IsEnabledMessage + 13;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        if (IsEnabledMessageCompanion.get(i) > 0) {
            int i3 = ColorUtilsCompanion + 11;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            if (view.getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i5 = ColorUtilsCompanion + 51;
        FlutterError = i5 % 128;
        Object obj = null;
        if (i5 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 83;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        Object obj = null;
        if (viewArr != null) {
            int i6 = i4 + 39;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int length = viewArr.length;
                obj.hashCode();
                throw null;
            }
            if (viewArr.length != 0 && IsEnabledMessageCompanion.get(i) > 0) {
                int i7 = ColorUtilsCompanion + 37;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                if (viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str == null) {
            int i2 = FlutterError + 55;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 != 0 ? 1 : 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtils.get(str);
        if (num == null) {
            return 0;
        }
        int i3 = ColorUtilsCompanion + 77;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int iIntValue = num.intValue();
        int i5 = ColorUtilsCompanion + 5;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        String str;
        int i2 = 2 % 2;
        int i3 = FlutterError + 3;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = InnerBrLookup.IsEnabledMessageCompanion.get(i);
            int i4 = 87 / 0;
        } else {
            str = InnerBrLookup.IsEnabledMessageCompanion.get(i);
        }
        int i5 = FlutterError + 25;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 11 / 0;
        }
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.widgets.core.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.widgets.shared.DataBinderMapperImpl());
        int i2 = ColorUtilsCompanion + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        static final SparseArray<String> IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            IsEnabledMessageCompanion = sparseArray;
            sparseArray.put(0, "_all");
            int i = ColorUtilsCompanion + 95;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> ColorUtils = new HashMap<>(0);
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            int i = IsEnabledMessageCompanion + 77;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }
}
