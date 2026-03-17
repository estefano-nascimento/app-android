package br.com.xpinc.credit.rotativeloan.data.mapper;

import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel;
import com.qualtrics.digital.AbstractC0374c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0007\u0010\u0013J#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00160\u00142\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0007\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u0007\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u0007\u0010\u001eJ\u0017\u0010\u000f\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\u000f\u0010!J\u0017\u0010\u0007\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\"H\u0002¢\u0006\u0004\b\u0007\u0010$J#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020&0\u00142\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020%0\u0014H\u0002¢\u0006\u0004\b\u000f\u0010\u0017J#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020(0\u00142\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020'0\u0014H\u0002¢\u0006\u0004\b\u000b\u0010\u0017J\u0017\u0010\u001a\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020)H\u0002¢\u0006\u0004\b\u001a\u0010+"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanHomeMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanHomeMapper;", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse;", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$ResumeResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Resume;", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$ResumeResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Resume;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DetailResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Detail;", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DetailResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Detail;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$InfoResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Info;", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$InfoResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Info;", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$InfoDescriptionItemResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$InfoDescriptionItem;", "(Ljava/util/List;)Ljava/util/List;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DescriptionResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Description;", "IsEnabledMessage", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DescriptionResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Description;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$LinkTextResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$LinkText;", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$LinkTextResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$LinkText;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DisclaimerResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Disclaimer;", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DisclaimerResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Disclaimer;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$OptionsResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Options;", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$OptionsResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Options;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$OptionsItemResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$OptionsItem;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$MenuItemResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItem;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$MenuItemActionResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItemAction;", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$MenuItemActionResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItemAction;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanHomeMapperImpl implements RotativeLoanHomeMapper {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = ~(i5 | i);
        int i11 = i9 | i10;
        int i12 = ~i5;
        int i13 = i9 | (~(i12 | i6)) | i10;
        int i14 = (~(i | i5 | i6)) | (~(i7 | i12 | i8));
        int i15 = i5 + i6 + i4 + (1322235619 * i2) + (440487356 * i3);
        int i16 = i15 * i15;
        int i17 = (((-1102165783) * i5) - 2100690944) + ((-281430247) * i6) + ((-820735536) * i11) + (i13 * 410367768) + (410367768 * i14) + ((-691798016) * i4) + ((-942931968) * i2) + ((-1410334720) * i3) + (1251606528 * i16);
        int i18 = (i5 * 157034417) + 1376579869 + (i6 * 157036385) + (i11 * (-1968)) + (i13 * 984) + (i14 * 984) + (i4 * 157035401) + (i2 * (-982187909)) + (i3 * (-1869533796)) + (i16 * (-899022848));
        return i17 + ((i18 * i18) * (-511311872)) != 1 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    @Inject
    public RotativeLoanHomeMapperImpl() {
    }

    @Override // br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanHomeMapper
    public final RotativeLoanHomeModel ColorUtilsCompanion(RotativeLoanHomeResponse p0) {
        RotativeLoanHomeModel.Disclaimer disclaimer;
        RotativeLoanHomeModel.Options options;
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String navigationTitle = p0.getNavigationTitle();
        String helpCenter = p0.getHelpCenter();
        RotativeLoanHomeModel.Resume resumeFlutterError = FlutterError(p0.getResume());
        RotativeLoanHomeResponse.DisclaimerResponse disclaimer2 = p0.getDisclaimer();
        Object obj = null;
        if (disclaimer2 != null) {
            int i4 = ColorUtils + 7;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            disclaimer = (RotativeLoanHomeModel.Disclaimer) FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), new Object[]{disclaimer2}, -1315091136, 1315091137);
        } else {
            int i5 = ColorUtils + 49;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            disclaimer = null;
        }
        RotativeLoanHomeResponse.OptionsResponse options2 = p0.getOptions();
        if (options2 != null) {
            options = (RotativeLoanHomeModel.Options) FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), new Object[]{options2}, 1993055310, -1993055310);
        } else {
            options = null;
        }
        return new RotativeLoanHomeModel(navigationTitle, helpCenter, resumeFlutterError, disclaimer, options, FlutterError(p0.getMenu()));
    }

    private final RotativeLoanHomeModel.Resume FlutterError(RotativeLoanHomeResponse.ResumeResponse p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        RotativeLoanHomeModel.Info infoColorUtilsCompanion = null;
        if (i2 % 2 != 0) {
            ColorUtils(p0.getLimitDetail());
            ColorUtilsCompanion(p0.getLimitInfo());
            p0.getConsumedDetail();
            throw null;
        }
        RotativeLoanHomeModel.Detail detailColorUtils = ColorUtils(p0.getLimitDetail());
        RotativeLoanHomeModel.Info infoColorUtilsCompanion2 = ColorUtilsCompanion(p0.getLimitInfo());
        RotativeLoanHomeModel.Detail detailColorUtils2 = p0.getConsumedDetail() != null ? ColorUtils(p0.getConsumedDetail()) : null;
        if (p0.getConditionsInfo() != null) {
            int i3 = IsEnabledMessageCompanion + 17;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                ColorUtilsCompanion(p0.getConditionsInfo());
                infoColorUtilsCompanion.hashCode();
                throw null;
            }
            infoColorUtilsCompanion = ColorUtilsCompanion(p0.getConditionsInfo());
        }
        RotativeLoanHomeModel.Resume resume = new RotativeLoanHomeModel.Resume(detailColorUtils, detailColorUtils2, infoColorUtilsCompanion2, infoColorUtilsCompanion, IsEnabledMessage(p0.getDescription()), ColorUtilsCompanion(p0.getLinkText()));
        int i4 = IsEnabledMessageCompanion + 95;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return resume;
    }

    private static RotativeLoanHomeModel.Detail ColorUtils(RotativeLoanHomeResponse.DetailResponse p0) {
        int i = 2 % 2;
        RotativeLoanHomeModel.Detail detail = new RotativeLoanHomeModel.Detail(p0.getLabel(), p0.getValue());
        int i2 = ColorUtils + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return detail;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static RotativeLoanHomeModel.Info ColorUtilsCompanion(RotativeLoanHomeResponse.InfoResponse p0) {
        int i = 2 % 2;
        RotativeLoanHomeModel.Info info = new RotativeLoanHomeModel.Info(p0.getNavigationTitle(), p0.getTitle(), ColorUtilsCompanion(p0.getDescription()));
        int i2 = ColorUtils + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return info;
    }

    private static RotativeLoanHomeModel.Description IsEnabledMessage(RotativeLoanHomeResponse.DescriptionResponse p0) {
        int i = 2 % 2;
        RotativeLoanHomeModel.Description description = new RotativeLoanHomeModel.Description(p0.getLabel(), p0.getIcon());
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return description;
    }

    private static RotativeLoanHomeModel.LinkText ColorUtilsCompanion(RotativeLoanHomeResponse.LinkTextResponse p0) {
        int i = 2 % 2;
        RotativeLoanHomeModel.LinkText linkText = new RotativeLoanHomeModel.LinkText(p0.getLabel(), p0.getAction());
        int i2 = ColorUtils + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 77 / 0;
        }
        return linkText;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RotativeLoanHomeResponse.DisclaimerResponse disclaimerResponse = (RotativeLoanHomeResponse.DisclaimerResponse) objArr[0];
        int i = 2 % 2;
        RotativeLoanHomeModel.Disclaimer disclaimer = new RotativeLoanHomeModel.Disclaimer(disclaimerResponse.getIcon(), disclaimerResponse.getTitle(), disclaimerResponse.getDescription());
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 83 / 0;
        }
        return disclaimer;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RotativeLoanHomeResponse.OptionsResponse optionsResponse = (RotativeLoanHomeResponse.OptionsResponse) objArr[0];
        int i = 2 % 2;
        RotativeLoanHomeModel.Options options = new RotativeLoanHomeModel.Options(optionsResponse.getTitle(), ColorUtils(optionsResponse.getList()));
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return options;
        }
        throw null;
    }

    private static RotativeLoanHomeModel.MenuItemAction IsEnabledMessage(RotativeLoanHomeResponse.MenuItemActionResponse p0) {
        int i = 2 % 2;
        RotativeLoanHomeModel.MenuItemAction menuItemAction = new RotativeLoanHomeModel.MenuItemAction(p0.getType(), p0.getValue());
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 44 / 0;
        }
        return menuItemAction;
    }

    private static List<RotativeLoanHomeModel.InfoDescriptionItem> ColorUtilsCompanion(List<RotativeLoanHomeResponse.InfoDescriptionItemResponse> p0) {
        int i = 2 % 2;
        List<RotativeLoanHomeResponse.InfoDescriptionItemResponse> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RotativeLoanHomeResponse.InfoDescriptionItemResponse infoDescriptionItemResponse : list) {
            arrayList.add(new RotativeLoanHomeModel.InfoDescriptionItem(infoDescriptionItemResponse.getLabel(), infoDescriptionItemResponse.getAccessibilityLabel()));
            int i2 = IsEnabledMessageCompanion + 85;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 4 % 3;
            }
        }
        ArrayList arrayList2 = arrayList;
        int i4 = ColorUtils + 121;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return arrayList2;
    }

    private static List<RotativeLoanHomeModel.OptionsItem> ColorUtils(List<RotativeLoanHomeResponse.OptionsItemResponse> p0) {
        int i = 2 % 2;
        List<RotativeLoanHomeResponse.OptionsItemResponse> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        for (RotativeLoanHomeResponse.OptionsItemResponse optionsItemResponse : list) {
            arrayList.add(new RotativeLoanHomeModel.OptionsItem(optionsItemResponse.getIcon(), optionsItemResponse.getTitle(), optionsItemResponse.getDescription(), optionsItemResponse.getAction()));
        }
        ArrayList arrayList2 = arrayList;
        int i4 = ColorUtils + 9;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return arrayList2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static List<RotativeLoanHomeModel.MenuItem> FlutterError(List<RotativeLoanHomeResponse.MenuItemResponse> p0) {
        int i = 2 % 2;
        List<RotativeLoanHomeResponse.MenuItemResponse> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtils = i2 % 128;
        while (true) {
            int i3 = i2 % 2;
            if (!it.hasNext()) {
                return arrayList;
            }
            RotativeLoanHomeResponse.MenuItemResponse menuItemResponse = (RotativeLoanHomeResponse.MenuItemResponse) it.next();
            arrayList.add(new RotativeLoanHomeModel.MenuItem(IsEnabledMessage(menuItemResponse.getAction()), menuItemResponse.getIcon(), menuItemResponse.getDescription(), menuItemResponse.getAnalyticsItemId()));
            i2 = ColorUtils + 101;
            IsEnabledMessageCompanion = i2 % 128;
        }
    }

    private static RotativeLoanHomeModel.Options ColorUtilsCompanion(RotativeLoanHomeResponse.OptionsResponse p0) {
        return (RotativeLoanHomeModel.Options) FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), new Object[]{p0}, 1993055310, -1993055310);
    }

    private static RotativeLoanHomeModel.Disclaimer ColorUtils(RotativeLoanHomeResponse.DisclaimerResponse p0) {
        return (RotativeLoanHomeModel.Disclaimer) FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), new Object[]{p0}, -1315091136, 1315091137);
    }
}
