package br.com.xpinc.mobile.commons.bindingadapters;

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
    private static int FlutterError = 0;
    private static final SparseIntArray IsEnabledMessage = new SparseIntArray(0);
    private static int IsEnabledMessageCompanion = 1;

    static {
        int i = ColorUtils + 103;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        if (IsEnabledMessage.get(i) > 0) {
            int i3 = ColorUtilsCompanion + 99;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            if (view.getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i5 = ColorUtilsCompanion + 13;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 68 / 0;
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 29;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (viewArr != null) {
            int i5 = i4 + 91;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            if (viewArr.length != 0) {
                int i7 = i4 + 21;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    IsEnabledMessage.get(i);
                    throw null;
                }
                if (IsEnabledMessage.get(i) > 0) {
                    int i8 = FlutterError + 21;
                    ColorUtilsCompanion = i8 % 128;
                    if (i8 % 2 != 0 ? viewArr[0].getTag() == null : viewArr[1].getTag() == null) {
                        throw new RuntimeException("view must have a tag");
                    }
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        Integer num;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (str == null || (num = InnerLayoutIdLookup.IsEnabledMessageCompanion.get(str)) == null) {
            return 0;
        }
        int i4 = ColorUtilsCompanion + 41;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return num.intValue();
        }
        num.intValue();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 31;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.IsEnabledMessageCompanion.get(i);
        int i5 = FlutterError + 11;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 34 / 0;
        }
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 32 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 1;
        private static int FlutterError;
        static final SparseArray<String> IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            IsEnabledMessageCompanion = sparseArray;
            sparseArray.put(0, "_all");
            int i = ColorUtils + 89;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        static final HashMap<String, Integer> IsEnabledMessageCompanion = new HashMap<>(0);

        private InnerLayoutIdLookup() {
        }

        static {
            int i = ColorUtilsCompanion + 113;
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
