package br.com.xpinc.commons.xpuzzle.extracontent.domain;

import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.commons.xpuzzle.extracontent.data.ExtraContentRepository;
import br.com.xpinc.commons.xpuzzle.extracontent.domain.model.exception.XPuzzlePositionNotFoundException;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0011\u001a\u00020\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\u000b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\t\u0010\u0014J%\u0010\u000f\u001a\u00020\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\u000b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0012J-\u0010\u0015\u001a\u00020\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/extracontent/domain/XPuzzleUseCaseImpl;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/domain/XPuzzleUseCase;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/ExtraContentRepository;", "p0", "<init>", "(Lbr/com/xpinc/commons/xpuzzle/extracontent/data/ExtraContentRepository;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "p1", "", "p2", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Ljava/lang/Integer;", "ColorUtils", "(Ljava/util/List;I)Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleState;", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleState;)Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "FlutterError", "(Ljava/util/List;ILbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleState;)Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/ExtraContentRepository;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPuzzleUseCaseImpl implements XPuzzleUseCase {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ExtraContentRepository IsEnabledMessage;

    @Inject
    public XPuzzleUseCaseImpl(ExtraContentRepository extraContentRepository) {
        Intrinsics.checkNotNullParameter(extraContentRepository, "");
        this.IsEnabledMessage = extraContentRepository;
    }

    @Override // br.com.xpinc.commons.xpuzzle.extracontent.domain.XPuzzleUseCase
    public final Single<XPuzzleVO> ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<XPuzzleVO> singleIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(p0);
        int i4 = ColorUtilsCompanion + 113;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 55 / 0;
        }
        return singleIsEnabledMessage;
    }

    @Override // br.com.xpinc.commons.xpuzzle.extracontent.domain.XPuzzleUseCase
    public final Integer IsEnabledMessageCompanion(String p0, String p1, List<XPuzzleVO> p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<XPuzzleVO> list = p2;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = ColorUtilsCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = 0;
        for (Object obj : list) {
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            XPuzzleVO xPuzzleVO = (XPuzzleVO) obj;
            if (Intrinsics.areEqual(xPuzzleVO.getId(), p0)) {
                int i5 = ColorUtilsCompanion + 29;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                linkedHashMap.put(Integer.valueOf(i4), xPuzzleVO);
            }
            arrayList.add(Unit.INSTANCE);
            i4++;
            int i7 = FlutterError + 77;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        if (linkedHashMap.size() == 1) {
            return (Integer) CollectionsKt.first(linkedHashMap.keySet());
        }
        Object key = null;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            XPuzzleVO xPuzzleVO2 = (XPuzzleVO) entry.getValue();
            if (Intrinsics.areEqual(xPuzzleVO2.getId(), p0) && Intrinsics.areEqual(xPuzzleVO2.getPath(), p1)) {
                key = entry.getKey();
            }
        }
        return (Integer) key;
    }

    @Override // br.com.xpinc.commons.xpuzzle.extracontent.domain.XPuzzleUseCase
    public final XPuzzleVO ColorUtils(List<XPuzzleVO> p0, int p1) throws XPuzzlePositionNotFoundException {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        XPuzzleVO xPuzzleVOFlutterError = FlutterError(p0, p1, XPuzzleState.ERROR);
        int i4 = FlutterError + 103;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return xPuzzleVOFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static XPuzzleVO ColorUtilsCompanion(XPuzzleVO p0, XPuzzleState p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strName = p1.name();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        XPuzzleVO xPuzzleVOCopy$default = XPuzzleVO.copy$default(p0, null, null, null, lowerCase, null, null, 55, null);
        int i4 = ColorUtilsCompanion + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return xPuzzleVOCopy$default;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.commons.xpuzzle.extracontent.domain.XPuzzleUseCase
    public final XPuzzleVO IsEnabledMessageCompanion(List<XPuzzleVO> p0, int p1) throws XPuzzlePositionNotFoundException {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        XPuzzleVO xPuzzleVOFlutterError = FlutterError(p0, p1, XPuzzleState.LOADING);
        int i4 = ColorUtilsCompanion + 3;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return xPuzzleVOFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static XPuzzleVO FlutterError(List<XPuzzleVO> p0, int p1, XPuzzleState p2) throws XPuzzlePositionNotFoundException {
        int i = 2 % 2;
        XPuzzleVO xPuzzleVO = (XPuzzleVO) CollectionsKt.getOrNull(p0, p1);
        if (xPuzzleVO != null) {
            int i2 = FlutterError + 13;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            XPuzzleVO xPuzzleVOColorUtilsCompanion = ColorUtilsCompanion(xPuzzleVO, p2);
            if (xPuzzleVOColorUtilsCompanion != null) {
                int i4 = ColorUtilsCompanion + 55;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return xPuzzleVOColorUtilsCompanion;
            }
        }
        throw new XPuzzlePositionNotFoundException(p1, p0);
    }
}
