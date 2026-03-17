package br.com.xpinc.widgets.core;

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
    private static final SparseIntArray ColorUtils = new SparseIntArray(0);
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        int i = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        if (ColorUtils.get(i) > 0) {
            int i3 = FlutterError + 43;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (view.getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i5 = FlutterError + 19;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        Object obj = null;
        if (viewArr != null) {
            int i3 = ColorUtilsCompanion + 115;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                if (viewArr.length != 0 && ColorUtils.get(i) > 0 && viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            } else {
                int length = viewArr.length;
                throw null;
            }
        }
        int i4 = FlutterError + 11;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str == null) {
            int i2 = FlutterError + 25;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.FlutterError.get(str);
        if (num == null) {
            return 0;
        }
        int i4 = FlutterError + 5;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 23;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.IsEnabledMessage.get(i);
        int i5 = ColorUtilsCompanion + 89;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 98 / 0;
        }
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
            SparseArray<String> sparseArray = new SparseArray<>(1);
            IsEnabledMessage = sparseArray;
            sparseArray.put(0, "_all");
            int i = IsEnabledMessageCompanion + 117;
            FlutterError = i % 128;
            int i2 = i % 2;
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
            int i = IsEnabledMessageCompanion + 55;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }
}
