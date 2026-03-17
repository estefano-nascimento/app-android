package br.com.xpinc.stock.commonsui.onboarding;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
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
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        FlutterError = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtils, 1);
        int i = ColorUtils + 31;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        if (r1 != null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        r2 = br.com.xpinc.stock.commonsui.onboarding.DataBinderMapperImpl.IsEnabledMessage;
        r3 = r2 + 41;
        br.com.xpinc.stock.commonsui.onboarding.DataBinderMapperImpl.IsEnabledMessageCompanion = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        if ((r3 % 2) != 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        if (r8 != 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        if (r8 != 1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        r2 = r2 + 19;
        br.com.xpinc.stock.commonsui.onboarding.DataBinderMapperImpl.IsEnabledMessageCompanion = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        if ("layout/activity_stock_onboarding_0".equals(r1) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        return new br.com.xpinc.stock.commonsui.onboarding.databinding.ActivityStockOnboardingBindingImpl(r6, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        r6 = new java.lang.StringBuilder("The tag for activity_stock_onboarding is invalid. Received: ");
        r6.append(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        throw new java.lang.IllegalArgumentException(r6.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        throw new java.lang.RuntimeException("view must have a tag");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r1 != null) goto L11;
     */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r6, android.view.View r7, int r8) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            android.util.SparseIntArray r1 = br.com.xpinc.stock.commonsui.onboarding.DataBinderMapperImpl.FlutterError
            int r8 = r1.get(r8)
            if (r8 <= 0) goto L69
            int r1 = br.com.xpinc.stock.commonsui.onboarding.DataBinderMapperImpl.IsEnabledMessage
            int r1 = r1 + 7
            int r2 = r1 % 128
            br.com.xpinc.stock.commonsui.onboarding.DataBinderMapperImpl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L21
            java.lang.Object r1 = r7.getTag()
            r2 = 93
            int r2 = r2 / 0
            if (r1 == 0) goto L61
            goto L27
        L21:
            java.lang.Object r1 = r7.getTag()
            if (r1 == 0) goto L61
        L27:
            int r2 = br.com.xpinc.stock.commonsui.onboarding.DataBinderMapperImpl.IsEnabledMessage
            int r3 = r2 + 41
            int r4 = r3 % 128
            br.com.xpinc.stock.commonsui.onboarding.DataBinderMapperImpl.IsEnabledMessageCompanion = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L35
            if (r8 != 0) goto L69
            goto L38
        L35:
            r3 = 1
            if (r8 != r3) goto L69
        L38:
            int r2 = r2 + 19
            int r8 = r2 % 128
            br.com.xpinc.stock.commonsui.onboarding.DataBinderMapperImpl.IsEnabledMessageCompanion = r8
            int r2 = r2 % r0
            java.lang.String r8 = "layout/activity_stock_onboarding_0"
            boolean r8 = r8.equals(r1)
            if (r8 == 0) goto L4d
            br.com.xpinc.stock.commonsui.onboarding.databinding.ActivityStockOnboardingBindingImpl r8 = new br.com.xpinc.stock.commonsui.onboarding.databinding.ActivityStockOnboardingBindingImpl
            r8.<init>(r6, r7)
            return r8
        L4d:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "The tag for activity_stock_onboarding is invalid. Received: "
            r6.<init>(r7)
            r6.append(r1)
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        L61:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.String r7 = "view must have a tag"
            r6.<init>(r7)
            throw r6
        L69:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commonsui.onboarding.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View, int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (viewArr != null && viewArr.length != 0 && FlutterError.get(i) > 0 && viewArr[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i5 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        Integer num;
        int i = 2 % 2;
        if (str == null || (num = InnerLayoutIdLookup.IsEnabledMessage.get(str)) == null) {
            return 0;
        }
        int i2 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIntValue = num.intValue();
        int i4 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            InnerBrLookup.ColorUtilsCompanion.get(i);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = InnerBrLookup.ColorUtilsCompanion.get(i);
        int i4 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(11);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.dynamic.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.exchange.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.widget.DataBinderMapperImpl());
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 1;
        static final SparseArray<String> ColorUtilsCompanion;
        private static int FlutterError;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(12);
            ColorUtilsCompanion = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "actionCardControl");
            sparseArray.put(2, "adapter");
            sparseArray.put(3, "clickCardControl");
            sparseArray.put(4, "contract");
            sparseArray.put(5, "control");
            sparseArray.put(6, TtmlNode.END);
            sparseArray.put(7, "indexListener");
            sparseArray.put(8, "start");
            sparseArray.put(9, "viewmodel");
            sparseArray.put(10, "vm");
            sparseArray.put(11, "vo");
            int i = FlutterError + 83;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        private static int FlutterError;
        static final HashMap<String, Integer> IsEnabledMessage;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(1);
            IsEnabledMessage = map;
            map.put("layout/activity_stock_onboarding_0", Integer.valueOf(R.layout.ColorUtils));
            int i = FlutterError + 73;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }
}
