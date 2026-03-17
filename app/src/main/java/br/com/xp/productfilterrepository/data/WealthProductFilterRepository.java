package br.com.xp.productfilterrepository.data;

import br.com.xp.dynamic.data.model.SimpleVO;
import io.reactivex.Single;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JA\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u00062\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u00062\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xp/productfilterrepository/data/WealthProductFilterRepository;", "", "", "p0", "p1", "p2", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface WealthProductFilterRepository {
    Single<Pair<Boolean, SimpleVO>> FlutterError(String p0, String p1);

    Single<Pair<Boolean, SimpleVO>> IsEnabledMessageCompanion(String p0, String p1, String p2);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0012, code lost:
        
            if (r9 == null) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0015, code lost:
        
            if (r9 == null) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0017, code lost:
        
            r1 = r1 + 79;
            br.com.xp.productfilterrepository.data.WealthProductFilterRepository.DefaultImpls.IsEnabledMessage = r1 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x001e, code lost:
        
            if ((r1 % 2) == 0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0023, code lost:
        
            if ((r8 & 1) == 0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0025, code lost:
        
            r5 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0026, code lost:
        
            r4 = r4.IsEnabledMessageCompanion(r5, r6, r7);
            r5 = br.com.xp.productfilterrepository.data.WealthProductFilterRepository.DefaultImpls.IsEnabledMessage + 45;
            br.com.xp.productfilterrepository.data.WealthProductFilterRepository.DefaultImpls.ColorUtilsCompanion = r5 % 128;
            r5 = r5 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0033, code lost:
        
            return r4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x003b, code lost:
        
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getProfitabilityView");
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static /* synthetic */ io.reactivex.Single IsEnabledMessageCompanion$default(br.com.xp.productfilterrepository.data.WealthProductFilterRepository r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, int r8, java.lang.Object r9) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xp.productfilterrepository.data.WealthProductFilterRepository.DefaultImpls.ColorUtilsCompanion
                int r2 = r1 + 9
                int r3 = r2 % 128
                br.com.xp.productfilterrepository.data.WealthProductFilterRepository.DefaultImpls.IsEnabledMessage = r3
                int r2 = r2 % r0
                if (r2 == 0) goto L15
                r2 = 49
                int r2 = r2 / 0
                if (r9 != 0) goto L34
                goto L17
            L15:
                if (r9 != 0) goto L34
            L17:
                int r1 = r1 + 79
                int r9 = r1 % 128
                br.com.xp.productfilterrepository.data.WealthProductFilterRepository.DefaultImpls.IsEnabledMessage = r9
                int r1 = r1 % r0
                if (r1 == 0) goto L21
                goto L26
            L21:
                r8 = r8 & 1
                if (r8 == 0) goto L26
                r5 = 0
            L26:
                io.reactivex.Single r4 = r4.IsEnabledMessageCompanion(r5, r6, r7)
                int r5 = br.com.xp.productfilterrepository.data.WealthProductFilterRepository.DefaultImpls.IsEnabledMessage
                int r5 = r5 + 45
                int r6 = r5 % 128
                br.com.xp.productfilterrepository.data.WealthProductFilterRepository.DefaultImpls.ColorUtilsCompanion = r6
                int r5 = r5 % r0
                return r4
            L34:
                java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
                java.lang.String r5 = "Super calls with default arguments not supported in this target, function: getProfitabilityView"
                r4.<init>(r5)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productfilterrepository.data.WealthProductFilterRepository.DefaultImpls.IsEnabledMessageCompanion$default(br.com.xp.productfilterrepository.data.WealthProductFilterRepository, java.lang.String, java.lang.String, java.lang.String, int, java.lang.Object):io.reactivex.Single");
        }

        public static /* synthetic */ Single FlutterError$default(WealthProductFilterRepository wealthProductFilterRepository, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 63;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPatrimonyView");
            }
            if ((i & 1) != 0) {
                int i6 = i4 + 123;
                IsEnabledMessage = i6 % 128;
                str = null;
                if (i6 % 2 != 0) {
                    throw null;
                }
            }
            return wealthProductFilterRepository.FlutterError(str, str2);
        }
    }
}
