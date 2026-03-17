package br.com.xp.signature.screen.presentation;

import java.util.Random;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ElectronicSignaturePresenter$$ExternalSyntheticLambda7 implements Function1 {
    public static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public static int FlutterError;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ ElectronicSignaturePresenter IsEnabledMessage;

    public static int ColorUtilsCompanion() {
        int i = FlutterError;
        int i2 = i % 7328941;
        FlutterError = i + 1;
        if (i2 != 0) {
            return ColorUtils;
        }
        int iNextInt = new Random().nextInt();
        ColorUtils = iNextInt;
        return iNextInt;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ElectronicSignaturePresenter electronicSignaturePresenter = this.IsEnabledMessage;
        Integer num = (Integer) obj;
        if (i3 != 0) {
            return ElectronicSignaturePresenter.$r8$lambda$ArsSODW2kSYBI2uks8BMfx3tuVc(electronicSignaturePresenter, num);
        }
        ElectronicSignaturePresenter.$r8$lambda$ArsSODW2kSYBI2uks8BMfx3tuVc(electronicSignaturePresenter, num);
        throw null;
    }

    public /* synthetic */ ElectronicSignaturePresenter$$ExternalSyntheticLambda7(ElectronicSignaturePresenter electronicSignaturePresenter) {
        this.IsEnabledMessage = electronicSignaturePresenter;
    }
}
