package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: loaded from: classes.dex */
public interface CustomTypeParameter {
    boolean isTypeParameter();

    KotlinType substitutionResult(KotlinType kotlinType);
}
