package br.com.topaz.s;

/* JADX INFO: loaded from: classes2.dex */
public enum g {
    ANDROID_MANIFEST(0),
    ENVIRONMENT_VARS(1),
    MEMORY_MAPS(2);

    private int a;

    public static g a(int i) {
        for (g gVar : values()) {
            if (gVar.a == i) {
                return gVar;
            }
        }
        return null;
    }

    g(int i) {
        this.a = i;
    }
}
