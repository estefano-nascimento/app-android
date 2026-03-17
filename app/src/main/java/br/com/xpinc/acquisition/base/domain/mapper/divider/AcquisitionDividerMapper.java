package br.com.xpinc.acquisition.base.domain.mapper.divider;

import br.com.xpinc.acquisition.base.domain.mapper.bounds.AcquisitionBoundsMapper;
import br.com.xpinc.acquisition.base.domain.mapper.style.AcquisitionComponentStylesMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionDataResponse;
import br.com.xpinc.acquisition.base.model.bounds.BoundsDataResponse;
import br.com.xpinc.acquisition.base.model.divider.AcquisitionDividerDataResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.bounds.AcquisitionBoundsVO;
import br.com.xpinc.acquisition.components.divider.model.AcquisitionDividerVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/divider/AcquisitionDividerMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/divider/model/AcquisitionDividerVO;", "Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;", "p0", "Lbr/com/xpinc/acquisition/base/domain/mapper/bounds/AcquisitionBoundsMapper;", "p1", "<init>", "(Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/bounds/AcquisitionBoundsMapper;)V", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;)Lbr/com/xpinc/acquisition/components/divider/model/AcquisitionDividerVO;", "FlutterError", "Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;", "ColorUtils", "Lbr/com/xpinc/acquisition/base/domain/mapper/bounds/AcquisitionBoundsMapper;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionDividerMapper implements IMapper<AcquisitionComponentResponse, AcquisitionDividerVO> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AcquisitionBoundsMapper ColorUtilsCompanion;
    private final AcquisitionComponentStylesMapper FlutterError;

    @Inject
    public AcquisitionDividerMapper(AcquisitionComponentStylesMapper acquisitionComponentStylesMapper, AcquisitionBoundsMapper acquisitionBoundsMapper) {
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionBoundsMapper, "");
        this.FlutterError = acquisitionComponentStylesMapper;
        this.ColorUtilsCompanion = acquisitionBoundsMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionDividerVO map(AcquisitionComponentResponse acquisitionComponentResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionDividerVO acquisitionDividerVOIsEnabledMessage = IsEnabledMessage(acquisitionComponentResponse);
        if (i3 == 0) {
            int i4 = 21 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionDividerVOIsEnabledMessage;
    }

    public final AcquisitionDividerVO IsEnabledMessage(AcquisitionComponentResponse p0) {
        String str;
        String str2;
        int size;
        AcquisitionBoundsVO acquisitionBoundsVOCopy$default;
        AcquisitionDividerDataResponse divider;
        BoundsDataResponse bounds;
        AcquisitionBoundsVO acquisitionBoundsVOColorUtilsCompanion;
        AcquisitionDividerDataResponse divider2;
        Integer barHeight;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i2 % 128;
        String color = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.getUniqueId();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        String uniqueId = p0.getUniqueId();
        if (uniqueId == null) {
            int i3 = IsEnabledMessage + 3;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                color.hashCode();
                throw null;
            }
            str = "";
        } else {
            str = uniqueId;
        }
        AcquisitionComponentStylesVO acquisitionComponentStylesVOIsEnabledMessage = AcquisitionComponentStylesMapper.IsEnabledMessage(p0.getStyle());
        AcquisitionDataResponse data = p0.getData();
        if (data != null) {
            int i4 = IsEnabledMessage + 35;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            AcquisitionDividerDataResponse divider3 = data.getDivider();
            if (divider3 != null) {
                color = divider3.getColor();
            }
        }
        if (color == null) {
            int i6 = IsEnabledMessage + 29;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str2 = "";
        } else {
            str2 = color;
        }
        AcquisitionDPVO.Companion companion = AcquisitionDPVO.INSTANCE;
        int size2 = AcquisitionDPVO.Companion.ColorUtilsCompanion(p0.getHeight()).getSize();
        AcquisitionDataResponse data2 = p0.getData();
        if (data2 == null || (divider2 = data2.getDivider()) == null || (barHeight = divider2.getBarHeight()) == null) {
            int i8 = R.dimen.IsEnabledMessage;
            int i9 = IsEnabledMessageCompanion + 67;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            size = i8;
        } else {
            int iIntValue = barHeight.intValue();
            AcquisitionDPVO.Companion companion2 = AcquisitionDPVO.INSTANCE;
            size = AcquisitionDPVO.Companion.ColorUtilsCompanion(Integer.valueOf(iIntValue)).getSize();
        }
        AcquisitionDataResponse data3 = p0.getData();
        if (data3 == null || (divider = data3.getDivider()) == null || (bounds = divider.getBounds()) == null || (acquisitionBoundsVOColorUtilsCompanion = AcquisitionBoundsMapper.ColorUtilsCompanion(bounds)) == null) {
            AcquisitionBoundsVO acquisitionBoundsVO = AcquisitionBoundsVO.INSTANCE.getDEFAULT();
            AcquisitionDPVO.Companion companion3 = AcquisitionDPVO.INSTANCE;
            int size3 = AcquisitionDPVO.Companion.ColorUtilsCompanion(p0.getHeight()).getSize();
            AcquisitionDPVO.Companion companion4 = AcquisitionDPVO.INSTANCE;
            acquisitionBoundsVOCopy$default = AcquisitionBoundsVO.copy$default(acquisitionBoundsVO, size3, 0, AcquisitionDPVO.Companion.ColorUtilsCompanion(p0.getHeight()).getSize(), 0, 10, null);
        } else {
            acquisitionBoundsVOCopy$default = acquisitionBoundsVOColorUtilsCompanion;
        }
        return new AcquisitionDividerVO(str, acquisitionComponentStylesVOIsEnabledMessage, str2, size2, size, acquisitionBoundsVOCopy$default);
    }
}
