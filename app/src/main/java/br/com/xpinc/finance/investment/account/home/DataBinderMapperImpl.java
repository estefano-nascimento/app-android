package br.com.xpinc.finance.investment.account.home;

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
    private static final SparseIntArray ColorUtilsCompanion = new SparseIntArray(0);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    static {
        int i = FlutterError + 27;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 77;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (ColorUtilsCompanion.get(i) > 0 && view.getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i5 = IsEnabledMessageCompanion + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr != null) {
            int i3 = IsEnabledMessageCompanion + 5;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            if (viewArr.length != 0 && ColorUtilsCompanion.get(i) > 0 && viewArr[0].getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i5 = ColorUtils + 107;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str != null) {
            Integer num = InnerLayoutIdLookup.IsEnabledMessageCompanion.get(str);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }
        int i2 = ColorUtils + 7;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 63 / 0;
        }
        return 0;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 95;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtils.get(i);
        int i5 = IsEnabledMessageCompanion + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(19);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.databinding.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.deeplinkhandler.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.bottomsheet.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.extensions.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.service.core.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.scheduled_list.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.ui.components.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financecomponenents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return arrayList;
        }
        throw null;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtils;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(6);
            ColorUtils = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "description");
            sparseArray.put(2, "title");
            sparseArray.put(3, "viewModel");
            sparseArray.put(4, "viewmodel");
            sparseArray.put(5, "vm");
            int i = IsEnabledMessageCompanion + 41;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        static final HashMap<String, Integer> IsEnabledMessageCompanion = new HashMap<>(0);

        private InnerLayoutIdLookup() {
        }

        static {
            int i = ColorUtils + 1;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }
}
