package br.com.xpinc.stock.widget;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static final SparseIntArray ColorUtilsCompanion;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(6);
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.layout.IsEnabledMessage, 1);
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 2);
        sparseIntArray.put(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, 3);
        sparseIntArray.put(R.layout.ICustomTabsServiceDefault, 4);
        sparseIntArray.put(R.layout.ICustomTabsCallback_Parcel, 5);
        sparseIntArray.put(R.layout.IEngagementSignalsCallback, 6);
        int i = FlutterError + 99;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 30 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        if (r1 != null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        switch(r6) {
            case 1: goto L43;
            case 2: goto L37;
            case 3: goto L31;
            case 4: goto L25;
            case 5: goto L19;
            case 6: goto L13;
            default: goto L53;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if ("layout/overview_dialog_0".equals(r1) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        return new br.com.xpinc.stock.widget.databinding.OverviewDialogBindingImpl(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
    
        r4 = new java.lang.StringBuilder("The tag for overview_dialog is invalid. Received: ");
        r4.append(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
    
        throw new java.lang.IllegalArgumentException(r4.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        if ("layout/item_overview_0".equals(r1) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0064, code lost:
    
        return new br.com.xpinc.stock.widget.databinding.ItemOverviewBindingImpl(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        r4 = new java.lang.StringBuilder("The tag for item_overview is invalid. Received: ");
        r4.append(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0078, code lost:
    
        throw new java.lang.IllegalArgumentException(r4.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
    
        if ("layout/item_feedback_view_0".equals(r1) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0086, code lost:
    
        return new br.com.xpinc.stock.widget.databinding.ItemFeedbackViewBindingImpl(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0087, code lost:
    
        r4 = new java.lang.StringBuilder("The tag for item_feedback_view is invalid. Received: ");
        r4.append(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009a, code lost:
    
        throw new java.lang.IllegalArgumentException(r4.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a1, code lost:
    
        if ("layout/feedback_message_0".equals(r1) == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
    
        return new br.com.xpinc.stock.widget.databinding.FeedbackMessageBindingImpl(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a9, code lost:
    
        r4 = new java.lang.StringBuilder("The tag for feedback_message is invalid. Received: ");
        r4.append(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00bc, code lost:
    
        throw new java.lang.IllegalArgumentException(r4.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c3, code lost:
    
        if ("layout/bottom_sheet_outdated_profile_0".equals(r1) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c5, code lost:
    
        r6 = new br.com.xpinc.stock.widget.databinding.BottomSheetOutdatedProfileBindingImpl(r4, r5);
        r4 = br.com.xpinc.stock.widget.DataBinderMapperImpl.IsEnabledMessage + 125;
        br.com.xpinc.stock.widget.DataBinderMapperImpl.IsEnabledMessageCompanion = r4 % 128;
        r4 = r4 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d3, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d4, code lost:
    
        r4 = new java.lang.StringBuilder("The tag for bottom_sheet_outdated_profile is invalid. Received: ");
        r4.append(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e7, code lost:
    
        throw new java.lang.IllegalArgumentException(r4.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ee, code lost:
    
        if ("layout/bottom_sheet_dialog_options_0".equals(r1) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f5, code lost:
    
        return new br.com.xpinc.stock.widget.databinding.BottomSheetDialogOptionsBindingImpl(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f6, code lost:
    
        r4 = new java.lang.StringBuilder("The tag for bottom_sheet_dialog_options is invalid. Received: ");
        r4.append(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0109, code lost:
    
        throw new java.lang.IllegalArgumentException(r4.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0111, code lost:
    
        throw new java.lang.RuntimeException("view must have a tag");
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0027, code lost:
    
        if (r1 != null) goto L11;
     */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r4, android.view.View r5, int r6) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View, int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (viewArr != null && viewArr.length != 0 && ColorUtilsCompanion.get(i) > 0 && viewArr[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i5 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return null;
        }
        throw null;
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
            int r1 = br.com.xpinc.stock.widget.DataBinderMapperImpl.IsEnabledMessage
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.DataBinderMapperImpl.IsEnabledMessageCompanion = r2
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
            java.util.HashMap<java.lang.String, java.lang.Integer> r1 = br.com.xpinc.stock.widget.DataBinderMapperImpl.InnerLayoutIdLookup.FlutterError
            java.lang.Object r4 = r1.get(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L32
            int r2 = r4.intValue()
            int r4 = br.com.xpinc.stock.widget.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r4 = r4 + 21
            int r1 = r4 % 128
            br.com.xpinc.stock.widget.DataBinderMapperImpl.IsEnabledMessage = r1
            int r4 = r4 % r0
            if (r4 != 0) goto L32
            r4 = 5
            int r4 = r4 / r4
        L32:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.DataBinderMapperImpl.getLayoutId(java.lang.String):int");
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.FlutterError.get(i);
        if (i4 == 0) {
            return str;
        }
        int i5 = 38 / 0;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.shared.DataBinderMapperImpl());
        int i2 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 80 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class InnerBrLookup {
        private static int ColorUtilsCompanion = 0;
        static final SparseArray<String> FlutterError;
        private static int IsEnabledMessageCompanion = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            FlutterError = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "viewmodel");
            int i = ColorUtilsCompanion + 95;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        static final HashMap<String, Integer> FlutterError;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(6);
            FlutterError = map;
            map.put("layout/bottom_sheet_dialog_options_0", Integer.valueOf(R.layout.IsEnabledMessage));
            map.put("layout/bottom_sheet_outdated_profile_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            map.put("layout/feedback_message_0", Integer.valueOf(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1));
            map.put("layout/item_feedback_view_0", Integer.valueOf(R.layout.ICustomTabsServiceDefault));
            map.put("layout/item_overview_0", Integer.valueOf(R.layout.ICustomTabsCallback_Parcel));
            map.put("layout/overview_dialog_0", Integer.valueOf(R.layout.IEngagementSignalsCallback));
            int i = ColorUtils + 3;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
