package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

/* JADX INFO: loaded from: classes.dex */
public interface NameResolver {
    String getQualifiedClassName(int i);

    String getString(int i);

    boolean isLocalClassName(int i);
}
