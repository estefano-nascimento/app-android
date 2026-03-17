package kotlinx.coroutines.internal;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010\u0006\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\n\u0010\u0011J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010\u0006\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014"}, d2 = {"Lkotlinx/coroutines/internal/FastServiceLoader;", "", "<init>", "()V", "S", "Ljava/lang/Class;", "p0", "Ljava/lang/ClassLoader;", "p1", "", "IsEnabledMessageCompanion", "(Ljava/lang/Class;Ljava/lang/ClassLoader;)Ljava/util/List;", "Lkotlinx/coroutines/internal/MainDispatcherFactory;", "IsEnabledMessage", "()Ljava/util/List;", "Ljava/net/URL;", "", "(Ljava/net/URL;)Ljava/util/List;", "Ljava/io/BufferedReader;", "ColorUtilsCompanion", "(Ljava/io/BufferedReader;)Ljava/util/List;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FastServiceLoader {
    public static final FastServiceLoader INSTANCE = new FastServiceLoader();

    private FastServiceLoader() {
    }

    public final List<MainDispatcherFactory> IsEnabledMessage() {
        MainDispatcherFactory mainDispatcherFactory;
        if (!FastServiceLoaderKt.IsEnabledMessageCompanion()) {
            return IsEnabledMessageCompanion(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader());
        }
        try {
            ArrayList arrayList = new ArrayList(2);
            MainDispatcherFactory mainDispatcherFactory2 = null;
            try {
                mainDispatcherFactory = (MainDispatcherFactory) MainDispatcherFactory.class.cast(Class.forName("kotlinx.coroutines.android.AndroidDispatcherFactory", true, MainDispatcherFactory.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (ClassNotFoundException unused) {
                mainDispatcherFactory = null;
            }
            if (mainDispatcherFactory != null) {
                arrayList.add(mainDispatcherFactory);
            }
            try {
                mainDispatcherFactory2 = (MainDispatcherFactory) MainDispatcherFactory.class.cast(Class.forName("kotlinx.coroutines.test.internal.TestMainDispatcherFactory", true, MainDispatcherFactory.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (ClassNotFoundException unused2) {
            }
            if (mainDispatcherFactory2 != null) {
                arrayList.add(mainDispatcherFactory2);
            }
            return arrayList;
        } catch (Throwable unused3) {
            return IsEnabledMessageCompanion(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader());
        }
    }

    private static List<String> IsEnabledMessageCompanion(URL p0) throws IOException {
        BufferedReader bufferedReader;
        String string = p0.toString();
        if (StringsKt.startsWith$default(string, "jar", false, 2, (Object) null)) {
            String strSubstringBefore$default = StringsKt.substringBefore$default(StringsKt.substringAfter$default(string, "jar:file:", (String) null, 2, (Object) null), '!', (String) null, 2, (Object) null);
            String strSubstringAfter$default = StringsKt.substringAfter$default(string, "!/", (String) null, 2, (Object) null);
            JarFile jarFile = new JarFile(strSubstringBefore$default, false);
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(jarFile.getInputStream(new ZipEntry(strSubstringAfter$default)), "UTF-8"));
                try {
                    List<String> listColorUtilsCompanion = ColorUtilsCompanion(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, null);
                    jarFile.close();
                    return listColorUtilsCompanion;
                } finally {
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        jarFile.close();
                        throw th2;
                    } catch (Throwable th3) {
                        ExceptionsKt.addSuppressed(th, th3);
                        throw th;
                    }
                }
            }
        } else {
            bufferedReader = new BufferedReader(new InputStreamReader(p0.openStream()));
            try {
                List<String> listColorUtilsCompanion2 = ColorUtilsCompanion(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                return listColorUtilsCompanion2;
            } catch (Throwable th4) {
                try {
                    throw th4;
                } finally {
                }
            }
        }
    }

    private static List<String> ColorUtilsCompanion(BufferedReader p0) throws IOException {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (true) {
            String line = p0.readLine();
            if (line != null) {
                String string = StringsKt.trim((CharSequence) StringsKt.substringBefore$default(line, "#", (String) null, 2, (Object) null)).toString();
                String str = string;
                for (int i = 0; i < str.length(); i++) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt != '.' && !Character.isJavaIdentifierPart(cCharAt)) {
                        StringBuilder sb = new StringBuilder("Illegal service provider class name: ");
                        sb.append(string);
                        throw new IllegalArgumentException(sb.toString().toString());
                    }
                }
                if (str.length() > 0) {
                    linkedHashSet.add(string);
                }
            } else {
                return CollectionsKt.toList(linkedHashSet);
            }
        }
    }

    private static <S> List<S> IsEnabledMessageCompanion(Class<S> p0, ClassLoader p1) {
        try {
            StringBuilder sb = new StringBuilder("META-INF/services/");
            sb.append(p0.getName());
            ArrayList list = Collections.list(p1.getResources(sb.toString()));
            Intrinsics.checkNotNullExpressionValue(list, "");
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CollectionsKt.addAll(arrayList, IsEnabledMessageCompanion((URL) it.next()));
            }
            Set set = CollectionsKt.toSet(arrayList);
            if (!(!set.isEmpty())) {
                throw new IllegalArgumentException("No providers were loaded with FastServiceLoader".toString());
            }
            Set set2 = set;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                Class<?> cls = Class.forName((String) it2.next(), false, p1);
                if (p0.isAssignableFrom(cls)) {
                    arrayList2.add(p0.cast(cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0])));
                } else {
                    StringBuilder sb2 = new StringBuilder("Expected service of class ");
                    sb2.append(p0);
                    sb2.append(", but found ");
                    sb2.append(cls);
                    throw new IllegalArgumentException(sb2.toString().toString());
                }
            }
            return arrayList2;
        } catch (Throwable unused) {
            return CollectionsKt.toList(ServiceLoader.load(p0, p1));
        }
    }
}
