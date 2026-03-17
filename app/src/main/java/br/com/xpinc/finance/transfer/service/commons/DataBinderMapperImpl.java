package br.com.xpinc.finance.transfer.service.commons;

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
    private static final SparseIntArray ColorUtils = new SparseIntArray(0);
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    static {
        int i = FlutterError + 97;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (ColorUtils.get(i) > 0) {
            int i5 = ColorUtilsCompanion + 91;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                view.getTag();
                throw null;
            }
            if (view.getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i6 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr != null && viewArr.length != 0) {
            int i3 = IsEnabledMessageCompanion + 125;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (ColorUtils.get(i) > 0) {
                int i5 = IsEnabledMessageCompanion + 107;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                if (viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            }
        }
        int i7 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int iIntValue = 0;
        if (str == null) {
            return 0;
        }
        Integer num = InnerLayoutIdLookup.IsEnabledMessage.get(str);
        if (num != null) {
            int i2 = ColorUtilsCompanion + 25;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iIntValue = num.intValue();
        }
        int i4 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtils.get(i);
        int i5 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(14);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.service.core.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financecomponenents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtils;
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(5);
            ColorUtils = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "description");
            sparseArray.put(2, "title");
            sparseArray.put(3, "viewmodel");
            sparseArray.put(4, "vm");
            int i = FlutterError + 15;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 27 / 0;
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        static final HashMap<String, Integer> IsEnabledMessage = new HashMap<>(0);

        private InnerLayoutIdLookup() {
        }

        static {
            int i = FlutterError + 61;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }
}
