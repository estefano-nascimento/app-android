package br.com.xpinc.riskgenius.riskgenius;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.riskgenius.riskgenius.databinding.PortfolioRiskBottomSheetBindingImpl;
import br.com.xpinc.riskgenius.riskgenius.databinding.PortfolioRiskSummaryBindingImpl;
import br.com.xpinc.riskgenius.riskgenius.databinding.WidgetPortfolioRiskScheduledTermBindingImpl;
import br.com.xpinc.riskgenius.riskgenius.databinding.WidgetPortfolioRiskSummaryBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray ColorUtils;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(4);
        ColorUtils = sparseIntArray;
        sparseIntArray.put(R.layout.IsEnabledMessage, 1);
        sparseIntArray.put(R.layout.IsEnabledMessageCompanion, 2);
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 3);
        sparseIntArray.put(R.layout.ColorUtils, 4);
        int i = FlutterError + 65;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils.get(i);
        Object obj = null;
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            int i4 = ColorUtilsCompanion;
            int i5 = i4 + 37;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0 ? i3 == 1 : i3 == 1) {
                if ("layout/portfolio_risk_bottom_sheet_0".equals(tag)) {
                    return new PortfolioRiskBottomSheetBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb = new StringBuilder("The tag for portfolio_risk_bottom_sheet is invalid. Received: ");
                sb.append(tag);
                throw new IllegalArgumentException(sb.toString());
            }
            if (i3 == 2) {
                if (!"layout/portfolio_risk_summary_0".equals(tag)) {
                    StringBuilder sb2 = new StringBuilder("The tag for portfolio_risk_summary is invalid. Received: ");
                    sb2.append(tag);
                    throw new IllegalArgumentException(sb2.toString());
                }
                PortfolioRiskSummaryBindingImpl portfolioRiskSummaryBindingImpl = new PortfolioRiskSummaryBindingImpl(dataBindingComponent, view);
                int i6 = IsEnabledMessageCompanion + 57;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    return portfolioRiskSummaryBindingImpl;
                }
                obj.hashCode();
                throw null;
            }
            int i7 = i4 + 69;
            int i8 = i7 % 128;
            IsEnabledMessageCompanion = i8;
            int i9 = i7 % 2;
            if (i3 == 3) {
                if ("layout/widget_portfolio_risk_scheduled_term_0".equals(tag)) {
                    return new WidgetPortfolioRiskScheduledTermBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb3 = new StringBuilder("The tag for widget_portfolio_risk_scheduled_term is invalid. Received: ");
                sb3.append(tag);
                throw new IllegalArgumentException(sb3.toString());
            }
            int i10 = i8 + 71;
            int i11 = i10 % 128;
            ColorUtilsCompanion = i11;
            int i12 = i10 % 2;
            if (i3 == 4) {
                int i13 = i11 + 31;
                IsEnabledMessageCompanion = i13 % 128;
                int i14 = i13 % 2;
                if ("layout/widget_portfolio_risk_summary_0".equals(tag)) {
                    return new WidgetPortfolioRiskSummaryBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb4 = new StringBuilder("The tag for widget_portfolio_risk_summary is invalid. Received: ");
                sb4.append(tag);
                throw new IllegalArgumentException(sb4.toString());
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        if (viewArr != null && viewArr.length != 0) {
            int i5 = i3 + 73;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            if (ColorUtils.get(i) > 0) {
                int i7 = ColorUtilsCompanion + 89;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                if (viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (str == null) {
            int i5 = i3 + 79;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i3 + 111;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                return 0;
            }
            throw null;
        }
        Integer num = InnerLayoutIdLookup.IsEnabledMessageCompanion.get(str);
        if (num == null) {
            return 0;
        }
        int i8 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            return num.intValue();
        }
        num.intValue();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtilsCompanion.get(i);
        int i5 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtilsCompanion;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            ColorUtilsCompanion = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "vm");
            int i = FlutterError + 25;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        static final HashMap<String, Integer> IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(4);
            IsEnabledMessageCompanion = map;
            map.put("layout/portfolio_risk_bottom_sheet_0", Integer.valueOf(R.layout.IsEnabledMessage));
            map.put("layout/portfolio_risk_summary_0", Integer.valueOf(R.layout.IsEnabledMessageCompanion));
            map.put("layout/widget_portfolio_risk_scheduled_term_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            map.put("layout/widget_portfolio_risk_summary_0", Integer.valueOf(R.layout.ColorUtils));
            int i = ColorUtils + 13;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 79 / 0;
            }
        }
    }
}
