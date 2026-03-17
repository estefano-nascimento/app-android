package br.com.topaz.f1;

import com.google.gson.annotations.SerializedName;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    public static String a(String str, Class<?> cls) {
        for (Field field : cls.getDeclaredFields()) {
            if (!field.isSynthetic()) {
                for (Annotation annotation : field.getDeclaredAnnotations()) {
                    if ((annotation instanceof SerializedName) && ((SerializedName) annotation).value().equals(str)) {
                        return field.getName();
                    }
                }
            }
        }
        return "";
    }
}
