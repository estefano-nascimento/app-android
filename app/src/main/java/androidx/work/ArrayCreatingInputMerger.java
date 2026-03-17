package androidx.work;

import androidx.work.Data;
import java.lang.reflect.Array;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class ArrayCreatingInputMerger extends InputMerger {
    @Override // androidx.work.InputMerger
    public final Data IsEnabledMessageCompanion(List<Data> list) throws Throwable {
        Object objNewInstance;
        Object objNewInstance2;
        Data.Builder builder = new Data.Builder();
        HashMap map = new HashMap();
        Iterator<Data> it = list.iterator();
        while (it.hasNext()) {
            for (Map.Entry entry : Collections.unmodifiableMap(it.next().IsEnabledMessageCompanion).entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                Class<?> cls = value.getClass();
                Object obj = map.get(str);
                if (obj == null) {
                    if (!cls.isArray()) {
                        objNewInstance2 = Array.newInstance(value.getClass(), 1);
                        Array.set(objNewInstance2, 0, value);
                        value = objNewInstance2;
                    }
                } else {
                    Class<?> cls2 = obj.getClass();
                    if (cls2.equals(cls)) {
                        if (cls2.isArray()) {
                            int length = Array.getLength(obj);
                            int length2 = Array.getLength(value);
                            Object objNewInstance3 = Array.newInstance(obj.getClass().getComponentType(), length + length2);
                            System.arraycopy(obj, 0, objNewInstance3, 0, length);
                            System.arraycopy(value, 0, objNewInstance3, length, length2);
                            value = objNewInstance3;
                        } else {
                            objNewInstance2 = Array.newInstance(obj.getClass(), 2);
                            Array.set(objNewInstance2, 0, obj);
                            Array.set(objNewInstance2, 1, value);
                            value = objNewInstance2;
                        }
                    } else {
                        if (!cls2.isArray() || !cls2.getComponentType().equals(cls)) {
                            if (!cls.isArray() || !cls.getComponentType().equals(cls2)) {
                                throw new IllegalArgumentException();
                            }
                            int length3 = Array.getLength(value);
                            objNewInstance = Array.newInstance(obj.getClass(), length3 + 1);
                            System.arraycopy(value, 0, objNewInstance, 0, length3);
                            Array.set(objNewInstance, length3, obj);
                        } else {
                            int length4 = Array.getLength(obj);
                            objNewInstance = Array.newInstance(value.getClass(), length4 + 1);
                            System.arraycopy(obj, 0, objNewInstance, 0, length4);
                            Array.set(objNewInstance, length4, value);
                        }
                        value = objNewInstance;
                    }
                }
                map.put(str, value);
            }
        }
        builder.FlutterError(map);
        Data data = new Data((Map<String, ?>) builder.FlutterError);
        Data.IsEnabledMessage(data);
        return data;
    }
}
