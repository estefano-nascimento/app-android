package br.com.xpinc.pix.withdraw.places.domain.mapper;

import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.pix.pix_service.model.PixCoordinatesResponse;
import br.com.xpinc.pix.pix_service.model.PixPlaceTypeResponse;
import br.com.xpinc.pix.pix_service.model.PixWithdrawPlacesResponse;
import br.com.xpinc.pix.withdraw.places.domain.model.PixCoordinates;
import br.com.xpinc.pix.withdraw.places.domain.model.PixPlaceType;
import br.com.xpinc.pix.withdraw.places.domain.model.PixWithdrawPlaces;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B1\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f"}, d2 = {"Lbr/com/xpinc/pix/withdraw/places/domain/mapper/PixWithdrawPlacesMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawPlacesResponse;", "Lbr/com/xpinc/pix/withdraw/places/domain/model/PixWithdrawPlaces;", "Lbr/com/xpinc/pix/pix_service/model/PixPlaceTypeResponse;", "Lbr/com/xpinc/pix/withdraw/places/domain/model/PixPlaceType;", "p0", "Lbr/com/xpinc/pix/pix_service/model/PixCoordinatesResponse;", "Lbr/com/xpinc/pix/withdraw/places/domain/model/PixCoordinates;", "p1", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/IMapper;Lbr/com/xpinc/financecomponenents/patterns/IMapper;)V", "IsEnabledMessage", "(Lbr/com/xpinc/pix/pix_service/model/PixWithdrawPlacesResponse;)Lbr/com/xpinc/pix/withdraw/places/domain/model/PixWithdrawPlaces;", "ColorUtilsCompanion", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "ColorUtils", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawPlacesMapper implements IMapper<PixWithdrawPlacesResponse, PixWithdrawPlaces> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IMapper<PixPlaceTypeResponse, PixPlaceType> ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IMapper<PixCoordinatesResponse, PixCoordinates> ColorUtilsCompanion;

    @Inject
    public PixWithdrawPlacesMapper(IMapper<PixPlaceTypeResponse, PixPlaceType> iMapper, IMapper<PixCoordinatesResponse, PixCoordinates> iMapper2) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iMapper2, "");
        this.ColorUtils = iMapper;
        this.ColorUtilsCompanion = iMapper2;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ PixWithdrawPlaces IsEnabledMessageCompanion(PixWithdrawPlacesResponse pixWithdrawPlacesResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PixWithdrawPlaces pixWithdrawPlacesIsEnabledMessage = IsEnabledMessage(pixWithdrawPlacesResponse);
        int i4 = ColorUtils + 5;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return pixWithdrawPlacesIsEnabledMessage;
    }

    private PixWithdrawPlaces IsEnabledMessage(PixWithdrawPlacesResponse p0) {
        PixCoordinates pixCoordinatesIsEnabledMessageCompanion;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int id = p0.getId();
        String name = p0.getName();
        String address = p0.getAddress();
        List<PixPlaceTypeResponse> products = p0.getProducts();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(products, 10));
        Iterator<T> it = products.iterator();
        while (it.hasNext()) {
            int i2 = ColorUtils + 21;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                arrayList.add(this.ColorUtils.IsEnabledMessageCompanion((PixPlaceTypeResponse) it.next()));
                int i3 = 97 / 0;
            } else {
                arrayList.add(this.ColorUtils.IsEnabledMessageCompanion((PixPlaceTypeResponse) it.next()));
            }
        }
        ArrayList arrayList2 = arrayList;
        String openingHours = p0.getOpeningHours();
        double maxAmount = p0.getMaxAmount();
        String conditions = p0.getConditions();
        PixCoordinatesResponse coordinates = p0.getCoordinates();
        if (coordinates != null) {
            int i4 = ColorUtils + 45;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                this.ColorUtilsCompanion.IsEnabledMessageCompanion(coordinates);
                throw null;
            }
            pixCoordinatesIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(coordinates);
        } else {
            pixCoordinatesIsEnabledMessageCompanion = null;
        }
        return new PixWithdrawPlaces(id, name, address, arrayList2, openingHours, maxAmount, conditions, pixCoordinatesIsEnabledMessageCompanion);
    }
}
