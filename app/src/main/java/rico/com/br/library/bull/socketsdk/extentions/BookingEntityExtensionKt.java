package rico.com.br.library.bull.socketsdk.extentions;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.model.BookType;
import rico.com.br.library.bull.socketsdk.data.model.BookUpdateAction;
import rico.com.br.library.bull.socketsdk.data.model.OfferBookEntity;
import rico.com.br.library.model.OfferBookEntityOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010!\n\u0002\u0010\u0002\n\u0000\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\u0004\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\t"}, d2 = {"Lrico/com/br/library/model/OfferBookEntityOuterClass$OfferBookEntity;", "", "p0", "Lrico/com/br/library/bull/socketsdk/data/model/OfferBookEntity;", "ColorUtilsCompanion", "(Lrico/com/br/library/model/OfferBookEntityOuterClass$OfferBookEntity;Ljava/lang/String;)Lrico/com/br/library/bull/socketsdk/data/model/OfferBookEntity;", "", "", "", "(Ljava/util/List;Ljava/util/List;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BookingEntityExtensionKt {
    public static final OfferBookEntity ColorUtilsCompanion(OfferBookEntityOuterClass.OfferBookEntity offerBookEntity, String str) {
        if (offerBookEntity != null) {
            String brokerCodeReal = offerBookEntity.getBrokerCodeReal();
            BookType value = BookType.INSTANCE.getValue(offerBookEntity.getTypeReal());
            double quantityReal = offerBookEntity.getQuantityReal();
            Double dValueOf = Double.valueOf(offerBookEntity.getPriceReal());
            if (offerBookEntity.getPriceCase() == OfferBookEntityOuterClass.OfferBookEntity.PriceCase.PRICE_NOT_SET) {
                dValueOf = null;
            }
            Double d = dValueOf;
            boolean updatedReal = offerBookEntity.getUpdatedReal();
            BookUpdateAction value2 = BookUpdateAction.INSTANCE.getValue(offerBookEntity.getUpdateActionReal());
            int positionReal = offerBookEntity.getPositionReal();
            return new OfferBookEntity(brokerCodeReal, value, Double.valueOf(quantityReal), d, Boolean.valueOf(updatedReal), value2, Integer.valueOf(positionReal), offerBookEntity.getOrderIdReal(), str);
        }
        return new OfferBookEntity(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public static final void ColorUtilsCompanion(List<OfferBookEntity> list, List<OfferBookEntity> list2) {
        Intrinsics.checkNotNullParameter(list, "");
        List<OfferBookEntity> list3 = list2;
        if (list3 == null || list3.isEmpty()) {
            return;
        }
        for (OfferBookEntity offerBookEntity : list) {
            Integer position = offerBookEntity.getPosition();
            if (position != null) {
                int iIntValue = position.intValue() - 1;
                BookUpdateAction updateAction = offerBookEntity.getUpdateAction();
                int i = updateAction == null ? -1 : WhenMappings.$EnumSwitchMapping$0[updateAction.ordinal()];
                if (i == 1) {
                    list2.add(iIntValue, offerBookEntity);
                } else if (i == 2) {
                    list2.set(iIntValue, offerBookEntity);
                } else if (i == 3) {
                    list2.remove(iIntValue);
                } else if (i == 4) {
                    ArrayList arrayList = new ArrayList();
                    int i2 = 0;
                    for (Object obj : list2) {
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        if (iIntValue < i2) {
                            arrayList.add(obj);
                        }
                        i2++;
                    }
                    list2.clear();
                    list2.addAll(arrayList);
                } else if (i == 5) {
                    list2.clear();
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BookUpdateAction.values().length];
            try {
                iArr[BookUpdateAction.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BookUpdateAction.MODIFY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BookUpdateAction.REMOVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BookUpdateAction.REMOVE_TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BookUpdateAction.REMOVE_ALL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
