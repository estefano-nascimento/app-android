package br.com.xpinc.finance.transference.receipt;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.receipt.databinding.ActivityCollapsedTransferReceiptBindingImpl;
import br.com.xpinc.finance.transference.receipt.databinding.ActivityExpandedTransferReceiptBindingImpl;
import br.com.xpinc.finance.transference.receipt.databinding.ActivitySimplifiedTransferenceReceiptBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static final SparseIntArray IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(3);
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.layout.FlutterError, 1);
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 2);
        sparseIntArray.put(R.layout.IsEnabledMessage, 3);
        int i = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 19 / 0;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage.get(i);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i3 == 1) {
                if ("layout/activity_collapsed_transfer_receipt_0".equals(tag)) {
                    return new ActivityCollapsedTransferReceiptBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb = new StringBuilder("The tag for activity_collapsed_transfer_receipt is invalid. Received: ");
                sb.append(tag);
                throw new IllegalArgumentException(sb.toString());
            }
            if (i3 == 2) {
                if (!"layout/activity_expanded_transfer_receipt_0".equals(tag)) {
                    StringBuilder sb2 = new StringBuilder("The tag for activity_expanded_transfer_receipt is invalid. Received: ");
                    sb2.append(tag);
                    throw new IllegalArgumentException(sb2.toString());
                }
                ActivityExpandedTransferReceiptBindingImpl activityExpandedTransferReceiptBindingImpl = new ActivityExpandedTransferReceiptBindingImpl(dataBindingComponent, view);
                int i4 = FlutterError + 33;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return activityExpandedTransferReceiptBindingImpl;
                }
                throw null;
            }
            int i5 = FlutterError + 11;
            int i6 = i5 % 128;
            ColorUtils = i6;
            if (i5 % 2 != 0 ? i3 == 3 : i3 == 2) {
                int i7 = i6 + 67;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                if ("layout/activity_simplified_transference_receipt_0".equals(tag)) {
                    return new ActivitySimplifiedTransferenceReceiptBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb3 = new StringBuilder("The tag for activity_simplified_transference_receipt is invalid. Received: ");
                sb3.append(tag);
                throw new IllegalArgumentException(sb3.toString());
            }
        }
        int i9 = FlutterError + 45;
        ColorUtils = i9 % 128;
        if (i9 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 47;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 60 / 0;
            if (viewArr == null) {
                return null;
            }
        } else if (viewArr == null) {
            return null;
        }
        int i6 = i3 + 95;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        if (viewArr.length == 0 || IsEnabledMessage.get(i) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int iIntValue;
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (str == null) {
            int i5 = i3 + 53;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 20 / 0;
            }
            return 0;
        }
        Integer num = InnerLayoutIdLookup.FlutterError.get(str);
        if (num != null) {
            int i7 = ColorUtils + 25;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i9 = ColorUtils + 65;
        FlutterError = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 57 / 0;
        }
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 61;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            InnerBrLookup.ColorUtils.get(i);
            throw null;
        }
        String str = InnerBrLookup.ColorUtils.get(i);
        int i4 = FlutterError + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(11);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.databinding.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.deeplinkhandler.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financecomponenents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = ColorUtils + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 46 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtils;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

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
            int i = ColorUtilsCompanion + 83;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 0;
        static final HashMap<String, Integer> FlutterError;
        private static int IsEnabledMessage = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(3);
            FlutterError = map;
            map.put("layout/activity_collapsed_transfer_receipt_0", Integer.valueOf(R.layout.FlutterError));
            map.put("layout/activity_expanded_transfer_receipt_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            map.put("layout/activity_simplified_transference_receipt_0", Integer.valueOf(R.layout.IsEnabledMessage));
            int i = ColorUtils + 61;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
