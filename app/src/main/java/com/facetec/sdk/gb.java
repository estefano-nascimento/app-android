package com.facetec.sdk;

/* JADX INFO: loaded from: classes4.dex */
public final class gb implements fb {
    private final fl b;

    public gb(fl flVar) {
        this.b = flVar;
    }

    @Override // com.facetec.sdk.fb
    public final <T> fd<T> d(eo eoVar, gw<T> gwVar) {
        ff ffVar = (ff) gwVar.a().getAnnotation(ff.class);
        if (ffVar == null) {
            return null;
        }
        return (fd<T>) d(this.b, eoVar, gwVar, ffVar);
    }

    static fd<?> d(fl flVar, eo eoVar, gw<?> gwVar, ff ffVar) {
        fd<?> glVar;
        Object objE = flVar.d(gw.c(ffVar.e())).e();
        boolean zA = ffVar.a();
        if (objE instanceof fd) {
            glVar = (fd) objE;
        } else if (objE instanceof fb) {
            glVar = ((fb) objE).d(eoVar, gwVar);
        } else {
            boolean z = objE instanceof eu;
            if (z || (objE instanceof er)) {
                glVar = new gl<>(z ? (eu) objE : null, objE instanceof er ? (er) objE : null, eoVar, gwVar, zA);
                zA = false;
            } else {
                StringBuilder sb = new StringBuilder("Invalid attempt to bind an instance of ");
                sb.append(objE.getClass().getName());
                sb.append(" as a @JsonAdapter for ");
                sb.append(gwVar.toString());
                sb.append(". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
                throw new IllegalArgumentException(sb.toString());
            }
        }
        return (glVar == null || !zA) ? glVar : glVar.e();
    }
}
