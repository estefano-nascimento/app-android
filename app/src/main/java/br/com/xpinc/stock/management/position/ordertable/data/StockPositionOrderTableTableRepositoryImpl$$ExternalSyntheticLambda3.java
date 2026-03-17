package br.com.xpinc.stock.management.position.ordertable.data;

import com.google.android.gms.internal.gtm.zzqq;
import io.reactivex.functions.Function;
import java.util.List;
import java.util.Random;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3 implements Function {
    public static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    public static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function1 ColorUtils;

    public static int IsEnabledMessage() {
        int i = IsEnabledMessage;
        int i2 = i % 7484046;
        IsEnabledMessage = i + 1;
        if (i2 != 0) {
            return ColorUtilsCompanion;
        }
        int iNextInt = new Random().nextInt(1865764462);
        ColorUtilsCompanion = iNextInt;
        return iNextInt;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        List list;
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            list = (List) StockPositionOrderTableTableRepositoryImpl.IsEnabledMessageCompanion(-1510699212, new Object[]{this.ColorUtils, obj}, 1510699212, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
            int i3 = 2 / 0;
        } else {
            list = (List) StockPositionOrderTableTableRepositoryImpl.IsEnabledMessageCompanion(-1510699212, new Object[]{this.ColorUtils, obj}, 1510699212, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
        }
        int i4 = FlutterError + 91;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 15 / 0;
        }
        return list;
    }

    public /* synthetic */ StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3(Function1 function1) {
        this.ColorUtils = function1;
    }
}
