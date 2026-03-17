package br.com.xpinc.di;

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
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        int i = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 21;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            ColorUtils.get(i);
            throw null;
        }
        if (ColorUtils.get(i) > 0) {
            int i4 = FlutterError + 105;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (view.getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i6 = ColorUtilsCompanion + 123;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 25 / 0;
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        Object obj = null;
        if (viewArr != null) {
            int i3 = FlutterError + 107;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                if (viewArr.length != 0 && ColorUtils.get(i) > 0) {
                    int i4 = ColorUtilsCompanion + 51;
                    FlutterError = i4 % 128;
                    if (i4 % 2 == 0 ? viewArr[0].getTag() == null : viewArr[1].getTag() == null) {
                        throw new RuntimeException("view must have a tag");
                    }
                }
            } else {
                int length = viewArr.length;
                obj.hashCode();
                throw null;
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str == null) {
            int i2 = FlutterError + 35;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 == 0 ? 1 : 0;
        }
        Integer num = InnerLayoutIdLookup.IsEnabledMessageCompanion.get(str);
        if (num == null) {
            return 0;
        }
        int i3 = ColorUtilsCompanion + 119;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return num.intValue();
        }
        int i4 = 58 / 0;
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 67;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            InnerBrLookup.ColorUtils.get(i);
            obj.hashCode();
            throw null;
        }
        String str = InnerBrLookup.ColorUtils.get(i);
        int i4 = FlutterError + 29;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(39);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.antifraud.antifraud.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.antifraud.sse.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.databinding.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.deeplinkhandler.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.digitalaccount.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.bottomsheet.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.extensions.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.otp.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.investment.account.home.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.pix.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.service.core.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transfer.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transfer.service.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.lobby.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.receipt.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.scheduled_list.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.ted.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.ui.components.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financecomponenents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.contacts.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.facialbiometrics.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.pix.pix_charge.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.pix.pix_receipts.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.pix.selectkeytype.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.pix.withdraw.DataBinderMapperImpl());
        int i2 = FlutterError + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtils;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(8);
            ColorUtils = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "activityVM");
            sparseArray.put(2, "activityViewModel");
            sparseArray.put(3, "description");
            sparseArray.put(4, "title");
            sparseArray.put(5, "viewModel");
            sparseArray.put(6, "viewmodel");
            sparseArray.put(7, "vm");
            int i = IsEnabledMessageCompanion + 23;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        static final HashMap<String, Integer> IsEnabledMessageCompanion = new HashMap<>(0);

        private InnerLayoutIdLookup() {
        }

        static {
            int i = ColorUtilsCompanion + 81;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }
}
