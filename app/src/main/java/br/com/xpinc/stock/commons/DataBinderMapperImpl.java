package br.com.xpinc.stock.commons;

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
    private static int FlutterError = 0;
    private static final SparseIntArray IsEnabledMessage = new SparseIntArray(0);
    private static int IsEnabledMessageCompanion = 1;

    static {
        int i = ColorUtilsCompanion + 53;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 76 / 0;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        Object obj = null;
        if (IsEnabledMessage.get(i) > 0) {
            int i3 = IsEnabledMessageCompanion + 97;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                view.getTag();
                obj.hashCode();
                throw null;
            }
            if (view.getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i4 = IsEnabledMessageCompanion + 17;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 73;
        IsEnabledMessageCompanion = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (viewArr != null && viewArr.length != 0) {
            int i5 = i3 + 43;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                if (IsEnabledMessage.get(i) > 0) {
                    int i6 = IsEnabledMessageCompanion + 99;
                    FlutterError = i6 % 128;
                    if (i6 % 2 == 0 ? viewArr[0].getTag() == null : viewArr[0].getTag() == null) {
                        throw new RuntimeException("view must have a tag");
                    }
                }
            } else {
                IsEnabledMessage.get(i);
                throw null;
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str == null) {
            int i2 = IsEnabledMessageCompanion + 71;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.FlutterError.get(str);
        if (num == null) {
            return 0;
        }
        int i4 = IsEnabledMessageCompanion + 5;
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
        int i3 = IsEnabledMessageCompanion + 63;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.FlutterError.get(i);
        if (i4 != 0) {
            int i5 = 83 / 0;
        }
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(15);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.shared.legacy.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.antifraud.antifraud.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.antifraud.sse.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.bindingadapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.facialbiometrics.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.feedback.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.mygoalprojection.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = IsEnabledMessageCompanion + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 16 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 1;
        static final SparseArray<String> FlutterError;
        private static int IsEnabledMessage;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            FlutterError = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "viewmodel");
            int i = ColorUtils + 97;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                int i2 = 22 / 0;
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 0;
        static final HashMap<String, Integer> FlutterError = new HashMap<>(0);
        private static int IsEnabledMessageCompanion = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            int i = ColorUtils + 3;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
