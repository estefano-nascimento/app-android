package br.com.xp.productoperations.suitability.data.service;

import br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoResponse;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JG\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\bH'¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xp/productoperations/suitability/data/service/SuitabilityService;", "", "", "p0", "", "p1", "p2", "p3", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfoResponse;", "FlutterError", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "", "IsEnabledMessage", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SuitabilityService {
    @GET
    Single<Response<SuitabilityInfoResponse>> FlutterError(@Url String p0, @Query(ColorUtils = "amount") double p1, @Query(ColorUtils = "id") String p2, @Query(ColorUtils = "duration") String p3);

    @GET(ColorUtilsCompanion = "portfolio/suitability/v1/sak-rollout")
    Single<Boolean> IsEnabledMessage();

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
        
            r1 = r1 + 35;
            br.com.xp.productoperations.suitability.data.service.SuitabilityService.DefaultImpls.IsEnabledMessage = r1 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
        
            if ((r1 % 2) == 0) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
        
            r7 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
        
            r7 = r13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0029, code lost:
        
            r8 = r8.FlutterError(r9, r10, r12, r7);
            r9 = br.com.xp.productoperations.suitability.data.service.SuitabilityService.DefaultImpls.FlutterError + 29;
            br.com.xp.productoperations.suitability.data.service.SuitabilityService.DefaultImpls.IsEnabledMessage = r9 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
        
            if ((r9 % 2) == 0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
        
            return r8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
        
            r15.hashCode();
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
        
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSuitabilityInfo");
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
        
            if (r15 == null) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
        
            if (r15 == null) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
        
            r15 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
        
            if ((r14 & 8) == 0) goto L14;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static /* synthetic */ io.reactivex.Single FlutterError$default(br.com.xp.productoperations.suitability.data.service.SuitabilityService r8, java.lang.String r9, double r10, java.lang.String r12, java.lang.String r13, int r14, java.lang.Object r15) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xp.productoperations.suitability.data.service.SuitabilityService.DefaultImpls.FlutterError
                int r2 = r1 + 111
                int r3 = r2 % 128
                br.com.xp.productoperations.suitability.data.service.SuitabilityService.DefaultImpls.IsEnabledMessage = r3
                int r2 = r2 % r0
                if (r2 != 0) goto L15
                r2 = 17
                int r2 = r2 / 0
                if (r15 != 0) goto L41
                goto L17
            L15:
                if (r15 != 0) goto L41
            L17:
                r14 = r14 & 8
                r15 = 0
                if (r14 == 0) goto L28
                int r1 = r1 + 35
                int r13 = r1 % 128
                br.com.xp.productoperations.suitability.data.service.SuitabilityService.DefaultImpls.IsEnabledMessage = r13
                int r1 = r1 % r0
                if (r1 == 0) goto L27
                r7 = r15
                goto L29
            L27:
                throw r15
            L28:
                r7 = r13
            L29:
                r2 = r8
                r3 = r9
                r4 = r10
                r6 = r12
                io.reactivex.Single r8 = r2.FlutterError(r3, r4, r6, r7)
                int r9 = br.com.xp.productoperations.suitability.data.service.SuitabilityService.DefaultImpls.FlutterError
                int r9 = r9 + 29
                int r10 = r9 % 128
                br.com.xp.productoperations.suitability.data.service.SuitabilityService.DefaultImpls.IsEnabledMessage = r10
                int r9 = r9 % r0
                if (r9 == 0) goto L3d
                return r8
            L3d:
                r15.hashCode()
                throw r15
            L41:
                java.lang.UnsupportedOperationException r8 = new java.lang.UnsupportedOperationException
                java.lang.String r9 = "Super calls with default arguments not supported in this target, function: getSuitabilityInfo"
                r8.<init>(r9)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.suitability.data.service.SuitabilityService.DefaultImpls.FlutterError$default(br.com.xp.productoperations.suitability.data.service.SuitabilityService, java.lang.String, double, java.lang.String, java.lang.String, int, java.lang.Object):io.reactivex.Single");
        }
    }
}
