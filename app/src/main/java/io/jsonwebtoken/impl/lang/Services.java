package io.jsonwebtoken.impl.lang;

import io.jsonwebtoken.lang.Assert;
import io.jsonwebtoken.lang.Collections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

/* JADX INFO: loaded from: classes10.dex */
public final class Services {
    private static final List<ClassLoaderAccessor> IsEnabledMessageCompanion = Collections.IsEnabledMessageCompanion(new ClassLoaderAccessor[]{new ClassLoaderAccessor() { // from class: io.jsonwebtoken.impl.lang.Services.1
        @Override // io.jsonwebtoken.impl.lang.Services.ClassLoaderAccessor
        public final ClassLoader IsEnabledMessageCompanion() {
            return Thread.currentThread().getContextClassLoader();
        }
    }, new ClassLoaderAccessor() { // from class: io.jsonwebtoken.impl.lang.Services.2
        @Override // io.jsonwebtoken.impl.lang.Services.ClassLoaderAccessor
        public final ClassLoader IsEnabledMessageCompanion() {
            return Services.class.getClassLoader();
        }
    }, new ClassLoaderAccessor() { // from class: io.jsonwebtoken.impl.lang.Services.3
        @Override // io.jsonwebtoken.impl.lang.Services.ClassLoaderAccessor
        public final ClassLoader IsEnabledMessageCompanion() {
            return ClassLoader.getSystemClassLoader();
        }
    }});

    interface ClassLoaderAccessor {
        ClassLoader IsEnabledMessageCompanion();
    }

    private Services() {
    }

    public static <T> List<T> ColorUtilsCompanion(Class<T> cls) {
        Assert.IsEnabledMessageCompanion(cls, "Parameter 'spi' must not be null.");
        Iterator<ClassLoaderAccessor> it = IsEnabledMessageCompanion.iterator();
        while (it.hasNext()) {
            ServiceLoader serviceLoaderLoad = ServiceLoader.load(cls, it.next().IsEnabledMessageCompanion());
            ArrayList arrayList = new ArrayList();
            Iterator it2 = serviceLoaderLoad.iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
            if (!arrayList.isEmpty()) {
                return java.util.Collections.unmodifiableList(arrayList);
            }
        }
        throw new UnavailableImplementationException(cls);
    }
}
