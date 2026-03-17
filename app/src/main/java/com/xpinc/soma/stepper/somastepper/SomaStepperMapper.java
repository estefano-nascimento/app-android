package com.xpinc.soma.stepper.somastepper;

import com.xpinc.soma.stepper.models.SomaStepVO;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\u0007"}, d2 = {"Lcom/xpinc/soma/stepper/somastepper/SomaStepperMapper;", "", "<init>", "()V", "", "Lcom/xpinc/soma/stepper/models/SomaStepVO;", "ColorUtilsCompanion", "(Ljava/util/List;)Ljava/util/List;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaStepperMapper {
    public static final SomaStepperMapper INSTANCE = new SomaStepperMapper();

    private SomaStepperMapper() {
    }

    public static List<SomaStepVO> ColorUtilsCompanion(List<SomaStepVO> list) {
        Intrinsics.checkNotNullParameter(list, "");
        List<SomaStepVO> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        int i = 0;
        for (Object obj : list2) {
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SomaStepVO somaStepVO = (SomaStepVO) obj;
            arrayList.add(somaStepVO.copy((127 & 1) != 0 ? somaStepVO.title : null, (127 & 2) != 0 ? somaStepVO.description : null, (127 & 4) != 0 ? somaStepVO.date : null, (127 & 8) != 0 ? somaStepVO.icon : null, (127 & 16) != 0 ? somaStepVO.status : null, (127 & 32) != 0 ? somaStepVO.action : null, (127 & 64) != 0 ? somaStepVO.previousStepStatus : i + (-1) >= 0 ? somaStepVO.getStatus() : null, (127 & 128) != 0 ? somaStepVO.nextStepStatus : null));
            i++;
        }
        return arrayList;
    }

    public static List<SomaStepVO> ColorUtils(List<SomaStepVO> list) {
        Intrinsics.checkNotNullParameter(list, "");
        List<SomaStepVO> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SomaStepVO somaStepVO = (SomaStepVO) obj;
            arrayList.add(somaStepVO.copy((127 & 1) != 0 ? somaStepVO.title : null, (127 & 2) != 0 ? somaStepVO.description : null, (127 & 4) != 0 ? somaStepVO.date : null, (127 & 8) != 0 ? somaStepVO.icon : null, (127 & 16) != 0 ? somaStepVO.status : null, (127 & 32) != 0 ? somaStepVO.action : null, (127 & 64) != 0 ? somaStepVO.previousStepStatus : null, (127 & 128) != 0 ? somaStepVO.nextStepStatus : i2 <= CollectionsKt.getLastIndex(list) ? somaStepVO.getStatus() : null));
            i = i2;
        }
        return arrayList;
    }
}
