package br.com.xpinc.mobile.facialbiometrics;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.facialbiometrics.databinding.ActivityFacialBiometricsBindingImpl;
import br.com.xpinc.mobile.facialbiometrics.databinding.ActivityRecognitionRouterBindingImpl;
import br.com.xpinc.mobile.facialbiometrics.databinding.ActivitySignupBindingImpl;
import br.com.xpinc.mobile.facialbiometrics.databinding.ActivityUserStatusBindingImpl;
import br.com.xpinc.mobile.facialbiometrics.databinding.ViewSignupResultBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static final SparseIntArray IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(5);
        IsEnabledMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 1);
        sparseIntArray.put(R.layout.IsEnabledMessage, 2);
        sparseIntArray.put(R.layout.FlutterError, 3);
        sparseIntArray.put(R.layout.IsEnabledMessageCompanion, 4);
        sparseIntArray.put(R.layout.ColorUtils, 5);
        int i = IsEnabledMessage + 53;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            int i2 = 61 / 0;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion.get(i);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i3 == 1) {
                if ("layout/activity_facial_biometrics_0".equals(tag)) {
                    return new ActivityFacialBiometricsBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb = new StringBuilder("The tag for activity_facial_biometrics is invalid. Received: ");
                sb.append(tag);
                throw new IllegalArgumentException(sb.toString());
            }
            int i4 = ColorUtilsCompanion;
            int i5 = i4 + 93;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0 ? i3 == 2 : i3 == 4) {
                if (!"layout/activity_recognition_router_0".equals(tag)) {
                    StringBuilder sb2 = new StringBuilder("The tag for activity_recognition_router is invalid. Received: ");
                    sb2.append(tag);
                    throw new IllegalArgumentException(sb2.toString());
                }
                ActivityRecognitionRouterBindingImpl activityRecognitionRouterBindingImpl = new ActivityRecognitionRouterBindingImpl(dataBindingComponent, view);
                int i6 = FlutterError + 1;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return activityRecognitionRouterBindingImpl;
            }
            int i8 = i4 + 39;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            if (i3 == 3) {
                if ("layout/activity_signup_0".equals(tag)) {
                    return new ActivitySignupBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb3 = new StringBuilder("The tag for activity_signup is invalid. Received: ");
                sb3.append(tag);
                throw new IllegalArgumentException(sb3.toString());
            }
            if (i3 == 4) {
                if ("layout/activity_user_status_0".equals(tag)) {
                    return new ActivityUserStatusBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb4 = new StringBuilder("The tag for activity_user_status is invalid. Received: ");
                sb4.append(tag);
                throw new IllegalArgumentException(sb4.toString());
            }
            if (i3 == 5) {
                if ("layout/view_signup_result_0".equals(tag)) {
                    return new ViewSignupResultBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb5 = new StringBuilder("The tag for view_signup_result is invalid. Received: ");
                sb5.append(tag);
                throw new IllegalArgumentException(sb5.toString());
            }
        }
        int i10 = ColorUtilsCompanion + 51;
        FlutterError = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 14 / 0;
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (viewArr != null && viewArr.length != 0 && IsEnabledMessageCompanion.get(i) > 0 && viewArr[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i5 = ColorUtilsCompanion + 35;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 57 / 0;
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (str == null) {
            int i5 = i3 + 27;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return 0;
            }
            throw null;
        }
        Integer num = InnerLayoutIdLookup.FlutterError.get(str);
        if (num == null) {
            return 0;
        }
        int i6 = FlutterError + 115;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return num.intValue();
        }
        num.intValue();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 65;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtilsCompanion.get(i);
        int i5 = ColorUtilsCompanion + 7;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl());
        int i2 = FlutterError + 67;
        ColorUtilsCompanion = i2 % 128;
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
            sparseArray.put(1, "viewmodel");
            int i = FlutterError + 61;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        static final HashMap<String, Integer> FlutterError;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(5);
            FlutterError = map;
            map.put("layout/activity_facial_biometrics_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            map.put("layout/activity_recognition_router_0", Integer.valueOf(R.layout.IsEnabledMessage));
            map.put("layout/activity_signup_0", Integer.valueOf(R.layout.FlutterError));
            map.put("layout/activity_user_status_0", Integer.valueOf(R.layout.IsEnabledMessageCompanion));
            map.put("layout/view_signup_result_0", Integer.valueOf(R.layout.ColorUtils));
            int i = ColorUtils + 53;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
