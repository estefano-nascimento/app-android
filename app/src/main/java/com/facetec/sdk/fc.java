package com.facetec.sdk;

import java.io.IOException;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes4.dex */
public enum fc implements fa {
    DOUBLE { // from class: com.facetec.sdk.fc.5
        @Override // com.facetec.sdk.fa
        public final /* synthetic */ Number c(gt gtVar) throws IOException {
            return Double.valueOf(gtVar.m());
        }
    },
    LAZILY_PARSED_NUMBER { // from class: com.facetec.sdk.fc.4
        @Override // com.facetec.sdk.fa
        public final Number c(gt gtVar) throws IOException {
            return new fo(gtVar.g());
        }
    },
    LONG_OR_DOUBLE { // from class: com.facetec.sdk.fc.1
        @Override // com.facetec.sdk.fa
        public final Number c(gt gtVar) throws Throwable {
            String strG = gtVar.g();
            try {
                try {
                    return Long.valueOf(Long.parseLong(strG));
                } catch (NumberFormatException unused) {
                    Double dValueOf = Double.valueOf(strG);
                    if ((!dValueOf.isInfinite() && !dValueOf.isNaN()) || gtVar.q()) {
                        return dValueOf;
                    }
                    StringBuilder sb = new StringBuilder("JSON forbids NaN and infinities: ");
                    sb.append(dValueOf);
                    sb.append("; at path ");
                    sb.append(gtVar.s());
                    throw new gv(sb.toString());
                }
            } catch (NumberFormatException e) {
                StringBuilder sb2 = new StringBuilder("Cannot parse ");
                sb2.append(strG);
                sb2.append("; at path ");
                sb2.append(gtVar.s());
                throw new ew(sb2.toString(), e);
            }
        }
    },
    BIG_DECIMAL { // from class: com.facetec.sdk.fc.3
        @Override // com.facetec.sdk.fa
        public final /* synthetic */ Number c(gt gtVar) throws IOException {
            return e(gtVar);
        }

        private static BigDecimal e(gt gtVar) throws Throwable {
            String strG = gtVar.g();
            try {
                return new BigDecimal(strG);
            } catch (NumberFormatException e) {
                StringBuilder sb = new StringBuilder("Cannot parse ");
                sb.append(strG);
                sb.append("; at path ");
                sb.append(gtVar.s());
                throw new ew(sb.toString(), e);
            }
        }
    };

    /* synthetic */ fc(byte b) {
        this();
    }
}
