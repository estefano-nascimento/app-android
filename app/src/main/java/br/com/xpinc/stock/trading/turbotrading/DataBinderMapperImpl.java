package br.com.xpinc.stock.trading.turbotrading;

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
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static final SparseIntArray IsEnabledMessage = new SparseIntArray(0);
    private static int IsEnabledMessageCompanion = 1;

    static {
        int i = ColorUtils + 65;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 19;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            IsEnabledMessage.get(i);
            obj.hashCode();
            throw null;
        }
        if (IsEnabledMessage.get(i) > 0 && view.getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i4 = FlutterError + 81;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 69;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if (viewArr != null) {
            int i6 = i4 + 111;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            if (viewArr.length != 0 && IsEnabledMessage.get(i) > 0 && viewArr[0].getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i8 = ColorUtilsCompanion + 41;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 43;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.FlutterError.get(str);
        if (num == null) {
            return 0;
        }
        int i4 = FlutterError + 83;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return num.intValue();
        }
        num.intValue();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 25;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            InnerBrLookup.IsEnabledMessage.get(i);
            throw null;
        }
        String str = InnerBrLookup.IsEnabledMessage.get(i);
        int i4 = ColorUtilsCompanion + 47;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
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
        int i2 = FlutterError + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class InnerBrLookup {
        private static int FlutterError = 1;
        static final SparseArray<String> IsEnabledMessage;
        private static int IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            IsEnabledMessage = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "viewmodel");
            int i = IsEnabledMessageCompanion + 105;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                int i2 = 18 / 0;
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 0;
        static final HashMap<String, Integer> FlutterError = new HashMap<>(0);
        private static int IsEnabledMessageCompanion = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            int i = ColorUtils + 9;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
