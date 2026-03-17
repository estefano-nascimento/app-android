package br.com.xpinc.financeui.bankcontacts.contacts;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financeui.bankcontacts.contacts.databinding.ActivityBankContactDetailBindingImpl;
import br.com.xpinc.financeui.bankcontacts.contacts.databinding.ActivityBankContactsBindingImpl;
import br.com.xpinc.financeui.bankcontacts.contacts.databinding.BankContactDeletableItemViewBindingImpl;
import br.com.xpinc.financeui.bankcontacts.contacts.databinding.ViewFinanceChangeLimitBindingImpl;
import br.com.xpinc.financeui.bankcontacts.contacts.databinding.ViewFinanceItemContactHeaderBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final SparseIntArray FlutterError;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(5);
        FlutterError = sparseIntArray;
        sparseIntArray.put(R.layout.IsEnabledMessage, 1);
        sparseIntArray.put(R.layout.ColorUtils, 2);
        sparseIntArray.put(R.layout.IsEnabledMessageCompanion, 3);
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 4);
        sparseIntArray.put(R.layout.FlutterError, 5);
        int i = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 69 / 0;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError.get(i);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            int i4 = IsEnabledMessage;
            int i5 = i4 + 87;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0 ? i3 == 1 : i3 == 1) {
                if ("layout/activity_bank_contact_detail_0".equals(tag)) {
                    return new ActivityBankContactDetailBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb = new StringBuilder("The tag for activity_bank_contact_detail is invalid. Received: ");
                sb.append(tag);
                throw new IllegalArgumentException(sb.toString());
            }
            if (i3 == 2) {
                if ("layout/activity_bank_contacts_0".equals(tag)) {
                    return new ActivityBankContactsBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb2 = new StringBuilder("The tag for activity_bank_contacts is invalid. Received: ");
                sb2.append(tag);
                throw new IllegalArgumentException(sb2.toString());
            }
            if (i3 == 3) {
                if ("layout/bank_contact_deletable_item_view_0".equals(tag)) {
                    return new BankContactDeletableItemViewBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb3 = new StringBuilder("The tag for bank_contact_deletable_item_view is invalid. Received: ");
                sb3.append(tag);
                throw new IllegalArgumentException(sb3.toString());
            }
            int i6 = i4 + 55;
            int i7 = i6 % 128;
            ColorUtils = i7;
            if (i6 % 2 != 0 ? i3 == 4 : i3 == 4) {
                if ("layout/view_finance_change_limit_0".equals(tag)) {
                    return new ViewFinanceChangeLimitBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb4 = new StringBuilder("The tag for view_finance_change_limit is invalid. Received: ");
                sb4.append(tag);
                throw new IllegalArgumentException(sb4.toString());
            }
            if (i3 == 5) {
                int i8 = i7 + 27;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 != 0) {
                    "layout/view_finance_item_contact_header_0".equals(tag);
                    throw null;
                }
                if ("layout/view_finance_item_contact_header_0".equals(tag)) {
                    return new ViewFinanceItemContactHeaderBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb5 = new StringBuilder("The tag for view_finance_item_contact_header is invalid. Received: ");
                sb5.append(tag);
                throw new IllegalArgumentException(sb5.toString());
            }
        }
        int i9 = IsEnabledMessage + 29;
        ColorUtils = i9 % 128;
        int i10 = i9 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r4, android.view.View[] r5, int r6) {
        /*
            r3 = this;
            r4 = 2
            int r0 = r4 % r4
            int r0 = br.com.xpinc.financeui.bankcontacts.contacts.DataBinderMapperImpl.ColorUtils
            int r0 = r0 + 109
            int r1 = r0 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.DataBinderMapperImpl.IsEnabledMessage = r1
            int r0 = r0 % r4
            r2 = 0
            if (r0 == 0) goto L14
            int r0 = r2 / r2
            if (r5 == 0) goto L39
            goto L16
        L14:
            if (r5 == 0) goto L39
        L16:
            int r0 = r5.length
            if (r0 == 0) goto L39
            int r1 = r1 + 51
            int r0 = r1 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.DataBinderMapperImpl.ColorUtils = r0
            int r1 = r1 % r4
            android.util.SparseIntArray r0 = br.com.xpinc.financeui.bankcontacts.contacts.DataBinderMapperImpl.FlutterError
            int r6 = r0.get(r6)
            if (r6 <= 0) goto L39
            r5 = r5[r2]
            java.lang.Object r5 = r5.getTag()
            if (r5 == 0) goto L31
            goto L39
        L31:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r5 = "view must have a tag"
            r4.<init>(r5)
            throw r4
        L39:
            int r5 = br.com.xpinc.financeui.bankcontacts.contacts.DataBinderMapperImpl.ColorUtils
            int r5 = r5 + 69
            int r6 = r5 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.DataBinderMapperImpl.IsEnabledMessage = r6
            int r5 = r5 % r4
            r4 = 0
            if (r5 != 0) goto L46
            return r4
        L46:
            r4.hashCode()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.contacts.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View[], int):androidx.databinding.ViewDataBinding");
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
    
        if (r4 == null) goto L8;
     */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getLayoutId(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financeui.bankcontacts.contacts.DataBinderMapperImpl.ColorUtils
            int r1 = r1 + 123
            int r2 = r1 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.DataBinderMapperImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L14
            if (r4 != 0) goto L12
            goto L16
        L12:
            r2 = 1
            goto L17
        L14:
            if (r4 != 0) goto L17
        L16:
            return r2
        L17:
            java.util.HashMap<java.lang.String, java.lang.Integer> r1 = br.com.xpinc.financeui.bankcontacts.contacts.DataBinderMapperImpl.InnerLayoutIdLookup.ColorUtils
            java.lang.Object r4 = r1.get(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L36
            int r1 = br.com.xpinc.financeui.bankcontacts.contacts.DataBinderMapperImpl.IsEnabledMessage
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.DataBinderMapperImpl.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L31
            int r2 = r4.intValue()
            goto L36
        L31:
            r4.intValue()
            r4 = 0
            throw r4
        L36:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.contacts.DataBinderMapperImpl.getLayoutId(java.lang.String):int");
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 37;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.IsEnabledMessageCompanion.get(i);
        if (i4 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(17);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.databinding.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.deeplinkhandler.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.service.core.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financecomponenents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.bindingadapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = IsEnabledMessage + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 1;
        private static int FlutterError;
        static final SparseArray<String> IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(5);
            IsEnabledMessageCompanion = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "description");
            sparseArray.put(2, "title");
            sparseArray.put(3, "viewmodel");
            sparseArray.put(4, "vm");
            int i = ColorUtils + 71;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                int i2 = 70 / 0;
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> ColorUtils;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(5);
            ColorUtils = map;
            map.put("layout/activity_bank_contact_detail_0", Integer.valueOf(R.layout.IsEnabledMessage));
            map.put("layout/activity_bank_contacts_0", Integer.valueOf(R.layout.ColorUtils));
            map.put("layout/bank_contact_deletable_item_view_0", Integer.valueOf(R.layout.IsEnabledMessageCompanion));
            map.put("layout/view_finance_change_limit_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            map.put("layout/view_finance_item_contact_header_0", Integer.valueOf(R.layout.FlutterError));
            int i = IsEnabledMessage + 89;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 49 / 0;
            }
        }
    }
}
