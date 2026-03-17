package br.com.xpinc.credit.rotativeloan.data.mapper;

import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsDetailsResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsDetailsModel;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH\u0002¢\u0006\u0004\b\u0010\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanContractsDetailsMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanContractsDetailsMapper;", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsDetailsResponse;", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel;", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsDetailsResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel;", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsDetailsResponse$SectionResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel$SectionModel;", "FlutterError", "(Ljava/util/List;)Ljava/util/List;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsDetailsResponse$ItemResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel$ItemModel;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanContractsDetailsMapperImpl implements RotativeLoanContractsDetailsMapper {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @Inject
    public RotativeLoanContractsDetailsMapperImpl() {
    }

    @Override // br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanContractsDetailsMapper
    public final RotativeLoanContractsDetailsModel ColorUtils(RotativeLoanContractsDetailsResponse p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RotativeLoanContractsDetailsModel rotativeLoanContractsDetailsModel = new RotativeLoanContractsDetailsModel(p0.getTitle(), p0.getSubtitle(), FlutterError(p0.getSections()));
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 39 / 0;
        }
        return rotativeLoanContractsDetailsModel;
    }

    private static List<RotativeLoanContractsDetailsModel.SectionModel> FlutterError(List<RotativeLoanContractsDetailsResponse.SectionResponse> p0) {
        int i = 2 % 2;
        List<RotativeLoanContractsDetailsResponse.SectionResponse> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RotativeLoanContractsDetailsResponse.SectionResponse sectionResponse : list) {
            arrayList.add(new RotativeLoanContractsDetailsModel.SectionModel(sectionResponse.getTitle(), ColorUtilsCompanion(sectionResponse.getItems())));
        }
        ArrayList arrayList2 = arrayList;
        int i2 = IsEnabledMessageCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.List<br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsDetailsModel.ItemModel> ColorUtilsCompanion(java.util.List<br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsDetailsResponse.ItemResponse> r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            r1 = r9
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r3)
            r2.<init>(r3)
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r1 = r1.iterator()
            r3 = 0
            r4 = r3
        L19:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L6c
            java.lang.Object r5 = r1.next()
            if (r4 >= 0) goto L39
            int r6 = br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanContractsDetailsMapperImpl.FlutterError
            int r6 = r6 + 23
            int r7 = r6 % 128
            br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanContractsDetailsMapperImpl.IsEnabledMessageCompanion = r7
            int r6 = r6 % r0
            if (r6 != 0) goto L34
            kotlin.collections.CollectionsKt.throwIndexOverflow()
            goto L39
        L34:
            kotlin.collections.CollectionsKt.throwIndexOverflow()
            r9 = 0
            throw r9
        L39:
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsDetailsResponse$ItemResponse r5 = (br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsDetailsResponse.ItemResponse) r5
            java.lang.String r6 = r5.getLabel()
            java.lang.String r5 = r5.getValue()
            int r7 = kotlin.collections.CollectionsKt.getLastIndex(r9)
            if (r7 == r4) goto L57
            int r7 = br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanContractsDetailsMapperImpl.FlutterError
            int r7 = r7 + 57
            int r8 = r7 % 128
            br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanContractsDetailsMapperImpl.IsEnabledMessageCompanion = r8
            int r7 = r7 % r0
            if (r7 == 0) goto L55
            goto L57
        L55:
            r7 = 1
            goto L58
        L57:
            r7 = r3
        L58:
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsDetailsModel$ItemModel r8 = new br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsDetailsModel$ItemModel
            r8.<init>(r6, r5, r7)
            r2.add(r8)
            int r4 = r4 + 1
            int r5 = br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanContractsDetailsMapperImpl.IsEnabledMessageCompanion
            int r5 = r5 + 125
            int r6 = r5 % 128
            br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanContractsDetailsMapperImpl.FlutterError = r6
            int r5 = r5 % r0
            goto L19
        L6c:
            java.util.List r2 = (java.util.List) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanContractsDetailsMapperImpl.ColorUtilsCompanion(java.util.List):java.util.List");
    }
}
