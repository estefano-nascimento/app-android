package br.com.xpinc.finance.transference.ui.components;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.ui.components.databinding.BottomSheetTransferAccountConfirmationBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final SparseIntArray FlutterError;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        FlutterError = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtils, 1);
        int i = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2;
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage + 87;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            i2 = FlutterError.get(i);
            int i5 = 90 / 0;
            if (i2 <= 0) {
                return null;
            }
        } else {
            i2 = FlutterError.get(i);
            if (i2 <= 0) {
                return null;
            }
        }
        int i6 = IsEnabledMessage + 35;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        if (i2 != 1) {
            return null;
        }
        int i8 = ColorUtils + 95;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        if ("layout/bottom_sheet_transfer_account_confirmation_0".equals(tag)) {
            return new BottomSheetTransferAccountConfirmationBindingImpl(dataBindingComponent, view);
        }
        StringBuilder sb = new StringBuilder("The tag for bottom_sheet_transfer_account_confirmation is invalid. Received: ");
        sb.append(tag);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr != null) {
            int i3 = IsEnabledMessage + 79;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            if (viewArr.length != 0 && FlutterError.get(i) > 0 && viewArr[0].getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i5 = IsEnabledMessage + 55;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (str == null) {
            return 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtils.get(str);
        int iIntValue = num != null ? num.intValue() : 0;
        int i4 = ColorUtils + 53;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iIntValue;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 75;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            InnerBrLookup.ColorUtils.get(i);
            obj.hashCode();
            throw null;
        }
        String str = InnerBrLookup.ColorUtils.get(i);
        int i4 = IsEnabledMessage + 101;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(12);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.bottomsheet.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financecomponenents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 87 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtils;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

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
            int i = IsEnabledMessage + 107;
            FlutterError = i % 128;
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
        static final HashMap<String, Integer> ColorUtils;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(1);
            ColorUtils = map;
            map.put("layout/bottom_sheet_transfer_account_confirmation_0", Integer.valueOf(R.layout.ColorUtils));
            int i = IsEnabledMessage + 41;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }
}
