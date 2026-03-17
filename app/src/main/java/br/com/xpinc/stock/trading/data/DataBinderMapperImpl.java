package br.com.xpinc.stock.trading.data;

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
    private static int ColorUtilsCompanion = 1;
    private static final SparseIntArray FlutterError = new SparseIntArray(0);
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    static {
        int i = ColorUtils + 109;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (FlutterError.get(i) <= 0) {
            return null;
        }
        int i5 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        if (view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        Object obj = null;
        if (viewArr != null) {
            int i3 = ColorUtilsCompanion + 73;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                int length = viewArr.length;
                obj.hashCode();
                throw null;
            }
            if (viewArr.length != 0 && FlutterError.get(i) > 0) {
                int i4 = IsEnabledMessage + 11;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                if (viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            }
        }
        int i6 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 87 / 0;
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int iIntValue;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (str == null) {
            int i5 = i3 + 81;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.FlutterError.get(str);
        if (num != null) {
            int i7 = IsEnabledMessage + 89;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            iIntValue = num.intValue();
            if (i8 == 0) {
                int i9 = 93 / 0;
            }
        } else {
            iIntValue = 0;
        }
        int i10 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 29 / 0;
        }
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.IsEnabledMessage.get(i);
        int i5 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        int i2 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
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
            int i = ColorUtilsCompanion + 3;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 70 / 0;
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtilsCompanion = 0;
        static final HashMap<String, Integer> FlutterError = new HashMap<>(0);
        private static int IsEnabledMessageCompanion = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            int i = IsEnabledMessageCompanion + 45;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
