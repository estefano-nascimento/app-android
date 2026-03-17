package br.com.xpinc.stock.exchange.domain.extension;

import br.com.xpinc.stock.exchange.model.BookItem;
import br.com.xpinc.stock.exchange.model.BookItemAction;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a'\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lbr/com/xpinc/stock/exchange/model/BookItem;", "", "p0", "", "ColorUtils", "(Ljava/util/List;Ljava/util/List;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BookingSignalRExtensionKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public static final void ColorUtils(List<BookItem> list, List<BookItem> list2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        List<BookItem> list3 = list2;
        if (list3 == null || list3.isEmpty()) {
            return;
        }
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        for (BookItem bookItem : list) {
            if (bookItem.getUpdateAction() != null) {
                int i6 = ColorUtilsCompanion + 111;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                Integer position = bookItem.getPosition();
                if (position != null) {
                    int iIntValue = position.intValue() - 1;
                    BookItemAction.Companion companion = BookItemAction.INSTANCE;
                    int i8 = WhenMappings.$EnumSwitchMapping$0[BookItemAction.Companion.ColorUtilsCompanion(Integer.valueOf(Integer.parseInt(bookItem.getUpdateAction()))).ordinal()];
                    if (i8 != 1) {
                        int i9 = IsEnabledMessageCompanion + 35;
                        ColorUtilsCompanion = i9 % 128;
                        int i10 = i9 % 2;
                        if (i8 == 2) {
                            list2.set(iIntValue, bookItem);
                        } else if (i8 == 3) {
                            list2.remove(iIntValue);
                        } else if (i8 == 4) {
                            ArrayList arrayList = new ArrayList();
                            int i11 = 0;
                            for (Object obj : list2) {
                                if (i11 < 0) {
                                    int i12 = IsEnabledMessageCompanion + 123;
                                    ColorUtilsCompanion = i12 % 128;
                                    int i13 = i12 % 2;
                                    CollectionsKt.throwIndexOverflow();
                                }
                                if (iIntValue < i11) {
                                    arrayList.add(obj);
                                }
                                i11++;
                            }
                            list2.clear();
                            list2.addAll(arrayList);
                        } else if (i8 == 5) {
                            list2.clear();
                        }
                    } else {
                        list2.add(iIntValue, bookItem);
                    }
                }
            }
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[BookItemAction.values().length];
            try {
                iArr[BookItemAction.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BookItemAction.MODIFY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BookItemAction.DELETE.ordinal()] = 3;
                int i = ColorUtils + 19;
                FlutterError = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BookItemAction.DELETE_FROM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BookItemAction.DELETE_THRU.ordinal()] = 5;
                int i3 = ColorUtils + 57;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                int i5 = 2 % 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
