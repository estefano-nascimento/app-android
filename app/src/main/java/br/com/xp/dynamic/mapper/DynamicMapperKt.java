package br.com.xp.dynamic.mapper;

import androidx.databinding.ObservableArrayList;
import br.com.xp.dynamic.data.model.DynamicResponse;
import br.com.xp.dynamic.data.model.MultipleChartItemVO;
import br.com.xp.dynamic.data.model.MultipleLineChartVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;
import kotlin.reflect.full.KClasses;
import kotlin.reflect.jvm.KCallablesJvm;
import retrofit2.Response;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\u0005\u001a\u00020\b*\u00020\u0007¢\u0006\u0004\b\u0005\u0010\n\u001a\u0019\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\"\u0010\u000e\u001a\u00028\u0000\"\n\b\u0000\u0010\u0000\u0018\u0001*\u00020\r*\u0004\u0018\u00010\rH\u0086\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a@\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0010j\b\u0012\u0004\u0012\u00028\u0000`\u0011\"\n\b\u0000\u0010\u0000\u0018\u0001*\u00020\r*\u0012\u0012\u0002\b\u0003\u0018\u00010\u0010j\b\u0012\u0002\b\u0003\u0018\u0001`\u0011H\u0086\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a!\u0010\u0016\u001a\u0006*\u00020\r0\r*\u00020\r2\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a#\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u000b\u0010\u001a\u001a\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u0019*\u00020\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0016\u0010\u001b\u001a\u001b\u0010\u001d\u001a\u00020\u0019*\u00020\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001d\u0010\u001e"}, d2 = {"T", "Lretrofit2/Response;", "Lkotlin/Pair;", "", "Lbr/com/xp/dynamic/data/model/DynamicResponse;", "ColorUtils", "(Lretrofit2/Response;)Lkotlin/Pair;", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "", "FlutterError", "(Lbr/com/xp/dynamic/data/model/SimpleVO;)V", "IsEnabledMessageCompanion", "(Lbr/com/xp/dynamic/data/model/SimpleVO;)Ljava/lang/Object;", "", "convertToVO", "(Ljava/lang/Object;)Ljava/lang/Object;", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "convertToArrayVO", "(Ljava/util/ArrayList;)Ljava/util/ArrayList;", "Ljava/lang/Class;", "p0", "IsEnabledMessage", "(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;", "Lbr/com/xp/dynamic/data/model/MultipleChartItemVO;", "", "(Lbr/com/xp/dynamic/data/model/MultipleChartItemVO;Ljava/lang/String;)Ljava/lang/Object;", "(Lbr/com/xp/dynamic/data/model/MultipleChartItemVO;Ljava/lang/String;)Ljava/lang/String;", "Lbr/com/xp/dynamic/data/model/MultipleLineChartVO;", "ColorUtilsCompanion", "(Lbr/com/xp/dynamic/data/model/MultipleLineChartVO;Ljava/lang/String;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DynamicMapperKt {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final <T> Pair<Integer, DynamicResponse> ColorUtils(Response<T> response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(response, "");
            boolean z = response.body instanceof DynamicResponse;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(response, "");
        if (!(response.body instanceof DynamicResponse)) {
            return new Pair<>(Integer.valueOf(response.rawResponse.code()), null);
        }
        int iCode = response.rawResponse.code();
        T t = response.body;
        Intrinsics.checkNotNull(t, "");
        Pair<Integer, DynamicResponse> pair = new Pair<>(Integer.valueOf(iCode), (DynamicResponse) t);
        int i3 = IsEnabledMessageCompanion + 103;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return pair;
    }

    public static final void FlutterError(SimpleVO simpleVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(simpleVO, "");
            ColorUtils(simpleVO);
        } else {
            Intrinsics.checkNotNullParameter(simpleVO, "");
            ColorUtils(simpleVO);
            throw null;
        }
    }

    private static void ColorUtils(SimpleVO simpleVO) {
        KClass<?> objectType;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(simpleVO, "");
        DynamicComponent dynamicComponentByName = DynamicComponent.INSTANCE.getDynamicComponentByName(simpleVO.getKey());
        if (dynamicComponentByName == null || (objectType = dynamicComponentByName.getObjectType()) == null) {
            return;
        }
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        Class javaClass = JvmClassMappingKt.getJavaClass((KClass) objectType);
        if (javaClass != null) {
            int i6 = IsEnabledMessageCompanion + 97;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            Object value = simpleVO.getValue();
            if (value != null) {
                IsEnabledMessage(value, (Class<?>) javaClass);
            }
        }
    }

    public static final <T> T IsEnabledMessageCompanion(SimpleVO simpleVO) {
        Object value;
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(simpleVO, "");
        DynamicComponent dynamicComponentByName = DynamicComponent.INSTANCE.getDynamicComponentByName(simpleVO.getKey());
        Object obj = null;
        if (dynamicComponentByName == null) {
            return null;
        }
        int i4 = ColorUtils + 87;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            dynamicComponentByName.getObjectType();
            obj.hashCode();
            throw null;
        }
        KClass<?> objectType = dynamicComponentByName.getObjectType();
        if (objectType == null) {
            return null;
        }
        int i5 = IsEnabledMessageCompanion + 119;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            JvmClassMappingKt.getJavaClass((KClass) objectType);
            throw null;
        }
        Class javaClass = JvmClassMappingKt.getJavaClass((KClass) objectType);
        if (javaClass == null || (value = simpleVO.getValue()) == null) {
            return null;
        }
        int i6 = IsEnabledMessageCompanion + 69;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return (T) IsEnabledMessage(value, (Class<?>) javaClass);
    }

    public static final /* synthetic */ <T> T convertToVO(Object obj) {
        int i = 2 % 2;
        ObjectMapper objectMapper = new ObjectMapper();
        Intrinsics.reifiedOperationMarker(4, "T");
        T t = (T) objectMapper.convertValue(obj, Object.class);
        Intrinsics.reifiedOperationMarker(1, "T");
        int i2 = ColorUtils + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return t;
    }

    public static final /* synthetic */ <T> ArrayList<T> convertToArrayVO(ArrayList<?> arrayList) {
        int i = 2 % 2;
        ObservableArrayList observableArrayList = (ArrayList<T>) new ArrayList();
        if (arrayList != null) {
            int i2 = ColorUtils + 83;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = ColorUtils + 53;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            for (T t : arrayList) {
                ObjectMapper objectMapper = new ObjectMapper();
                Intrinsics.reifiedOperationMarker(4, "T");
                observableArrayList.add(objectMapper.convertValue(t, Object.class));
            }
        }
        return observableArrayList;
    }

    private static Object IsEnabledMessage(Object obj, Class<?> cls) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(cls, "");
        Object objConvertValue = new ObjectMapper().convertValue(obj, cls);
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return objConvertValue;
    }

    public static final <T> T IsEnabledMessageCompanion(MultipleChartItemVO multipleChartItemVO, String str) {
        Object obj;
        T next;
        Object obj2;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(multipleChartItemVO, "");
        Iterator<T> it = KClasses.getMemberProperties(Reflection.getOrCreateKotlinClass(MultipleChartItemVO.class)).iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                int i2 = ColorUtils + 105;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                next = null;
                break;
            }
            int i4 = IsEnabledMessageCompanion + 13;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                next = it.next();
                int i5 = 74 / 0;
                if (Intrinsics.areEqual(((KProperty1) next).getName(), str)) {
                    break;
                }
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((KProperty1) next).getName(), str)) {
                    break;
                }
            }
        }
        KProperty1 kProperty1 = (KProperty1) next;
        if (kProperty1 != null) {
            int i6 = IsEnabledMessageCompanion + 97;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            KCallablesJvm.setAccessible(kProperty1, true);
            obj2 = kProperty1.get(multipleChartItemVO);
        } else {
            obj2 = null;
        }
        if (obj2 != null) {
            return (T) obj2;
        }
        int i8 = IsEnabledMessageCompanion + 47;
        ColorUtils = i8 % 128;
        if (i8 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public static final String IsEnabledMessage(MultipleChartItemVO multipleChartItemVO, String str) {
        Object next;
        String strValueOf;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(multipleChartItemVO, "");
        Iterator it = KClasses.getMemberProperties(Reflection.getOrCreateKotlinClass(MultipleChartItemVO.class)).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((KProperty1) next).getName(), str)) {
                break;
            }
        }
        KProperty1 kProperty1 = (KProperty1) next;
        if (kProperty1 == null) {
            return null;
        }
        KCallablesJvm.setAccessible(kProperty1, true);
        Object obj = kProperty1.get(multipleChartItemVO);
        if (obj instanceof Float) {
            int i2 = ColorUtils + 117;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            strValueOf = KotlinExtensionsKt.ColorUtils((Float) obj);
        } else if (obj instanceof Double) {
            int i4 = ColorUtils + 109;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            strValueOf = KotlinExtensionsKt.ColorUtilsCompanion((Double) obj);
        } else {
            strValueOf = String.valueOf(obj);
        }
        return strValueOf;
    }

    public static final String ColorUtilsCompanion(MultipleLineChartVO multipleLineChartVO, String str) {
        Object next;
        String string;
        int i = 2 % 2;
        String str2 = "";
        Intrinsics.checkNotNullParameter(multipleLineChartVO, "");
        Iterator it = KClasses.getMemberProperties(Reflection.getOrCreateKotlinClass(MultipleLineChartVO.class)).iterator();
        while (true) {
            if (it.hasNext()) {
                int i2 = IsEnabledMessageCompanion + 35;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    Intrinsics.areEqual(((KProperty1) it.next()).getName(), str);
                    throw null;
                }
                next = it.next();
                if (Intrinsics.areEqual(((KProperty1) next).getName(), str)) {
                    int i3 = IsEnabledMessageCompanion + 125;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    break;
                }
            } else {
                int i5 = ColorUtils + 81;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 2 / 4;
                }
                next = null;
            }
        }
        KProperty1 kProperty1 = (KProperty1) next;
        if (kProperty1 != null) {
            KCallablesJvm.setAccessible(kProperty1, true);
            Object obj = kProperty1.get(multipleLineChartVO);
            if (obj instanceof Float) {
                string = KotlinExtensionsKt.ColorUtils((Float) obj);
            } else if (!(!(obj instanceof Double))) {
                string = KotlinExtensionsKt.ColorUtilsCompanion((Double) obj);
                int i7 = IsEnabledMessageCompanion + 21;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
            } else if (obj == null || (string = obj.toString()) == null) {
                string = "";
            }
            if (string != null) {
                str2 = string;
            }
        }
        int i9 = IsEnabledMessageCompanion + 53;
        ColorUtils = i9 % 128;
        if (i9 % 2 == 0) {
            return str2;
        }
        throw null;
    }
}
