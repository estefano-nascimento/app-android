package br.com.xpinc.acquisition.base.domain.mapper.radiobutton;

import br.com.xpinc.acquisition.base.model.radiobutton.AcquisitionRadioButtonButtonsResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonButtonsVO;
import br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonSubtitleVO;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/radiobutton/AcquisitionRadioButtonButtonsMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonButtonsResponse;", "Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonButtonsVO;", "Lbr/com/xpinc/acquisition/base/domain/mapper/radiobutton/AcquisitionRadioButtonSubtitleMapper;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/base/domain/mapper/radiobutton/AcquisitionRadioButtonSubtitleMapper;)V", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonButtonsResponse;)Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonButtonsVO;", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/base/domain/mapper/radiobutton/AcquisitionRadioButtonSubtitleMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionRadioButtonButtonsMapper implements IMapper<AcquisitionRadioButtonButtonsResponse, AcquisitionRadioButtonButtonsVO> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AcquisitionRadioButtonSubtitleMapper IsEnabledMessage;

    @Inject
    public AcquisitionRadioButtonButtonsMapper(AcquisitionRadioButtonSubtitleMapper acquisitionRadioButtonSubtitleMapper) {
        Intrinsics.checkNotNullParameter(acquisitionRadioButtonSubtitleMapper, "");
        this.IsEnabledMessage = acquisitionRadioButtonSubtitleMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionRadioButtonButtonsVO map(AcquisitionRadioButtonButtonsResponse acquisitionRadioButtonButtonsResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionRadioButtonButtonsVO acquisitionRadioButtonButtonsVOIsEnabledMessage = IsEnabledMessage(acquisitionRadioButtonButtonsResponse);
        int i4 = ColorUtils + 69;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 95 / 0;
        }
        return acquisitionRadioButtonButtonsVOIsEnabledMessage;
    }

    public final AcquisitionRadioButtonButtonsVO IsEnabledMessage(AcquisitionRadioButtonButtonsResponse p0) {
        String str;
        boolean zBooleanValue;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.getUniqueId();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        String uniqueId = p0.getUniqueId();
        String str2 = uniqueId == null ? "" : uniqueId;
        List<String> dependencies = p0.getDependencies();
        if (dependencies == null) {
            int i3 = IsEnabledMessageCompanion + 45;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            dependencies = CollectionsKt.emptyList();
        }
        List<String> list = dependencies;
        String title = p0.getTitle();
        if (title == null) {
            int i5 = IsEnabledMessageCompanion + 61;
            int i6 = i5 % 128;
            ColorUtils = i6;
            if (i5 % 2 == 0) {
                int i7 = 80 / 0;
            }
            int i8 = i6 + 83;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            str = "";
        } else {
            str = title;
        }
        Boolean boolIsSelected = p0.isSelected();
        if (boolIsSelected != null) {
            zBooleanValue = boolIsSelected.booleanValue();
        } else {
            int i10 = IsEnabledMessageCompanion + 49;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            zBooleanValue = false;
        }
        Boolean showDivider = p0.getShowDivider();
        boolean zBooleanValue2 = showDivider != null ? showDivider.booleanValue() : false;
        AcquisitionRadioButtonSubtitleVO acquisitionRadioButtonSubtitleVOIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(p0.getSubtitleValue());
        String optionId = p0.getOptionId();
        return new AcquisitionRadioButtonButtonsVO(str2, list, optionId == null ? "" : optionId, str, zBooleanValue, zBooleanValue2, acquisitionRadioButtonSubtitleVOIsEnabledMessageCompanion);
    }
}
