package com.facetec.sdk;

/* JADX INFO: loaded from: classes4.dex */
public interface ez {

    public enum a {
        ALLOW,
        INDECISIVE,
        BLOCK_INACCESSIBLE,
        BLOCK_ALL
    }

    a a(Class<?> cls);

    static {
        new ez() { // from class: com.facetec.sdk.ez.5
            @Override // com.facetec.sdk.ez
            public final a a(Class<?> cls) {
                if (ft.d(cls)) {
                    return a.BLOCK_INACCESSIBLE;
                }
                return a.INDECISIVE;
            }
        };
        new ez() { // from class: com.facetec.sdk.ez.3
            @Override // com.facetec.sdk.ez
            public final a a(Class<?> cls) {
                if (ft.d(cls)) {
                    return a.BLOCK_ALL;
                }
                return a.INDECISIVE;
            }
        };
        new ez() { // from class: com.facetec.sdk.ez.4
            @Override // com.facetec.sdk.ez
            public final a a(Class<?> cls) {
                if (ft.a(cls.getName())) {
                    return a.BLOCK_ALL;
                }
                return a.INDECISIVE;
            }
        };
        new ez() { // from class: com.facetec.sdk.ez.2
            @Override // com.facetec.sdk.ez
            public final a a(Class<?> cls) {
                String name = cls.getName();
                if (ft.a(name) || name.startsWith("kotlin.") || name.startsWith("kotlinx.") || name.startsWith("scala.")) {
                    return a.BLOCK_ALL;
                }
                return a.INDECISIVE;
            }
        };
    }
}
