package com.squareup.moshi;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.internal.Util;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class AdapterMethodsFactory implements JsonAdapter.Factory {
    private final List<AdapterMethod> fromAdapters;
    private final List<AdapterMethod> toAdapters;

    AdapterMethodsFactory(List<AdapterMethod> list, List<AdapterMethod> list2) {
        this.toAdapters = list;
        this.fromAdapters = list2;
    }

    @Override // com.squareup.moshi.JsonAdapter.Factory
    @Nullable
    public final JsonAdapter<?> create(Type type, Set<? extends Annotation> set, Moshi moshi) {
        AdapterMethod adapterMethod = get(this.toAdapters, type, set);
        AdapterMethod adapterMethod2 = get(this.fromAdapters, type, set);
        JsonAdapter jsonAdapterNextAdapter = null;
        if (adapterMethod == null && adapterMethod2 == null) {
            return null;
        }
        if (adapterMethod == null || adapterMethod2 == null) {
            try {
                jsonAdapterNextAdapter = moshi.nextAdapter(this, type, set);
            } catch (IllegalArgumentException e) {
                String str = adapterMethod == null ? "@ToJson" : "@FromJson";
                StringBuilder sb = new StringBuilder("No ");
                sb.append(str);
                sb.append(" adapter for ");
                sb.append(Util.typeAnnotatedWithAnnotations(type, set));
                throw new IllegalArgumentException(sb.toString(), e);
            }
        }
        JsonAdapter jsonAdapter = jsonAdapterNextAdapter;
        if (adapterMethod != null) {
            adapterMethod.bind(moshi, this);
        }
        if (adapterMethod2 != null) {
            adapterMethod2.bind(moshi, this);
        }
        return new JsonAdapter<Object>() { // from class: com.squareup.moshi.AdapterMethodsFactory.1
            final /* synthetic */ Set val$annotations;
            final /* synthetic */ JsonAdapter val$delegate;
            final /* synthetic */ AdapterMethod val$fromAdapter;
            final /* synthetic */ Moshi val$moshi;
            final /* synthetic */ AdapterMethod val$toAdapter;
            final /* synthetic */ Type val$type;

            AnonymousClass1(AdapterMethod adapterMethod3, JsonAdapter jsonAdapter2, Moshi moshi2, AdapterMethod adapterMethod22, Set set2, Type type2) {
                adapterMethod = adapterMethod3;
                jsonAdapter = jsonAdapter2;
                moshi = moshi2;
                adapterMethod = adapterMethod22;
                set = set2;
                type = type2;
            }

            @Override // com.squareup.moshi.JsonAdapter
            public void toJson(JsonWriter jsonWriter, @Nullable Object obj) throws IOException {
                AdapterMethod adapterMethod3 = adapterMethod;
                if (adapterMethod3 == null) {
                    jsonAdapter.toJson(jsonWriter, obj);
                    return;
                }
                if (!adapterMethod3.nullable && obj == null) {
                    jsonWriter.nullValue();
                    return;
                }
                try {
                    adapterMethod.toJson(moshi, jsonWriter, obj);
                } catch (InvocationTargetException e2) {
                    Throwable cause = e2.getCause();
                    if (cause instanceof IOException) {
                        throw ((IOException) cause);
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(cause);
                    sb2.append(" at ");
                    sb2.append(jsonWriter.getPath());
                    throw new JsonDataException(sb2.toString(), cause);
                }
            }

            @Override // com.squareup.moshi.JsonAdapter
            @Nullable
            public Object fromJson(JsonReader jsonReader) throws IOException {
                AdapterMethod adapterMethod3 = adapterMethod;
                if (adapterMethod3 == null) {
                    return jsonAdapter.fromJson(jsonReader);
                }
                if (!adapterMethod3.nullable && jsonReader.peek() == JsonReader.Token.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                try {
                    return adapterMethod.fromJson(moshi, jsonReader);
                } catch (InvocationTargetException e2) {
                    Throwable cause = e2.getCause();
                    if (cause instanceof IOException) {
                        throw ((IOException) cause);
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(cause);
                    sb2.append(" at ");
                    sb2.append(jsonReader.getPath());
                    throw new JsonDataException(sb2.toString(), cause);
                }
            }

            public String toString() {
                StringBuilder sb2 = new StringBuilder("JsonAdapter");
                sb2.append(set);
                sb2.append("(");
                sb2.append(type);
                sb2.append(")");
                return sb2.toString();
            }
        };
    }

    /* JADX INFO: renamed from: com.squareup.moshi.AdapterMethodsFactory$1 */
    class AnonymousClass1 extends JsonAdapter<Object> {
        final /* synthetic */ Set val$annotations;
        final /* synthetic */ JsonAdapter val$delegate;
        final /* synthetic */ AdapterMethod val$fromAdapter;
        final /* synthetic */ Moshi val$moshi;
        final /* synthetic */ AdapterMethod val$toAdapter;
        final /* synthetic */ Type val$type;

        AnonymousClass1(AdapterMethod adapterMethod3, JsonAdapter jsonAdapter2, Moshi moshi2, AdapterMethod adapterMethod22, Set set2, Type type2) {
            adapterMethod = adapterMethod3;
            jsonAdapter = jsonAdapter2;
            moshi = moshi2;
            adapterMethod = adapterMethod22;
            set = set2;
            type = type2;
        }

        @Override // com.squareup.moshi.JsonAdapter
        public void toJson(JsonWriter jsonWriter, @Nullable Object obj) throws IOException {
            AdapterMethod adapterMethod3 = adapterMethod;
            if (adapterMethod3 == null) {
                jsonAdapter.toJson(jsonWriter, obj);
                return;
            }
            if (!adapterMethod3.nullable && obj == null) {
                jsonWriter.nullValue();
                return;
            }
            try {
                adapterMethod.toJson(moshi, jsonWriter, obj);
            } catch (InvocationTargetException e2) {
                Throwable cause = e2.getCause();
                if (cause instanceof IOException) {
                    throw ((IOException) cause);
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(cause);
                sb2.append(" at ");
                sb2.append(jsonWriter.getPath());
                throw new JsonDataException(sb2.toString(), cause);
            }
        }

        @Override // com.squareup.moshi.JsonAdapter
        @Nullable
        public Object fromJson(JsonReader jsonReader) throws IOException {
            AdapterMethod adapterMethod3 = adapterMethod;
            if (adapterMethod3 == null) {
                return jsonAdapter.fromJson(jsonReader);
            }
            if (!adapterMethod3.nullable && jsonReader.peek() == JsonReader.Token.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return adapterMethod.fromJson(moshi, jsonReader);
            } catch (InvocationTargetException e2) {
                Throwable cause = e2.getCause();
                if (cause instanceof IOException) {
                    throw ((IOException) cause);
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(cause);
                sb2.append(" at ");
                sb2.append(jsonReader.getPath());
                throw new JsonDataException(sb2.toString(), cause);
            }
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("JsonAdapter");
            sb2.append(set);
            sb2.append("(");
            sb2.append(type);
            sb2.append(")");
            return sb2.toString();
        }
    }

    public static AdapterMethodsFactory get(Object obj) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            for (Method method : superclass.getDeclaredMethods()) {
                if (method.isAnnotationPresent(ToJson.class)) {
                    AdapterMethod adapter = toAdapter(obj, method);
                    AdapterMethod adapterMethod = get(arrayList, adapter.type, adapter.annotations);
                    if (adapterMethod != null) {
                        StringBuilder sb = new StringBuilder("Conflicting @ToJson methods:\n    ");
                        sb.append(adapterMethod.method);
                        sb.append("\n    ");
                        sb.append(adapter.method);
                        throw new IllegalArgumentException(sb.toString());
                    }
                    arrayList.add(adapter);
                }
                if (method.isAnnotationPresent(FromJson.class)) {
                    AdapterMethod adapterMethodFromAdapter = fromAdapter(obj, method);
                    AdapterMethod adapterMethod2 = get(arrayList2, adapterMethodFromAdapter.type, adapterMethodFromAdapter.annotations);
                    if (adapterMethod2 != null) {
                        StringBuilder sb2 = new StringBuilder("Conflicting @FromJson methods:\n    ");
                        sb2.append(adapterMethod2.method);
                        sb2.append("\n    ");
                        sb2.append(adapterMethodFromAdapter.method);
                        throw new IllegalArgumentException(sb2.toString());
                    }
                    arrayList2.add(adapterMethodFromAdapter);
                }
            }
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty()) {
            StringBuilder sb3 = new StringBuilder("Expected at least one @ToJson or @FromJson method on ");
            sb3.append(obj.getClass().getName());
            throw new IllegalArgumentException(sb3.toString());
        }
        return new AdapterMethodsFactory(arrayList, arrayList2);
    }

    static AdapterMethod toAdapter(Object obj, Method method) {
        method.setAccessible(true);
        Type genericReturnType = method.getGenericReturnType();
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        if (genericParameterTypes.length >= 2 && genericParameterTypes[0] == JsonWriter.class && genericReturnType == Void.TYPE && parametersAreJsonAdapters(2, genericParameterTypes)) {
            return new AdapterMethod(genericParameterTypes[1], Util.jsonAnnotations(parameterAnnotations[1]), obj, method, genericParameterTypes.length, 2, true) { // from class: com.squareup.moshi.AdapterMethodsFactory.2
                AnonymousClass2(Type type, Set set, Object obj2, Method method2, int i, int i2, boolean z) {
                    super(type, set, obj2, method2, i, i2, z);
                }

                @Override // com.squareup.moshi.AdapterMethodsFactory.AdapterMethod
                public void toJson(Moshi moshi, JsonWriter jsonWriter, @Nullable Object obj2) throws IOException, InvocationTargetException {
                    invoke(jsonWriter, obj2);
                }
            };
        }
        if (genericParameterTypes.length == 1 && genericReturnType != Void.TYPE) {
            Set<? extends Annotation> setJsonAnnotations = Util.jsonAnnotations(method2);
            Set<? extends Annotation> setJsonAnnotations2 = Util.jsonAnnotations(parameterAnnotations[0]);
            return new AdapterMethod(genericParameterTypes[0], setJsonAnnotations2, obj2, method2, genericParameterTypes.length, 1, Util.hasNullable(parameterAnnotations[0])) { // from class: com.squareup.moshi.AdapterMethodsFactory.3
                private JsonAdapter<Object> delegate;
                final /* synthetic */ Type[] val$parameterTypes;
                final /* synthetic */ Set val$qualifierAnnotations;
                final /* synthetic */ Type val$returnType;
                final /* synthetic */ Set val$returnTypeAnnotations;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass3(Type type, Set setJsonAnnotations22, Object obj2, Method method2, int i, int i2, boolean z, Type[] genericParameterTypes2, Type genericReturnType2, Set setJsonAnnotations222, Set setJsonAnnotations3) {
                    super(type, setJsonAnnotations222, obj2, method2, i, i2, z);
                    typeArr = genericParameterTypes2;
                    type = genericReturnType2;
                    set = setJsonAnnotations222;
                    set = setJsonAnnotations3;
                }

                @Override // com.squareup.moshi.AdapterMethodsFactory.AdapterMethod
                public void bind(Moshi moshi, JsonAdapter.Factory factory) {
                    JsonAdapter<Object> jsonAdapterAdapter;
                    super.bind(moshi, factory);
                    if (Types.equals(typeArr[0], type) && set.equals(set)) {
                        jsonAdapterAdapter = moshi.nextAdapter(factory, type, set);
                    } else {
                        jsonAdapterAdapter = moshi.adapter(type, set);
                    }
                    this.delegate = jsonAdapterAdapter;
                }

                @Override // com.squareup.moshi.AdapterMethodsFactory.AdapterMethod
                public void toJson(Moshi moshi, JsonWriter jsonWriter, @Nullable Object obj2) throws IOException, InvocationTargetException {
                    this.delegate.toJson(jsonWriter, invoke(obj2));
                }
            };
        }
        StringBuilder sb = new StringBuilder("Unexpected signature for ");
        sb.append(method2);
        sb.append(".\n@ToJson method signatures may have one of the following structures:\n    <any access modifier> void toJson(JsonWriter writer, T value) throws <any>;\n    <any access modifier> void toJson(JsonWriter writer, T value, JsonAdapter<any> delegate, <any more delegates>) throws <any>;\n    <any access modifier> R toJson(T value) throws <any>;\n");
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: com.squareup.moshi.AdapterMethodsFactory$2 */
    class AnonymousClass2 extends AdapterMethod {
        AnonymousClass2(Type type, Set set, Object obj2, Method method2, int i, int i2, boolean z) {
            super(type, set, obj2, method2, i, i2, z);
        }

        @Override // com.squareup.moshi.AdapterMethodsFactory.AdapterMethod
        public void toJson(Moshi moshi, JsonWriter jsonWriter, @Nullable Object obj2) throws IOException, InvocationTargetException {
            invoke(jsonWriter, obj2);
        }
    }

    /* JADX INFO: renamed from: com.squareup.moshi.AdapterMethodsFactory$3 */
    class AnonymousClass3 extends AdapterMethod {
        private JsonAdapter<Object> delegate;
        final /* synthetic */ Type[] val$parameterTypes;
        final /* synthetic */ Set val$qualifierAnnotations;
        final /* synthetic */ Type val$returnType;
        final /* synthetic */ Set val$returnTypeAnnotations;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Type type, Set setJsonAnnotations222, Object obj2, Method method2, int i, int i2, boolean z, Type[] genericParameterTypes2, Type genericReturnType2, Set setJsonAnnotations2222, Set setJsonAnnotations3) {
            super(type, setJsonAnnotations2222, obj2, method2, i, i2, z);
            typeArr = genericParameterTypes2;
            type = genericReturnType2;
            set = setJsonAnnotations2222;
            set = setJsonAnnotations3;
        }

        @Override // com.squareup.moshi.AdapterMethodsFactory.AdapterMethod
        public void bind(Moshi moshi, JsonAdapter.Factory factory) {
            JsonAdapter<Object> jsonAdapterAdapter;
            super.bind(moshi, factory);
            if (Types.equals(typeArr[0], type) && set.equals(set)) {
                jsonAdapterAdapter = moshi.nextAdapter(factory, type, set);
            } else {
                jsonAdapterAdapter = moshi.adapter(type, set);
            }
            this.delegate = jsonAdapterAdapter;
        }

        @Override // com.squareup.moshi.AdapterMethodsFactory.AdapterMethod
        public void toJson(Moshi moshi, JsonWriter jsonWriter, @Nullable Object obj2) throws IOException, InvocationTargetException {
            this.delegate.toJson(jsonWriter, invoke(obj2));
        }
    }

    private static boolean parametersAreJsonAdapters(int i, Type[] typeArr) {
        int length = typeArr.length;
        while (i < length) {
            Type type = typeArr[i];
            if (!(type instanceof ParameterizedType) || ((ParameterizedType) type).getRawType() != JsonAdapter.class) {
                return false;
            }
            i++;
        }
        return true;
    }

    static AdapterMethod fromAdapter(Object obj, Method method) {
        method.setAccessible(true);
        Type genericReturnType = method.getGenericReturnType();
        Set<? extends Annotation> setJsonAnnotations = Util.jsonAnnotations(method);
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        if (genericParameterTypes.length > 0 && genericParameterTypes[0] == JsonReader.class && genericReturnType != Void.TYPE && parametersAreJsonAdapters(1, genericParameterTypes)) {
            return new AdapterMethod(genericReturnType, setJsonAnnotations, obj, method, genericParameterTypes.length, 1, true) { // from class: com.squareup.moshi.AdapterMethodsFactory.4
                AnonymousClass4(Type genericReturnType2, Set setJsonAnnotations2, Object obj2, Method method2, int i, int i2, boolean z) {
                    super(genericReturnType2, setJsonAnnotations2, obj2, method2, i, i2, z);
                }

                @Override // com.squareup.moshi.AdapterMethodsFactory.AdapterMethod
                public Object fromJson(Moshi moshi, JsonReader jsonReader) throws IOException, InvocationTargetException {
                    return invoke(jsonReader);
                }
            };
        }
        if (genericParameterTypes.length == 1 && genericReturnType2 != Void.TYPE) {
            Set<? extends Annotation> setJsonAnnotations2 = Util.jsonAnnotations(parameterAnnotations[0]);
            return new AdapterMethod(genericReturnType2, setJsonAnnotations2, obj2, method2, genericParameterTypes.length, 1, Util.hasNullable(parameterAnnotations[0])) { // from class: com.squareup.moshi.AdapterMethodsFactory.5
                JsonAdapter<Object> delegate;
                final /* synthetic */ Type[] val$parameterTypes;
                final /* synthetic */ Set val$qualifierAnnotations;
                final /* synthetic */ Type val$returnType;
                final /* synthetic */ Set val$returnTypeAnnotations;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass5(Type genericReturnType2, Set setJsonAnnotations22, Object obj2, Method method2, int i, int i2, boolean z, Type[] genericParameterTypes2, Type genericReturnType22, Set setJsonAnnotations23, Set setJsonAnnotations222) {
                    super(genericReturnType22, setJsonAnnotations222, obj2, method2, i, i2, z);
                    typeArr = genericParameterTypes2;
                    type = genericReturnType22;
                    set = setJsonAnnotations23;
                    set = setJsonAnnotations222;
                }

                @Override // com.squareup.moshi.AdapterMethodsFactory.AdapterMethod
                public void bind(Moshi moshi, JsonAdapter.Factory factory) {
                    JsonAdapter<Object> jsonAdapterAdapter;
                    super.bind(moshi, factory);
                    if (Types.equals(typeArr[0], type) && set.equals(set)) {
                        jsonAdapterAdapter = moshi.nextAdapter(factory, typeArr[0], set);
                    } else {
                        jsonAdapterAdapter = moshi.adapter(typeArr[0], set);
                    }
                    this.delegate = jsonAdapterAdapter;
                }

                @Override // com.squareup.moshi.AdapterMethodsFactory.AdapterMethod
                public Object fromJson(Moshi moshi, JsonReader jsonReader) throws IOException, InvocationTargetException {
                    return invoke(this.delegate.fromJson(jsonReader));
                }
            };
        }
        StringBuilder sb = new StringBuilder("Unexpected signature for ");
        sb.append(method2);
        sb.append(".\n@FromJson method signatures may have one of the following structures:\n    <any access modifier> R fromJson(JsonReader jsonReader) throws <any>;\n    <any access modifier> R fromJson(JsonReader jsonReader, JsonAdapter<any> delegate, <any more delegates>) throws <any>;\n    <any access modifier> R fromJson(T value) throws <any>;\n");
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: com.squareup.moshi.AdapterMethodsFactory$4 */
    class AnonymousClass4 extends AdapterMethod {
        AnonymousClass4(Type genericReturnType22, Set setJsonAnnotations222, Object obj2, Method method2, int i, int i2, boolean z) {
            super(genericReturnType22, setJsonAnnotations222, obj2, method2, i, i2, z);
        }

        @Override // com.squareup.moshi.AdapterMethodsFactory.AdapterMethod
        public Object fromJson(Moshi moshi, JsonReader jsonReader) throws IOException, InvocationTargetException {
            return invoke(jsonReader);
        }
    }

    /* JADX INFO: renamed from: com.squareup.moshi.AdapterMethodsFactory$5 */
    class AnonymousClass5 extends AdapterMethod {
        JsonAdapter<Object> delegate;
        final /* synthetic */ Type[] val$parameterTypes;
        final /* synthetic */ Set val$qualifierAnnotations;
        final /* synthetic */ Type val$returnType;
        final /* synthetic */ Set val$returnTypeAnnotations;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(Type genericReturnType22, Set setJsonAnnotations222, Object obj2, Method method2, int i, int i2, boolean z, Type[] genericParameterTypes2, Type genericReturnType222, Set setJsonAnnotations23, Set setJsonAnnotations2222) {
            super(genericReturnType222, setJsonAnnotations2222, obj2, method2, i, i2, z);
            typeArr = genericParameterTypes2;
            type = genericReturnType222;
            set = setJsonAnnotations23;
            set = setJsonAnnotations2222;
        }

        @Override // com.squareup.moshi.AdapterMethodsFactory.AdapterMethod
        public void bind(Moshi moshi, JsonAdapter.Factory factory) {
            JsonAdapter<Object> jsonAdapterAdapter;
            super.bind(moshi, factory);
            if (Types.equals(typeArr[0], type) && set.equals(set)) {
                jsonAdapterAdapter = moshi.nextAdapter(factory, typeArr[0], set);
            } else {
                jsonAdapterAdapter = moshi.adapter(typeArr[0], set);
            }
            this.delegate = jsonAdapterAdapter;
        }

        @Override // com.squareup.moshi.AdapterMethodsFactory.AdapterMethod
        public Object fromJson(Moshi moshi, JsonReader jsonReader) throws IOException, InvocationTargetException {
            return invoke(this.delegate.fromJson(jsonReader));
        }
    }

    @Nullable
    private static AdapterMethod get(List<AdapterMethod> list, Type type, Set<? extends Annotation> set) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            AdapterMethod adapterMethod = list.get(i);
            if (Types.equals(adapterMethod.type, type) && adapterMethod.annotations.equals(set)) {
                return adapterMethod;
            }
        }
        return null;
    }

    /* JADX INFO: loaded from: classes10.dex */
    static abstract class AdapterMethod {
        final Object adapter;
        final int adaptersOffset;
        final Set<? extends Annotation> annotations;
        final JsonAdapter<?>[] jsonAdapters;
        final Method method;
        final boolean nullable;
        final Type type;

        AdapterMethod(Type type, Set<? extends Annotation> set, Object obj, Method method, int i, int i2, boolean z) {
            this.type = Util.canonicalize(type);
            this.annotations = set;
            this.adapter = obj;
            this.method = method;
            this.adaptersOffset = i2;
            this.jsonAdapters = new JsonAdapter[i - i2];
            this.nullable = z;
        }

        public void bind(Moshi moshi, JsonAdapter.Factory factory) {
            JsonAdapter<?> jsonAdapterAdapter;
            if (this.jsonAdapters.length > 0) {
                Type[] genericParameterTypes = this.method.getGenericParameterTypes();
                Annotation[][] parameterAnnotations = this.method.getParameterAnnotations();
                int length = genericParameterTypes.length;
                for (int i = this.adaptersOffset; i < length; i++) {
                    Type type = ((ParameterizedType) genericParameterTypes[i]).getActualTypeArguments()[0];
                    Set<? extends Annotation> setJsonAnnotations = Util.jsonAnnotations(parameterAnnotations[i]);
                    JsonAdapter<?>[] jsonAdapterArr = this.jsonAdapters;
                    int i2 = this.adaptersOffset;
                    if (Types.equals(this.type, type) && this.annotations.equals(setJsonAnnotations)) {
                        jsonAdapterAdapter = moshi.nextAdapter(factory, type, setJsonAnnotations);
                    } else {
                        jsonAdapterAdapter = moshi.adapter(type, setJsonAnnotations);
                    }
                    jsonAdapterArr[i - i2] = jsonAdapterAdapter;
                }
            }
        }

        public void toJson(Moshi moshi, JsonWriter jsonWriter, @Nullable Object obj) throws IOException, InvocationTargetException {
            throw new AssertionError();
        }

        @Nullable
        public Object fromJson(Moshi moshi, JsonReader jsonReader) throws IOException, InvocationTargetException {
            throw new AssertionError();
        }

        @Nullable
        protected Object invoke(@Nullable Object obj) throws InvocationTargetException {
            JsonAdapter<?>[] jsonAdapterArr = this.jsonAdapters;
            Object[] objArr = new Object[jsonAdapterArr.length + 1];
            objArr[0] = obj;
            System.arraycopy(jsonAdapterArr, 0, objArr, 1, jsonAdapterArr.length);
            try {
                return this.method.invoke(this.adapter, objArr);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        }

        protected Object invoke(@Nullable Object obj, @Nullable Object obj2) throws InvocationTargetException {
            JsonAdapter<?>[] jsonAdapterArr = this.jsonAdapters;
            Object[] objArr = new Object[jsonAdapterArr.length + 2];
            objArr[0] = obj;
            objArr[1] = obj2;
            System.arraycopy(jsonAdapterArr, 0, objArr, 2, jsonAdapterArr.length);
            try {
                return this.method.invoke(this.adapter, objArr);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        }
    }
}
