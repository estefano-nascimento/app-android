package br.com.xpinc.acquisition.base.domain.mapper.dialog;

import br.com.xpinc.acquisition.base.domain.mapper.style.AcquisitionComponentStylesMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionDataResponse;
import br.com.xpinc.acquisition.base.model.dialog.AcquisitionDialogDataResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.dialog.model.AcquisitionDialogVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/dialog/AcquisitionDialogMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/dialog/model/AcquisitionDialogVO;", "Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;)V", "FlutterError", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;)Lbr/com/xpinc/acquisition/components/dialog/model/AcquisitionDialogVO;", "IsEnabledMessage", "Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionDialogMapper implements IMapper<AcquisitionComponentResponse, AcquisitionDialogVO> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AcquisitionComponentStylesMapper FlutterError;

    @Inject
    public AcquisitionDialogMapper(AcquisitionComponentStylesMapper acquisitionComponentStylesMapper) {
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesMapper, "");
        this.FlutterError = acquisitionComponentStylesMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionDialogVO map(AcquisitionComponentResponse acquisitionComponentResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        AcquisitionComponentResponse acquisitionComponentResponse2 = acquisitionComponentResponse;
        if (i2 % 2 == 0) {
            return FlutterError(acquisitionComponentResponse2);
        }
        FlutterError(acquisitionComponentResponse2);
        throw null;
    }

    public final AcquisitionDialogVO FlutterError(AcquisitionComponentResponse p0) {
        String label;
        String message;
        String str;
        String str2;
        AcquisitionDialogDataResponse dialog;
        Boolean boolIsHidden;
        AcquisitionDialogDataResponse dialog2;
        AcquisitionDialogDataResponse dialog3;
        AcquisitionDialogDataResponse dialog4;
        AcquisitionDialogDataResponse dialog5;
        AcquisitionDialogDataResponse dialog6;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String uniqueId = p0.getUniqueId();
        String str3 = uniqueId == null ? "" : uniqueId;
        List<String> dependencies = p0.getDependencies();
        if (dependencies == null) {
            dependencies = CollectionsKt.emptyList();
        }
        List<String> list = dependencies;
        AcquisitionComponentStylesVO acquisitionComponentStylesVOIsEnabledMessage = AcquisitionComponentStylesMapper.IsEnabledMessage(p0.getStyle());
        AcquisitionDataResponse data = p0.getData();
        String infoIconColor = null;
        if (data == null || (dialog6 = data.getDialog()) == null) {
            label = null;
        } else {
            int i2 = ColorUtilsCompanion + 65;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                dialog6.getLabel();
                infoIconColor.hashCode();
                throw null;
            }
            label = dialog6.getLabel();
        }
        String str4 = label == null ? "" : label;
        AcquisitionDataResponse data2 = p0.getData();
        if (data2 == null || (dialog5 = data2.getDialog()) == null) {
            message = null;
        } else {
            int i3 = ColorUtilsCompanion + 95;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            message = dialog5.getMessage();
        }
        if (message == null) {
            int i5 = ColorUtils + 15;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str = "";
        } else {
            str = message;
        }
        AcquisitionDataResponse data3 = p0.getData();
        String closeIcon = (data3 == null || (dialog4 = data3.getDialog()) == null) ? null : dialog4.getCloseIcon();
        if (closeIcon == null) {
            int i7 = ColorUtilsCompanion + 105;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 18 / 0;
            }
            closeIcon = "";
        }
        AcquisitionDataResponse data4 = p0.getData();
        String infoIcon = (data4 == null || (dialog3 = data4.getDialog()) == null) ? null : dialog3.getInfoIcon();
        if (infoIcon == null) {
            infoIcon = "";
        }
        AcquisitionDataResponse data5 = p0.getData();
        if (data5 != null && (dialog2 = data5.getDialog()) != null) {
            int i9 = ColorUtils + 103;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            infoIconColor = dialog2.getInfoIconColor();
        }
        if (infoIconColor == null) {
            int i11 = ColorUtils + 33;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            str2 = "";
        } else {
            str2 = infoIconColor;
        }
        AcquisitionDataResponse data6 = p0.getData();
        return new AcquisitionDialogVO(str3, list, acquisitionComponentStylesVOIsEnabledMessage, str4, str, closeIcon, infoIcon, str2, (data6 == null || (dialog = data6.getDialog()) == null || (boolIsHidden = dialog.isHidden()) == null) ? false : boolIsHidden.booleanValue());
    }
}
