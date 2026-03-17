package br.com.xpinc.mobile.commons.rasp;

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
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static final SparseIntArray IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 1);
        int i = ColorUtilsCompanion + 69;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        if (r1 != null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        r2 = br.com.xpinc.mobile.commons.rasp.DataBinderMapperImpl.IsEnabledMessageCompanion;
        r3 = r2 + 3;
        br.com.xpinc.mobile.commons.rasp.DataBinderMapperImpl.FlutterError = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0031, code lost:
    
        if ((r3 % 2) != 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
    
        if (r8 != 1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        if (r8 != 1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        r2 = r2 + 109;
        br.com.xpinc.mobile.commons.rasp.DataBinderMapperImpl.FlutterError = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
    
        if ("layout/activity_rasp_block_0".equals(r1) == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        return new br.com.xpinc.mobile.commons.rasp.databinding.ActivityRaspBlockBindingImpl(r6, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        r6 = new java.lang.StringBuilder("The tag for activity_rasp_block is invalid. Received: ");
        r6.append(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
    
        throw new java.lang.IllegalArgumentException(r6.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        throw new java.lang.RuntimeException("view must have a tag");
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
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
            android.util.SparseIntArray r1 = br.com.xpinc.mobile.commons.rasp.DataBinderMapperImpl.IsEnabledMessage
            int r8 = r1.get(r8)
            if (r8 <= 0) goto L69
            int r1 = br.com.xpinc.mobile.commons.rasp.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r1 = r1 + 69
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.rasp.DataBinderMapperImpl.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L21
            java.lang.Object r1 = r7.getTag()
            r2 = 66
            int r2 = r2 / 0
            if (r1 == 0) goto L61
            goto L27
        L21:
            java.lang.Object r1 = r7.getTag()
            if (r1 == 0) goto L61
        L27:
            int r2 = br.com.xpinc.mobile.commons.rasp.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r3 = r2 + 3
            int r4 = r3 % 128
            br.com.xpinc.mobile.commons.rasp.DataBinderMapperImpl.FlutterError = r4
            int r3 = r3 % r0
            r4 = 1
            if (r3 != 0) goto L36
            if (r8 != r4) goto L69
            goto L38
        L36:
            if (r8 != r4) goto L69
        L38:
            int r2 = r2 + 109
            int r8 = r2 % 128
            br.com.xpinc.mobile.commons.rasp.DataBinderMapperImpl.FlutterError = r8
            int r2 = r2 % r0
            java.lang.String r8 = "layout/activity_rasp_block_0"
            boolean r8 = r8.equals(r1)
            if (r8 == 0) goto L4d
            br.com.xpinc.mobile.commons.rasp.databinding.ActivityRaspBlockBindingImpl r8 = new br.com.xpinc.mobile.commons.rasp.databinding.ActivityRaspBlockBindingImpl
            r8.<init>(r6, r7)
            return r8
        L4d:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "The tag for activity_rasp_block is invalid. Received: "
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
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.rasp.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View, int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 63;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if (viewArr == null) {
            return null;
        }
        int i6 = i4 + 63;
        int i7 = i6 % 128;
        IsEnabledMessageCompanion = i7;
        if (i6 % 2 != 0) {
            int i8 = 95 / 0;
            if (viewArr.length == 0) {
                return null;
            }
        } else if (viewArr.length == 0) {
            return null;
        }
        int i9 = i7 + 79;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        if (IsEnabledMessage.get(i) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0 ? str != null : str != null) {
            Integer num = InnerLayoutIdLookup.ColorUtils.get(str);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }
        int i4 = i2 + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return 0;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 125;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            InnerBrLookup.ColorUtils.get(i);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = InnerBrLookup.ColorUtils.get(i);
        int i4 = FlutterError + 97;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        int i2 = FlutterError + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtils;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            ColorUtils = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "viewModel");
            int i = IsEnabledMessageCompanion + 81;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> ColorUtils;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(1);
            ColorUtils = map;
            map.put("layout/activity_rasp_block_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            int i = IsEnabledMessage + 69;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
