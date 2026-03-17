package br.com.topaz.s;

/* JADX INFO: loaded from: classes2.dex */
public enum e {
    BASE_64_ENCODED_STRING(0);

    private int a;

    public final int a() {
        return this.a;
    }

    public static e a(int i) {
        for (e eVar : values()) {
            if (eVar.a == i) {
                return eVar;
            }
        }
        return null;
    }

    e(int i) {
        this.a = i;
    }
}
