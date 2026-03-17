package br.com.xpinc.acquisition.base.domain.mapper.cellwithicon;

import br.com.xpinc.acquisition.base.domain.mapper.action.AcquisitionActionMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionActionResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionDataResponse;
import br.com.xpinc.acquisition.base.model.cellwithicon.AcquisitionCellWithIconResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.cellwithicon.model.AcquisitionCellWithIconVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/cellwithicon/AcquisitionCellWithIconMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/cellwithicon/model/AcquisitionCellWithIconVO;", "Lbr/com/xpinc/acquisition/base/domain/mapper/action/AcquisitionActionMapper;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/base/domain/mapper/action/AcquisitionActionMapper;)V", "ColorUtils", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;)Lbr/com/xpinc/acquisition/components/cellwithicon/model/AcquisitionCellWithIconVO;", "Lbr/com/xpinc/acquisition/base/domain/mapper/action/AcquisitionActionMapper;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionCellWithIconMapper implements IMapper<AcquisitionComponentResponse, AcquisitionCellWithIconVO> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AcquisitionActionMapper IsEnabledMessageCompanion;

    @Inject
    public AcquisitionCellWithIconMapper(AcquisitionActionMapper acquisitionActionMapper) {
        Intrinsics.checkNotNullParameter(acquisitionActionMapper, "");
        this.IsEnabledMessageCompanion = acquisitionActionMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionCellWithIconVO map(AcquisitionComponentResponse acquisitionComponentResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i2 % 128;
        AcquisitionComponentResponse acquisitionComponentResponse2 = acquisitionComponentResponse;
        if (i2 % 2 != 0) {
            ColorUtils(acquisitionComponentResponse2);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionCellWithIconVO acquisitionCellWithIconVOColorUtils = ColorUtils(acquisitionComponentResponse2);
        int i3 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionCellWithIconVOColorUtils;
    }

    public final AcquisitionCellWithIconVO ColorUtils(AcquisitionComponentResponse p0) {
        String str;
        String title;
        String str2;
        String description;
        boolean zBooleanValue;
        AcquisitionCellWithIconResponse titleValueIcon;
        Boolean showDivider;
        AcquisitionCellWithIconResponse titleValueIcon2;
        AcquisitionCellWithIconResponse titleValueIcon3;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String uniqueId = p0.getUniqueId();
        if (uniqueId == null) {
            int i4 = ColorUtilsCompanion + 57;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            str = "";
        } else {
            str = uniqueId;
        }
        AcquisitionDataResponse data = p0.getData();
        AcquisitionActionResponse androidAction = null;
        if (data == null || (titleValueIcon3 = data.getTitleValueIcon()) == null) {
            title = null;
        } else {
            int i6 = ColorUtilsCompanion + 63;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            title = titleValueIcon3.getTitle();
        }
        if (title == null) {
            str2 = "";
        } else {
            int i8 = ColorUtilsCompanion + 117;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            str2 = title;
        }
        AcquisitionDataResponse data2 = p0.getData();
        if (data2 == null || (titleValueIcon2 = data2.getTitleValueIcon()) == null) {
            description = null;
        } else {
            int i10 = ColorUtilsCompanion + 43;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            description = titleValueIcon2.getDescription();
        }
        String str3 = description == null ? "" : description;
        AcquisitionDataResponse data3 = p0.getData();
        if (data3 == null || (titleValueIcon = data3.getTitleValueIcon()) == null || (showDivider = titleValueIcon.getShowDivider()) == null) {
            zBooleanValue = false;
        } else {
            int i12 = IsEnabledMessage + 21;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
            zBooleanValue = showDivider.booleanValue();
        }
        boolean z = zBooleanValue;
        AcquisitionActionMapper acquisitionActionMapper = this.IsEnabledMessageCompanion;
        AcquisitionDataResponse data4 = p0.getData();
        if (data4 != null) {
            int i14 = IsEnabledMessage + 19;
            ColorUtilsCompanion = i14 % 128;
            if (i14 % 2 == 0) {
                data4.getTitleValueIcon();
                androidAction.hashCode();
                throw null;
            }
            AcquisitionCellWithIconResponse titleValueIcon4 = data4.getTitleValueIcon();
            if (titleValueIcon4 != null) {
                int i15 = ColorUtilsCompanion + 95;
                IsEnabledMessage = i15 % 128;
                int i16 = i15 % 2;
                androidAction = titleValueIcon4.getAndroidAction();
            }
        }
        return new AcquisitionCellWithIconVO(str, str2, str3, z, acquisitionActionMapper.IsEnabledMessage(androidAction));
    }
}
