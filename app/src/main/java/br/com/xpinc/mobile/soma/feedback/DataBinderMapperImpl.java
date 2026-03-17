package br.com.xpinc.mobile.soma.feedback;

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
    private static final SparseIntArray ColorUtilsCompanion = new SparseIntArray(0);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    static {
        int i = IsEnabledMessage + 45;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        if (ColorUtilsCompanion.get(i) > 0) {
            int i3 = FlutterError + 91;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                view.getTag();
                throw null;
            }
            if (view.getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i4 = IsEnabledMessageCompanion + 99;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 73;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if (viewArr != null) {
            int i6 = i4 + 111;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            if (viewArr.length != 0 && ColorUtilsCompanion.get(i) > 0 && viewArr[0].getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i8 = IsEnabledMessageCompanion + 117;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 57;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0 ? str == null : str == null) {
            int i4 = i2 + 101;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.IsEnabledMessageCompanion.get(str);
        if (num == null) {
            return 0;
        }
        int iIntValue = num.intValue();
        int i6 = IsEnabledMessageCompanion + 25;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 119;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.IsEnabledMessage.get(i);
        int i5 = FlutterError + 75;
        IsEnabledMessageCompanion = i5 % 128;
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
        int i2 = IsEnabledMessageCompanion + 47;
        FlutterError = i2 % 128;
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
            SparseArray<String> sparseArray = new SparseArray<>(1);
            IsEnabledMessage = sparseArray;
            sparseArray.put(0, "_all");
            int i = IsEnabledMessageCompanion + 53;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        static final HashMap<String, Integer> IsEnabledMessageCompanion = new HashMap<>(0);

        private InnerLayoutIdLookup() {
        }

        static {
            int i = ColorUtilsCompanion + 125;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }
}
