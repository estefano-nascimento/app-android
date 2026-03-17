package kotlin.reflect.jvm.internal.impl.load.java.structure;

/* JADX INFO: loaded from: classes.dex */
public interface JavaWildcardType extends JavaType {
    JavaType getBound();

    boolean isExtends();
}
