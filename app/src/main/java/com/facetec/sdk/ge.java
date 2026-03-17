package com.facetec.sdk;

import com.facetec.sdk.ez;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ge implements fb {
    private final gb a;
    private final fm b;
    private final fl c;
    private final ek d;
    private final List<ez> e;

    public ge(fl flVar, ek ekVar, fm fmVar, gb gbVar, List<ez> list) {
        this.c = flVar;
        this.d = ekVar;
        this.b = fmVar;
        this.a = gbVar;
        this.e = list;
    }

    private boolean d(Field field, boolean z) {
        fm fmVar = this.b;
        if (fmVar.a(field.getType()) || fmVar.e(z)) {
            return false;
        }
        fm fmVar2 = this.b;
        if ((fmVar2.e & field.getModifiers()) != 0) {
            return false;
        }
        if ((fmVar2.b != -1.0d && !fmVar2.d((fh) field.getAnnotation(fh.class), (fe) field.getAnnotation(fe.class))) || field.isSynthetic()) {
            return false;
        }
        if (fmVar2.a) {
            fi fiVar = (fi) field.getAnnotation(fi.class);
            if (fiVar == null) {
                return false;
            }
            if (z) {
                if (!fiVar.a()) {
                    return false;
                }
            } else if (!fiVar.e()) {
                return false;
            }
        }
        if ((!fmVar2.d && fm.b(field.getType())) || fm.e(field.getType())) {
            return false;
        }
        List<ef> list = z ? fmVar2.g : fmVar2.f;
        if (list.isEmpty()) {
            return true;
        }
        new ei(field);
        Iterator<ef> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().c()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.facetec.sdk.fb
    public final <T> fd<T> d(eo eoVar, gw<T> gwVar) {
        Class<? super T> clsA = gwVar.a();
        if (!Object.class.isAssignableFrom(clsA)) {
            return null;
        }
        ez.a aVarD = ft.d(this.e, clsA);
        if (aVarD == ez.a.BLOCK_ALL) {
            StringBuilder sb = new StringBuilder("ReflectionAccessFilter does not permit using reflection for ");
            sb.append(clsA);
            sb.append(". Register a TypeAdapter for this type or adjust the access filter.");
            throw new et(sb.toString());
        }
        boolean z = aVarD == ez.a.BLOCK_INACCESSIBLE;
        if (gr.e(clsA)) {
            return new e(clsA, c(eoVar, gwVar, clsA, z, true), z);
        }
        return new d(this.c.d(gwVar), c(eoVar, gwVar, clsA, z, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x020e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0225 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.Map<java.lang.String, com.facetec.sdk.ge.c> c(final com.facetec.sdk.eo r41, com.facetec.sdk.gw<?> r42, java.lang.Class<?> r43, boolean r44, boolean r45) {
        /*
            Method dump skipped, instruction units count: 619
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ge.c(com.facetec.sdk.eo, com.facetec.sdk.gw, java.lang.Class, boolean, boolean):java.util.Map");
    }

    static abstract class c {
        final boolean a;
        final String c;
        final boolean d;
        final String e;

        abstract void b(gu guVar, Object obj) throws IllegalAccessException, IOException;

        abstract void c(gt gtVar, Object obj) throws IllegalAccessException, IOException;

        abstract void e(gt gtVar, int i, Object[] objArr) throws ew, IOException;

        protected c(String str, String str2, boolean z, boolean z2) {
            this.e = str;
            this.c = str2;
            this.d = z;
            this.a = z2;
        }
    }

    public static abstract class a<T, A> extends fd<T> {
        private Map<String, c> a;

        abstract T b(A a);

        abstract A c();

        abstract void c(A a, gt gtVar, c cVar) throws IllegalAccessException, IOException;

        a(Map<String, c> map) {
            this.a = map;
        }

        @Override // com.facetec.sdk.fd
        public final void a(gu guVar, T t) throws IOException {
            if (t == null) {
                guVar.g();
                return;
            }
            guVar.e();
            try {
                Iterator<c> it = this.a.values().iterator();
                while (it.hasNext()) {
                    it.next().b(guVar, t);
                }
                guVar.d();
            } catch (IllegalAccessException e) {
                throw gr.b(e);
            }
        }

        @Override // com.facetec.sdk.fd
        public final T b(gt gtVar) throws Throwable {
            if (gtVar.f() == gs.NULL) {
                gtVar.k();
                return null;
            }
            A aC = c();
            try {
                gtVar.b();
                while (gtVar.d()) {
                    c cVar = this.a.get(gtVar.i());
                    if (cVar == null || !cVar.a) {
                        gtVar.n();
                    } else {
                        c(aC, gtVar, cVar);
                    }
                }
                gtVar.c();
                return b(aC);
            } catch (IllegalAccessException e) {
                throw gr.b(e);
            } catch (IllegalStateException e2) {
                throw new ev(e2);
            }
        }
    }

    static final class d<T> extends a<T, T> {
        private final fs<T> e;

        @Override // com.facetec.sdk.ge.a
        final T b(T t) {
            return t;
        }

        d(fs<T> fsVar, Map<String, c> map) {
            super(map);
            this.e = fsVar;
        }

        @Override // com.facetec.sdk.ge.a
        final T c() {
            return this.e.e();
        }

        @Override // com.facetec.sdk.ge.a
        final void c(T t, gt gtVar, c cVar) throws IllegalAccessException, IOException {
            cVar.c(gtVar, t);
        }
    }

    static final class e<T> extends a<T, Object[]> {
        private static Map<Class<?>, Object> e;
        private final Constructor<T> a;
        private final Map<String, Integer> c;
        private final Object[] d;

        @Override // com.facetec.sdk.ge.a
        final /* synthetic */ void c(Object[] objArr, gt gtVar, c cVar) throws IllegalAccessException, IOException {
            Object[] objArr2 = objArr;
            Integer num = this.c.get(cVar.c);
            if (num == null) {
                StringBuilder sb = new StringBuilder("Could not find the index in the constructor '");
                sb.append(gr.d(this.a));
                sb.append("' for field with name '");
                sb.append(cVar.c);
                sb.append("', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
                throw new IllegalStateException(sb.toString());
            }
            cVar.e(gtVar, num.intValue(), objArr2);
        }

        e(Class<T> cls, Map<String, c> map, boolean z) {
            super(map);
            this.c = new HashMap();
            Constructor<T> constructorA = gr.a(cls);
            this.a = constructorA;
            if (z) {
                ge.e(null, constructorA);
            } else {
                gr.b(constructorA);
            }
            String[] strArrB = gr.b((Class<?>) cls);
            for (int i = 0; i < strArrB.length; i++) {
                this.c.put(strArrB[i], Integer.valueOf(i));
            }
            Class<?>[] parameterTypes = this.a.getParameterTypes();
            this.d = new Object[parameterTypes.length];
            for (int i2 = 0; i2 < parameterTypes.length; i2++) {
                this.d[i2] = e.get(parameterTypes[i2]);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.facetec.sdk.ge.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public T b(Object[] objArr) {
            try {
                return this.a.newInstance(objArr);
            } catch (IllegalAccessException e2) {
                throw gr.b(e2);
            } catch (IllegalArgumentException e3) {
                e = e3;
                StringBuilder sb = new StringBuilder("Failed to invoke constructor '");
                sb.append(gr.d(this.a));
                sb.append("' with args ");
                sb.append(Arrays.toString(objArr));
                throw new RuntimeException(sb.toString(), e);
            } catch (InstantiationException e4) {
                e = e4;
                StringBuilder sb2 = new StringBuilder("Failed to invoke constructor '");
                sb2.append(gr.d(this.a));
                sb2.append("' with args ");
                sb2.append(Arrays.toString(objArr));
                throw new RuntimeException(sb2.toString(), e);
            } catch (InvocationTargetException e5) {
                StringBuilder sb3 = new StringBuilder("Failed to invoke constructor '");
                sb3.append(gr.d(this.a));
                sb3.append("' with args ");
                sb3.append(Arrays.toString(objArr));
                throw new RuntimeException(sb3.toString(), e5.getCause());
            }
        }

        @Override // com.facetec.sdk.ge.a
        final /* synthetic */ Object[] c() {
            return (Object[]) this.d.clone();
        }

        static {
            HashMap map = new HashMap();
            map.put(Byte.TYPE, (byte) 0);
            map.put(Short.TYPE, (short) 0);
            map.put(Integer.TYPE, 0);
            map.put(Long.TYPE, 0L);
            map.put(Float.TYPE, Float.valueOf(0.0f));
            map.put(Double.TYPE, Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
            map.put(Character.TYPE, (char) 0);
            map.put(Boolean.TYPE, Boolean.FALSE);
            e = map;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void e(Object obj, AccessibleObject accessibleObject) {
        if (Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (ft.e(accessibleObject, obj)) {
            return;
        }
        String strA = gr.a(accessibleObject, true);
        StringBuilder sb = new StringBuilder();
        sb.append(strA);
        sb.append(" is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type.");
        throw new et(sb.toString());
    }
}
