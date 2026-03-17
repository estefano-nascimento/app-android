package br.com.xpinc.acquisition.base.domain.mapper.radiobutton;

import br.com.xpinc.acquisition.base.domain.mapper.style.AcquisitionComponentStylesMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionDataResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionSendableDataResponse;
import br.com.xpinc.acquisition.base.model.radiobutton.AcquisitionRadioButtonButtonsResponse;
import br.com.xpinc.acquisition.base.model.radiobutton.AcquisitionRadioButtonResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO;
import br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonRulesVO;
import br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonVO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/radiobutton/AcquisitionRadioButtonMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonVO;", "Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;", "p0", "Lbr/com/xpinc/acquisition/base/domain/mapper/radiobutton/AcquisitionRadioButtonRulesMapper;", "p1", "Lbr/com/xpinc/acquisition/base/domain/mapper/radiobutton/AcquisitionRadioButtonButtonsMapper;", "p2", "<init>", "(Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/radiobutton/AcquisitionRadioButtonRulesMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/radiobutton/AcquisitionRadioButtonButtonsMapper;)V", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;)Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonVO;", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/acquisition/base/domain/mapper/radiobutton/AcquisitionRadioButtonRulesMapper;", "FlutterError", "Lbr/com/xpinc/acquisition/base/domain/mapper/radiobutton/AcquisitionRadioButtonButtonsMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionRadioButtonMapper implements IMapper<AcquisitionComponentResponse, AcquisitionRadioButtonVO> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AcquisitionComponentStylesMapper IsEnabledMessageCompanion;
    private final AcquisitionRadioButtonButtonsMapper IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AcquisitionRadioButtonRulesMapper FlutterError;

    @Inject
    public AcquisitionRadioButtonMapper(AcquisitionComponentStylesMapper acquisitionComponentStylesMapper, AcquisitionRadioButtonRulesMapper acquisitionRadioButtonRulesMapper, AcquisitionRadioButtonButtonsMapper acquisitionRadioButtonButtonsMapper) {
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionRadioButtonRulesMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionRadioButtonButtonsMapper, "");
        this.IsEnabledMessageCompanion = acquisitionComponentStylesMapper;
        this.FlutterError = acquisitionRadioButtonRulesMapper;
        this.IsEnabledMessage = acquisitionRadioButtonButtonsMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionRadioButtonVO map(AcquisitionComponentResponse acquisitionComponentResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionRadioButtonVO acquisitionRadioButtonVOIsEnabledMessage = IsEnabledMessage(acquisitionComponentResponse);
        if (i3 == 0) {
            int i4 = 64 / 0;
        }
        int i5 = ColorUtils + 107;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 20 / 0;
        }
        return acquisitionRadioButtonVOIsEnabledMessage;
    }

    public final AcquisitionRadioButtonVO IsEnabledMessage(AcquisitionComponentResponse p0) {
        String str;
        List listEmptyList;
        String str2;
        AcquisitionRadioButtonResponse radioButton;
        List<AcquisitionRadioButtonButtonsResponse> buttons;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String uniqueId = p0.getUniqueId();
        if (uniqueId == null) {
            int i2 = FlutterError + 3;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 86 / 0;
            }
            str = "";
        } else {
            str = uniqueId;
        }
        AcquisitionComponentStylesVO acquisitionComponentStylesVOIsEnabledMessage = AcquisitionComponentStylesMapper.IsEnabledMessage(p0.getStyle());
        AcquisitionRadioButtonRulesVO acquisitionRadioButtonRulesVOColorUtils = AcquisitionRadioButtonRulesMapper.ColorUtils(p0);
        AcquisitionDataResponse data = p0.getData();
        String attributeName = null;
        if (data == null || (radioButton = data.getRadioButton()) == null || (buttons = radioButton.getButtons()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            List<AcquisitionRadioButtonButtonsResponse> list = buttons;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int i4 = FlutterError + 35;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    arrayList.add(this.IsEnabledMessage.IsEnabledMessage((AcquisitionRadioButtonButtonsResponse) it.next()));
                    throw null;
                }
                arrayList.add(this.IsEnabledMessage.IsEnabledMessage((AcquisitionRadioButtonButtonsResponse) it.next()));
            }
            int i5 = ColorUtils + 103;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            listEmptyList = arrayList;
        }
        List<String> dependencies = p0.getDependencies();
        if (dependencies == null) {
            dependencies = CollectionsKt.emptyList();
        }
        List<String> list2 = dependencies;
        AcquisitionSendableDataResponse sendableData = p0.getSendableData();
        if (sendableData != null) {
            int i7 = FlutterError + 39;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                sendableData.getAttributeName();
                attributeName.hashCode();
                throw null;
            }
            attributeName = sendableData.getAttributeName();
        }
        if (attributeName == null) {
            int i8 = ColorUtils + 45;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str2 = "";
        } else {
            str2 = attributeName;
        }
        return new AcquisitionRadioButtonVO(str, list2, str2, acquisitionRadioButtonRulesVOColorUtils, acquisitionComponentStylesVOIsEnabledMessage, listEmptyList);
    }
}
