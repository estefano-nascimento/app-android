package br.com.xpinc.global.customeradditionalquestions;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.global.customeradditionalquestions.databinding.ActivityQuestionsFormBindingImpl;
import br.com.xpinc.global.customeradditionalquestions.databinding.FragmentQuestionsFormItemBindingImpl;
import br.com.xpinc.global.customeradditionalquestions.databinding.FragmentQuestionsWelcomeBindingImpl;
import br.com.xpinc.global.customeradditionalquestions.databinding.ViewQuestionsDynamicFormBindingImpl;
import br.com.xpinc.global.customeradditionalquestions.databinding.ViewQuestionsDynamicFormEditTextBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray ColorUtils;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(5);
        ColorUtils = sparseIntArray;
        sparseIntArray.put(R.layout.FlutterError, 1);
        sparseIntArray.put(R.layout.IsEnabledMessage, 2);
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 3);
        sparseIntArray.put(R.layout.IsEnabledMessageCompanion, 4);
        sparseIntArray.put(R.layout.ColorUtils, 5);
        int i = ColorUtilsCompanion + 117;
        FlutterError = i % 128;
        int i2 = i % 2;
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
            if (i3 == 1) {
                if (!"layout/activity_questions_form_0".equals(tag)) {
                    StringBuilder sb = new StringBuilder("The tag for activity_questions_form is invalid. Received: ");
                    sb.append(tag);
                    throw new IllegalArgumentException(sb.toString());
                }
                ActivityQuestionsFormBindingImpl activityQuestionsFormBindingImpl = new ActivityQuestionsFormBindingImpl(dataBindingComponent, view);
                int i4 = IsEnabledMessageCompanion + 121;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return activityQuestionsFormBindingImpl;
                }
                obj.hashCode();
                throw null;
            }
            int i5 = IsEnabledMessageCompanion;
            int i6 = i5 + 67;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0 ? i3 == 2 : i3 == 3) {
                if (!"layout/fragment_questions_form_item_0".equals(tag)) {
                    StringBuilder sb2 = new StringBuilder("The tag for fragment_questions_form_item is invalid. Received: ");
                    sb2.append(tag);
                    throw new IllegalArgumentException(sb2.toString());
                }
                FragmentQuestionsFormItemBindingImpl fragmentQuestionsFormItemBindingImpl = new FragmentQuestionsFormItemBindingImpl(dataBindingComponent, view);
                int i7 = IsEnabledMessageCompanion + 103;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                return fragmentQuestionsFormItemBindingImpl;
            }
            if (i3 == 3) {
                if ("layout/fragment_questions_welcome_0".equals(tag)) {
                    return new FragmentQuestionsWelcomeBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb3 = new StringBuilder("The tag for fragment_questions_welcome is invalid. Received: ");
                sb3.append(tag);
                throw new IllegalArgumentException(sb3.toString());
            }
            if (i3 == 4) {
                if ("layout/view_questions_dynamic_form_0".equals(tag)) {
                    return new ViewQuestionsDynamicFormBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb4 = new StringBuilder("The tag for view_questions_dynamic_form is invalid. Received: ");
                sb4.append(tag);
                throw new IllegalArgumentException(sb4.toString());
            }
            if (i3 == 5) {
                int i9 = i5 + 89;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                if (!"layout/view_questions_dynamic_form_edit_text_0".equals(tag)) {
                    StringBuilder sb5 = new StringBuilder("The tag for view_questions_dynamic_form_edit_text is invalid. Received: ");
                    sb5.append(tag);
                    throw new IllegalArgumentException(sb5.toString());
                }
                ViewQuestionsDynamicFormEditTextBindingImpl viewQuestionsDynamicFormEditTextBindingImpl = new ViewQuestionsDynamicFormEditTextBindingImpl(dataBindingComponent, view);
                int i11 = IsEnabledMessageCompanion + 67;
                IsEnabledMessage = i11 % 128;
                int i12 = i11 % 2;
                return viewQuestionsDynamicFormEditTextBindingImpl;
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr == null) {
            return null;
        }
        int i3 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (viewArr.length == 0 || ColorUtils.get(i) <= 0) {
            return null;
        }
        int i5 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        if (viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if (r6 == null) goto L7;
     */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getLayoutId(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.global.customeradditionalquestions.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r2 = r1 + 73
            int r3 = r2 % 128
            br.com.xpinc.global.customeradditionalquestions.DataBinderMapperImpl.IsEnabledMessage = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L13
            if (r6 != 0) goto L21
            goto L15
        L13:
            if (r6 != 0) goto L20
        L15:
            int r1 = r1 + 79
            int r6 = r1 % 128
            br.com.xpinc.global.customeradditionalquestions.DataBinderMapperImpl.IsEnabledMessage = r6
            int r1 = r1 % r0
            if (r1 != 0) goto L1f
            return r3
        L1f:
            return r4
        L20:
            r3 = r4
        L21:
            java.util.HashMap<java.lang.String, java.lang.Integer> r1 = br.com.xpinc.global.customeradditionalquestions.DataBinderMapperImpl.InnerLayoutIdLookup.ColorUtilsCompanion
            java.lang.Object r6 = r1.get(r6)
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto L38
            int r1 = br.com.xpinc.global.customeradditionalquestions.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xpinc.global.customeradditionalquestions.DataBinderMapperImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            int r3 = r6.intValue()
        L38:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.DataBinderMapperImpl.getLayoutId(java.lang.String):int");
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.IsEnabledMessage.get(i);
        int i5 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i5 % 128;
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
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.widgets.core.DataBinderMapperImpl());
        int i2 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        throw null;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        static final SparseArray<String> IsEnabledMessage;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            IsEnabledMessage = sparseArray;
            sparseArray.put(0, "_all");
            int i = FlutterError + 3;
            ColorUtilsCompanion = i % 128;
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
        private static int ColorUtils = 0;
        static final HashMap<String, Integer> ColorUtilsCompanion;
        private static int IsEnabledMessageCompanion = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(5);
            ColorUtilsCompanion = map;
            map.put("layout/activity_questions_form_0", Integer.valueOf(R.layout.FlutterError));
            map.put("layout/fragment_questions_form_item_0", Integer.valueOf(R.layout.IsEnabledMessage));
            map.put("layout/fragment_questions_welcome_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            map.put("layout/view_questions_dynamic_form_0", Integer.valueOf(R.layout.IsEnabledMessageCompanion));
            map.put("layout/view_questions_dynamic_form_edit_text_0", Integer.valueOf(R.layout.ColorUtils));
            int i = IsEnabledMessageCompanion + 29;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }
}
