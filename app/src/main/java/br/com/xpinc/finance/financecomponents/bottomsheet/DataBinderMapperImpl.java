package br.com.xpinc.finance.financecomponents.bottomsheet;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.financecomponents.bottomsheet.databinding.BottomSheetChangeLimitWarningBindingImpl;
import br.com.xpinc.finance.financecomponents.bottomsheet.databinding.BottomSheetPixDuplicatedWarningBindingImpl;
import br.com.xpinc.finance.financecomponents.bottomsheet.databinding.BottomSheetPortabilityContestWarningBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray ColorUtils;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(3);
        ColorUtils = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtils, 1);
        sparseIntArray.put(R.layout.FlutterError, 2);
        sparseIntArray.put(R.layout.IsEnabledMessage, 3);
        int i = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils.get(i);
        if (i3 > 0) {
            int i4 = FlutterError + 29;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                view.getTag();
                throw null;
            }
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i3 == 1) {
                if ("layout/bottom_sheet_change_limit_warning_0".equals(tag)) {
                    return new BottomSheetChangeLimitWarningBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb = new StringBuilder("The tag for bottom_sheet_change_limit_warning is invalid. Received: ");
                sb.append(tag);
                throw new IllegalArgumentException(sb.toString());
            }
            if (i3 == 2) {
                if ("layout/bottom_sheet_pix_duplicated_warning_0".equals(tag)) {
                    return new BottomSheetPixDuplicatedWarningBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb2 = new StringBuilder("The tag for bottom_sheet_pix_duplicated_warning is invalid. Received: ");
                sb2.append(tag);
                throw new IllegalArgumentException(sb2.toString());
            }
            if (i3 == 3) {
                int i5 = ColorUtilsCompanion + 77;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                if ("layout/bottom_sheet_portability_contest_warning_0".equals(tag)) {
                    return new BottomSheetPortabilityContestWarningBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb3 = new StringBuilder("The tag for bottom_sheet_portability_contest_warning is invalid. Received: ");
                sb3.append(tag);
                throw new IllegalArgumentException(sb3.toString());
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if (viewArr == null) {
            return null;
        }
        int i6 = i3 + 41;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        if (viewArr.length == 0) {
            return null;
        }
        int i8 = i3 + 93;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 64 / 0;
            if (ColorUtils.get(i) <= 0) {
                return null;
            }
        } else if (ColorUtils.get(i) <= 0) {
            return null;
        }
        if (viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (str == null) {
            return 0;
        }
        Integer num = InnerLayoutIdLookup.IsEnabledMessageCompanion.get(str);
        int iIntValue = num != null ? num.intValue() : 0;
        int i4 = FlutterError + 23;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iIntValue;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 55;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.FlutterError.get(i);
        int i5 = ColorUtilsCompanion + 71;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(6);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financecomponenents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl());
        int i2 = FlutterError + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 58 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        static final SparseArray<String> FlutterError;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(5);
            FlutterError = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "description");
            sparseArray.put(2, "title");
            sparseArray.put(3, "viewmodel");
            sparseArray.put(4, "vm");
            int i = IsEnabledMessage + 75;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        static final HashMap<String, Integer> IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(3);
            IsEnabledMessageCompanion = map;
            map.put("layout/bottom_sheet_change_limit_warning_0", Integer.valueOf(R.layout.ColorUtils));
            map.put("layout/bottom_sheet_pix_duplicated_warning_0", Integer.valueOf(R.layout.FlutterError));
            map.put("layout/bottom_sheet_portability_contest_warning_0", Integer.valueOf(R.layout.IsEnabledMessage));
            int i = IsEnabledMessage + 69;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }
}
