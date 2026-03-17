package br.com.xpinc.widgets.shared;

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
    private static int FlutterError = 0;
    private static final SparseIntArray IsEnabledMessage = new SparseIntArray(0);
    private static int IsEnabledMessageCompanion = 1;

    static {
        int i = IsEnabledMessageCompanion + 71;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 2 / 0;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 63;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (IsEnabledMessage.get(i) > 0 && view.getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i5 = ColorUtilsCompanion + 39;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        Object obj = null;
        if (viewArr != null) {
            int i3 = ColorUtils + 97;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            if (viewArr.length != 0) {
                int i6 = i4 + 67;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    if (IsEnabledMessage.get(i) > 0 && viewArr[0].getTag() == null) {
                        throw new RuntimeException("view must have a tag");
                    }
                } else {
                    IsEnabledMessage.get(i);
                    obj.hashCode();
                    throw null;
                }
            }
        }
        int i7 = ColorUtils + 3;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str != null) {
            Integer num = InnerLayoutIdLookup.ColorUtilsCompanion.get(str);
            if (num == null) {
                return 0;
            }
            int i2 = ColorUtilsCompanion + 67;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return num.intValue();
        }
        int i4 = ColorUtils + 11;
        int i5 = i4 % 128;
        ColorUtilsCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 81;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return 0;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 3;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtils.get(i);
        if (i4 == 0) {
            int i5 = 21 / 0;
        }
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.widgets.core.DataBinderMapperImpl());
        int i2 = ColorUtilsCompanion + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtils;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            ColorUtils = sparseArray;
            sparseArray.put(0, "_all");
            int i = IsEnabledMessage + 71;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 0;
        static final HashMap<String, Integer> ColorUtilsCompanion = new HashMap<>(0);
        private static int IsEnabledMessage = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            int i = IsEnabledMessage + 51;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
