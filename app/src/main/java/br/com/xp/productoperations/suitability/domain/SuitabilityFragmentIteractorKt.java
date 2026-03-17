package br.com.xp.productoperations.suitability.domain;

import br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfo;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOption;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOptionsResponse;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a'\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\u0007\u001a\u00020\u0004*\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000b0\t*\b\u0012\u0004\u0012\u00020\n0\tH\u0000¢\u0006\u0004\b\u0005\u0010\f"}, d2 = {"Lretrofit2/Response;", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfoResponse;", "Lkotlin/Pair;", "", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfo;", "ColorUtils", "(Lretrofit2/Response;)Lkotlin/Pair;", "IsEnabledMessage", "(Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfoResponse;)Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfo;", "", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfoOptionsResponse;", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfoOption;", "(Ljava/util/List;)Ljava/util/List;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SuitabilityFragmentIteractorKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static final Pair<Integer, SuitabilityInfo> ColorUtils(Response<SuitabilityInfoResponse> response) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        Pair<Integer, SuitabilityInfo> pair = new Pair<>(Integer.valueOf(response.rawResponse.code()), IsEnabledMessage(response.body));
        int i2 = IsEnabledMessage + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return pair;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfo IsEnabledMessage(br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoResponse r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            r2 = 0
            if (r6 == 0) goto L1e
            int r3 = br.com.xp.productoperations.suitability.domain.SuitabilityFragmentIteractorKt.IsEnabledMessage
            int r3 = r3 + 93
            int r4 = r3 % 128
            br.com.xp.productoperations.suitability.domain.SuitabilityFragmentIteractorKt.FlutterError = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L1a
            java.lang.String r3 = r6.getTitle()
            if (r3 != 0) goto L1f
            goto L1e
        L1a:
            r6.getTitle()
            throw r2
        L1e:
            r3 = r1
        L1f:
            if (r6 == 0) goto L32
            java.lang.String r4 = r6.getSubtitle()
            if (r4 != 0) goto L31
            int r4 = br.com.xp.productoperations.suitability.domain.SuitabilityFragmentIteractorKt.IsEnabledMessage
            int r4 = r4 + 71
            int r5 = r4 % 128
            br.com.xp.productoperations.suitability.domain.SuitabilityFragmentIteractorKt.FlutterError = r5
            int r4 = r4 % r0
            goto L32
        L31:
            r1 = r4
        L32:
            if (r6 == 0) goto L51
            java.util.List r6 = r6.getOptions()
            if (r6 == 0) goto L51
            int r4 = br.com.xp.productoperations.suitability.domain.SuitabilityFragmentIteractorKt.FlutterError
            int r4 = r4 + 69
            int r5 = r4 % 128
            br.com.xp.productoperations.suitability.domain.SuitabilityFragmentIteractorKt.IsEnabledMessage = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L4a
            java.util.List r6 = ColorUtils(r6)
            goto L5e
        L4a:
            ColorUtils(r6)
            r2.hashCode()
            throw r2
        L51:
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
            int r2 = br.com.xp.productoperations.suitability.domain.SuitabilityFragmentIteractorKt.IsEnabledMessage
            int r2 = r2 + 83
            int r4 = r2 % 128
            br.com.xp.productoperations.suitability.domain.SuitabilityFragmentIteractorKt.FlutterError = r4
            int r2 = r2 % r0
        L5e:
            br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfo r0 = new br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfo
            r0.<init>(r3, r1, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.suitability.domain.SuitabilityFragmentIteractorKt.IsEnabledMessage(br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoResponse):br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfo");
    }

    private static List<SuitabilityInfoOption> ColorUtils(List<SuitabilityInfoOptionsResponse> list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        List<SuitabilityInfoOptionsResponse> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (SuitabilityInfoOptionsResponse suitabilityInfoOptionsResponse : list2) {
            String title = suitabilityInfoOptionsResponse.getTitle();
            if (title == null) {
                title = "";
            }
            String key = suitabilityInfoOptionsResponse.getKey();
            if (key != null) {
                int i2 = IsEnabledMessage;
                int i3 = i2 + 121;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 59 / 0;
                }
                int i5 = i2 + 55;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            } else {
                key = "";
            }
            arrayList.add(new SuitabilityInfoOption(title, key));
            int i7 = FlutterError + 55;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        return arrayList;
    }
}
