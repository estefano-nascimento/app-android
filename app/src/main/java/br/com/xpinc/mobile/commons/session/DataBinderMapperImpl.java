package br.com.xpinc.mobile.commons.session;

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
    private static int FlutterError = 1;
    private static final SparseIntArray IsEnabledMessage = new SparseIntArray(0);
    private static int IsEnabledMessageCompanion;

    static {
        int i = ColorUtils + 79;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 85;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (IsEnabledMessage.get(i) <= 0) {
            return null;
        }
        int i5 = IsEnabledMessageCompanion + 89;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        if (view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr != null) {
            int i3 = FlutterError;
            int i4 = i3 + 7;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (viewArr.length != 0) {
                int i6 = i3 + 13;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    if (IsEnabledMessage.get(i) > 0 && viewArr[0].getTag() == null) {
                        throw new RuntimeException("view must have a tag");
                    }
                } else {
                    IsEnabledMessage.get(i);
                    throw null;
                }
            }
        }
        int i7 = FlutterError + 73;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (str == null) {
            int i5 = i2 + 107;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.FlutterError.get(str);
        if (num == null) {
            return 0;
        }
        int i7 = FlutterError + 13;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return num.intValue();
        }
        int i8 = 92 / 0;
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 33;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtilsCompanion.get(i);
        int i5 = IsEnabledMessageCompanion + 3;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 0;
        static final SparseArray<String> ColorUtilsCompanion;
        private static int FlutterError = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            ColorUtilsCompanion = sparseArray;
            sparseArray.put(0, "_all");
            int i = FlutterError + 83;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> FlutterError = new HashMap<>(0);
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            int i = IsEnabledMessage + 115;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
