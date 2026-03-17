package br.com.xpinc.pix.withdraw.places.presentation;

import br.com.xpinc.pix.withdraw.R;
import br.com.xpinc.pix.withdraw.places.domain.model.PixPlaceType;
import br.com.xpinc.pix.withdraw.places.domain.model.PixWithdrawPlaces;
import br.com.xpinc.pix.withdraw.places.presentation.model.PixWithdrawPlaceVO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H\u0002¢\u0006\u0004\b\f\u0010\t"}, d2 = {"Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesUIModel;", "Lbr/com/xpinc/pix/withdraw/places/presentation/IPixWithdrawPlacesUIModel;", "<init>", "()V", "", "Lbr/com/xpinc/pix/withdraw/places/domain/model/PixWithdrawPlaces;", "p0", "Lbr/com/xpinc/pix/withdraw/places/presentation/model/PixWithdrawPlaceVO;", "ColorUtilsCompanion", "(Ljava/util/List;)Ljava/util/List;", "Lbr/com/xpinc/pix/withdraw/places/domain/model/PixPlaceType;", "", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawPlacesUIModel implements IPixWithdrawPlacesUIModel {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    @Inject
    public PixWithdrawPlacesUIModel() {
    }

    @Override // br.com.xpinc.pix.withdraw.places.presentation.IPixWithdrawPlacesUIModel
    public final List<PixWithdrawPlaceVO> ColorUtilsCompanion(List<PixWithdrawPlaces> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List<PixWithdrawPlaces> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = ColorUtils + 101;
        ColorUtilsCompanion = i2 % 128;
        while (true) {
            int i3 = i2 % 2;
            if (!it.hasNext()) {
                return arrayList;
            }
            PixWithdrawPlaces pixWithdrawPlaces = (PixWithdrawPlaces) it.next();
            arrayList.add(new PixWithdrawPlaceVO(pixWithdrawPlaces.getId(), pixWithdrawPlaces.getName(), pixWithdrawPlaces.getOpeningHours(), pixWithdrawPlaces.getAddress(), R.drawable.ColorUtilsCompanion, R.drawable.IsEnabledMessage, IsEnabledMessageCompanion(pixWithdrawPlaces.getProducts())));
            i2 = ColorUtilsCompanion + 63;
            ColorUtils = i2 % 128;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a A[PHI: r2
      0x004a: PHI (r2v10 int) = (r2v9 int), (r2v21 int) binds: [B:11:0x0048, B:8:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.List<java.lang.Integer> IsEnabledMessageCompanion(java.util.List<? extends br.com.xpinc.pix.withdraw.places.domain.model.PixPlaceType> r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r2)
            r1.<init>(r2)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r4 = r4.iterator()
        L16:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L6f
            int r2 = br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesUIModel.ColorUtils
            int r2 = r2 + 73
            int r3 = r2 % 128
            br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesUIModel.ColorUtilsCompanion = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L39
            java.lang.Object r2 = r4.next()
            br.com.xpinc.pix.withdraw.places.domain.model.PixPlaceType r2 = (br.com.xpinc.pix.withdraw.places.domain.model.PixPlaceType) r2
            int[] r3 = br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesUIModel.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r3[r2]
            if (r2 == 0) goto L65
            goto L4a
        L39:
            java.lang.Object r2 = r4.next()
            br.com.xpinc.pix.withdraw.places.domain.model.PixPlaceType r2 = (br.com.xpinc.pix.withdraw.places.domain.model.PixPlaceType) r2
            int[] r3 = br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesUIModel.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r3[r2]
            r3 = 1
            if (r2 == r3) goto L65
        L4a:
            if (r2 != r0) goto L5f
            int r2 = br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesUIModel.ColorUtilsCompanion
            int r2 = r2 + 55
            int r3 = r2 % 128
            br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesUIModel.ColorUtils = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L5b
            int r2 = br.com.xpinc.pix.withdraw.R.string.FlutterError
            goto L67
        L5b:
            int r4 = br.com.xpinc.pix.withdraw.R.string.FlutterError
            r4 = 0
            throw r4
        L5f:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L65:
            int r2 = br.com.xpinc.pix.withdraw.R.string.IsEnabledMessage
        L67:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.add(r2)
            goto L16
        L6f:
            java.util.List r1 = (java.util.List) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesUIModel.IsEnabledMessageCompanion(java.util.List):java.util.List");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        static {
            int[] iArr = new int[PixPlaceType.values().length];
            try {
                iArr[PixPlaceType.Withdraw.ordinal()] = 1;
                int i = ColorUtils + 89;
                ColorUtilsCompanion = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PixPlaceType.Change.ordinal()] = 2;
                int i3 = ColorUtilsCompanion + 83;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 3 / 3;
                } else {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
