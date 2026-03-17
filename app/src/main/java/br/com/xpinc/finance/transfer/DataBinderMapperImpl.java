package br.com.xpinc.finance.transfer;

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
    private static int IsEnabledMessage;
    private static final SparseIntArray IsEnabledMessageCompanion = new SparseIntArray(0);

    static {
        int i = FlutterError + 49;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 63 / 0;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 117;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (IsEnabledMessageCompanion.get(i) > 0) {
            int i5 = ColorUtils + 105;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            if (view.getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i7 = ColorUtils + 15;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 39;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (viewArr == null || viewArr.length == 0 || IsEnabledMessageCompanion.get(i) <= 0) {
            return null;
        }
        int i5 = ColorUtils + 3;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            if (viewArr[1].getTag() != null) {
                return null;
            }
        } else if (viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0 ? str == null : str == null) {
            return 0;
        }
        Integer num = InnerLayoutIdLookup.FlutterError.get(str);
        if (num == null) {
            return 0;
        }
        int i3 = ColorUtils + 89;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return num.intValue();
        }
        int i4 = 7 / 0;
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.IsEnabledMessageCompanion.get(i);
        int i5 = IsEnabledMessage + 23;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 2 / 0;
        }
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(26);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.databinding.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.deeplinkhandler.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.bottomsheet.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.extensions.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.otp.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.service.core.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transfer.service.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.lobby.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.receipt.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.scheduled_list.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.ted.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.ui.components.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financecomponenents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = ColorUtils + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return arrayList;
        }
        throw null;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;
        static final SparseArray<String> IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(8);
            IsEnabledMessageCompanion = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "activityVM");
            sparseArray.put(2, "activityViewModel");
            sparseArray.put(3, "description");
            sparseArray.put(4, "title");
            sparseArray.put(5, "viewModel");
            sparseArray.put(6, "viewmodel");
            sparseArray.put(7, "vm");
            int i = IsEnabledMessage + 45;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        static final HashMap<String, Integer> FlutterError = new HashMap<>(0);

        private InnerLayoutIdLookup() {
        }

        static {
            int i = ColorUtils + 81;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 78 / 0;
            }
        }
    }
}
