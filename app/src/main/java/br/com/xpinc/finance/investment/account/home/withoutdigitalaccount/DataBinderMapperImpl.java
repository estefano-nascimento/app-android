package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.databinding.FragmentInvestmentAccountHomeWithoutActivationBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static final SparseIntArray IsEnabledMessage;
    private static int IsEnabledMessageCompanion = 1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.layout.FlutterError, 1);
        int i = FlutterError + 117;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            IsEnabledMessage.get(i);
            throw null;
        }
        int i4 = IsEnabledMessage.get(i);
        if (i4 > 0) {
            int i5 = IsEnabledMessageCompanion + 107;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i4 == 1) {
                int i7 = ColorUtilsCompanion + 115;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                if ("layout/fragment_investment_account_home_without_activation_0".equals(tag)) {
                    return new FragmentInvestmentAccountHomeWithoutActivationBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb = new StringBuilder("The tag for fragment_investment_account_home_without_activation is invalid. Received: ");
                sb.append(tag);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        int i9 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r6, android.view.View[] r7, int r8) {
        /*
            r5 = this;
            r6 = 2
            int r0 = r6 % r6
            r0 = 0
            if (r7 == 0) goto L44
            int r1 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.DataBinderMapperImpl.ColorUtilsCompanion = r2
            int r1 = r1 % r6
            r3 = 0
            if (r1 == 0) goto L19
            int r1 = r7.length
            r4 = 86
            int r4 = r4 / r3
            if (r1 == 0) goto L44
            goto L1c
        L19:
            int r1 = r7.length
            if (r1 == 0) goto L44
        L1c:
            int r2 = r2 + 49
            int r1 = r2 % 128
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.DataBinderMapperImpl.IsEnabledMessageCompanion = r1
            int r2 = r2 % r6
            if (r2 == 0) goto L3e
            android.util.SparseIntArray r1 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.DataBinderMapperImpl.IsEnabledMessage
            int r8 = r1.get(r8)
            if (r8 <= 0) goto L44
            r7 = r7[r3]
            java.lang.Object r7 = r7.getTag()
            if (r7 == 0) goto L36
            goto L44
        L36:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.String r7 = "view must have a tag"
            r6.<init>(r7)
            throw r6
        L3e:
            android.util.SparseIntArray r6 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.DataBinderMapperImpl.IsEnabledMessage
            r6.get(r8)
            throw r0
        L44:
            int r7 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r7 = r7 + 57
            int r8 = r7 % 128
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.DataBinderMapperImpl.ColorUtilsCompanion = r8
            int r7 = r7 % r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View[], int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 13;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.IsEnabledMessage.get(str);
        if (num == null) {
            return 0;
        }
        int i4 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            InnerBrLookup.ColorUtilsCompanion.get(i);
            obj.hashCode();
            throw null;
        }
        String str = InnerBrLookup.ColorUtilsCompanion.get(i);
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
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
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtilsCompanion;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(6);
            ColorUtilsCompanion = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "description");
            sparseArray.put(2, "title");
            sparseArray.put(3, "viewModel");
            sparseArray.put(4, "viewmodel");
            sparseArray.put(5, "vm");
            int i = IsEnabledMessageCompanion + 5;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtilsCompanion = 1;
        static final HashMap<String, Integer> IsEnabledMessage;
        private static int IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(1);
            IsEnabledMessage = map;
            map.put("layout/fragment_investment_account_home_without_activation_0", Integer.valueOf(R.layout.FlutterError));
            int i = ColorUtilsCompanion + 63;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
